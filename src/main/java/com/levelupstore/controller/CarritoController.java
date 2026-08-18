package com.levelupstore.controller;

import com.levelupstore.service.*;
import jakarta.servlet.http.HttpSession;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    private final CarritoService c;
    private final UsuarioService u;

    public CarritoController(CarritoService c, UsuarioService u) {
        this.c = c;
        this.u = u;
    }

    @GetMapping
    String ver(HttpSession s, Model m) {
        var x = c.obtener(s);
        m.addAttribute("items", x);
        m.addAttribute("total", c.total(x));
        return "carrito";
    }

    @PostMapping("/agregar")
    String agregar(@RequestParam Integer idArticulo, HttpSession s, RedirectAttributes r) {
        try {
            var x = c.obtener(s);
            c.agregar(x, idArticulo);
            c.guardar(s, x);
            r.addFlashAttribute("todoOk", "Artículo agregado");
        } catch (Exception e) {
            r.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/carrito";
    }

    @PostMapping("/actualizar")
    String actualizar(@RequestParam Integer idArticulo, @RequestParam int cantidad, HttpSession s) {
        var x = c.obtener(s);
        c.actualizar(x, idArticulo, cantidad);
        c.guardar(s, x);
        return "redirect:/carrito";
    }

    @PostMapping("/eliminar/{id}")
    String eliminar(@PathVariable Integer id, HttpSession s) {
        var x = c.obtener(s);
        c.eliminar(x, id);
        c.guardar(s, x);
        return "redirect:/carrito";
    }

    @PostMapping("/confirmar")
    String confirmar(HttpSession s, Principal p, RedirectAttributes r) {
        if (p == null) {
            return "redirect:/login";
        }
        var pedido = c.comprar(c.obtener(s), u.porUsername(p.getName()));
        c.obtener(s).clear();
        return "redirect:/pedido/comprobante/" + pedido.getIdPedido();
    }
}
