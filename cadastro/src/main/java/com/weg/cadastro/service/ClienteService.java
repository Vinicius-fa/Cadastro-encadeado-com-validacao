package com.weg.cadastro.service;

import com.weg.cadastro.dto.request.ClienteRequestDto;
import com.weg.cadastro.dto.response.ClienteResponseDto;
import com.weg.cadastro.mapper.ClienteMapper;
import com.weg.cadastro.model.Cliente;
import com.weg.cadastro.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;
    private final ClienteMapper mapper;

    public ClienteService(ClienteRepository repository, ClienteMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ClienteResponseDto save(ClienteRequestDto request){
        Cliente cliente = mapper.toEntity(request);
        return mapper.toResponse(repository.save(cliente));
    }

    public List<ClienteResponseDto> listarTodos() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ClienteResponseDto buscarPorId(Long id){
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente com o ID " + id + " não encontrado"));
        return mapper.toResponse(cliente);
    }

    public List<ClienteResponseDto> buscarPorNome(String nome){
        return repository.findByNomeContainingIgnoreCase(nome)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public Cliente buscarEntidadePorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entidade com o ID" + id + " não encontrada"));
    }
}