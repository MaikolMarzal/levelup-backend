package cl.duoc.levelup_backend.dto;

import cl.duoc.levelup_backend.model.Rol;
import cl.duoc.levelup_backend.model.Usuario;

public record UsuarioResponse(
        Long id,
        String run,
        String nombre,
        String apellidos,
        String correo,
        String region,
        Rol rol
) {
    public static UsuarioResponse from(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getRun(), u.getNombre(), u.getApellidos(),
                u.getCorreo(), u.getRegion(), u.getRol());
    }
}