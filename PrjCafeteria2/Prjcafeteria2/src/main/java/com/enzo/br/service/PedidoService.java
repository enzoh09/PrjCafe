package com.enzo.br.service;

import com.enzo.br.dto.PedidoDTO;
import com.enzo.br.model.Cliente;
import com.enzo.br.model.Pedido;
import com.enzo.br.repository.ClienteRepository;
import com.enzo.br.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    public Pedido salvar(PedidoDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        if (dto.valorTotal() <= 0) {
            throw new RuntimeException("Valor deve ser maior que zero");
        }

        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.descricao());
        pedido.setValorTotal(dto.valorTotal());
        pedido.setDataPedido(LocalDateTime.now());
        pedido.setCliente(cliente);

        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    public List<Pedido> buscarPorNomeCliente(String nome) {
        return pedidoRepository.findByClienteNomeContainingIgnoreCase(nome);
    }
}
