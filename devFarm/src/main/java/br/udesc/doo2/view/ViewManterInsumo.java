package br.udesc.doo2.view;

import br.udesc.doo2.exception.ExcecaoInsumo;
import br.udesc.doo2.model.ModelInsumo;
import br.udesc.doo2.model.enumerador.EnumTipoInsumo;
import br.udesc.doo2.utils.ComparadorInsumoDescricao;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 * @author 09899483907
 */
public class ViewManterInsumo extends javax.swing.JFrame {

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabPrincipal = new javax.swing.JTabbedPane();
        pnlListagem = new javax.swing.JPanel();
        btnEditar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblInsumos = new javax.swing.JTable();
        cbFiltroTipoInsumo = new javax.swing.JComboBox<>();
        txtFiltroDescricao = new javax.swing.JTextField();
        txtFiltroCodigo = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        btnFiltrar = new javax.swing.JButton();
        btnAtivarDesativar = new javax.swing.JButton();
        lblTotaisPorTipo = new javax.swing.JLabel();
        pnlDetalhe = new javax.swing.JPanel();
        spnQuantidade = new javax.swing.JSpinner();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnSalvar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDescricao = new javax.swing.JTextArea();
        txtValorTotal = new javax.swing.JFormattedTextField();
        txtValorUnitario = new javax.swing.JFormattedTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cbTipoInsumo = new javax.swing.JComboBox<>();
        chkAtivo = new javax.swing.JCheckBox();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        btnEditar.setText("Editar");

        btnExcluir.setText("Excluir");

        btnNovo.setText("Novo");

        tblInsumos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Descrição", "Quantidade", "Valor unitário", "Valor total", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblInsumos);

        jLabel5.setText("Filtros:");

        jLabel6.setText("Insumo:");

        jLabel7.setText("Descrição:");

        jLabel8.setText("Código:");

        btnFiltrar.setText("Filtrar");

        btnAtivarDesativar.setText("Ativar/Desativar");

