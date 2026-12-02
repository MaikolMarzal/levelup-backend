package cl.duoc.levelup_backend.controller;

import cl.duoc.levelup_backend.dto.LoginRequest;
import cl.duoc.levelup_backend.dto.LoginResponse;
import cl.duoc.levelup_backend.dto.RegistroRequest;
import cl.duoc.levelup_backend.dto.UsuarioResponse;
import cl.duoc.levelup_backend.service.AuthService;
import cl.duoc.levelup_backend.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Registro, inicio de sesión y renovación de token")
public class AuthController {

    private final UsuarioService usuarioService;
    private final AuthService authService;

    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un cliente nuevo")
    public UsuarioResponse registro(@Valid @RequestBody RegistroRequest req) {
        return usuarioService.registrar(req);
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión y obtener un token JWT")
    public LoginResponse login(@Valid @RequestBody LoginRequest req) {
        return authService.login(req);
    }

    @PostMapping("/refresh")
    @Operation(summary = "Renovar el token (requiere un token válido)")
    public LoginResponse refresh(Authentication authentication) {
        return authService.renovar(authentication.getName());
    }
}