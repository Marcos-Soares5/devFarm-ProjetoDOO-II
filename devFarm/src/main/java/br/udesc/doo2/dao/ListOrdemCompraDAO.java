/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.dao;

import br.udesc.doo2.model.ModelOrdemCompras;
import br.udesc.doo2.repository.ManterOrdemComprasRepositorio;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Marcos
 */
public class ListOrdemCompraDAO implements ManterOrdemComprasRepositorio{

    private static List<ModelOrdemCompras> ordemCompras = new ArrayList<>();
    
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
    
    
    
}
