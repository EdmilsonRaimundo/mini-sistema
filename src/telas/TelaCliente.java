package telas;

import controlo.CadastroClienteControlo;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.CadastroCliente;

public class TelaCliente extends javax.swing.JInternalFrame {

    CadastroClienteControlo cliente = new CadastroClienteControlo();
    int indiceSelecionado = -1;

    public TelaCliente() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtContacto = new javax.swing.JTextField();
        txtEmail = new javax.swing.JTextField();
        bntCriar = new javax.swing.JButton();
        bntEditar = new javax.swing.JButton();
        bntEliminar = new javax.swing.JButton();
        txtPesquisar = new javax.swing.JTextField();
        bntPesquisar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblInformacoes = new javax.swing.JTable();

        setClosable(true);
        setTitle("Clientes");
        setPreferredSize(new java.awt.Dimension(795, 530));

        jLabel1.setText("Nome");

        jLabel2.setText("Contacto");

        jLabel3.setText("E-mail");

        bntCriar.setText("Criar");
        bntCriar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bntCriarActionPerformed(evt);
            }
        });

        bntEditar.setText("Editar");
        bntEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bntEditarActionPerformed(evt);
            }
        });

        bntEliminar.setText("Eliminar");
        bntEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bntEliminarActionPerformed(evt);
            }
        });

        txtPesquisar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPesquisarActionPerformed(evt);
            }
        });

        bntPesquisar.setText("Pequisar");
        bntPesquisar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bntPesquisarActionPerformed(evt);
            }
        });

        tblInformacoes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Nome", "Email", "Contacto"
            }
        ));
        tblInformacoes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblInformacoesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblInformacoes);
        if (tblInformacoes.getColumnModel().getColumnCount() > 0) {
            tblInformacoes.getColumnModel().getColumn(2).setResizable(false);
        }

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(139, 139, 139)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3))
                        .addGap(38, 38, 38)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtContacto)
                                .addComponent(txtEmail)
                                .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(bntCriar)
                                .addGap(18, 18, 18)
                                .addComponent(bntEditar)
                                .addGap(18, 18, 18)
                                .addComponent(bntEliminar))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(87, 87, 87)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(txtPesquisar)
                                .addGap(18, 18, 18)
                                .addComponent(bntPesquisar))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(103, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtPesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bntPesquisar))
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtContacto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bntEliminar)
                    .addComponent(bntEditar)
                    .addComponent(bntCriar))
                .addContainerGap(59, Short.MAX_VALUE))
        );

        setBounds(0, 0, 802, 552);
    }// </editor-fold>//GEN-END:initComponents

    private void bntCriarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntCriarActionPerformed
        // recolha de dados     
        String nome = txtNome.getText();
        String email = txtEmail.getText();
        String contacto = txtContacto.getText();

        // salvar os dados
        cliente.salvarCliente(nome, email, contacto);
        // mostrar mensagem de sucesso
        JOptionPane.showMessageDialog(null, "Cliente salvo com sucesso!");

        // limpar os campos
        txtNome.setText("");
        txtEmail.setText("");
        txtContacto.setText("");
    }//GEN-LAST:event_bntCriarActionPerformed

    public void pesquisar() {
        String texto = txtPesquisar.getText();

        DefaultTableModel modelo = (DefaultTableModel) tblInformacoes.getModel();
        // limpa tela
        modelo.setRowCount(0);

        for (CadastroCliente c : cliente.listar()) {
            if (c.getNome().toLowerCase().contains(texto.toLowerCase())) {
                modelo.addRow(new Object[]{
                    c.getNome(),
                    c.getEmail(),
                    c.getContacto()
                });
            }
        }
    }

    private void bntEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntEditarActionPerformed

        if (indiceSelecionado == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um cliente na tabela!");
            return;
        }

        String nome = txtNome.getText();
        String email = txtEmail.getText();
        String contacto = txtContacto.getText();

        cliente.editarCliente(indiceSelecionado, nome, email, contacto);

        JOptionPane.showMessageDialog(null, "Cliente editado com sucesso!");

        pesquisar(); // atualiza a tabela 
    }//GEN-LAST:event_bntEditarActionPerformed

    private void txtPesquisarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPesquisarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPesquisarActionPerformed

    private void bntPesquisarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntPesquisarActionPerformed
        pesquisar();
    }//GEN-LAST:event_bntPesquisarActionPerformed

    private void tblInformacoesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblInformacoesMouseClicked

        int linha = tblInformacoes.getSelectedRow();

        if (linha >= 0) {
            indiceSelecionado = linha;

            txtNome.setText(tblInformacoes.getValueAt(linha, 0).toString());
            txtEmail.setText(tblInformacoes.getValueAt(linha, 1).toString());
            txtContacto.setText(tblInformacoes.getValueAt(linha, 2).toString());
        }
    }//GEN-LAST:event_tblInformacoesMouseClicked

    private void bntEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bntEliminarActionPerformed

        if (indiceSelecionado == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um cliente na tabela!");
            return;
        }

        int opcao = JOptionPane.showConfirmDialog(
                null,
                "Tem certeza que deseja eliminar este cliente?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (opcao == JOptionPane.YES_OPTION) {
            cliente.eliminarCliente(indiceSelecionado);
            JOptionPane.showMessageDialog(null, "Cliente eliminado com sucesso!");
            pesquisar(); // atualiza tabela
            indiceSelecionado = -1;
        }
    }//GEN-LAST:event_bntEliminarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bntCriar;
    private javax.swing.JButton bntEditar;
    private javax.swing.JButton bntEliminar;
    private javax.swing.JButton bntPesquisar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblInformacoes;
    private javax.swing.JTextField txtContacto;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtPesquisar;
    // End of variables declaration//GEN-END:variables
}
