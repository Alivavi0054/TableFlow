package az.developia.restaurantservice.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class CreateOrderRequest {

    @NotNull(message = "Table ID cannot be null")
    private Long tableId;

    @NotNull(message = "Order items cannot be null")
    private List<AddOrderItemRequest> items;
}