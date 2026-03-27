package com.weg.cadastro.controller;

import com.weg.cadastro.dto.request.ClienteRequestDto;
import com.weg.cadastro.dto.response.ClienteResponseDto;
import com.weg.cadastro.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<ClienteResponseDto> cadastrar(@RequestBody @Valid ClienteRequestDto request) {
        return ResponseEntity.status(201).body(service.save(request));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDto>> listar(@RequestParam(required = false) String nome) {

        if(nome != null) {
            return ResponseEntity.ok(service.buscarPorNome(nome));
        }
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDto> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
