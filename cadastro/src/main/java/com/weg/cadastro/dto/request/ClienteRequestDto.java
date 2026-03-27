package com.weg.cadastro.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequestDto {

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @Email(message = "email é invalido")
    @NotBlank(message = "email é obrigatório")
    private String email;

    @NotBlank(message = "Telefone é obrigatório")
    private String telefone;
}
