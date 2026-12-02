package cl.duoc.levelup_backend.dto;

public record LoginResponse(
        String token,
        UsuarioResponse usuario
) {}