package com.levelupstore.repository;

import com.levelupstore.domain.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository
        extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByUsername(String username);

    Optional<Usuario> findByUsernameAndActivoTrue(
            String username
    );

    boolean existsByUsername(String username);

    boolean existsByCorreo(String correo);
}