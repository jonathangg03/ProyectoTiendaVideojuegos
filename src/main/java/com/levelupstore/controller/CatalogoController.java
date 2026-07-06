package com.levelupstore.controller;

import com.levelupstore.service.ArticuloService;
import com.levelupstore.service.CategoriaService;
import com.levelupstore.service.PlataformaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class CatalogoController {

    private final ArticuloService articuloService;
    private final CategoriaService categoriaService;
    private final PlataformaService plataformaService;

    public CatalogoController(ArticuloService articuloService,
            CategoriaService categoriaService,
            PlataformaService plataformaService) {
        this.articuloService = articuloService;
        this.categoriaService = categoriaService;
        this.plataformaService = plataformaService;
    }

    @GetMapping("/catalogo")
    public String catalogo(Model model) {
        model.addAttribute("articulos", articuloService.getArticulos(true));
        model.addAttribute("categorias", categoriaService.getCategorias(true));
        model.addAttribute("plataformas", plataformaService.getPlataformas(true));
        return "catalogo";
    }

    @GetMapping("/catalogo/detalle/{idArticulo}")
    public String detalle(@PathVariable("idArticulo") Integer idArticulo,
            Model model) {
        var articulo = articuloService.getArticulo(idArticulo);

        if (articulo.isPresent()) {
            model.addAttribute("articulo", articulo.get());
            return "detalle";
        }

        return "redirect:/catalogo";

    }

    @GetMapping("/carrito")
    public String carrito() {
        return "carrito";
    }
}
