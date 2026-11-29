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
import java.awt.image.DataBuffer;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 *
 * @author Marcos
 */
public class ControllerManterOrdemCompras {
    
    private ViewManterOrdemCompras visao;
    private ModelOrdemCompras ordemCompra;
    private ManterOrdemComprasRepositorio ordemCompraDAO;
    private OrdemCompraTableModel ordemCompraTable;
    private DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    

    public ControllerManterOrdemCompras(ViewManterOrdemCompras visao, ManterOrdemComprasRepositorio OrdemCompraDAO) {
        this.visao = visao;
        this.ordemCompraDAO = OrdemCompraDAO;
        
        teste();
        
        this.ordemCompraTable = new OrdemCompraTableModel(OrdemCompraDAO.buscaTodasOrdemCompras());
        
        setTableModel();
        addAcaoBtns();
        configuraTela();
    }

    private void setTableModel() {
        visao.setTblListagem(ordemCompraTable);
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
        visao.addAcaoBtnSalvar(e -> UpdateOrInsertOC());
        visao.addAcaoBtnExcluirDetalhe(e -> ExcluirDetalhe());
    }

    public void novaOrdemCompra(){
        //criar um produto zerado
        ordemCompra = new ModelOrdemCompras();
        
        //carregar produto
        carregarOrdem(ordemCompra);
        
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
        ordemCompra = ordemCompraTable.getOrdemCompra(linhaSelecionada);
                
        //carregarProduto
        carregarOrdem(ordemCompra);
        
        //AbrirDetelhe
        AbrirDetalhe();
    }
    
    private void ExcluirListagem() {
        //Produto selecionado
        int linhaSelecionada = visao.getTblListagemSelecionado();
        
        if (linhaSelecionada < 0){
            visao.apresentaMensagem("Selecione uma Ordem de Compra");
            return;
        }
        
        ordemCompra = ordemCompraTable.getOrdemCompra(linhaSelecionada);
        
        //remover o produto do DAO
        if (ordemCompraDAO.deleteOrdemCompra(ordemCompra)){
            visao.apresentaMensagem("Ordem de compra excluida!");
            ordemCompraTable.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
        }
    }
    
    private void ExcluirDetalhe(){
        if (ordemCompra == null)
            return;
        
        if (ordemCompraDAO.deleteOrdemCompra(ordemCompra)){
            
            visao.exibirListagem(true);
            ordemCompraTable.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
            visao.apresentaMensagem("Ordem de Compra Excluida!");
        } 
    }

    private void teste() {
        ModelOrdemCompras oc1 = new ModelOrdemCompras();
        ModelOrdemCompras oc2 = new ModelOrdemCompras();
        ModelOrdemCompras oc3 = new ModelOrdemCompras();
        
        oc1.setFornecedor("Teste 1");
        oc2.setFornecedor("Teste 2");
        oc3.setFornecedor("Teste 3");
        
        oc2.setStatus(StatusOrdemCompras.FINALIZADA);
        
        ordemCompraDAO.salvarOrdemCompras(oc1);
        ordemCompraDAO.salvarOrdemCompras(oc2);
        ordemCompraDAO.salvarOrdemCompras(oc3);
    }
    
    public void salvarOrdemCompra(){
        //gets
        String fornecedor = visao.getFornecedor();
        LocalDate Data = LocalDate.parse(visao.getData(), formatoData);
        StatusOrdemCompras status = visao.getStatusDetalhe();
        
        
        
        //sets no produto
        ordemCompra.setFornecedor(fornecedor);
        ordemCompra.setDataCriacao(Data);
        ordemCompra.setStatus(status);
        
        //salvar no dao
        ordemCompraDAO.salvarOrdemCompras(ordemCompra);
                
        visao.apresentaMensagem("Produto salvo");
        
        ordemCompraTable.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
        
        ordemCompra = null;
    }
    
    public void UpdateOrInsertOC(){
        
        if (ordemCompra.getCodigo() < 1){
            salvarOrdemCompra();
        } else {
            AtualizarOrdemCompra();
        }
        
        visao.exibirListagem(true);
        
    }

    private void AtualizarOrdemCompra() {
        
        //gets
        String fornecedor = visao.getFornecedor();
        LocalDate Data = LocalDate.parse(visao.getData(), formatoData);
        StatusOrdemCompras status = visao.getStatusDetalhe();
        
        //sets
        ordemCompra.setFornecedor(fornecedor);
        ordemCompra.setDataCriacao(Data);
        ordemCompra.setStatus(status);
        
        ordemCompraTable.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
        
        visao.apresentaMensagem("Produto atualizado!");
    }
        

    
    
    
    
    
}
