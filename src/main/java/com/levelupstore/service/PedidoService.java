package com.levelupstore.service;

import com.levelupstore.domain.*;
import com.levelupstore.repository.*;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PedidoService {

    private final PedidoRepository r;

    public PedidoService(PedidoRepository r) {
        this.r = r;
    }

    @Transactional(readOnly = true)
    public Pedido detalle(Integer id) {
        return r.findConDetalle(id).orElseThrow();
    }

    @Transactional(readOnly = true)
    public List<Pedido> historial(String u) {
        return r.findByUsuarioUsernameOrderByFechaDesc(u);
    }
}
