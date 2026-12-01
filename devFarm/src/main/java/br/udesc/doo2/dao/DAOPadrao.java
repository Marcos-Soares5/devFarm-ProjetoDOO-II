package br.udesc.doo2.dao;

import br.udesc.doo2.model.ModelPadrao;
import br.udesc.doo2.repository.RepositorioPadrao;
import br.udesc.doo2.utils.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

/**
 * @author Pablo Floriano
 */
public abstract class DAOPadrao<T extends ModelPadrao> implements RepositorioPadrao<T> {

    protected final Class<T> classe;

    protected DAOPadrao(Class<T> classe) {
        this.classe = classe;
    }

    @Override
    public boolean salvar(T modelo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (modelo.getCodigo() == 0) {
                em.persist(modelo);
            } else {
                em.merge(modelo);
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

    @Override
    public List<T> buscarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM " + classe.getSimpleName(), classe).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public boolean apagar(T modelo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            T existente = em.find(classe, modelo.getCodigo());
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

}
