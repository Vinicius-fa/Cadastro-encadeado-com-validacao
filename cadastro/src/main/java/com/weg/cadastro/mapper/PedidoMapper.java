package com.weg.cadastro.mapper;

import com.weg.cadastro.dto.response.PedidoResponseDto;
import com.weg.cadastro.model.Pedido;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public PedidoResponseDto toResponse(Pedido pedido){
        PedidoResponseDto response =  new PedidoResponseDto();
        response.setId(pedido.getId());
        response.setDescricao(pedido.getDescricao());
        response.setValor(pedido.getValor());
        response.setClienteNome(pedido.getCliente().getNome());
        response.setClienteId(pedido.getCliente().getId());
        return response;
    }
}
