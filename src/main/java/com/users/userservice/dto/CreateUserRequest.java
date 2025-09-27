package com.users.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequest {
    @NotBlank(message="field is required")
    private String firstname;
    @NotBlank(message="field is required")
    private String lastname;
    @Email
    private String email;
    @NotBlank(message="field is required")
    @Size(min=8)
    @Pattern(
      regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$",
      message = "Password must be 8+ chars, include upper, lower, digit, and special, and contain no spaces"
    )
    private String password;
    @Pattern(regexp = "^\\+?\\d{10,15}$")
    private String phoneNumber;
}
