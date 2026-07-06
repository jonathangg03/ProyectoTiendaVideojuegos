package com.levelupstore.service;

import com.levelupstore.domain.Plataforma;
import com.levelupstore.repository.PlataformaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PlataformaService {

    // Repositorio que permite acceder a la tabla Plataforma
    private final PlataformaRepository plataformaRepository;

    // Constructor con inyección de dependencias
    public PlataformaService(PlataformaRepository plataformaRepository) {
        this.plataformaRepository = plataformaRepository;
    }

    // Recupera todas las plataformas o únicamente las activas
    @Transactional(readOnly = true)
    public List<Plataforma> getPlataformas(boolean activo) {
        if (activo) {
            return plataformaRepository.findByActivoTrue();
        }
        return plataformaRepository.findAll();
    }

    // Recupera una plataforma por su identificador
    @Transactional(readOnly = true)
    public Optional<Plataforma> getPlataforma(Integer idPlataforma) {
        return plataformaRepository.findById(idPlataforma);
    }

    // Guarda una nueva plataforma o actualiza una existente
    @Transactional
    public void save(Plataforma plataforma) {
        plataformaRepository.save(plataforma);
    }

    // Elimina una plataforma por su identificador
    @Transactional
    public void delete(Integer idPlataforma) {
        plataformaRepository.deleteById(idPlataforma);
    }
}
