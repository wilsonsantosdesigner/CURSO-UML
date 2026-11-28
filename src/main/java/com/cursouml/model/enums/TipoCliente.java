package com.cursouml.model.enums;

import lombok.Getter;

@Getter
public enum TipoCliente {

    PESSOA_FISICA(1, "Pessoa Física"),
    PESSOA_JURIDICA(2, "Pessoa Jurídica");

    private Integer codigo;
    private String descricao;

    private TipoCliente(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public static TipoCliente findByCodigo(Integer codigo) {
        if (codigo == null) return null;

        for (TipoCliente tipoCliente : TipoCliente.values()) {
            if (tipoCliente.getCodigo().equals(codigo)) {
                return tipoCliente;
            }
        }
        throw  new IllegalArgumentException("Id inválido: "+ codigo);

    }


}
