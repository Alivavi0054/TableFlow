package az.developia.restaurantservice.response;

import az.developia.restaurantservice.entity.OrderEntity;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {

    private Long id;
    private String waiterUsername;
    private TableResponse table;
    private LocalDateTime createdAt;
    private BigDecimal totalAmount;
    private OrderEntity.OrderStatus status;
    private List<OrderItemResponse> items;
}