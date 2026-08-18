package com.levelupstore.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

@Data
@Entity
@Table(name = "articulo")
public class Articulo implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_articulo")
    private Integer idArticulo;
    
    @NotBlank
    @Size(max = 75)
    @Column(nullable = false, unique = true, length = 75)
    private String descripcion;
    
    @Column(columnDefinition = "TEXT")
    private String detalle;
    
    @NotNull
    @DecimalMin("0.0")
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precio;
    
    @NotNull
    @Min(0)
    @Column(nullable = false)
    private Integer existencias;
    
    @Column(name = "ruta_imagen", length = 1024)
    private String rutaImagen;
    
    private boolean destacado;
    
    private boolean activo;
    
    @NotNull
    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false)
    private Categoria categoria;
    
    @NotNull
    @ManyToOne
    @JoinColumn(name = "id_plataforma", nullable = false)
    private Plataforma plataforma;
}
