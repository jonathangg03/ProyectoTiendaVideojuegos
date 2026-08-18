package com.levelupstore.controller;

import com.levelupstore.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CatalogoController {

    private final ArticuloService a;
    private final CategoriaService c;
    private final PlataformaService p;

    public CatalogoController(ArticuloService a, CategoriaService c, PlataformaService p) {
        this.a = a;
        this.c = c;
        this.p = p;
    }

    @GetMapping("/catalogo")
    String catalogo(Model m) {
        m.addAttribute("articulos", a.getArticulos(true));
        m.addAttribute("categorias", c.getCategorias(true));
        m.addAttribute("plataformas", p.getPlataformas(true));
        return "catalogo";
    }

    @GetMapping("/catalogo/detalle/{id}")
    String detalle(@PathVariable Integer id, Model m) {
        m.addAttribute("articulo", a.getArticulo(id).orElseThrow());
        return "detalle";
    }
}

