package com.levelupstore.service;

import com.levelupstore.domain.Articulo;
import com.levelupstore.repository.ArticuloRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ArticuloService {

    private final ArticuloRepository articuloRepository;

    public ArticuloService(ArticuloRepository articuloRepository) {
        this.articuloRepository = articuloRepository;
    }

    @Transactional(readOnly = true)
    public List<Articulo> getArticulos(boolean activo) {
        if (activo) {
            return articuloRepository.findByActivoTrue();
        }
        return articuloRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Articulo> getArticulosDestacados() {
        return articuloRepository.findByDestacadoTrue();
    }

    @Transactional(readOnly = true)
    public Optional<Articulo> getArticulo(Integer idArticulo) {
        return articuloRepository.findById(idArticulo);
    }

    @Transactional
    public void save(Articulo articulo) {
        articuloRepository.save(articulo);
    }

    @Transactional
    public void delete(Integer idArticulo) {
        articuloRepository.deleteById(idArticulo);
    }
}