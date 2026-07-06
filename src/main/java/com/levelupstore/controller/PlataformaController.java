package com.levelupstore.controller;

import com.levelupstore.domain.Plataforma;
import com.levelupstore.service.PlataformaService;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/plataforma")
public class PlataformaController {

    private final PlataformaService plataformaService;

    public PlataformaController(PlataformaService plataformaService) {
        this.plataformaService = plataformaService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var plataformas = plataformaService.getPlataformas(false);
        model.addAttribute("plataformas", plataformas);
        model.addAttribute("totalPlataformas", plataformas.size());
        return "/plataforma/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Plataforma plataforma) {
        plataformaService.save(plataforma);
        return "redirect:/plataforma/listado";
    }

    @GetMapping("/modificar/{idPlataforma}")
    public String modificar(@PathVariable("idPlataforma") Integer idPlataforma, Model model) {
        Optional<Plataforma> plataforma = plataformaService.getPlataforma(idPlataforma);

        if (plataforma.isPresent()) {
            model.addAttribute("plataforma", plataforma.get());
            return "/plataforma/modifica";
        }

        return "redirect:/plataforma/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer idPlataforma) {
        plataformaService.delete(idPlataforma);
        return "redirect:/plataforma/listado";
    }
}
