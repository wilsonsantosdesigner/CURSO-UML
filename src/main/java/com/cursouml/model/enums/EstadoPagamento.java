package com.cursouml.model.enums;

import lombok.Getter;

@Getter
public enum EstadoPagamento {

    PENDENTE(1, "Pendente"),
    QUITADO(2, "Quitado"),
    CANCELADO(3, "Cancelado");

    private final Integer codigo;
    private final String descricao;

    private EstadoPagamento(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public static EstadoPagamento findByCodigo(Integer codigo) {
        if (codigo == null) return null;

        for (EstadoPagamento ep : EstadoPagamento.values()) {
            if (ep.getCodigo().equals(codigo)) {
                return ep;
            }
        }
        throw  new IllegalArgumentException("Id inválido: "+ codigo);

    }


}
