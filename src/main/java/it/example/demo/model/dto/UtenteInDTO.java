package it.example.demo.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UtenteInDTO {
    
    @Email
    @NotBlank
    private String username;
    @NotBlank
    private String password;
}
