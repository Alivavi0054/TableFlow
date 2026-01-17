package az.developia.restaurantservice.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddCategoryRequest {

    @NotBlank(message = "Name cannot be blank")
    private String name;
}