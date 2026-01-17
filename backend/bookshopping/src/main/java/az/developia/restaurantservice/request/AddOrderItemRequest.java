package az.developia.restaurantservice.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AddOrderItemRequest {

    @NotNull(message = "Menu item ID cannot be null")
    private Long menuItemId;

    @NotNull(message = "Quantity cannot be null")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;
}