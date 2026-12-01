package br.udesc.doo2.controller;

import br.udesc.doo2.dao.JPAInsumoDAO;
import br.udesc.doo2.dao.JPAOrdemCompraDAO;
import br.udesc.doo2.repository.ManterInsumoRepositorio;
import br.udesc.doo2.repository.ManterOrdemComprasRepositorio;
import br.udesc.doo2.view.ViewManterInsumo;
import br.udesc.doo2.view.ViewManterOrdemCompras;
import br.udesc.doo2.view.ViewMenuInicial;

/**
 * @author Pablo Floriano
 */
public class ControllerMenuInicial extends ControllerManutencaoPadrao {
    
    private ViewMenuInicial visao;
    private ManterInsumoRepositorio manterInsumoRepositorio = new JPAInsumoDAO();
    private ViewManterInsumo viewManterInsumo;
    private ViewManterOrdemCompras viewManterOrdemCompras;

    public ControllerMenuInicial(ViewMenuInicial visao) {
        this.visao = visao;
        iniciaTela();
    }
    
    @Override
    protected void apresentarTela() {
        visao.iniciaTela();
    }

    @Override
    protected void adicionaAcoes() {
        visao.acaoManterInsumos(e -> addAcaoManterInsumos());
        visao.acaoManterOrdemCompras(e -> addAcaoManterOrdemCompras());
    }
    
    private void addAcaoManterInsumos() {
        if (viewManterInsumo != null && viewManterInsumo.isDisplayable()) {
            viewManterInsumo.toFront();
            return;
        }
        viewManterInsumo = new ViewManterInsumo();
        
        ControllerManterInsumo controllerManterInsumo = new ControllerManterInsumo(viewManterInsumo, manterInsumoRepositorio);
    }
    
    private void addAcaoManterOrdemCompras() {
        if (viewManterOrdemCompras != null && viewManterOrdemCompras.isDisplayable()) {
            viewManterOrdemCompras.toFront();
            return;
        }
        viewManterOrdemCompras = new ViewManterOrdemCompras();
        ManterOrdemComprasRepositorio manterOrdemComprasRepositorio = new JPAOrdemCompraDAO();
        
        ControllerManterOrdemCompras ControllerManterOrdemCompras = new ControllerManterOrdemCompras(viewManterOrdemCompras, manterOrdemComprasRepositorio, manterInsumoRepositorio);
    }

}
