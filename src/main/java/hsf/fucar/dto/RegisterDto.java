package hsf.fucar.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RegisterDto {
    @NotBlank
    @Size(max = 100)
    private String accountName;

    @NotBlank
    @Email
    @Size(max = 200)
    private String email;

    @NotBlank
    @Size(max = 200)
    private String password;

    @NotBlank
    @Size(max = 200)
    private String fullName;

    @NotBlank
    @Size(max = 15)
    private String mobile;

    @NotNull
    private LocalDate birthday;

    @NotBlank
    @Size(max = 20)
    private String identityCard;

    @NotBlank
    @Size(max = 20)
    private String licenceNumber;

    @NotNull
    private LocalDate licenceDate;
}
