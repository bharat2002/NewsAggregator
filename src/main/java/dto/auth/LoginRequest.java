package dto.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank
    @Size(min = 5, max = 30)
    private String username;
    @Size(min = 8, max = 30)
    private String password;
}
