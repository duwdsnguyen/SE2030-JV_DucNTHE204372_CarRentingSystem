package hsf.fucar.dto;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Getter
@Setter
public class AccountDto {
    private Integer accountId;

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
    @Size(max = 10)
    private String role;
}
