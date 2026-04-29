package com.enzo.br.controller;


import com.enzo.br.dto.ClienteDTO;
import com.enzo.br.model.Cliente;
import com.enzo.br.service.ClienteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @PostMapping
    public Cliente salvar(@RequestBody ClienteDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
    public List<Cliente> listar() {
        return service.listar();
    }

    @GetMapping("/buscar")
    public List<Cliente> buscar(@RequestParam String nome) {
        return service.buscarPorNome(nome);
    }
}
