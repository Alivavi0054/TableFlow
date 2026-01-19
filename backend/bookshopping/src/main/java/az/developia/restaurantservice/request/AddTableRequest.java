package az.developia.restaurantservice.request;

import lombok.Data;

@Data
public class AddTableRequest {
    private String tableNumber;
    private Integer capacity;
    private Boolean available;
}