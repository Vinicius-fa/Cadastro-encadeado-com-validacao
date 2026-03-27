package com.weg.cadastro.controller;

import com.weg.cadastro.dto.request.PedidoRequestDto;
import com.weg.cadastro.dto.response.PedidoResponseDto;
import com.weg.cadastro.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<PedidoResponseDto> cadastrar(@RequestBody @Valid PedidoRequestDto request) {
        return ResponseEntity.status(201).body(service.salvar(request));
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponseDto>> listar(@RequestParam(required = false) Long clienteId, @RequestParam(required = false) String nomeCliente) {

        if (clienteId != null) {
            return ResponseEntity.ok(service.buscarPorClienteId(clienteId));
        }

        if (nomeCliente != null) {
            return ResponseEntity.ok(service.buscarPorNomeCliente(nomeCliente));
        }
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/cliente/{clienteId}/ordenado")
    public ResponseEntity<List<PedidoResponseDto>> listarOrdenado(@PathVariable Long clienteId) {
        return ResponseEntity.ok(service.listarPorClienteOrdenado(clienteId));
    }
}
