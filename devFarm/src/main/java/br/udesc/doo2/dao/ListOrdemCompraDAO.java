/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.dao;

import br.udesc.doo2.model.ModelOrdemCompras;
import br.udesc.doo2.model.enumerador.EnumStatusOrdemCompras;
import br.udesc.doo2.repository.ManterOrdemComprasRepositorio;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Marcos
 */
public class ListOrdemCompraDAO implements ManterOrdemComprasRepositorio{

    private static List<ModelOrdemCompras> ordemCompras = new ArrayList<>();

    private static boolean exemploCarregado = false;

    public ListOrdemCompraDAO() {
        carregarDadosExemplo();
    }

    /**
     * Dados de exemplo só para testar a tela. Carrega uma única vez, porque o
     * menu cria um novo DAO toda vez que a tela de ordens é aberta.
     */
    private void carregarDadosExemplo() {
        if (exemploCarregado) {
            return;
        }
        exemploCarregado = true;
        ModelOrdemCompras oc1 = new ModelOrdemCompras();
        ModelOrdemCompras oc2 = new ModelOrdemCompras();
        ModelOrdemCompras oc3 = new ModelOrdemCompras();
        oc1.setFornecedor("Teste 1");
        oc2.setFornecedor("Teste 2");
        oc3.setFornecedor("Teste 3");
        oc2.setStatus(EnumStatusOrdemCompras.FINALIZADA);
        salvarOrdemCompras(oc1);
        salvarOrdemCompras(oc2);
        salvarOrdemCompras(oc3);
    }
    
    @Override
    public boolean salvarOrdemCompras(ModelOrdemCompras oc) {
        oc.setCodigo();
        return ordemCompras.add(oc);
    }

    @Override
    public List<ModelOrdemCompras> buscaTodasOrdemCompras() {
        return ordemCompras;
    }

    @Override
    public boolean deleteOrdemCompra(ModelOrdemCompras oc) {
        return ordemCompras.remove(oc);
    }

    @Override
    public List<ModelOrdemCompras> filtrar(EnumStatusOrdemCompras filtro) {
        
        List<ModelOrdemCompras> listFiltro = new ArrayList<>();
        
        for (ModelOrdemCompras oc : buscaTodasOrdemCompras()){
            if (oc.getStatus() == filtro){
                listFiltro.add(oc);
            }
        }
        
        return listFiltro;
    }
    
    
    
}
