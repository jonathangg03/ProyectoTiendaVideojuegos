package com.levelupstore.controller;

import com.levelupstore.domain.Usuario;
import com.levelupstore.service.ArticuloService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    private final ArticuloService s;

    public IndexController(ArticuloService s) {
        this.s = s;
    }

    @GetMapping("/")
    String index(Model m) {
        m.addAttribute("destacados", s.getDestacados());
        return "index";
    }

    @GetMapping("/login")
    String login() {
        return "login";
    }

    @GetMapping("/acceso-denegado")
    String denied() {
        return "acceso_denegado";
    }
}
