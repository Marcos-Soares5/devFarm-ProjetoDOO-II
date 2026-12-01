package br.udesc.doo2.repository;

import br.udesc.doo2.model.ModelPadrao;
import java.util.List;

/**
 * @author Pablo Floriano
 */
public interface RepositorioPadrao<T extends ModelPadrao> {
    
    boolean salvar(T modelo);

    List<T> buscarTodos();

    boolean apagar(T modelo);
    
}
