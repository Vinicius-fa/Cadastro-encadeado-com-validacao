package com.weg.cadastro.service;

import com.weg.cadastro.dto.request.PedidoRequestDto;
import com.weg.cadastro.dto.response.PedidoResponseDto;
import com.weg.cadastro.mapper.PedidoMapper;
import com.weg.cadastro.model.Cliente;
import com.weg.cadastro.model.Pedido;
import com.weg.cadastro.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    private final PedidoRepository repository;
    private final ClienteService service;
    private final PedidoMapper mapper;

    public PedidoService(PedidoRepository repository, ClienteService service, PedidoMapper mapper) {
        this.repository = repository;
        this.service = service;
        this.mapper = mapper;
    }

    public PedidoResponseDto salvar(PedidoRequestDto request) {
        Cliente cliente = service.buscarEntidadePorId(request.getClienteId());

        Pedido pedido = new Pedido();
        pedido.setDescricao(request.getDescricao());
        pedido.setValor(request.getValor());
        pedido.setCliente(cliente);

        return mapper.toResponse(repository.save(pedido));
    }

    public List<PedidoResponseDto> listarTodos() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public PedidoResponseDto buscarPorId(Long id) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido com o ID " + id + " não encontrado"));
        return mapper.toResponse(pedido);
    }

    public List<PedidoResponseDto> buscarPorNomeCliente(String nome) {
        return repository.findByClienteNomeContainingIgnoreCase(nome)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<PedidoResponseDto> buscarPorClienteId(Long id) {
        return repository.findById(id)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<PedidoResponseDto> listarPorClienteOrdenado(Long clienteId) {
        return repository.findByClienteIdOrderById(clienteId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
