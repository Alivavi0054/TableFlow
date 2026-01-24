package az.developia.restaurantservice.service;

import az.developia.restaurantservice.entity.*;
import az.developia.restaurantservice.exception.CustomException;
import az.developia.restaurantservice.repository.MenuItemRepository;
import az.developia.restaurantservice.repository.OrderItemRepository;
import az.developia.restaurantservice.repository.OrderRepository;
import az.developia.restaurantservice.repository.UserRepository;
import az.developia.restaurantservice.request.AddOrderItemRequest;
import az.developia.restaurantservice.request.UpdateOrderStatusRequest;
import az.developia.restaurantservice.response.OrderItemResponse;
import az.developia.restaurantservice.response.OrderResponse;
import az.developia.restaurantservice.response.TableResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final MenuItemRepository menuItemRepository;
    private final UserRepository userRepository;
    private final TableService tableService;

    @Transactional
    public OrderResponse createOrder(Long tableId) {
        UserEntity waiter = getCurrentWaiter();
        TableEntity table = tableService.getTableById(tableId);
        OrderEntity order = new OrderEntity();
        order.setWaiter(waiter);
        order.setTable(table);
        order.setStatus(OrderEntity.OrderStatus.CREATED);
        order.setTotalAmount(BigDecimal.ZERO);
        order = orderRepository.save(order);
        // Mark table as occupied
        tableService.markTableAsOccupied(tableId);
        return mapToResponse(order);
    }

    @Transactional
    public OrderResponse addOrderItem(Long orderId, AddOrderItemRequest request) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new CustomException("Order not found", "Not Found", 404));
        UserEntity waiter = getCurrentWaiter();
        if (!order.getWaiter().getId().equals(waiter.getId())) {
            throw new CustomException("Order does not belong to current waiter", "Forbidden", 403);
        }
        if (order.getStatus() != OrderEntity.OrderStatus.CREATED) {
            throw new CustomException("Cannot add items to order with status " + order.getStatus(), "Bad Request", 400);
        }
        MenuItemEntity menuItem = menuItemRepository.findById(request.getMenuItemId())
                .orElseThrow(() -> new CustomException("Menu item not found", "Not Found", 404));
        OrderItemEntity orderItem = new OrderItemEntity();
        orderItem.setOrder(order);
        orderItem.setMenuItem(menuItem);
        orderItem.setQuantity(request.getQuantity());
        orderItem.setPrice(menuItem.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        orderItem = orderItemRepository.save(orderItem);
        updateOrderTotal(order);
        return mapToResponse(order);
    }

    @Transactional
    public OrderResponse updateOrderStatus(Long orderId, UpdateOrderStatusRequest request) {
        OrderEntity order = orderRepository.findById(orderId)
                .orElseThrow(() -> new CustomException("Order not found", "Not Found", 404));
        UserEntity waiter = getCurrentWaiter();
        if (!order.getWaiter().getId().equals(waiter.getId())) {
            throw new CustomException("Order does not belong to current waiter", "Forbidden", 403);
        }
        order.setStatus(request.getStatus());
        order = orderRepository.save(order);
        // Mark table as available when order is completed
        if (request.getStatus() == OrderEntity.OrderStatus.COMPLETED && order.getTable() != null) {
            tableService.markTableAsAvailable(order.getTable().getId());
        }
        return mapToResponse(order);
    }

    public Page<OrderResponse> getOrders(Pageable pageable, LocalDate date, OrderEntity.OrderStatus status) {
        UserEntity waiter = getCurrentWaiter();
        Specification<OrderEntity> spec = (root, query, cb) -> cb.equal(root.get("waiter").get("id"), waiter.getId());
        if (date != null) {
            spec = spec.and((root, query, cb) -> cb.equal(cb.function("DATE", LocalDate.class, root.get("createdAt")), date));
        }
        if (status != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("status"), status));
        }
        Page<OrderEntity> entities = orderRepository.findAll(spec, pageable);
        return entities.map(this::mapToResponse);
    }

    public OrderResponse getOrderById(Long id) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new CustomException("Order not found", "Not Found", 404));
        UserEntity waiter = getCurrentWaiter();
        if (!order.getWaiter().getId().equals(waiter.getId())) {
            throw new CustomException("Order does not belong to current waiter", "Forbidden", 403);
        }
        return mapToResponse(order);
    }

    private UserEntity getCurrentWaiter() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        UserEntity user = userRepository.findByUsername(username)
                .orElseThrow(() -> new CustomException("User not found", "Internal Server Error", 500));
        if (!user.getRoles().stream().anyMatch(role -> "ROLE_WAITER".equals(role.getName()) || "ROLE_RESTAURANT_ADMIN".equals(role.getName()))) {
            throw new CustomException("User is not authorized to manage orders", "Forbidden", 403);
        }
        return user;
    }

    private void updateOrderTotal(OrderEntity order) {
        BigDecimal total = order.getItems().stream()
                .map(OrderItemEntity::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(total);
        orderRepository.save(order);
    }

    private OrderResponse mapToResponse(OrderEntity order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setWaiterUsername(order.getWaiter().getUsername());
        if (order.getTable() != null) {
            TableResponse tableResponse = new TableResponse();
            tableResponse.setId(order.getTable().getId());
            tableResponse.setTableNumber(order.getTable().getTableNumber());
            tableResponse.setCapacity(order.getTable().getCapacity());
            tableResponse.setAvailable(order.getTable().getAvailable());
            tableResponse.setCreatedAt(order.getTable().getCreatedAt());
            tableResponse.setUpdatedAt(order.getTable().getUpdatedAt());
            response.setTable(tableResponse);
        }
        response.setCreatedAt(order.getCreatedAt());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus());
        List<OrderItemResponse> items = (order.getItems() != null ? order.getItems() : new ArrayList<OrderItemEntity>()).stream().map(item -> {
            OrderItemResponse itemResponse = new OrderItemResponse();
            itemResponse.setId(item.getId());
            itemResponse.setMenuItemName(item.getMenuItem().getName());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setPrice(item.getPrice());
            return itemResponse;
        }).toList();
        response.setItems(items);
        return response;
    }
}