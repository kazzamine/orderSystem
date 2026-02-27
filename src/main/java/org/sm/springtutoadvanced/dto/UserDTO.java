package org.sm.springtutoadvanced.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    @NotBlank(message = "Username can't be just whitespaces")
    @NotNull(message = "Username cannot be null")
    @Size(min = 3, max = 25,message = "Username must be between 3 and 25 characters")
    private String username;
    @NotBlank(message = "Role can't be just whitespaces")
    private String role;
    @NotBlank(message = "Password can't be just whitespaces")
    @NotNull(message = "Password cannot be null")
    private String password;
    private Long version;

}
