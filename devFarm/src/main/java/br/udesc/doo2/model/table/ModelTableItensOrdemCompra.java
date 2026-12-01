/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.model.table;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import br.udesc.doo2.model.ModelItensOrdemCompras;

/**
 *
 * @author Marcos
 */
public class ModelTableItensOrdemCompra extends AbstractTableModel {

    private List<ModelItensOrdemCompras> itens = new ArrayList<>();
    
    private final String nomeColunas[] = {"Cod. Produto", "Descrição", "Quantidade", "Preço", "Total"}; 
    
    private final int COLUNA_CODIGO = 0;
    private final int COLUNA_DESCRICAO = 1;
    private final int COLUNA_QUANTIDADE = 2;
    private final int COLUNA_PRECO = 3;
    private final int COLUNA_TOTAL = 4;
    
    public void addItens(List<ModelItensOrdemCompras> itens){
        this.itens = new ArrayList<>(itens);
        fireTableDataChanged();
    }
    
    @Override
    public int getRowCount() {
        return itens.size();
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
        ModelItensOrdemCompras item = this.itens.get(rowIndex);
        
        switch(columnIndex){
            case COLUNA_CODIGO:
                return item.getInsumo().getCodigo();
            case COLUNA_DESCRICAO:
                return item.getInsumo().getDescricao();
            case COLUNA_QUANTIDADE:
                return item.getQuantidade();
            case COLUNA_PRECO:
                return item.getInsumo().getValorUnitario();
            case COLUNA_TOTAL:
                return item.getValorTotal();
        }
        
        return null;
        
    }
    
}
