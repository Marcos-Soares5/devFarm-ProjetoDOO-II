/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model;

// NOVO (JPA)
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 *
 * @author Marcos
 */
// NOVO (JPA): vira a tabela "itens_ordem_compras"
@Entity
@Table(name = "itens_ordem_compras")
public class ModelItensOrdemCompras {


    // ANTES: private int codigo;  (contador estático)
    // NOVO (JPA): chave primária gerada pelo banco
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int codigo;

    // NOVO (JPA): muitos itens apontam para um insumo (@ManyToOne, citado no PDF).
    // Vira uma coluna de chave estrangeira (insumo_codigo) para a tabela insumo.
    @ManyToOne
    private ModelInsumo insumo;
    private int quantidade;
    private double precoInsumo;
    private double valorTotal;

    // ANTES: private static int geradorCodigo=0;  AGORA o banco gera o código.

    // NOVO (JPA): construtor sem parâmetros obrigatório para o Hibernate
    public ModelItensOrdemCompras() {
    }

    public ModelItensOrdemCompras(ModelInsumo insumo, int quantidade) {
        this.insumo = insumo;
        this.quantidade = quantidade;
        this.precoInsumo = insumo.getValorUnitario();

        this.valorTotal = quantidade * precoInsumo;

        // ANTES: this.codigo = ++geradorCodigo;
        // AGORA: o código é preenchido pelo banco quando a ordem de compra é salva.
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
