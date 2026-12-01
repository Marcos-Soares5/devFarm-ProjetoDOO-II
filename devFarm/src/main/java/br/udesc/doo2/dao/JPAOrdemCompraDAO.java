package br.udesc.doo2.dao;

import br.udesc.doo2.model.ModelInsumo;
import br.udesc.doo2.model.ModelOrdemCompras;
import br.udesc.doo2.model.enumerador.EnumStatusOrdemCompras;
import br.udesc.doo2.repository.ManterOrdemComprasRepositorio;
import br.udesc.doo2.utils.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * NOVO: substitui o ListOrdemCompraDAO (lista estática em memória). Mesma interface
 * (ManterOrdemComprasRepositorio), mas agora salva no banco SQLite via JPA.
 * Os itens da ordem são gravados junto (cascade = ALL no ModelOrdemCompras).
 */
public class JPAOrdemCompraDAO implements ManterOrdemComprasRepositorio {

    // ANTES: private static List<ModelOrdemCompras> ordemCompras = new ArrayList<>();
    //        private static boolean exemploCarregado = false;

    public JPAOrdemCompraDAO() {
        carregarDadosExemplo();
    }

    /**
     * Dados de exemplo só para testar a tela (os mesmos de antes).
     * ANTES: carregava uma única vez por execução (flag estática). AGORA: só se a tabela estiver vazia.
     */
    private void carregarDadosExemplo() {
        if (!buscaTodasOrdemCompras().isEmpty()) {
            return;
        }
        ModelOrdemCompras oc1 = new ModelOrdemCompras();
        ModelOrdemCompras oc2 = new ModelOrdemCompras();
        ModelOrdemCompras oc3 = new ModelOrdemCompras();
        oc1.setFornecedor("Teste 1");
        oc2.setFornecedor("Teste 2");
        oc3.setFornecedor("Teste 3");
        oc2.setStatus(EnumStatusOrdemCompras.FINALIZADA);

        // NOVO: a primeira ordem usa a Amoxicilina, mantendo aquele insumo "vinculado a uma ordem de compra"
        ModelInsumo amoxicilina = buscarInsumoPorDescricao("Amoxicilina Injetável");
        if (amoxicilina != null) {
            oc1.addInsumo(amoxicilina, 10);
        }

        salvarOrdemCompras(oc1);
        salvarOrdemCompras(oc2);
        salvarOrdemCompras(oc3);
    }

    private ModelInsumo buscarInsumoPorDescricao(String descricao) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<ModelInsumo> lista = em.createQuery(
                    "FROM ModelInsumo i WHERE i.descricao = :descricao", ModelInsumo.class)
                    .setParameter("descricao", descricao)
                    .getResultList();
            return lista.isEmpty() ? null : lista.get(0);
        } finally {
            em.close();
        }
    }

    /*
     * ANTES:
     * @Override
     * public boolean salvarOrdemCompras(ModelOrdemCompras oc) {
     *     oc.setCodigo();
     *     return ordemCompras.add(oc);
     * }
     */
    // NOVO (JPA): código 0 = ordem nova (persist/INSERT); código > 0 = ordem existente (merge/UPDATE)
    @Override
    public boolean salvarOrdemCompras(ModelOrdemCompras oc) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (oc.getCodigo() == 0) {
                em.persist(oc);
            } else {
                em.merge(oc);
            }
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    /*
     * ANTES:
     * @Override
     * public List<ModelOrdemCompras> buscaTodasOrdemCompras() {
     *     return ordemCompras;
     * }
     */
    // NOVO (JPA): consulta JPQL (slide "Consultando Todos os Registros")
    @Override
    public List<ModelOrdemCompras> buscaTodasOrdemCompras() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM ModelOrdemCompras", ModelOrdemCompras.class).getResultList();
        } finally {
            em.close();
        }
    }

    /*
     * ANTES:
     * @Override
     * public boolean deleteOrdemCompra(ModelOrdemCompras oc) {
     *     return ordemCompras.remove(oc);
     * }
     */
    // NOVO (JPA): busca pelo código e remove; os itens são removidos junto (cascade ALL)
    @Override
    public boolean deleteOrdemCompra(ModelOrdemCompras oc) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            ModelOrdemCompras existente = em.find(ModelOrdemCompras.class, oc.getCodigo());
            if (existente != null) {
                em.remove(existente);
            }
            em.getTransaction().commit();
            return existente != null;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    /*
     * ANTES (lista em memória): percorria a lista e comparava oc.getStatus() == filtro.
     */
    // NOVO (JPA): o filtro por status é feito direto no banco, com consulta JPQL parametrizada
    @Override
    public List<ModelOrdemCompras> filtrar(EnumStatusOrdemCompras filtro) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM ModelOrdemCompras oc WHERE oc.status = :status", ModelOrdemCompras.class)
                    .setParameter("status", filtro)
                    .getResultList();
        } finally {
            em.close();
        }
    }

}
