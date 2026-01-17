package az.developia.restaurantservice.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CustomerResponse {

    private Long id;
    private String name;
    private String surname;
    private String email;
    private String phone;
    private LocalDate birthday;
    private String username;
    private String profilePictureUrl;
}
