package az.developia.restaurantservice.request;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AddCustomerRequest {

    @NotBlank(message = "Ad boş ola bilməz")
    private String name;

    @NotBlank(message = "Soyad boş ola bilməz")
    private String surname;

    @NotBlank(message = "Email boş ola bilməz")
    @Email(message = "Verilən dəyər email formatında olmalıdır. Nümunə(example12@gmail.com)")
    private String email;

    @NotBlank(message = "Telefon nömrəsi boş ola bilməz")
    @Pattern(regexp = "[0-9]{10}", message = "Verilən telefon nömrəsi 10 simvoldan ibarət olmalıdır. Nümunə(055XXXXXXX)")
    private String phone;

    @NotNull(message = "Doğum tarixi boş ola bilməz")
    @Past(message = "Verilən tarix gələcək ola bilməz")
    @JsonDeserialize(using = LocalDateDeserializer.class)
    private LocalDate birthday;

    @NotBlank(message = "İstifadəçi adı boş ola bilməz")
    @Size(min = 4, max = 10, message = "İstifadəçi adı minimum 4, maksimum isə 10 simvoldan ibarət ola bilər")
    private String username;

    @NotBlank(message = "Şifrə boş ola bilməz")
    @Size(min = 4, max = 10, message = "Şifrə minimum 4, maksimum isə 10 simvoldan ibarət ola bilər")
    private String password;
}
