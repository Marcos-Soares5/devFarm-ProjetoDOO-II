/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model.enumerador;

/**
 *
 * @author Pablo Floriano
 */
public enum EnumTipoInsumo {
    
    MEDICAMENTO("Medicamento"),
    RACAO("Ração");

    private final String descricao;

    private EnumTipoInsumo(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
