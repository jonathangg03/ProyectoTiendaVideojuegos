package com.levelupstore.service;

import com.levelupstore.domain.*;
import com.levelupstore.repository.*;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PlataformaService {

    private final PlataformaRepository r;

    public PlataformaService(PlataformaRepository r) {
        this.r = r;
    }

    @Transactional(readOnly = true)
    public List<Plataforma> getPlataformas(boolean a) {
        return a ? r.findByActivoTrue() : r.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Plataforma> getPlataforma(Integer id) {
        return r.findById(id);
    }

    @Transactional
    public void save(Plataforma a) {
        r.save(a);
    }

    @Transactional
    public void delete(Integer id) {
        if (!r.existsById(id)) {
            throw new IllegalArgumentException("Plataforma inexistente");
        }
        r.deleteById(id);
    }
}
