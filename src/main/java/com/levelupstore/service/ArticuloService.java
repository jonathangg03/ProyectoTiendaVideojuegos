package com.levelupstore.service;

import com.levelupstore.domain.*;
import com.levelupstore.repository.*;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ArticuloService {

    private final ArticuloRepository r;

    public ArticuloService(ArticuloRepository r) {
        this.r = r;
    }

    @Transactional(readOnly = true)
    public List<Articulo> getArticulos(boolean a) {
        return a ? r.findByActivoTrue() : r.findAll();
    }

    @Transactional(readOnly = true)
    public List<Articulo> getDestacados() {
        return r.findByActivoTrueAndDestacadoTrue();
    }

    @Transactional(readOnly = true)
    public Optional<Articulo> getArticulo(Integer id) {
        return r.findById(id);
    }

    @Transactional
    public void save(Articulo a) {
        r.save(a);
    }

    @Transactional
    public void delete(Integer id) {
        if (!r.existsById(id)) {
            throw new IllegalArgumentException("Artículo inexistente");
        }
        r.deleteById(id);
    }
}
