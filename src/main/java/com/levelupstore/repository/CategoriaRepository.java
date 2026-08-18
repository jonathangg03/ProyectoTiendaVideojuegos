package com.levelupstore.repository;

import com.levelupstore.domain.Categoria;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    List<Categoria> findByActivoTrue();
}
