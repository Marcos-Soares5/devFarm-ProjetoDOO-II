/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model.table;

import br.udesc.doo2.model.ModelOrdemCompras;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Marcos
 */
public class ModelTableOrdemCompra extends AbstractTableModel {

    private List<ModelOrdemCompras> oc;

    private final String[] nomeColunas = {"COD.", "Fornecedor", "Data Criação", "Status", "Total"};
    private final int COLUNA_COD = 0;
    private final int COLUNA_FORNECEDOR = 1;
    private final int COLUNA_DATACRIACAO = 2;
    private final int COLUNA_STATUS = 3;
    private final int COLUNA_TOTAL = 4;
    
    public ModelTableOrdemCompra(List<ModelOrdemCompras> oc) {
        this.oc = new ArrayList<>(oc);
        
        Collections.sort(this.oc);
    }
    
    
    
    @Override
    public int getRowCount() {
        return oc.size();
    }

    @Override
    public int getColumnCount() {
        return nomeColunas.length;
    }

    @Override
    public String getColumnName(int column) {
        return nomeColunas[column];
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ModelOrdemCompras oc = this.oc.get(rowIndex);
        
        switch(columnIndex){
            
            case COLUNA_COD:
                return oc.getCodigo();
            case COLUNA_FORNECEDOR:
                return oc.getFornecedor();
            case COLUNA_DATACRIACAO:
                return oc.getDataCriacao();
            case COLUNA_STATUS:
                return oc.getStatus();
            case COLUNA_TOTAL:
                return "R$" + oc.getValorTotal();
        }
        
        return null;
    }
    
    public ModelOrdemCompras getOrdemCompra(int linha){
        return oc.get(linha);
    }
    
    public void atualiza(List<ModelOrdemCompras> ocAtualizada){
        this.oc = new ArrayList<>(ocAtualizada);
        Collections.sort(this.oc);
        fireTableDataChanged();
    }
    
}
