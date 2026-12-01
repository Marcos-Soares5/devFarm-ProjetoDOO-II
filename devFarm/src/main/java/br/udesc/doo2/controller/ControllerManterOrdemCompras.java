package br.udesc.doo2.controller;

import br.udesc.doo2.dao.DAOPadrao;
import br.udesc.doo2.exception.ExcecaoOrdem;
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
import java.util.ArrayList;
import java.util.List;

/**
 * @author Marcos
 */
public class ControllerManterOrdemCompras {
    
    private ViewManterOrdemCompras visao;
    private ModelOrdemCompras ordemCompra;
    private ManterOrdemComprasRepositorio ordemCompraDAO;
    private ManterInsumoRepositorio insumoDAO;
    private ModelTableOrdemCompra tableOrdem;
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

    private void setTableModel() {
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
    
    private void addAcaoBtns() {
        visao.addAcaoBtnNovo(e -> novaOrdemCompra());
        visao.addAcaoBtnEditar(e -> EditarProduto());
        visao.addAcaoBtnExcluir(e -> ExcluirListagem());
        visao.addAcaoBtnFiltrar(e -> filtrar());
        
        visao.addAcaoBtnVoltar(e -> voltarListagem());
        visao.addAcaoBtnSalvar(e -> UpdateOrInsertOC());
        visao.addAcaoBtnExcluirDetalhe(e -> ExcluirDetalhe());
        visao.addAcaoBtnAdicionarItem(e -> adicionarInsumo());
    }

    public void novaOrdemCompra(){
        ordemCompra = new ModelOrdemCompras();

        carregarOrdem(ordemCompra);
        visao.setModoSomenteVisualizar(false);

        AbrirDetalhe();
        
    }
    
    public void carregarOrdem(ModelOrdemCompras oc){
        visao.setDateDetalhe(oc.getDataCriacao());
        visao.setFornecedor(oc.getFornecedor());
        visao.setCbStatusDetalhe(oc.getStatus());

        tableItens.addItens(oc.getInsumo());

        visao.setTotal("R$" + oc.getValorTotal());
    }
    
    private void AbrirDetalhe() {
        visao.exibirDetalhes(true);
        visao.enableDetalhe(true);
        visao.enableListagem(false);
    }

    private void voltarListagem() {
        tableOrdem.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
        visao.exibirListagem(true);
        visao.enableListagem(true);
        visao.enableDetalhe(false);
        ordemCompra = null;
    }

    private void EditarProduto() {
        int linhaSelecionada = visao.getTblListagemSelecionado();

        if (linhaSelecionada < 0){
            visao.apresentaMensagem("Selecione uma Ordem de Compra");
            return;
        }

        ordemCompra = tableOrdem.getOrdemCompra(linhaSelecionada);

        carregarOrdem(ordemCompra);
        visao.setModoSomenteVisualizar(ordemCompra.isFinalizada());

        AbrirDetalhe();

        if (ordemCompra.isFinalizada()){
            visao.apresentaMensagem("Ordem de Compra finalizada: disponível apenas para visualização");
        }
    }
    
    private void ExcluirListagem() {
        int linhaSelecionada = visao.getTblListagemSelecionado();
        
        if (linhaSelecionada < 0){
            visao.apresentaMensagem("Selecione uma Ordem de Compra");
            return;
        }
        
        ordemCompra = tableOrdem.getOrdemCompra(linhaSelecionada);

        if (ordemCompra.isFinalizada()){
            visao.apresentaMensagem("Não é possível excluir uma Ordem de Compra finalizada");
            ordemCompra = null;
            return;
        }

        if (!visao.confirmar("Deseja excluir a Ordem de Compra " + ordemCompra.getCodigo() + "?")){
            return;
        }

        if (ordemCompraDAO.deleteOrdemCompra(ordemCompra)){
            visao.apresentaMensagem("Ordem de compra excluida!");
            tableOrdem.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
        }
        ordemCompra = null;
    }

    private void ExcluirDetalhe(){
        if (ordemCompra == null)
            return;

        if (ordemCompra.getCodigo() == 0){
            voltarListagem();
            return;
        }

        if (ordemCompra.isFinalizada()){
            visao.apresentaMensagem("Não é possível excluir uma Ordem de Compra finalizada");
            return;
        }

        if (!visao.confirmar("Deseja excluir a Ordem de Compra " + ordemCompra.getCodigo() + "?")){
            return;
        }

        if (ordemCompraDAO.deleteOrdemCompra(ordemCompra)){
            visao.apresentaMensagem("Ordem de Compra Excluida!");
            voltarListagem();
        }
    }

    private void preencherOrdemComDadosDaTela() throws ExcecaoOrdem {
        String fornecedor = visao.getFornecedor();
        LocalDate data = visao.getData();
        EnumStatusOrdemCompras status = visao.getStatusDetalhe();

        ordemCompra.setFornecedor(fornecedor);
        ordemCompra.setDataCriacao(data);
        ordemCompra.setStatus(status);
    }

    public void UpdateOrInsertOC(){
        if (ordemCompra == null)
            return;

        try {
            if (ordemCompra.isFinalizada() && ordemCompra.getCodigo() > 0){
                throw new ExcecaoOrdem("Não é possível alterar uma Ordem de Compra finalizada");
            }
            
            //verifico se já tem o codigo, se tive é um update
            boolean ordemNova = ordemCompra.getCodigo() < 1;

            preencherOrdemComDadosDaTela();

            if (!ordemCompraDAO.salvarOrdemCompras(ordemCompra)){
                throw new ExcecaoOrdem("Erro ao salvar a Ordem de Compra no banco de dados");
            }

            visao.apresentaMensagem(ordemNova ? "Ordem de Compra salva!" : "Ordem de Compra atualizada!");

            voltarListagem();

        } catch (ExcecaoOrdem ex) {
            visao.apresentaMensagem(ex.getMessage());
        }
    }

    private void adicionarInsumo() {
        if (ordemCompra == null)
            return;

        try {
            ModelInsumo insumo = visao.getInsumo();
            int quantidade = visao.getQuantidade();

            if (ordemCompra.contemInsumo(insumo)){
                boolean atualizar = visao.confirmar("O insumo \"" + insumo.getDescricao() + "\" já está nesta ordem. Deseja atualizar a quantidade para " + quantidade + "?");

                if (!atualizar)
                    return;

                ordemCompra.atualizarQuantidade(insumo, quantidade);
                visao.apresentaMensagem("Quantidade atualizada");
            } else{

                ordemCompra.addInsumo(insumo, quantidade);
                visao.apresentaMensagem("Insumo adicionado a ordem de compra.");
            }

            visao.setTotal("R$" + ordemCompra.getValorTotal());

            tableItens.addItens(ordemCompra.getInsumo());

        } catch (ExcecaoOrdem ex) {
            visao.apresentaMensagem(ex.getMessage());
        }
    }

    private void filtrar() {
        EnumStatusOrdemCompras filtro = visao.getCbFiltro();
        
        if (filtro == null){
            tableOrdem.atualiza(ordemCompraDAO.buscaTodasOrdemCompras());
            return;
        }
        
        List<ModelOrdemCompras> listFiltro = new ArrayList<>(ordemCompraDAO.filtrar(filtro));
        
        tableOrdem.atualiza(listFiltro);
    }
        
}
