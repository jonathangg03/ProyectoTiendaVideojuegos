package com.levelupstore.controller;

import com.levelupstore.domain.Usuario;
import com.levelupstore.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    private final UsuarioService s;

    public RegistroController(UsuarioService s) {
        this.s = s;
    }

    @GetMapping
    String form(Model m) {
        m.addAttribute("usuario", new Usuario());
        return "registro";
    }

    @PostMapping("/guardar")
    String guardar(@Valid @ModelAttribute Usuario u, BindingResult b, Model m) {
        if (b.hasErrors()) {
            return "registro";
        }
        try {
            s.registrar(u);
            return "redirect:/login?registro=true";
        } catch (Exception e) {
            m.addAttribute("error", e.getMessage());
            return "registro";
        }
    }
}
