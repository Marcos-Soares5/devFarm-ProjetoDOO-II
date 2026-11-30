/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.controller;

import br.udesc.doo2.dao.DAOPadrao;
import br.udesc.doo2.dao.ListInsumoDAO;
import br.udesc.doo2.dao.ListOrdemCompraDAO;
import br.udesc.doo2.model.ModelInsumo;
import br.udesc.doo2.model.ModelOrdemCompras;
import br.udesc.doo2.model.enumerador.EnumStatusOrdemCompras;
import br.udesc.doo2.model.enumerador.EnumTipoInsumo;
import br.udesc.doo2.model.table.ModelTableItensOrdemCompra;
import br.udesc.doo2.model.table.ModelTableOrdemCompra;
import br.udesc.doo2.repository.ManterInsumoRepositorio;
import br.udesc.doo2.repository.ManterOrdemComprasRepositorio;
import br.udesc.doo2.view.ViewManterOrdemCompras;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Marcos
 */
public class ControllerManterOrdemCompras {
    
    private ViewManterOrdemCompras visao;
    private ModelOrdemCompras ordemCompra;
    private ManterOrdemComprasRepositorio ordemCompraDAO;
    private ManterInsumoRepositorio insumoDAO;
    private ModelTableOrdemCompra tableOrdem;
    private DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private ModelTableItensOrdemCompra tableItens;

    public ControllerManterOrdemCompras(ViewManterOrdemCompras visao, ManterOrdemComprasRepositorio OrdemCompraDAO, ManterInsumoRepositorio insumoDAO ) {
        this.visao = visao;
        this.ordemCompraDAO = OrdemCompraDAO;
        this.insumoDAO = insumoDAO;
        this.tableOrdem = new ModelTableOrdemCompra(OrdemCompraDAO.buscaTodasOrdemCompras());
        this.tableItens = new ModelTableItensOrdemCompra();
        
        setTableModel();
        addAcaoBtns();
        configuraTela();
    }

    public void setTableModel() {
        visao.setTblListagem(tableOrdem);
        visao.setTblInsumosDetalhes(tableItens);
    }
    
    public void configuraTela(){
        visao.inicializarCbFiltro();
        visao.inicializaCbStatusDetalhe();
        visao.inicializaCbInsumo(insumoDAO.buscarTodos());
        visao.enableDetalhe(false);
        visao.exibirTela(true);
        
    }
    
    public void addAcaoBtns() {
        //listagem
        visao.addAcaoBtnNovo(e -> novaOrdemCompra());
        visao.addAcaoBtnEditar(e -> editarProduto());
        visao.addAcaoBtnExcluir(e -> excluirListagem());
        visao.addAcaoBtnFiltrar(e -> filtrar());
        
        //detalhes
        visao.addAcaoBtnVoltar(e -> voltarListagem());
        visao.addAcaoBtnSalvar(e -> updateOrInsertOC());
        visao.addAcaoBtnExcluirDetalhe(e -> excluirDetalhe());
        visao.addAcaoBtnAdicionarItem(e -> adicionarInsumo());
    }

    public void novaOrdemCompra(){
        //criar um produto zerado
        ordemCompra = new ModelOrdemCompras();
        
        //carregar produto
        carregarOrdem(ordemCompra);
        
        //abrir a tela
        abrirDetalhe();
    }
    
    public void carregarOrdem(ModelOrdemCompras oc){
        visao.setDateDetalhe(oc.getDataCriacao());
        visao.setFornecedor(oc.getFornecedor());
        visao.setCbStatusDetalhe(oc.getStatus());
        
        tableItens.addItens(oc.getInsumo());
    }
    
    public void abrirDetalhe() {
        visao.exibirDetalhes(true);
        visao.enableDetalhe(true);
        visao.enableListagem(false);
    }

    public void voltarListagem() {
        visao.exibirListagem(true);
        visao.enableListagem(true);
        visao.enableDetalhe(false);
    }

    public void editarProduto() {
        //Pegar o produto selecionado
        int linhaSelecionada = visao.getTblListagemSelecionado();
        ordemCompra = tableOrdem.getOrdemCompra(linhaSelecionada);
                
        //carregarProduto
        carregarOrdem(ordemCompra);
        
        //AbrirDetelhe
        abrirDetalhe();
    }
    
    public void excluirListagem() {
        //Produto selecionado
        int linhaSelecionada = visao.getTblListagemSelecionado();
        
        if (linhaSelecionada < 0){
            visao.apresentaMensagem("Selecione uma Ordem de Compra");
            return;
        }
        
        ordemCompra = tableOrdem.getOrdemCompra(linhaSelecionada);
        
        //remover o produto do DAO
        if (ordemCompraDAO.deleteOrdemCompra(ordemCompra)){
            visao.apresentaMensagem("Ordem de compra excluida!");
            tableOrdem.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
        }
    }
    
    public void excluirDetalhe(){
        if (ordemCompra == null)
            return;
        
        if (ordemCompraDAO.deleteOrdemCompra(ordemCompra)){
            
            visao.exibirListagem(true);
            tableOrdem.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
            visao.apresentaMensagem("Ordem de Compra Excluida!");
        } 
    }
    
    public void salvarOrdemCompra(){
        //gets
        String fornecedor = visao.getFornecedor();
        LocalDate Data = LocalDate.parse(visao.getData(), formatoData);
        EnumStatusOrdemCompras status = visao.getStatusDetalhe();
        
        //sets no produto
        ordemCompra.setFornecedor(fornecedor);
        ordemCompra.setDataCriacao(Data);
        ordemCompra.setStatus(status);
        
        //salvar no dao
        ordemCompraDAO.salvarOrdemCompras(ordemCompra);
                
        visao.apresentaMensagem("Produto salvo");
        
        tableOrdem.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
        
        ordemCompra = null;
    }
    
    public void updateOrInsertOC(){
        
        if (ordemCompra.getCodigo() < 1){
            salvarOrdemCompra();
        } else {
            atualizarOrdemCompra();
        }
        
        visao.exibirListagem(true);
        
    }

    public void atualizarOrdemCompra() {
        
        //gets
        String fornecedor = visao.getFornecedor();
        LocalDate Data = LocalDate.parse(visao.getData(), formatoData);
        EnumStatusOrdemCompras status = visao.getStatusDetalhe();
        
        //sets
        ordemCompra.setFornecedor(fornecedor);
        ordemCompra.setDataCriacao(Data);
        ordemCompra.setStatus(status);
        
        tableOrdem.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
        
        visao.apresentaMensagem("Produto atualizado!");
    }

    public void adicionarInsumo() {
        //get
        ModelInsumo insumo = visao.getInsumo();
        int quantidade = visao.getQuantidade();
        
        ordemCompra.addInsumo(insumo, quantidade);
        
        //atualizar valor
        visao.setTotal("R$" + ordemCompra.getValorTotal());
        
        //apresentarTela
        visao.apresentaMensagem("Item Adicionado a Ordem de Compra");
        
      
        tableItens.addItens(ordemCompra.getInsumo());
    }

    private void filtrar() {
        //get filtro
        EnumStatusOrdemCompras filtro = visao.getCbFiltro();
        
        if (filtro == null){
            tableOrdem.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
            return;
        }
        
        //filtro
        List<ModelOrdemCompras> listFiltro= new ArrayList<>(ordemCompraDAO.filtrar(filtro));
        
        //atualiza tabela
        tableOrdem.atualiza(listFiltro);
        
    }
        

    
    
    
    
    
}
