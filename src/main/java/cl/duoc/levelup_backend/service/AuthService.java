package cl.duoc.levelup_backend.service;

import cl.duoc.levelup_backend.dto.LoginRequest;
import cl.duoc.levelup_backend.dto.LoginResponse;
import cl.duoc.levelup_backend.dto.UsuarioResponse;
import cl.duoc.levelup_backend.model.Usuario;
import cl.duoc.levelup_backend.repository.UsuarioRepository;
import cl.duoc.levelup_backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public LoginResponse login(LoginRequest req) {
        // Mismo mensaje si falla el correo o la contraseña, para no revelar cuál fue
        Usuario u = repo.findByCorreoIgnoreCase(req.correo())
                .filter(x -> encoder.matches(req.password(), x.getPassword()))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos"));
        return new LoginResponse(jwt.generar(u), UsuarioResponse.from(u));
    }

    // Renovación: con un token todavía válido se obtiene uno nuevo
    public LoginResponse renovar(String correo) {
        Usuario u = repo.findByCorreoIgnoreCase(correo)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Usuario no encontrado"));
        return new LoginResponse(jwt.generar(u), UsuarioResponse.from(u));
    }
}