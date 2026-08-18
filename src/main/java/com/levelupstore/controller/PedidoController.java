package com.levelupstore.controller;

import com.levelupstore.service.PedidoService;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pedido")
public class PedidoController {

    private final PedidoService s;

    public PedidoController(PedidoService s) {
        this.s = s;
    }

    @GetMapping("/comprobante/{id}")
    String comprobante(@PathVariable Integer id, Model m) {
        m.addAttribute("pedido", s.detalle(id));
        return "pedido/comprobante";
    }

    @GetMapping("/historial")
    String historial(Principal p, Model m) {
        m.addAttribute("pedidos", s.historial(p.getName()));
        return "pedido/historial";
    }
}
