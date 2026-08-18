package com.levelupstore.controller;

import com.levelupstore.domain.Plataforma;
import com.levelupstore.service.*;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/plataforma")
public class PlataformaController {

    private final PlataformaService s;

    public PlataformaController(PlataformaService s) {
        this.s = s;
    }

    @GetMapping("/listado")
    String listado(Model m) {
        var x = s.getPlataformas(false);
        m.addAttribute("plataformas", x);
        m.addAttribute("totalPlataformas", x.size());
        return "plataforma/listado";
    }

    @PostMapping("/guardar")
    String guardar(@Valid Plataforma x, BindingResult b) {
        if (!b.hasErrors()) {
            s.save(x);
        }
        return "redirect:/plataforma/listado";
    }

    @GetMapping("/modificar/{id}")
    String modificar(@PathVariable Integer id, Model m) {
        m.addAttribute("plataforma", s.getPlataforma(id).orElseThrow());
        return "plataforma/modifica";
    }

    @PostMapping("/eliminar")
    String eliminar(@RequestParam Integer idPlataforma) {
        s.delete(idPlataforma);
        return "redirect:/plataforma/listado";
    }
}
