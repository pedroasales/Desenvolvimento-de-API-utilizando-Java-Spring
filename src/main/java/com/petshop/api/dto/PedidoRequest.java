package com.petshop.api.dto;

import com.petshop.api.entity.StatusPedido;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PedidoRequest {

    @NotNull
    private Long clienteId;

    private StatusPedido status;

    @NotEmpty
    @Valid
    private List<ItemPedidoRequest> itens;
}
