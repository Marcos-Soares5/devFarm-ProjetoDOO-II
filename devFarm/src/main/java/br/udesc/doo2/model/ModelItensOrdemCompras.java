/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model;

/**
 *
 * @author Marcos
 */
public class ModelItensOrdemCompras {
    
    
    private int codigo;
    private ModelInsumo insumo;
    private int quantidade;
    private double precoInsumo;
    private double valorTotal;
    
    private static int geradorCodigo=0;

    public ModelItensOrdemCompras(ModelInsumo insumo, int quantidade) {
        this.insumo = insumo;
        this.quantidade = quantidade;
        this.precoInsumo = insumo.getValorUnitario();
        
        this.valorTotal = quantidade * precoInsumo;
        
        this.codigo = ++geradorCodigo;
    }

    public int getCodigo() {
        return this.codigo;
    }

    public ModelInsumo getInsumo() {
        return insumo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValorTotal() {
        return valorTotal;
    }
    
    
    
    
    
}
