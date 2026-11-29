/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model;

import br.udesc.doo2.model.enumerador.EnumTipoInsumo;

/**
 *
 * @author 09899483907
 */
public class ModelInsumo extends ModelPadrao{
    private String descricao;
    private EnumTipoInsumo tipo;
    private int quantidade;
    private double valorUnitario;
    private boolean ativo;
    private boolean vinculadoOrdemCompra;

    private static int geradorCodigo = 0;

    public ModelInsumo(String descricao, EnumTipoInsumo tipo, int quantidade, double valorUnitario) {
        this.descricao = descricao;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.ativo = true;

        this.codigo = ++geradorCodigo;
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
        return "Insumo{" + "codigo=" + codigo + ", descricao=" + descricao + ", tipo=" + tipo
                + ", quantidade=" + quantidade + ", valorUnitario=" + valorUnitario
                + ", ativo=" + ativo + '}';
    }
}
