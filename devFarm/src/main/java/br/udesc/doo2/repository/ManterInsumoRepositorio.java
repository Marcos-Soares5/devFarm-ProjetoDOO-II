package br.udesc.doo2.repository;

import br.udesc.doo2.model.ModelInsumo;
import br.udesc.doo2.model.enumerador.EnumTipoInsumo;
import java.util.List;
import java.util.Map;

/**
 * @author Pablo Floriano
 */
public interface ManterInsumoRepositorio extends RepositorioPadrao<ModelInsumo> {
    
    public List<ModelInsumo> buscarPorFiltro(EnumTipoInsumo tipo, String descricao, Integer codigo);
    
    boolean possuiOrdemCompra(ModelInsumo insumo);
    
    Map<EnumTipoInsumo, Double> totalPorTipo();
}
