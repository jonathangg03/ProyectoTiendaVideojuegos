package com.levelupstore.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import lombok.Data;

@Data
@Entity
@Table(name = "usuario")
public class Usuario implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;
    
    @NotBlank
    @Size(max = 30)
    @Column(nullable = false, unique = true, length = 30)
    private String username;
    
    @NotBlank
    @Column(nullable = false, length = 512)
    private String password;
    
    @NotBlank
    @Size(max = 30)
    private String nombre;
    
    @NotBlank
    @Size(max = 50)
    private String apellidos;
    
    @NotBlank
    @Email
    @Size(max = 75)
    @Column(unique = true)
    private String correo;
    
    private String telefono;
    
    @Column(name = "ruta_imagen", length = 1024)
    private String rutaImagen;
    
    private boolean activo;
    
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "usuario_rol", joinColumns = @JoinColumn(name = "id_usuario"), inverseJoinColumns = @JoinColumn(name = "id_rol"))
    private Set<Rol> roles = new HashSet<>();
}
