package com.levelupstore.repository;

import com.levelupstore.domain.Articulo;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticuloRepository extends JpaRepository<Articulo, Integer> {

    List<Articulo> findByActivoTrue();

    List<Articulo> findByActivoTrueAndDestacadoTrue();

    List<Articulo> findByActivoTrueAndDescripcionContainingIgnoreCase(String texto);
}
