/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model;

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
    private StatusOrdemCompras status;
    
    private static List<ModelItensOrdemCompras> insumo = new ArrayList<>();

    private static int codigoGerador=0;
    
    public ModelOrdemCompras() {
        
        this.dataCriacao = LocalDate.now();
        this.status = StatusOrdemCompras.PENDENTE;
                
        
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public void setStatus(StatusOrdemCompras status) {
        this.status = status;
    }
    
    public StatusOrdemCompras getStatus() {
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

    public static List<ModelItensOrdemCompras> getInsumo() {
        return insumo;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    
    public void setCodigo(){
        this.codigo = ++codigoGerador;
    }
    
    
    
    
    
    
    
}
