package br.udesc.doo2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * @author Marcos
 */
@Entity
@Table(name = "itens_ordem_compras")
public class ModelItensOrdemCompras {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int codigo;

    @ManyToOne
    private ModelInsumo insumo;
    private int quantidade;
    private double precoInsumo;
    private double valorTotal;

    public ModelItensOrdemCompras() {
    }

    public ModelItensOrdemCompras(ModelInsumo insumo, int quantidade) {
        this.insumo = insumo;
        this.quantidade = quantidade;
        this.precoInsumo = insumo.getValorUnitario();

        this.valorTotal = quantidade * precoInsumo;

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

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
        this.valorTotal = quantidade * precoInsumo;
    }
    
}
