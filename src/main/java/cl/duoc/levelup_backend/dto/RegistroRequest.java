package cl.duoc.levelup_backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistroRequest(
        String run,
        @NotBlank String nombre,
        String apellidos,
        @NotBlank @Email String correo,
        @NotBlank @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres") String password,
        String region
) {}