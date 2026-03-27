package com.weg.cadastro.dto.response;

import lombok.Data;

@Data
public class PedidoResponseDto {

    private Long id;
    private String descricao;
    private double valor;
    private Long clienteId;
    private String clienteNome;
}
