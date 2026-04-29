package com.enzo.br.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoDTO(
        Long id,
        String descricao,
        BigDecimal valorTotal,
        LocalDateTime dataPedido,
        Long clienteId
) {}
