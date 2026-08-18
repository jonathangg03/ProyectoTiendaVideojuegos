package com.levelupstore.service;

import com.levelupstore.domain.*;
import com.levelupstore.repository.*;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CarritoService {

    private static final String KEY = "carrito";
    private final ArticuloRepository ar;
    private final PedidoRepository pr;

    public CarritoService(ArticuloRepository ar, PedidoRepository pr) {
        this.ar = ar;
        this.pr = pr;
    }

    public List<Item> obtener(HttpSession s) {
        var c = (List<Item>) s.getAttribute(KEY);
        if (c == null) {
            c = new ArrayList<>();
            s.setAttribute(KEY, c);
        }
        return c;
    }

    public void guardar(HttpSession s, List<Item> c) {
        s.setAttribute(KEY, c);
    }

    public void agregar(List<Item> c, Integer id) {
        var a = ar.findById(id).orElseThrow();
        if (!a.isActivo() || a.getExistencias() < 1) {
            throw new IllegalStateException("Sin existencias");
        }
        var i = c.stream().filter(x -> x.getArticulo().getIdArticulo().equals(id)).findFirst();
        if (i.isPresent()) {
            if (i.get().getCantidad() + 1 > a.getExistencias()) {
                throw new IllegalStateException("Stock insuficiente");
            }
            i.get().setCantidad(i.get().getCantidad() + 1);
        } else {
            c.add(new Item(a, 1, a.getPrecio()));
        }
    }

    public void actualizar(List<Item> c, Integer id, int q) {
        if (q <= 0) {
            eliminar(c, id);
            return;
        }
        var i = c.stream().filter(x -> x.getArticulo().getIdArticulo().equals(id)).findFirst().orElseThrow();
        var a = ar.findById(id).orElseThrow();
        if (q > a.getExistencias()) {
            throw new IllegalStateException("Stock insuficiente");
        }
        i.setCantidad(q);
    }

    public void eliminar(List<Item> c, Integer id) {
        c.removeIf(x -> x.getArticulo().getIdArticulo().equals(id));
    }

    public BigDecimal total(List<Item> c) {
        return c.stream().map(Item::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Transactional
    public Pedido comprar(List<Item> c, Usuario u) {
        if (c.isEmpty()) {
            throw new IllegalStateException("Carrito vacío");
        }
        var p = new Pedido();
        p.setUsuario(u);
        p.setFecha(LocalDateTime.now());
        p.setEstado(EstadoPedido.Pagado);
        p.setTotal(total(c));
        for (var i : c) {
            var a = ar.findById(i.getArticulo().getIdArticulo()).orElseThrow();
            if (i.getCantidad() > a.getExistencias()) {
                throw new IllegalStateException("Stock insuficiente: " + a.getDescripcion());
            }
            a.setExistencias(a.getExistencias() - i.getCantidad());
            var d = new DetallePedido();
            d.setPedido(p);
            d.setArticulo(a);
            d.setCantidad(i.getCantidad());
            d.setPrecioHistorico(i.getPrecioHistorico());
            d.setSubtotal(i.getSubtotal());
            p.getDetalles().add(d);
        }
        return pr.save(p);
    }
}
