package com.levelupstore.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item implements Serializable {

    private Articulo articulo;
    private int cantidad;
    private BigDecimal precioHistorico;

    public BigDecimal getSubtotal() {
        return precioHistorico.multiply(BigDecimal.valueOf(cantidad));
    }
}
