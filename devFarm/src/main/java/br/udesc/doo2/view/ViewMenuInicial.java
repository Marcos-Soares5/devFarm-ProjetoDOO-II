package br.udesc.doo2.view;

import java.awt.event.ActionListener;

/**
 * @author Pablo Floriano
 */
public class ViewMenuInicial extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ViewMenuInicial.class.getName());

    public ViewMenuInicial() {
        initComponents();
    }
    
    public void iniciaTela() {
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    public void acaoManterInsumos(ActionListener a) {
        btnManterInsumos.addActionListener(a);
    }
    
    public void acaoManterOrdemCompras(ActionListener a) {
        btnManterOrdemCompra.addActionListener(a);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnManterInsumos = new javax.swing.JButton();
        btnManterOrdemCompra = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnManterInsumos.setText("Manter Insumos");

        btnManterOrdemCompra.setText("Manter Ordem de Compras");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(366, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnManterInsumos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnManterOrdemCompra))
                .addGap(359, 359, 359))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(221, 221, 221)
                .addComponent(btnManterInsumos)
                .addGap(18, 18, 18)
                .addComponent(btnManterOrdemCompra)
                .addContainerGap(315, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnManterInsumos;
    private javax.swing.JButton btnManterOrdemCompra;
    // End of variables declaration//GEN-END:variables
}
