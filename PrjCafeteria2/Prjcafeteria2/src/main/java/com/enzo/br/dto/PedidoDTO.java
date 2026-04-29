package com.enzo.br.dto;

public record PedidoDTO(
        Long id,
        String descricao,
        Double valorTotal,
        Long clienteId
) {} 
