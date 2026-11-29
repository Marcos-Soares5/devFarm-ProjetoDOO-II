/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.controller;

/**
 *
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
