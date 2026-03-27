package com.weg.cadastro.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PedidoRequestDto {

    @NotBlank(message = "A descrição do pedido é obrigatória")
    private String descricao;

    @NotNull(message = "O valor do pedido é obrigatório")
    @Positive(message = "O valor do pedido deve ser positivo")
    private double valor;

    @NotNull(message = "Cliente é obrigatório")
    private Long clienteId;
}
