/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.dao;

import br.udesc.doo2.model.ModelPadrao;
import br.udesc.doo2.repository.RepositorioPadrao;
import br.udesc.doo2.utils.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;
// ANTES: import java.util.ArrayList;

/**
 *
 * @author Pablo Floriano
 */
public abstract class DAOPadrao<T extends ModelPadrao> implements RepositorioPadrao<T> {

    // ANTES: os registros ficavam numa lista em memória (perdidos ao fechar o programa)
    // protected List<T> registros = new ArrayList<>();

    // NOVO (JPA): guarda a classe da entidade (ex.: ModelInsumo.class) para usar no find() e na consulta
    protected final Class<T> classe;

    protected DAOPadrao(Class<T> classe) {
        this.classe = classe;
    }

    /*
     * ANTES (lista em memória):
     *
     * @Override
     * public boolean salvar(T modelo) {
     *     // Verifica se já existe um registro com o mesmo código e altera o valor dele se existir
     *     for (int i = 0; i < registros.size(); i++) {
     *         if (registros.get(i).getCodigo() == modelo.getCodigo()) {
     *             registros.set(i, modelo);
     *             return true;
     *         }
     *     }
     *     return registros.add(modelo);
     * }
     */
    // NOVO (JPA): fluxo do slide "Fluxo Completo JPA": EntityManager -> transação -> persist -> commit -> close
    @Override
    public boolean salvar(T modelo) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (modelo.getCodigo() == 0) {
                em.persist(modelo);   // objeto novo (ainda sem código): INSERT; o banco preenche o código
            } else {
                em.merge(modelo);     // objeto já existente: UPDATE (equivale ao "altera se já existir" de antes)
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
     * public List<T> buscarTodos() {
     *     return registros;
     * }
     */
    // NOVO (JPA): consulta JPQL (slide "Consultando Todos os Registros"). O nome após o FROM é o nome da entidade.
    @Override
    public List<T> buscarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("FROM " + classe.getSimpleName(), classe).getResultList();
        } finally {
            em.close();
        }
    }

    /*
     * ANTES:
     * @Override
     * public boolean apagar(T modelo) {
     *     return registros.remove(modelo);
     * }
     */
    // NOVO (JPA): slide "Removendo Objeto com JPA": busca o objeto pelo código (find) e remove (remove)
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
