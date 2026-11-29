/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.controller;

import br.udesc.doo2.dao.ListOrdemCompraDAO;
import br.udesc.doo2.model.ModelOrdemCompras;
import br.udesc.doo2.model.StatusOrdemCompras;
import br.udesc.doo2.model.table.OrdemCompraTableModel;
import br.udesc.doo2.repository.ManterOrdemComprasRepositorio;
import br.udesc.doo2.view.ViewManterOrdemCompras;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 *
 * @author Marcos
 */
public class ControllerManterOrdemCompras {
    
    private ViewManterOrdemCompras visao;
    private ModelOrdemCompras OrdemCompra;
    private ManterOrdemComprasRepositorio OrdemCompraDAO;
    private OrdemCompraTableModel OrdemCompraTable;
    

    public ControllerManterOrdemCompras(ViewManterOrdemCompras visao, ManterOrdemComprasRepositorio OrdemCompraDAO) {
        this.visao = visao;
        this.OrdemCompraDAO = OrdemCompraDAO;
        
        teste();
        
        this.OrdemCompraTable = new OrdemCompraTableModel(OrdemCompraDAO.buscaTodasOrdemCompras());
        
        setTableModel();
        addAcaoBtns();
        configuraTela();
    }

    private void setTableModel() {
        visao.setTblListagem(OrdemCompraTable);
    }
    
    public void configuraTela(){
        
        visao.inicializarCbFiltro();
        visao.inicializaCbStatusDetalhe();
       
        
        visao.enableDetalhe(false);
        
        visao.exibirTela(true);
        
    }
    
    private void addAcaoBtns() {
        //listagem
        visao.addAcaoBtnNovo(e -> novaOrdemCompra());
        visao.addAcaoBtnEditar(e -> EditarProduto());
        visao.addAcaoBtnExcluir(e -> ExcluirListagem());
        //detalhes
        visao.addAcaoBtnVoltar(e -> voltarListagem());
    }

    public void novaOrdemCompra(){
        //criar um produto zerado
        if (OrdemCompra == null)
            OrdemCompra = new ModelOrdemCompras();
        
        //carregar produto
        carregarOrdem(OrdemCompra);
        
        //abrir a tela
        AbrirDetalhe();
        
        
    }
    
    public void carregarOrdem(ModelOrdemCompras oc){
        visao.setDateDetalhe(oc.getDataCriacao());
        visao.setFornecedor(oc.getFornecedor());
        visao.setCbStatusDetalhe(oc.getStatus());
    }
    
    private void AbrirDetalhe() {
        visao.exibirDetalhes(true);
        visao.enableDetalhe(true);
        visao.enableListagem(false);
    }

    private void voltarListagem() {
        visao.exibirListagem(true);
        visao.enableListagem(true);
        visao.enableDetalhe(false);
    }

    private void EditarProduto() {
        //Pegar o produto selecionado
        int linhaSelecionada = visao.getTblListagemSelecionado();
        OrdemCompra = OrdemCompraTable.getOrdemCompra(linhaSelecionada);
                
        //carregarProduto
        carregarOrdem(OrdemCompra);
        
        //AbrirDetelhe
        AbrirDetalhe();
    }
    
    private void ExcluirListagem() {
        //Produto selecionado
        int linhaSelecionada = visao.getTblListagemSelecionado();
        
        OrdemCompra = OrdemCompraTable.getOrdemCompra(linhaSelecionada);
        
        //remover o produto do DAO
        if (OrdemCompraDAO.deleteOrdemCompra(OrdemCompra)){
            visao.apresentaMensagem("Ordem de compra excluida!");
            OrdemCompraTable.atualiza(OrdemCompraDAO.buscaTodasOrdemCompras());
        }
        
        //
    }

    private void teste() {
        ModelOrdemCompras oc1 = new ModelOrdemCompras();
        ModelOrdemCompras oc2 = new ModelOrdemCompras();
        ModelOrdemCompras oc3 = new ModelOrdemCompras();
        
        oc1.setFornecedor("Teste 1");
        oc2.setFornecedor("Teste 2");
        oc3.setFornecedor("Teste 3");
        
        oc2.setStatus(StatusOrdemCompras.FINALIZADA);
        
        OrdemCompraDAO.salvarOrdemCompras(oc1);
        OrdemCompraDAO.salvarOrdemCompras(oc2);
        OrdemCompraDAO.salvarOrdemCompras(oc3);
    }

    
    
    
    
    
}
