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

/**
 * NOVO: substitui o ListInsumoDAO (lista em memória). Mesma interface
 * (ManterInsumoRepositorio), mas agora os dados ficam no banco SQLite via JPA.
 * salvar / buscarTodos / apagar são herdados do DAOPadrao.
 */
public class JPAInsumoDAO extends DAOPadrao<ModelInsumo> implements ManterInsumoRepositorio {

    public JPAInsumoDAO() {
        super(ModelInsumo.class);
    }

    /*
     * ANTES (filtro feito em Java, percorrendo a lista em memória):
     *
     * for (ModelInsumo insumo : registros) {
     *     if (tipo != null && insumo.getTipo() != tipo) continue;
     *     if (descricao != null && !descricao.isBlank()
     *         && !insumo.getDescricao().toLowerCase().contains(descricao.trim().toLowerCase())) continue;
     *     if (codigo != null && insumo.getCodigo() != codigo) continue;
     *     resultado.add(insumo);
     * }
     */
    // NOVO (JPA): o filtro virou uma consulta JPQL com parâmetros nomeados (:tipo, :descricao, :codigo)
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

    /*
     * ANTES: apenas devolvia o boolean fixo do objeto (simulação)
     * return insumo.isVinculadoOrdemCompra();
     */
    // NOVO (JPA): pergunta ao banco se existe algum item de ordem de compra usando este insumo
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
            // merge: se a chave já existe soma os valores (Double::sum), senão insere o valor
            totais.merge(insumo.getTipo(), insumo.getValorTotal(), Double::sum);
        }
        return totais;
    }

//    private void carregarDadosExemplo() {
//        if (!buscarTodos().isEmpty()) {
//            return;
//        }
//        salvar(new ModelInsumo("Ração Inicial Leitões", EnumTipoInsumo.RACAO, 1200, 4.80));
//        salvar(new ModelInsumo("Ração Crescimento", EnumTipoInsumo.RACAO, 800, 3.90));
//        salvar(new ModelInsumo("Ivermectina 1%", EnumTipoInsumo.MEDICAMENTO, 50, 1.25));
//        // ANTES: este insumo era marcado como "vinculado" na mão (setVinculadoOrdemCompra(true)).
//        // AGORA: ele fica vinculado de verdade, pois o JPAOrdemCompraDAO cria uma ordem de exemplo que o usa.
//        salvar(new ModelInsumo("Amoxicilina Injetável", EnumTipoInsumo.MEDICAMENTO, 30, 2.10));
//    }

}
