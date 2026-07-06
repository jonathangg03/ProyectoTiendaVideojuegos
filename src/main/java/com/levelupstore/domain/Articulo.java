package com.levelupstore.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

@Data
@Entity
@Table(name = "articulo")
public class Articulo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_articulo")
    private Integer idArticulo;

    @Column(unique = true, nullable = false, length = 75)
    private String descripcion;

    @Column(columnDefinition = "TEXT")
    private String detalle;

    @Column(precision = 12, scale = 2)
    private BigDecimal precio;

    private Integer existencias;

    @Column(name = "ruta_imagen", length = 1024)
    private String rutaImagen;

    private boolean destacado;

    private boolean activo;

    // Relación Muchos a Uno con Categoría
    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;

    // Relación Muchos a Uno con Plataforma
    @ManyToOne
    @JoinColumn(name = "id_plataforma")
    private Plataforma plataforma;

}