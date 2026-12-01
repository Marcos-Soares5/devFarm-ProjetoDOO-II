/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.udesc.doo2.app;

import br.udesc.doo2.controller.ControllerManterOrdemCompras;
import br.udesc.doo2.controller.ControllerManutencaoPadrao;
import br.udesc.doo2.controller.ControllerMenuInicial;
// ANTES: import br.udesc.doo2.dao.ListOrdemCompraDAO;  (não era usado; a classe agora está comentada)
import br.udesc.doo2.repository.ManterOrdemComprasRepositorio;
import br.udesc.doo2.view.ViewManterOrdemCompras;
import br.udesc.doo2.view.ViewMenuInicial;

/**
 *
 * @author Marcos
 */
public class DevFarm {

    public static void main(String[] args) {
        ViewMenuInicial viewMenuInicial = new ViewMenuInicial();
        ControllerManutencaoPadrao controllerMenuInicial = new ControllerMenuInicial(viewMenuInicial);
    }
    
}