        javax.swing.GroupLayout pnlListagemLayout = new javax.swing.GroupLayout(pnlListagem);
        pnlListagem.setLayout(pnlListagemLayout);
        pnlListagemLayout.setHorizontalGroup(
            pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlListagemLayout.createSequentialGroup()
                .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlListagemLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnNovo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnAtivarDesativar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnExcluir))
                    .addGroup(pnlListagemLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(pnlListagemLayout.createSequentialGroup()
                                .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pnlListagemLayout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addGap(18, 18, 18)
                                        .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cbFiltroTipoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel6))
                                        .addGap(38, 38, 38)
                                        .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtFiltroDescricao, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel7))
                                        .addGap(61, 61, 61)
                                        .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel8)
                                            .addGroup(pnlListagemLayout.createSequentialGroup()
                                                .addComponent(txtFiltroCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnFiltrar))))
                                    .addComponent(lblTotaisPorTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 427, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 159, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        pnlListagemLayout.setVerticalGroup(
            pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlListagemLayout.createSequentialGroup()
                .addContainerGap(27, Short.MAX_VALUE)
                .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbFiltroTipoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFiltroDescricao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFiltroCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(btnFiltrar))
                .addGap(28, 28, 28)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotaisPorTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addGroup(pnlListagemLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditar)
                    .addComponent(btnExcluir)
                    .addComponent(btnNovo)
                    .addComponent(btnAtivarDesativar))
                .addContainerGap())
        );

        tabPrincipal.addTab("Listagem", pnlListagem);

        pnlDetalhe.setEnabled(false);

        jLabel1.setText("Descrição do Insumo");

        jLabel2.setText("Quantidade");

        btnSalvar.setText("Salvar");

        btnVoltar.setText("Voltar");

        txtDescricao.setColumns(20);
        txtDescricao.setRows(5);
        jScrollPane2.setViewportView(txtDescricao);

        txtValorTotal.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#,###.00"))));
        txtValorTotal.setEnabled(false);

        txtValorUnitario.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#,###.00"))));

        jLabel3.setText("Valor total");

        jLabel4.setText("Valor Unitário");

        chkAtivo.setText("Ativo?");

        jLabel9.setText("Tipo de Insumo");

        javax.swing.GroupLayout pnlDetalheLayout = new javax.swing.GroupLayout(pnlDetalhe);
        pnlDetalhe.setLayout(pnlDetalheLayout);
        pnlDetalheLayout.setHorizontalGroup(
            pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDetalheLayout.createSequentialGroup()
                .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDetalheLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnSalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnVoltar))
                    .addGroup(pnlDetalheLayout.createSequentialGroup()
                        .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlDetalheLayout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addComponent(jLabel1))
                            .addGroup(pnlDetalheLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 353, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(69, 69, 69)
                                .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(txtValorUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3)
                                    .addComponent(txtValorTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(chkAtivo))))
                        .addGap(0, 256, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDetalheLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbTipoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlDetalheLayout.setVerticalGroup(
            pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDetalheLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDetalheLayout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(spnQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbTipoInsumo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(chkAtivo))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 329, Short.MAX_VALUE)
                        .addGroup(pnlDetalheLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSalvar)
                            .addComponent(btnVoltar)))
                    .addGroup(pnlDetalheLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtValorUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addGap(4, 4, 4)
                        .addComponent(txtValorTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        tabPrincipal.addTab("Detalhe", pnlDetalhe);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabPrincipal)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabPrincipal)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtivarDesativar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<Object> cbFiltroTipoInsumo;
    private javax.swing.JComboBox<Object> cbTipoInsumo;
    private javax.swing.JCheckBox chkAtivo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTotaisPorTipo;
    private javax.swing.JPanel pnlDetalhe;
    private javax.swing.JPanel pnlListagem;
    private javax.swing.JSpinner spnQuantidade;
    private javax.swing.JTabbedPane tabPrincipal;
    private javax.swing.JTable tblInsumos;
    private javax.swing.JTextArea txtDescricao;
    private javax.swing.JTextField txtFiltroCodigo;
    private javax.swing.JTextField txtFiltroDescricao;
    private javax.swing.JFormattedTextField txtValorTotal;
    private javax.swing.JFormattedTextField txtValorUnitario;
    // End of variables declaration//GEN-END:variables

    private List<ModelInsumo> insumosExibidos = new ArrayList<>();
    private static final int ABA_LISTAGEM = 0;
    private static final int ABA_DETALHES = 1;

    public ViewManterInsumo() {
        initComponents();
        inicializaCbTipoInsumo();
        addAcaoAtualizarValorTotal();
    }

    public void apresentarTotaisPorTipo(Map<EnumTipoInsumo, Double> totais) {
        java.text.NumberFormat moeda = java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("pt", "BR"));
        StringBuilder texto = new StringBuilder("<html>Total em estoque por tipo:");
        for (java.util.Map.Entry<EnumTipoInsumo, Double> entrada : totais.entrySet()) {
            texto.append("<br>").append(entrada.getKey()).append(": ").append(moeda.format(entrada.getValue()));
        }
        texto.append("</html>");
        lblTotaisPorTipo.setText(texto.toString());
    }
    
    public void iniciaTela() {
        setLocationRelativeTo(null);
        setVisible(true);
        tabPrincipal.setEnabledAt(1, false);
    }
    
    public void addAcaoAtualizarValorTotal() {
        spnQuantidade.addChangeListener(e -> atualizarValorTotal());
        txtValorUnitario.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                atualizarValorTotal();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                atualizarValorTotal();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                atualizarValorTotal();
            }
        });
    }
    
    public void inicializaCbTipoInsumo(){
        cbFiltroTipoInsumo.addItem("Todos");
        for (EnumTipoInsumo item : EnumTipoInsumo.values()) {
            cbFiltroTipoInsumo.addItem(item);
        }
        
        cbTipoInsumo.addItem("Todos");
        for (EnumTipoInsumo item : EnumTipoInsumo.values()) {
            cbTipoInsumo.addItem(item);
        }
    }
    
    public void apresentarMensagem(String msg) {
        JOptionPane.showMessageDialog(null, msg);
    }
    
    public boolean exibeMsgconfirmar(String msg) {
        return JOptionPane.showConfirmDialog(null, msg, "Confirmação",
               JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
    
    public void mostrarListagem() {
        tabPrincipal.setEnabledAt(ABA_LISTAGEM, true);
        tabPrincipal.setSelectedIndex(ABA_LISTAGEM);
        tabPrincipal.setEnabledAt(ABA_DETALHES, false);
    }

    public void mostrarDetalhes() {
        tabPrincipal.setEnabledAt(ABA_DETALHES, true);
        tabPrincipal.setSelectedIndex(ABA_DETALHES);
        tabPrincipal.setEnabledAt(ABA_LISTAGEM, false);
    }
    
    public void adicionarAcaoBtnFiltrar(ActionListener acao) {
        btnFiltrar.addActionListener(acao);
    }

    public void adicionarAcaoBtnNovo(ActionListener acao) {
        btnNovo.addActionListener(acao);
    }

    public void adicionarAcaoBtnEditar(ActionListener acao) {
        btnEditar.addActionListener(acao);
    }

    public void adicionarAcaoBtnExcluir(ActionListener acao) {
        btnExcluir.addActionListener(acao);
    }

    public void adicionarAcaoBtnAtivarDesativar(ActionListener acao) {
        btnAtivarDesativar.addActionListener(acao);
    }

    public void adicionarAcaoBtnSalvar(ActionListener acao) {
        btnSalvar.addActionListener(acao);
    }

    public void adicionarAcaoBtnVoltar(ActionListener acao) {
        btnVoltar.addActionListener(acao);
    }
    
    public EnumTipoInsumo getFiltroTipo() {
        Object selecionado = cbFiltroTipoInsumo.getSelectedItem();
        return (selecionado instanceof EnumTipoInsumo) ? (EnumTipoInsumo) selecionado : null;
    }

    public String getFiltroDescricao() {
        return txtFiltroDescricao.getText();
    }

    public Integer getFiltroCodigo() throws ExcecaoInsumo {
        String texto = txtFiltroCodigo.getText().trim();
        if (texto.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(texto);
        } catch (NumberFormatException ex) {
            throw new ExcecaoInsumo("O código do filtro deve ser um número inteiro");
        }
    }

    public void apresentarInsumos(List<ModelInsumo> insumos) {
        insumosExibidos = new ArrayList<>(insumos);
        insumosExibidos.sort(new ComparadorInsumoDescricao());
        DefaultTableModel modeloTabela = (DefaultTableModel) tblInsumos.getModel();
        modeloTabela.setRowCount(0);
        for (ModelInsumo insumo : insumosExibidos) {
            modeloTabela.addRow(new Object[]{
                insumo.getCodigo(),
                insumo.getDescricao(),
                insumo.getQuantidade(),
                formatarValor(insumo.getValorUnitario()),
                formatarValor(insumo.getValorTotal()),
                insumo.isAtivo()
            });
        }
    }

    public ModelInsumo getInsumoSelecionado() throws ExcecaoInsumo {
        int linha = tblInsumos.getSelectedRow();
        if (linha < 0 || linha >= insumosExibidos.size()) {
            throw new ExcecaoInsumo("Selecione um insumo na tabela");
        }
        return insumosExibidos.get(linha);
    }
    
    private String formatarValor(double valor) {
        return String.format("R$ %.2f", valor);
    }
    
    public void preencherDetalhes(ModelInsumo insumo) throws ExcecaoInsumo {
        txtDescricao.setText(insumo.getDescricao());
        cbTipoInsumo.setSelectedItem(insumo.getTipo());
        spnQuantidade.setValue(insumo.getQuantidade());
        txtValorUnitario.setText(String.format("%.2f", insumo.getValorUnitario()).replace('.', ','));
        chkAtivo.setSelected(insumo.isAtivo());
        atualizarValorTotal();
    }

    public void limparDetalhes() throws ExcecaoInsumo {
        txtDescricao.setText("");
        cbTipoInsumo.setSelectedIndex(0);
        spnQuantidade.setValue(0);
        txtValorUnitario.setText("");
        chkAtivo.setSelected(true);
        atualizarValorTotal();
    }

    public void setModoSomenteStatus(boolean somenteStatus) {
        txtDescricao.setEnabled(!somenteStatus);
        cbTipoInsumo.setEnabled(!somenteStatus);
        spnQuantidade.setEnabled(!somenteStatus);
        txtValorUnitario.setEnabled(!somenteStatus);
    }

    public String getDescricao() throws ExcecaoInsumo {
        String descricao = txtDescricao.getText().trim();
        if (descricao.isEmpty()) {
            throw new ExcecaoInsumo("Preencha a descrição do insumo");
        }
        return descricao;
    }

    public EnumTipoInsumo getTipo() throws ExcecaoInsumo {
        Object selecionado = cbTipoInsumo.getSelectedItem();
        if (!(selecionado instanceof EnumTipoInsumo)) {
            throw new ExcecaoInsumo("Selecione o tipo do insumo");
        }
        return (EnumTipoInsumo) selecionado;
    }

    public int getQuantidade() throws ExcecaoInsumo {
        int quantidade = (Integer) spnQuantidade.getValue();
        if (quantidade < 0) {
            throw new ExcecaoInsumo("A quantidade não pode ser negativa");
        }
        return quantidade;
    }

    public double getValorUnitario() throws ExcecaoInsumo {
        double valor;
        try {
            valor = Double.parseDouble(txtValorUnitario.getText().trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new ExcecaoInsumo("Formato do valor unitário inválido");
        }
        if (valor < 0) {
            throw new ExcecaoInsumo("O valor unitário não pode ser negativo");
        }
        return valor;
    }

    public boolean isAtivo() {
        return chkAtivo.isSelected();
    }
    
    private void atualizarValorTotal() {
        try {
            double total = ((Integer) spnQuantidade.getValue()) * Double.parseDouble(txtValorUnitario.getText().trim().replace(',', '.'));
            txtValorTotal.setText(formatarValor(total));
        } catch (NumberFormatException ex) {
            txtValorTotal.setText("");
        }
    }
}
