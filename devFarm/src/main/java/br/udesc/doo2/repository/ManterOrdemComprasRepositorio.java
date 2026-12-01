package br.udesc.doo2.repository;

import br.udesc.doo2.model.ModelOrdemCompras;
import br.udesc.doo2.model.enumerador.EnumStatusOrdemCompras;
import java.util.List;

/**
 * @author Marcos
 */
public interface ManterOrdemComprasRepositorio {
    
    public boolean salvarOrdemCompras(ModelOrdemCompras oc);
    
    public List<ModelOrdemCompras> buscaTodasOrdemCompras();
    
    public boolean deleteOrdemCompra(ModelOrdemCompras oc);
    
    public List<ModelOrdemCompras> filtrar(EnumStatusOrdemCompras status);
}
