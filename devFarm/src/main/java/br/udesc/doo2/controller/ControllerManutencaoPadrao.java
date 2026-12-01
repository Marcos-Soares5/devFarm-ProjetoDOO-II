package br.udesc.doo2.controller;

/**
 * @author Pablo Floriano
 */
public abstract class ControllerManutencaoPadrao {
    
    public void iniciaTela() {
        apresentarTela();
        adicionaAcoes();
    }
    
    protected abstract void apresentarTela();
    
    protected abstract void adicionaAcoes();
}
