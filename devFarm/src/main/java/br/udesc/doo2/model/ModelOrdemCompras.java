/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model;

import br.udesc.doo2.exception.ExcecaoOrdem;
import br.udesc.doo2.model.enumerador.EnumStatusOrdemCompras;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
// NOVO (JPA)
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author Marcos
 */
// NOVO (JPA): vira a tabela "ordem_compras"
@Entity
@Table(name = "ordem_compras")
public class ModelOrdemCompras implements Comparable<ModelOrdemCompras> {

    // ANTES: private int codigo;  (preenchido por setCodigo() com contador estático)
    // NOVO (JPA): chave primária gerada pelo banco (auto incremento)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int codigo;
    private String fornecedor;
    private LocalDate dataCriacao;

    // NOVO (JPA): salva o status como texto (PENDENTE / FINALIZADA)
    @Enumerated(EnumType.STRING)
    private EnumStatusOrdemCompras status;

    // ANTES: private List<ModelItensOrdemCompras> itens = new ArrayList<>();
    // NOVO (JPA): uma ordem tem vários itens (@OneToMany, citado no slide "Principais Anotações JPA").
    //  - cascade ALL: salvar/excluir a ordem também salva/exclui seus itens
    //  - orphanRemoval: item removido da lista é apagado do banco
    //  - EAGER: carrega os itens junto com a ordem (as telas leem os itens depois que o EntityManager já fechou)
    //  - @JoinColumn: coluna da chave estrangeira criada na tabela dos itens
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "ordem_compras_codigo")
    private List<ModelItensOrdemCompras> itens = new ArrayList<>();

    // ANTES: contador estático para gerar o código. AGORA o banco gera.
    // private static int codigoGerador=0;

    public ModelOrdemCompras() {
        
        this.dataCriacao = LocalDate.now();
        this.status = EnumStatusOrdemCompras.PENDENTE;
                
        
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public void setStatus(EnumStatusOrdemCompras status) {
        this.status = status;
    }
    
    public EnumStatusOrdemCompras getStatus() {
        return this.status;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDataCriacao() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String data = this.dataCriacao.format(fmt);
        
        return data;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public List<ModelItensOrdemCompras> getInsumo() {
        return itens;
    }
    
    public boolean atualizarQuantidade(ModelInsumo insumo, int quantidade) {
        for (ModelItensOrdemCompras item : itens) {
            if (item.getInsumo().equals(insumo)) {
                item.setQuantidade(quantidade);
                return true;
            }
        }
        return false;
    }
    
    public boolean contemInsumo(ModelInsumo insumo) {
        return getInsumosDaOrdem().contains(insumo);
    }
    
    public boolean addInsumo(ModelInsumo insumo, int quantidade) {
        //verifica se o produto já existe na lista
        if(contemInsumo(insumo)){
            return false;
        }
        
        ModelItensOrdemCompras item = new ModelItensOrdemCompras(insumo,quantidade);
        
        return this.itens.add(item);
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    
    // ANTES: o DAO em memória chamava setCodigo() para numerar a ordem.
    // public void setCodigo(){
    //     this.codigo = ++codigoGerador;
    // }
    // AGORA: não é mais necessário, o banco numera a ordem ao salvar (persist).
    
    public double getValorTotal(){
        double total = 0;
        
        for (ModelItensOrdemCompras item : getInsumo()){
            total = total + item.getValorTotal();
        }
        
        return total;
    }
    
    @Override
    public int compareTo(ModelOrdemCompras model) {
        int resultado = this.dataCriacao.compareTo(model.dataCriacao);
        if (resultado != 0) {
            return resultado;
        }
        return Integer.compare(this.codigo, model.codigo);
    }
    
    
    
    private Set<ModelInsumo> getInsumosDaOrdem(){
        Set<ModelInsumo> insumos = new HashSet<>();
        
        for (ModelItensOrdemCompras i : itens){
            insumos.add(i.getInsumo());
        }
        
        return insumos;
    }

}
