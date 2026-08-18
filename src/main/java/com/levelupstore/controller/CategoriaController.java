package com.levelupstore.controller;

import com.levelupstore.domain.Categoria;
import com.levelupstore.service.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService s;

    public CategoriaController(CategoriaService s) {
        this.s = s;
    }

    @GetMapping("/listado")
    String listado(Model m) {
        var x = s.getCategorias(false);
        m.addAttribute("categorias", x);
        m.addAttribute("totalCategorias", x.size());
        return "categoria/listado";
    }

    @PostMapping("/guardar")
    String guardar(@Valid Categoria x, BindingResult b) {
        if (!b.hasErrors()) {
            s.save(x);
        }
        return "redirect:/categoria/listado";
    }

    @GetMapping("/modificar/{id}")
    String modificar(@PathVariable Integer id, Model m) {
        m.addAttribute("categoria", s.getCategoria(id).orElseThrow());
        return "categoria/modifica";
    }

    @PostMapping("/eliminar")
    String eliminar(@RequestParam Integer idCategoria) {
        s.delete(idCategoria);
        return "redirect:/categoria/listado";
    }
}
