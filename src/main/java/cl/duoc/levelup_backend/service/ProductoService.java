package cl.duoc.levelup_backend.service;

import cl.duoc.levelup_backend.model.Producto;
import cl.duoc.levelup_backend.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository repo;

    public List<Producto> listar() {
        return repo.findAll();
    }

    public Producto obtener(Long id) {
        return repo.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    public Producto crear(Producto producto) {
        if (repo.existsByCodigo(producto.getCodigo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                "Ya existe un producto con el código " + producto.getCodigo());
        }
        producto.setId(null);   // el id lo genera la base de datos
        return repo.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        Producto existente = obtener(id);

        repo.findByCodigo(datos.getCodigo())
            .filter(otro -> !otro.getId().equals(id))
            .ifPresent(otro -> {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Ya existe otro producto con el código " + datos.getCodigo());
            });

        existente.setCodigo(datos.getCodigo());
        existente.setNombre(datos.getNombre());
        existente.setCategoria(datos.getCategoria());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        existente.setImagen(datos.getImagen());
        existente.setStock(datos.getStock());
        return repo.save(existente);
    }

    public void eliminar(Long id) {
        repo.delete(obtener(id));
    }
}
