package br.udesc.doo2.model;

import br.udesc.doo2.exception.ExcecaoOrdem;
import br.udesc.doo2.model.enumerador.EnumStatusOrdemCompras;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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
 * @author Marcos
 */
@Entity
@Table(name = "ordem_compras")
public class ModelOrdemCompras implements Comparable<ModelOrdemCompras> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int codigo;
    private String fornecedor;
    private LocalDate dataCriacao;

    @Enumerated(EnumType.STRING)
    private EnumStatusOrdemCompras status;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "ordem_compras_codigo")
    private List<ModelItensOrdemCompras> itens = new ArrayList<>();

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

    public boolean isFinalizada() {
        return this.status == EnumStatusOrdemCompras.FINALIZADA;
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
        if(contemInsumo(insumo)){
            return false;
        }
        
        ModelItensOrdemCompras item = new ModelItensOrdemCompras(insumo,quantidade);
        
        return this.itens.add(item);
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    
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
