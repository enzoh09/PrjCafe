package com.enzo.br.controller;


import com.enzo.br.dto.PedidoDTO;
import com.enzo.br.model.Pedido;
import com.enzo.br.service.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @PostMapping
    public Pedido salvar(@RequestBody PedidoDTO dto) {
        return service.salvar(dto);
    }
    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }

    @GetMapping("/buscar")
    public List<Pedido> buscar(@RequestParam String nome) {
        return service.buscarPorNomeCliente(nome);
    }
}
