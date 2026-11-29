/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.dao;

import br.udesc.doo2.model.ModelPadrao;
import br.udesc.doo2.repository.RepositorioPadrao;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Pablo Floriano
 */
public abstract class DAOPadrao<T extends ModelPadrao> implements RepositorioPadrao<T> {
    
    protected List<T> registros = new ArrayList<>();

    @Override
    public boolean salvar(T modelo) {
        // Verifica se já existe um registro com o mesmo código e altera o valor dele se existir
        for (int i = 0; i < registros.size(); i++) {
            if (registros.get(i).getCodigo() == modelo.getCodigo()) {
                registros.set(i, modelo);
                return true;
            }
        }
        return registros.add(modelo);
    }

    @Override
    public List<T> buscarTodos() {
        return registros;
    }

    @Override
    public boolean apagar(T modelo) {
        return registros.remove(modelo);
    }
    
}
