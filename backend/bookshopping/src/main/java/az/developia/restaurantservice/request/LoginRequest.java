package az.developia.restaurantservice.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequest {

    @NotNull(message = "İstifadəçi adını yazmaq vacibdir")
    private String username;

    @NotNull(message = "Şifrəni yazmaq vacibdir")
    @Size(min = 4, max = 12, message = "Şifrə minimum 4 maksimum isə 12 simvoldan ibarət ola bilər")
    private String password;
}
