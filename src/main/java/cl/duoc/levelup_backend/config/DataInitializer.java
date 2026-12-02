package cl.duoc.levelup_backend.config;

import cl.duoc.levelup_backend.model.Producto;
import cl.duoc.levelup_backend.model.Rol;
import cl.duoc.levelup_backend.model.Usuario;
import cl.duoc.levelup_backend.repository.ProductoRepository;
import cl.duoc.levelup_backend.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner cargarDatos(ProductoRepository productos,
                                  UsuarioRepository usuarios,
                                  PasswordEncoder encoder) {
        return args -> {
            cargar(productos, "JM001", "Juegos de Mesa", "Catan", 29990, "Catan",
                "Clásico juego de estrategia para colonizar la isla de Catan. Ideal para 3-4 jugadores.");
            cargar(productos, "JM002", "Juegos de Mesa", "Carcassonne", 24990, "Carcassonne",
                "Juego de colocación de fichas para construir el paisaje de la fortaleza medieval. Para 2-5 jugadores.");
            cargar(productos, "AC001", "Accesorios", "Controlador Inalámbrico Xbox Series X", 59990, "Xbox Controller",
                "Botones mapeables y respuesta táctil mejorada. Compatible con Xbox y PC.");
            cargar(productos, "AC002", "Accesorios", "Auriculares Gamer HyperX Cloud II", 79990, "HyperX Cloud II",
                "Sonido envolvente, micrófono desmontable y almohadillas de espuma viscoelástica.");
            cargar(productos, "CO001", "Consolas", "PlayStation 5", 549990, "PlayStation 5",
                "Consola de última generación con gráficos impresionantes y tiempos de carga ultrarrápidos.");
            cargar(productos, "CG001", "Computadores Gamers", "PC Gamer ASUS ROG Strix", 1299990, "ASUS ROG Strix",
                "Equipo potente para gamers exigentes, con los últimos componentes.");
            cargar(productos, "SG001", "Sillas Gamers", "Silla Gamer Secretlab Titan", 349990, "Secretlab Titan",
                "Soporte ergonómico y ajustes personalizables para sesiones de juego prolongadas.");
            cargar(productos, "MS001", "Mouse", "Mouse Gamer Logitech G502 HERO", 49990, "Logitech G502",
                "Sensor de alta precisión y botones personalizables para un control preciso.");
            cargar(productos, "MP001", "Mousepad", "Mousepad Razer Goliathus Extended Chroma", 29990, "Razer Goliathus",
                "Área de juego amplia con iluminación RGB personalizable.");
            cargar(productos, "PP001", "Poleras Personalizadas", "Polera Gamer Personalizada 'Level-Up'", 14990, "Polera Level-Up",
                "Polera cómoda y estilizada que puedes personalizar con tu gamer tag.");

            if (usuarios.findByCorreoIgnoreCase("admin@levelup.com").isEmpty()) {
                Usuario admin = new Usuario();
                admin.setNombre("Admin");
                admin.setCorreo("admin@levelup.com");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRol(Rol.ADMINISTRADOR);
                usuarios.save(admin);
            }
        };
    }

    private void cargar(ProductoRepository repo, String codigo, String categoria, String nombre,
                        int precio, String textoImagen, String descripcion) {
        if (repo.existsByCodigo(codigo)) return;
        Producto p = new Producto();
        p.setCodigo(codigo);
        p.setCategoria(categoria);
        p.setNombre(nombre);
        p.setPrecio(precio);
        p.setDescripcion(descripcion);
        p.setImagen("https://placehold.co/400x300/111111/39FF14?text=" + textoImagen.replace(" ", "%20"));
        p.setStock(10);
        repo.save(p);
    }
}