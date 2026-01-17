package az.developia.restaurantservice.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemResponse {

    private Long id;
    private String menuItemName;
    private int quantity;
    private BigDecimal price;
}