/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.udesc.doo2.controller;

import br.udesc.doo2.exception.ExcecaoInsumo;
import br.udesc.doo2.model.ModelInsumo;
import br.udesc.doo2.model.enumerador.EnumTipoInsumo;
import br.udesc.doo2.repository.ManterInsumoRepositorio;
import br.udesc.doo2.view.ViewManterInsumo;

/**
 *
 * @author Pablo Floriano
 */
public class ControllerManterInsumo extends ControllerManutencaoPadrao {
    
    private ViewManterInsumo visao;
    private ManterInsumoRepositorio repositorio;
    private ModelInsumo modelo;

    public ControllerManterInsumo(ViewManterInsumo visao, ManterInsumoRepositorio repositorio) {
        this.visao = visao;
        this.repositorio = repositorio;
        iniciaTela();
    }

    @Override
    protected void apresentarTela() {
        visao.iniciaTela();
        filtrar();
    }

    @Override
    protected void adicionaAcoes() {
        visao.adicionarAcaoBtnFiltrar(e -> filtrar());
        visao.adicionarAcaoBtnNovo(e -> novo());
        visao.adicionarAcaoBtnEditar(e -> editar());
        visao.adicionarAcaoBtnExcluir(e -> excluir());
        visao.adicionarAcaoBtnAtivarDesativar(e -> ativarDesativar());
        visao.adicionarAcaoBtnSalvar(e -> salvar());
        visao.adicionarAcaoBtnVoltar(e -> voltar());
    }
    
    public void filtrar() {
        // Atualiza os totais por tipo (Map) exibidos na tela: ao abrir e após salvar/excluir/ativar
        visao.apresentarTotaisPorTipo(repositorio.totalPorTipo());
        try {
            EnumTipoInsumo tipo = visao.getFiltroTipo();
            String descricao = visao.getFiltroDescricao();
            Integer codigo = visao.getFiltroCodigo();
            visao.apresentarInsumos(repositorio.buscarPorFiltro(tipo, descricao, codigo));
        } catch (ExcecaoInsumo ex) {
            visao.apresentarMensagem(ex.getMessage());
        }
    }

    public void novo() {
        try {
            modelo = null;
            visao.limparDetalhes();
            visao.setModoSomenteStatus(false);
            visao.mostrarDetalhes();
        } catch (ExcecaoInsumo ex) {
            visao.apresentarMensagem(ex.getMessage());
        }
    }

    public void editar() {
        try {
            modelo = visao.getInsumoSelecionado();
            visao.preencherDetalhes(modelo);
            visao.setModoSomenteStatus(repositorio.possuiOrdemCompra(modelo));
            visao.mostrarDetalhes();
        } catch (ExcecaoInsumo ex) {
            visao.apresentarMensagem(ex.getMessage());
        }
    }

    public void excluir() {
        try {
            ModelInsumo selecionado = visao.getInsumoSelecionado();
            if (repositorio.possuiOrdemCompra(selecionado)) {
                visao.apresentarMensagem("Não é possível excluir: o insumo está relacionado a uma ordem de compra");
                return;
            }
            if (!visao.exibeMsgconfirmar("Deseja excluir o insumo \"" + selecionado.getDescricao() + "\"?")) {
                return;
            }
            repositorio.apagar(selecionado);
            filtrar();
            visao.apresentarMensagem("Insumo excluído com sucesso");
        } catch (ExcecaoInsumo ex) {
            visao.apresentarMensagem(ex.getMessage());
        }
    }

    public void ativarDesativar() {
        try {
            ModelInsumo selecionado = visao.getInsumoSelecionado();
            selecionado.setAtivo(!selecionado.isAtivo());
            repositorio.salvar(selecionado);
            filtrar();
            visao.apresentarMensagem("Insumo " + (selecionado.isAtivo() ? "ativado" : "desativado") + " com sucesso");
        } catch (ExcecaoInsumo ex) {
            visao.apresentarMensagem(ex.getMessage());
        }
    }

    // Fluxo principal
    public void salvar() {
        try {
            if (modelo != null && repositorio.possuiOrdemCompra(modelo)) {
                // Só o status pode mudar
                modelo.setAtivo(visao.isAtivo());
            } else {
                String descricao = visao.getDescricao();
                EnumTipoInsumo tipo = visao.getTipo();
                int quantidade = visao.getQuantidade();
                double valorUnitario = visao.getValorUnitario();

                if (modelo == null) {
                    modelo = new ModelInsumo(descricao, tipo, quantidade, valorUnitario);
                } else {
                    modelo.setDescricao(descricao);
                    modelo.setTipo(tipo);
                    modelo.setQuantidade(quantidade);
                    modelo.setValorUnitario(valorUnitario);
                }
                modelo.setAtivo(visao.isAtivo());
            }

            repositorio.salvar(modelo);
            modelo = null;

            filtrar();
            visao.apresentarMensagem("Insumo salvo com sucesso");
            visao.mostrarListagem();
        } catch (ExcecaoInsumo ex) {
            visao.apresentarMensagem(ex.getMessage());
        }
    }

    public void voltar() {
        modelo = null;
        visao.mostrarListagem();
    }
    
}
