package az.developia.restaurantservice.request;

import lombok.Data;

@Data
public class AddCategoryRequest {
    private String name;
    private String description;
}