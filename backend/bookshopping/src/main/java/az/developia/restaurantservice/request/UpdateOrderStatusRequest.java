package az.developia.restaurantservice.request;

import az.developia.restaurantservice.entity.OrderEntity;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UpdateOrderStatusRequest {

    @NotNull(message = "Status cannot be null")
    private OrderEntity.OrderStatus status;
}