package br.udesc.doo2.dao;

import br.udesc.doo2.model.ModelInsumo;
import br.udesc.doo2.model.enumerador.EnumTipoInsumo;
import br.udesc.doo2.repository.ManterInsumoRepositorio;
import br.udesc.doo2.utils.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class JPAInsumoDAO extends DAOPadrao<ModelInsumo> implements ManterInsumoRepositorio {

    public JPAInsumoDAO() {
        super(ModelInsumo.class);
    }

    @Override
    public List<ModelInsumo> buscarPorFiltro(EnumTipoInsumo tipo, String descricao, Integer codigo) {
        StringBuilder jpql = new StringBuilder("FROM ModelInsumo i WHERE 1 = 1");
        boolean filtraDescricao = descricao != null && !descricao.isBlank();

        if (tipo != null) {
            jpql.append(" AND i.tipo = :tipo");
        }
        if (filtraDescricao) {
            jpql.append(" AND LOWER(i.descricao) LIKE :descricao");
        }
        if (codigo != null) {
            jpql.append(" AND i.codigo = :codigo");
        }

        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<ModelInsumo> query = em.createQuery(jpql.toString(), ModelInsumo.class);
            if (tipo != null) {
                query.setParameter("tipo", tipo);
            }
            if (filtraDescricao) {
                query.setParameter("descricao", "%" + descricao.trim().toLowerCase() + "%");
            }
            if (codigo != null) {
                query.setParameter("codigo", codigo);
            }
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public boolean possuiOrdemCompra(ModelInsumo insumo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long total = em.createQuery(
                    "SELECT COUNT(item) FROM ModelItensOrdemCompras item WHERE item.insumo.codigo = :codigo",
                    Long.class)
                    .setParameter("codigo", insumo.getCodigo())
                    .getSingleResult();
            return total > 0;
        } finally {
            em.close();
        }
    }
    
    @Override
    public Map<EnumTipoInsumo, Double> totalPorTipo() {
        Map<EnumTipoInsumo, Double> totais = new EnumMap<>(EnumTipoInsumo.class);
        for (EnumTipoInsumo tipo : EnumTipoInsumo.values()) {
            totais.put(tipo, 0.0);
        }
        for (ModelInsumo insumo : buscarTodos()) {
            totais.merge(insumo.getTipo(), insumo.getValorTotal(), Double::sum);
        }
        return totais;
    }

}
