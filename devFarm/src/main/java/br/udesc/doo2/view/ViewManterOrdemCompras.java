package br.udesc.doo2.view;

import br.udesc.doo2.exception.ExcecaoOrdem;
import br.udesc.doo2.model.ModelInsumo;
import br.udesc.doo2.model.ModelOrdemCompras;
import br.udesc.doo2.model.enumerador.EnumStatusOrdemCompras;
import br.udesc.doo2.model.table.ModelTableItensOrdemCompra;
import br.udesc.doo2.model.table.ModelTableOrdemCompra;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * @author Marcos
 */
public class ViewManterOrdemCompras extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewManterOrdemCompras.class.getName());

    public ViewManterOrdemCompras() {
        initComponents();
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        tabPrincipal = new javax.swing.JTabbedPane();
        pnlListagem = new javax.swing.JPanel();
        pnlFiltro = new javax.swing.JPanel();
        lbStatus = new javax.swing.JLabel();
        cbFiltro = new javax.swing.JComboBox<>();
        btnFiltrar = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblListagem = new javax.swing.JTable();
        pnlDetalhe = new javax.swing.JPanel();
        pnlFormulario = new javax.swing.JPanel();
        lbFornecedor = new javax.swing.JLabel();
        txtFornecedor = new javax.swing.JTextField();
        lbData = new javax.swing.JLabel();
        txtData = new javax.swing.JTextField();
        lbStatusDetalhe = new javax.swing.JLabel();
        cbStatusDetalhe = new javax.swing.JComboBox<>();
        btnVoltar = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        pnlItens = new javax.swing.JPanel();
        lbInsumo = new javax.swing.JLabel();
        cbInsumo = new javax.swing.JComboBox<>();
        lbQuantidade = new javax.swing.JLabel();
        spQuantidade = new javax.swing.JSpinner();
        btnAdicionarItem = new javax.swing.JButton();
        lbTotal = new javax.swing.JLabel();
        txtTotal = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblInsumosDetalhes = new javax.swing.JTable();
        btnExcluirDetalhe = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tabPrincipal.setFocusable(false);

        pnlListagem.setName("Listagem"); // NOI18N

        lbStatus.setText("Status");

        btnFiltrar.setText("Filtrar");

        javax.swing.GroupLayout pnlFiltroLayout = new javax.swing.GroupLayout(pnlFiltro);
        pnlFiltro.setLayout(pnlFiltroLayout);
        pnlFiltroLayout.setHorizontalGroup(
            pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFiltroLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlFiltroLayout.createSequentialGroup()
                        .addComponent(cbFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnFiltrar))
                    .addComponent(lbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlFiltroLayout.setVerticalGroup(
            pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFiltroLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lbStatus)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        btnNovo.setText("Novo");

        btnEditar.setText("Editar");

        btnExcluir.setText("Excluir");

        tblListagem.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblListagem);

        javax.swing.GroupLayout pnlListagemLayout = new javax.swing.GroupLayout(pnlListagem);
        pnlListagem.setLayout(pnlListagemLayout);
        pnlListagemLayout.setHorizontalGroup(
            pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlListagemLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlListagemLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnNovo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnExcluir))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 888, Short.MAX_VALUE)
                    .addComponent(pnlFiltro, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlListagemLayout.setVerticalGroup(
            pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlListagemLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(pnlFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 388, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNovo)
                    .addComponent(btnEditar)
                    .addComponent(btnExcluir))
                .addGap(25, 25, 25))
        );

        tabPrincipal.addTab("Listagem", pnlListagem);

        pnlDetalhe.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        lbFornecedor.setText("Fornecedor");

        lbData.setText("Data Criação");

        lbStatusDetalhe.setText("Status");

        javax.swing.GroupLayout pnlFormularioLayout = new javax.swing.GroupLayout(pnlFormulario);
        pnlFormulario.setLayout(pnlFormularioLayout);
        pnlFormularioLayout.setHorizontalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbFornecedor)
                    .addComponent(txtFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, 390, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtData, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbData))
                .addGap(96, 96, 96)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbStatusDetalhe, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbStatusDetalhe, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlFormularioLayout.setVerticalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbStatusDetalhe, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbFornecedor)
                        .addComponent(lbData)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFornecedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbStatusDetalhe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46))
        );

        btnVoltar.setText("Voltar");

        btnSalvar.setText("Salvar");

        lbInsumo.setText("Insumo");

        lbQuantidade.setText("Quantidade");

        btnAdicionarItem.setText("Adicionar Item");

        lbTotal.setText("Total");

        txtTotal.setEnabled(false);

        tblInsumosDetalhes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblInsumosDetalhes);

        javax.swing.GroupLayout pnlItensLayout = new javax.swing.GroupLayout(pnlItens);
        pnlItens.setLayout(pnlItensLayout);
        pnlItensLayout.setHorizontalGroup(
            pnlItensLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlItensLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlItensLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlItensLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(lbTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2)
                    .addGroup(pnlItensLayout.createSequentialGroup()
                        .addComponent(lbInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(516, 516, 516)
                        .addComponent(lbQuantidade)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlItensLayout.createSequentialGroup()
                        .addComponent(cbInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(76, 76, 76)
                        .addComponent(spQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 89, Short.MAX_VALUE)
                        .addGroup(pnlItensLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtTotal, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAdicionarItem, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        pnlItensLayout.setVerticalGroup(
            pnlItensLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlItensLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlItensLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbInsumo)
                    .addComponent(lbQuantidade))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlItensLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdicionarItem))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbTotal)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );

        btnExcluirDetalhe.setText("Excluir");

        javax.swing.GroupLayout pnlDetalheLayout = new javax.swing.GroupLayout(pnlDetalhe);
        pnlDetalhe.setLayout(pnlDetalheLayout);
        pnlDetalheLayout.setHorizontalGroup(
            pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDetalheLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pnlItens, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlDetalheLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnVoltar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnExcluirDetalhe))
                    .addComponent(pnlFormulario, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlDetalheLayout.setVerticalGroup(
            pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDetalheLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(pnlFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlItens, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSalvar)
                    .addComponent(btnExcluirDetalhe)
                    .addComponent(btnVoltar))
                .addGap(25, 25, 25))
        );

        tabPrincipal.addTab("Detalhe", pnlDetalhe);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabPrincipal)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 22, Short.MAX_VALUE)
                .addComponent(tabPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 590, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void exibirTela(boolean apresentar){
        setLocationRelativeTo(null);
        setVisible(apresentar);
    }
    
    public void apresentaMensagem(String mensagem){
        JOptionPane.showMessageDialog(null, mensagem);
    }
    
    public boolean confirmar(String mensagem) {
        return JOptionPane.showConfirmDialog(null, mensagem, "Confirmação",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
    
    public void exibirListagem(boolean apresentar){
        tabPrincipal.setSelectedComponent(pnlListagem);
    }
    
    public void enableListagem(boolean enable){
        tabPrincipal.setEnabledAt(tabPrincipal.indexOfComponent(pnlListagem), enable);
    }
    
    public void inicializarCbFiltro(){
        cbFiltro.removeAllItems();
        
        cbFiltro.addItem("Todos");
        
        for (EnumStatusOrdemCompras s : EnumStatusOrdemCompras.values()){
            cbFiltro.addItem(s);
        }
    }
    
    public EnumStatusOrdemCompras getCbFiltro(){
        Object selecionado = cbFiltro.getSelectedItem();
        return (selecionado instanceof EnumStatusOrdemCompras) ? (EnumStatusOrdemCompras) selecionado : null;
    }
    
    public void setTblListagem(ModelTableOrdemCompra ordemCompraTable){
        tblListagem.setModel(ordemCompraTable);
    }
    
    public int getTblListagemSelecionado(){
        return tblListagem.getSelectedRow();
    }
    
    public void addAcaoBtnFiltrar(ActionListener acao){
        btnFiltrar.addActionListener(acao);
    }
    
    public void addAcaoBtnEditar(ActionListener acao){
        btnEditar.addActionListener(acao);
    }
    
    public void addAcaoBtnExcluir(ActionListener acao){
        btnExcluir.addActionListener(acao);
    }
    
    public void addAcaoBtnNovo(ActionListener acao){
        btnNovo.addActionListener(acao);
    }
    
    public void exibirDetalhes(boolean apresentar){
        if (apresentar) {
            tabPrincipal.setSelectedComponent(pnlDetalhe);
        } else {
            tabPrincipal.setSelectedComponent(pnlListagem);
        }
    }
    
    public void enableDetalhe(boolean enable){
        tabPrincipal.setEnabledAt(tabPrincipal.indexOfComponent(pnlDetalhe), enable);
    }
    
    public String getFornecedor() throws ExcecaoOrdem {
        String fornecedor = txtFornecedor.getText().trim();
        if (fornecedor.isEmpty()) {
            throw new ExcecaoOrdem("Informe o fornecedor");
        }
        return fornecedor;
    }

    public LocalDate getData() throws ExcecaoOrdem {
        try {
            return LocalDate.parse(txtData.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException ex) {
            throw new ExcecaoOrdem("Data inválida. Use o formato dd/MM/aaaa");
        }
    }

    public EnumStatusOrdemCompras getStatusDetalhe(){
        return (EnumStatusOrdemCompras) cbStatusDetalhe.getSelectedItem();
    }

    public ModelInsumo getInsumo() throws ExcecaoOrdem {
        ModelInsumo insumo = (ModelInsumo) cbInsumo.getSelectedItem();
        if (insumo == null) {
            throw new ExcecaoOrdem("Selecione um insumo");
        }
        return insumo;
    }

    public int getQuantidade() throws ExcecaoOrdem {
        int quantidade = (Integer) spQuantidade.getValue();
        if (quantidade <= 0) {
            throw new ExcecaoOrdem("A quantidade deve ser maior que zero");
        }
        return quantidade;
    }
    
    public void inicializaCbStatusDetalhe(){
        
        cbStatusDetalhe.removeAllItems();
        
        for (EnumStatusOrdemCompras s : EnumStatusOrdemCompras.values()){
            cbStatusDetalhe.addItem(s);
        }
    }
    
    public void inicializaCbInsumo(List<ModelInsumo> insumos){
        
        for (ModelInsumo insumo : insumos){
            cbInsumo.addItem(insumo);
        }
    }
    
    public void setTblInsumosDetalhes(ModelTableItensOrdemCompra itens){
        tblInsumosDetalhes.setModel(itens);
    }
    
    public void setTotal(String valor){
        txtTotal.setText(valor);
    }
    
    public void addAcaoBtnAdicionarItem(ActionListener acao){
        btnAdicionarItem.addActionListener(acao);
    }
    
    public void addAcaoBtnExcluirDetalhe(ActionListener acao){
        btnExcluirDetalhe.addActionListener(acao);
    }
    
    public void addAcaoBtnSalvar(ActionListener acao){
        btnSalvar.addActionListener(acao);
    }
     
    public void addAcaoBtnVoltar(ActionListener acao){
        btnVoltar.addActionListener(acao);
    }
    
    public void setDateDetalhe(String data){
        
        txtData.setText(data);
    }
    
    public void setFornecedor (String forncedor){
        txtFornecedor.setText(forncedor);
    }
    
    public void setCbStatusDetalhe(EnumStatusOrdemCompras status){
        cbStatusDetalhe.setSelectedItem(status);
    }

    public void setModoSomenteVisualizar(boolean somenteVisualizar){
        txtFornecedor.setEnabled(!somenteVisualizar);
        txtData.setEnabled(!somenteVisualizar);
        cbStatusDetalhe.setEnabled(!somenteVisualizar);
        cbInsumo.setEnabled(!somenteVisualizar);
        spQuantidade.setEnabled(!somenteVisualizar);
        btnAdicionarItem.setEnabled(!somenteVisualizar);
        btnSalvar.setEnabled(!somenteVisualizar);
        btnExcluirDetalhe.setEnabled(!somenteVisualizar);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarItem;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnExcluirDetalhe;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<Object> cbFiltro;
    private javax.swing.JComboBox<ModelInsumo> cbInsumo;
    private javax.swing.JComboBox<EnumStatusOrdemCompras> cbStatusDetalhe;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lbData;
    private javax.swing.JLabel lbFornecedor;
    private javax.swing.JLabel lbInsumo;
    private javax.swing.JLabel lbQuantidade;
    private javax.swing.JLabel lbStatus;
    private javax.swing.JLabel lbStatusDetalhe;
    private javax.swing.JLabel lbTotal;
    private javax.swing.JPanel pnlDetalhe;
    private javax.swing.JPanel pnlFiltro;
    private javax.swing.JPanel pnlFormulario;
    private javax.swing.JPanel pnlItens;
    private javax.swing.JPanel pnlListagem;
    private javax.swing.JSpinner spQuantidade;
    private javax.swing.JTabbedPane tabPrincipal;
    private javax.swing.JTable tblInsumosDetalhes;
    private javax.swing.JTable tblListagem;
    private javax.swing.JTextField txtData;
    private javax.swing.JTextField txtFornecedor;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables
}
