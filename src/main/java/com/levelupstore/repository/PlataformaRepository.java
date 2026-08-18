package com.levelupstore.repository;

import com.levelupstore.domain.Plataforma;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlataformaRepository extends JpaRepository<Plataforma, Integer> {

    List<Plataforma> findByActivoTrue();
}
