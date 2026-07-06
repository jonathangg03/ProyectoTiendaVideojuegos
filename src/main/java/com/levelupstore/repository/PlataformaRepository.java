package com.levelupstore.repository;

import com.levelupstore.domain.Plataforma;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlataformaRepository extends JpaRepository<Plataforma, Integer> {

    // Recupera únicamente las plataformas activas
    public List<Plataforma> findByActivoTrue();

}
