package az.developia.restaurantservice.controller;

import az.developia.restaurantservice.entity.OrderEntity;
import az.developia.restaurantservice.request.AddOrderItemRequest;
import az.developia.restaurantservice.request.CreateOrderRequest;
import az.developia.restaurantservice.request.UpdateOrderStatusRequest;
import az.developia.restaurantservice.response.OrderResponse;
import az.developia.restaurantservice.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('WAITER') or hasRole('ADMIN')")
    @Operation(summary = "Create a new order with table assignment")
    public OrderResponse createOrder(@RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request.getTableId());
    }

    @PostMapping("/{orderId}/items")
    @PreAuthorize("hasRole('WAITER') or hasRole('ADMIN')")
    @Operation(summary = "Add item to order")
    public OrderResponse addOrderItem(@PathVariable Long orderId, @RequestBody @Valid AddOrderItemRequest request) {
        return orderService.addOrderItem(orderId, request);
    }

    @PutMapping("/{orderId}/status")
    @PreAuthorize("hasRole('WAITER') or hasRole('ADMIN')")
    @Operation(summary = "Update order status")
    public OrderResponse updateOrderStatus(@PathVariable Long orderId, @RequestBody @Valid UpdateOrderStatusRequest request) {
        return orderService.updateOrderStatus(orderId, request);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('WAITER') or hasRole('ADMIN')")
    @Operation(summary = "Get order by ID")
    public OrderResponse getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping
    @PreAuthorize("hasRole('WAITER') or hasRole('ADMIN')")
    @Operation(summary = "Get orders for current waiter with filters")
    public Page<OrderResponse> getOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(required = false) OrderEntity.OrderStatus status) {
        Pageable pageable = PageRequest.of(page, size);
        return orderService.getOrders(pageable, date, status);
    }
}