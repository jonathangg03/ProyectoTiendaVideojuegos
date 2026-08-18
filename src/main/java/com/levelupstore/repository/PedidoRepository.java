package com.levelupstore.repository;

import com.levelupstore.domain.Pedido;
import java.util.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    @Query("SELECT DISTINCT p FROM Pedido p LEFT JOIN FETCH p.usuario LEFT JOIN FETCH p.detalles d LEFT JOIN FETCH d.articulo WHERE p.idPedido=:id")
    Optional<Pedido> findConDetalle(@Param("id") Integer id);

    List<Pedido> findByUsuarioUsernameOrderByFechaDesc(String username);
}
