package com.levelupstore.service;

import com.levelupstore.domain.*;
import com.levelupstore.repository.*;
import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    private final UsuarioRepository ur;
    private final RolRepository rr;
    private final PasswordEncoder pe;

    public UsuarioService(UsuarioRepository ur, RolRepository rr, PasswordEncoder pe) {
        this.ur = ur;
        this.rr = rr;
        this.pe = pe;
    }

    @Transactional
    public void registrar(Usuario u) {
        if (ur.existsByUsername(u.getUsername()) || ur.existsByCorreo(u.getCorreo())) {
            throw new IllegalArgumentException("Usuario o correo existente");
        }
        u.setPassword(pe.encode(u.getPassword()));
        u.setActivo(true);
        u.getRoles().add(rr.findByRol("CLIENTE").orElseThrow());
        ur.save(u);
    }

    @Transactional(readOnly = true)
    public Usuario porUsername(String u) {
        return ur.findByUsername(u).orElseThrow();
    }
    
    @Transactional(readOnly = true)
public List<Usuario> getUsuarios() {
    return ur.findAll();
}

@Transactional(readOnly = true)
public Optional<Usuario> getUsuario(Integer idUsuario) {
    return ur.findById(idUsuario);
}

@Transactional(readOnly = true)
public List<Rol> getTodosLosRoles() {
    return rr.findAll();
}

@Transactional
public void asignarRol(
        Integer idUsuario,
        Integer idRol) {

    Usuario usuario = ur
            .findById(idUsuario)
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "El usuario seleccionado no existe."
                    )
            );

    Rol rol = rr
            .findById(idRol)
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "El rol seleccionado no existe."
                    )
            );

    boolean yaAsignado = usuario.getRoles()
            .stream()
            .anyMatch(rolAsignado ->
                    rolAsignado.getIdRol().equals(idRol)
            );

    if (yaAsignado) {
        throw new IllegalStateException(
                "El usuario ya tiene asignado ese rol."
        );
    }

    usuario.getRoles().add(rol);
    ur.save(usuario);
}

@Transactional
public void eliminarRol(
        Integer idUsuario,
        Integer idRol) {

    Usuario usuario = ur
            .findById(idUsuario)
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "El usuario seleccionado no existe."
                    )
            );

    boolean eliminado = usuario.getRoles()
            .removeIf(rol ->
                    rol.getIdRol().equals(idRol)
            );

    if (!eliminado) {
        throw new IllegalStateException(
                "El usuario no tiene asignado ese rol."
        );
    }

    if (usuario.getRoles().isEmpty()) {
        throw new IllegalStateException(
                "El usuario debe conservar al menos un rol."
        );
    }

    ur.save(usuario);
}
}
