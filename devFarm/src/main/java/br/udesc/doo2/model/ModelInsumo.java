package br.udesc.doo2.model;

import br.udesc.doo2.model.enumerador.EnumTipoInsumo;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

/**
 * @author 09899483907
 */
@Entity
@Table(name = "insumo")
public class ModelInsumo extends ModelPadrao{
    private String descricao;

    @Enumerated(EnumType.STRING)
    private EnumTipoInsumo tipo;
    private int quantidade;
    private double valorUnitario;
    private boolean ativo;

    @Transient
    private boolean vinculadoOrdemCompra;

    public ModelInsumo() {
        this.ativo = true;
    }

    public ModelInsumo(String descricao, EnumTipoInsumo tipo, int quantidade, double valorUnitario) {
        this.descricao = descricao;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.ativo = true;

    }

    public double getValorTotal() {
        return quantidade * valorUnitario;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public EnumTipoInsumo getTipo() {
        return tipo;
    }

    public void setTipo(EnumTipoInsumo tipo) {
        this.tipo = tipo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getValorUnitario() {
        return valorUnitario;
    }

    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public boolean isVinculadoOrdemCompra() {
        return vinculadoOrdemCompra;
    }

    public void setVinculadoOrdemCompra(boolean vinculadoOrdemCompra) {
        this.vinculadoOrdemCompra = vinculadoOrdemCompra;
    }

    @Override
    public String toString() {
        return descricao;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModelInsumo)) {
            return false;
        }
        ModelInsumo outro = (ModelInsumo) obj;
        return this.codigo == outro.codigo;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(codigo);
    }
}
