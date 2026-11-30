/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model.enumerador;

/**
 *
 * @author Marcos
 */
public enum EnumStatusOrdemCompras {
    
    PENDENTE("Pendente"),
    FINALIZADA("Finalizada");
    
    private final String descricao;
    
    private EnumStatusOrdemCompras(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
