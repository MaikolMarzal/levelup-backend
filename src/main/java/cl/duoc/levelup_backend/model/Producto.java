package cl.duoc.levelup_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "productos")
@Getter @Setter
public class Producto {

     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true, length = 20)
    private String codigo;          // JM001, AC001, etc.

    @NotBlank
    @Column(nullable = false)
    private String nombre;

    @NotBlank
    private String categoria;

    @Column(length = 1000)
    private String descripcion;

    @NotNull @Positive
    @Column(nullable = false)
    private Integer precio;

    @Column(length = 500)
    private String imagen;

    @NotNull @PositiveOrZero
    @Column(nullable = false)
    private Integer stock = 0;
}
