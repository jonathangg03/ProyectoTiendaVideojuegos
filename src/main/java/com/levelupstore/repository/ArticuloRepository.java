package com.levelupstore.repository;

import com.levelupstore.domain.Articulo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Integer> {

    // Recupera únicamente los artículos activos
    public List<Articulo> findByActivoTrue();

    // Recupera artículos destacados
    public List<Articulo> findByDestacadoTrue();

}