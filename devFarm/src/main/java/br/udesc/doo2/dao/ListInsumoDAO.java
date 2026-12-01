// ANTES (lista em memória): classe inteira comentada, pois foi substituída por JPAInsumoDAO (JPA).
// Mantida apenas como referência do código original; não é mais usada pelo programa.
//
// /*
//  * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
//  * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
//  */
// package br.udesc.doo2.dao;
//
// import br.udesc.doo2.model.ModelInsumo;
// import br.udesc.doo2.model.enumerador.EnumTipoInsumo;
// import br.udesc.doo2.repository.ManterInsumoRepositorio;
// import java.util.ArrayList;
// import java.util.List;
//
// /**
//  *
//  * @author Pablo Floriano
//  */
// public class ListInsumoDAO extends DAOPadrao<ModelInsumo> implements ManterInsumoRepositorio{
//     public ListInsumoDAO() {
//         carregarDadosExemplo();
//     }
//
//     @Override
//     public List<ModelInsumo> buscarPorFiltro(EnumTipoInsumo tipo, String descricao, Integer codigo) {
//         List<ModelInsumo> resultado = new ArrayList<>();
//         for (ModelInsumo insumo : registros) {
//             if (tipo != null && insumo.getTipo() != tipo) {
//                 continue;
//             }
//             if (descricao != null && !descricao.isBlank()
//                 && !insumo.getDescricao().toLowerCase().contains(descricao.trim().toLowerCase())) {
//                 continue;
//             }
//             if (codigo != null && insumo.getCodigo() != codigo) {
//                 continue;
//             }
//             resultado.add(insumo);
//         }
//         return resultado;
//     }
//
//     @Override
//     public boolean possuiOrdemCompra(ModelInsumo insumo) {
//         return insumo.isVinculadoOrdemCompra();
//     }
//
//     /**
//      * Dados de exemplo só para poder testar a tela.
//      */
//     private void carregarDadosExemplo() {
//         registros.add(new ModelInsumo("Ração Inicial Leitões", EnumTipoInsumo.RACAO, 1200, 4.80));
//         registros.add(new ModelInsumo("Ração Crescimento", EnumTipoInsumo.RACAO, 800, 3.90));
//         registros.add(new ModelInsumo("Ivermectina 1%", EnumTipoInsumo.MEDICAMENTO, 50, 1.25));
//
//         ModelInsumo vinculado = new ModelInsumo("Amoxicilina Injetável", EnumTipoInsumo.MEDICAMENTO, 30, 2.10);
//         vinculado.setVinculadoOrdemCompra(true); // simula insumo já usado em uma ordem de compra
//         registros.add(vinculado);
//     }
//
// }
