package com.levelupstore.controller;

import com.levelupstore.domain.Articulo;
import com.levelupstore.service.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/articulo")
public class ArticuloController {

    private final ArticuloService s;
    private final CategoriaService cs;
    private final PlataformaService ps;

    public ArticuloController(ArticuloService s, CategoriaService cs, PlataformaService ps) {
        this.s = s;
        this.cs = cs;
        this.ps = ps;
    }

    @GetMapping("/listado")
    String listado(Model m) {
        var x = s.getArticulos(false);
        m.addAttribute("articulos", x);
        m.addAttribute("totalArticulos", x.size());
        m.addAttribute("categorias", cs.getCategorias(true));
        m.addAttribute("plataformas", ps.getPlataformas(true));
        return "articulo/listado";
    }

    @PostMapping("/guardar")
    String guardar(@Valid Articulo x, BindingResult b) {
        if (!b.hasErrors()) {
            s.save(x);
        }
        return "redirect:/articulo/listado";
    }

    @GetMapping("/modificar/{id}")
    String modificar(@PathVariable Integer id, Model m) {
        m.addAttribute("articulo", s.getArticulo(id).orElseThrow());
        m.addAttribute("categorias", cs.getCategorias(true));
        m.addAttribute("plataformas", ps.getPlataformas(true));
        return "articulo/modifica";
    }

    @PostMapping("/eliminar")
    String eliminar(@RequestParam Integer idArticulo) {
        s.delete(idArticulo);
        return "redirect:/articulo/listado";
    }
}
