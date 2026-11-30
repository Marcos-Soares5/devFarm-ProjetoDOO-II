/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model;

import br.udesc.doo2.model.enumerador.EnumStatusOrdemCompras;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Marcos
 */
public class ModelOrdemCompras {
    
    private int codigo;
    private String fornecedor;
    private LocalDate dataCriacao;
    private EnumStatusOrdemCompras status;
    
    private List<ModelItensOrdemCompras> itens = new ArrayList<>();

    private static int codigoGerador=0;
    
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
    
    public boolean addInsumo(ModelInsumo insumo, int quantidade){
        ModelItensOrdemCompras item = new ModelItensOrdemCompras(insumo,quantidade);
        
        return this.itens.add(item);
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    
    public void setCodigo(){
        this.codigo = ++codigoGerador;
    }
    
    public double getValorTotal(){
        double total = 0;
        
        for (ModelItensOrdemCompras item : getInsumo()){
            total = total + item.getValorTotal();
        }
        
        return total;
    }
    
    
    
    
    
    
    
}
