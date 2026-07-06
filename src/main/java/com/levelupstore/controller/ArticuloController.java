package com.levelupstore.controller;

import com.levelupstore.domain.Articulo;
import com.levelupstore.service.ArticuloService;
import com.levelupstore.service.CategoriaService;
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
@RequestMapping("/articulo")
public class ArticuloController {

    private final ArticuloService articuloService;
    private final CategoriaService categoriaService;
    private final PlataformaService plataformaService;

    public ArticuloController(ArticuloService articuloService,
                              CategoriaService categoriaService,
                              PlataformaService plataformaService) {
        this.articuloService = articuloService;
        this.categoriaService = categoriaService;
        this.plataformaService = plataformaService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        var articulos = articuloService.getArticulos(false);

        model.addAttribute("articulos", articulos);
        model.addAttribute("categorias", categoriaService.getCategorias(true));
        model.addAttribute("plataformas", plataformaService.getPlataformas(true));
        model.addAttribute("totalArticulos", articulos.size());

        return "/articulo/listado";
    }

    @PostMapping("/guardar")
    public String guardar(Articulo articulo) {
        articuloService.save(articulo);
        return "redirect:/articulo/listado";
    }

    @GetMapping("/modificar/{idArticulo}")
    public String modificar(@PathVariable("idArticulo") Integer idArticulo,
                            Model model) {

        Optional<Articulo> articulo = articuloService.getArticulo(idArticulo);

        if (articulo.isPresent()) {
            model.addAttribute("articulo", articulo.get());
            model.addAttribute("categorias", categoriaService.getCategorias(true));
            model.addAttribute("plataformas", plataformaService.getPlataformas(true));
            return "/articulo/modifica";
        }

        return "redirect:/articulo/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer idArticulo) {
        articuloService.delete(idArticulo);
        return "redirect:/articulo/listado";
    }
}