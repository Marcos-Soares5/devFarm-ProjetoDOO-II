/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.udesc.doo2.repository;

import br.udesc.doo2.model.ModelPadrao;
import java.util.List;

/**
 *
 * @author Pablo Floriano
 */
public interface RepositorioPadrao<T extends ModelPadrao> {
    
    boolean salvar(T modelo);

    List<T> buscarTodos();

    boolean apagar(T modelo);
    
}
