package az.developia.restaurantservice.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class AddWaiterRequest {

    @NotBlank(message = "Username cannot be blank")
    @Size(min = 4, max = 20, message = "Username must be between 4 and 20 characters")
    private String username;

    @NotBlank(message = "Password cannot be blank")
    @Size(min = 4, max = 20, message = "Password must be between 4 and 20 characters")
    private String password;

    @NotBlank(message = "Name cannot be blank")
    private String name;
}