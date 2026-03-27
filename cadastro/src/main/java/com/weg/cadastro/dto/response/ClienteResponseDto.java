package com.weg.cadastro.dto.response;

import lombok.Data;

@Data
public class ClienteResponseDto {

    private Long id;
    private String nome;
    private String email;
    private String telefone;
}
