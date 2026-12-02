package cl.duoc.levelup_backend.service;

import cl.duoc.levelup_backend.dto.RegistroRequest;
import cl.duoc.levelup_backend.dto.UsuarioRequest;
import cl.duoc.levelup_backend.dto.UsuarioResponse;
import cl.duoc.levelup_backend.model.Rol;
import cl.duoc.levelup_backend.model.Usuario;
import cl.duoc.levelup_backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public List<UsuarioResponse> listar() {
        return repo.findAll().stream().map(UsuarioResponse::from).toList();
    }

    public UsuarioResponse obtener(Long id) {
        return UsuarioResponse.from(buscar(id));
    }

    // Registro público: el rol siempre es CLIENTE
    public UsuarioResponse registrar(RegistroRequest req) {
        validarCorreoLibre(req.correo(), null);
        Usuario u = new Usuario();
        u.setRun(req.run());
        u.setNombre(req.nombre());
        u.setApellidos(req.apellidos());
        u.setCorreo(req.correo());
        u.setRegion(req.region());
        u.setPassword(encoder.encode(req.password()));
        u.setRol(Rol.CLIENTE);
        return UsuarioResponse.from(repo.save(u));
    }

    // Creación por un administrador: puede elegir el rol
    public UsuarioResponse crear(UsuarioRequest req) {
        if (req.password() == null || req.password().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
        }
        validarCorreoLibre(req.correo(), null);
        Usuario u = new Usuario();
        copiarDatos(u, req);
        u.setPassword(encoder.encode(req.password()));
        return UsuarioResponse.from(repo.save(u));
    }

    public UsuarioResponse actualizar(Long id, UsuarioRequest req) {
        Usuario u = buscar(id);
        validarCorreoLibre(req.correo(), id);
        copiarDatos(u, req);
        // Si no envían contraseña, se conserva la actual
        if (req.password() != null && !req.password().isBlank()) {
            u.setPassword(encoder.encode(req.password()));
        }
        return UsuarioResponse.from(repo.save(u));
    }

    public void eliminar(Long id) {
        repo.delete(buscar(id));
    }

    // ---- auxiliares ----

    private Usuario buscar(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    private void validarCorreoLibre(String correo, Long idExcluido) {
        repo.findByCorreoIgnoreCase(correo)
            .filter(otro -> !otro.getId().equals(idExcluido))
            .ifPresent(otro -> {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Ese correo ya está registrado");
            });
    }

    private void copiarDatos(Usuario u, UsuarioRequest req) {
        u.setRun(req.run());
        u.setNombre(req.nombre());
        u.setApellidos(req.apellidos());
        u.setCorreo(req.correo());
        u.setRegion(req.region());
        u.setRol(req.rol() != null ? req.rol() : Rol.CLIENTE);
    }
}