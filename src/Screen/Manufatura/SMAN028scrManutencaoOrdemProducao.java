package Screen.Manufatura;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AlbNecessidadeDAO;
import br.com.alberflex.model.dto.AlbNecessidade;
import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import br.com.alberflex.util.LimitaJTextField;

/*
 * NewJInternalFrame.java
 *
 * Created on 14 de Outubro de 2008, 16:41
 */
/**
 *
 * @author  tsutilo
 */
public class SMAN028scrManutencaoOrdemProducao extends javax.swing.JInternalFrame {

    private SimpleDateFormat formata = new SimpleDateFormat("dd/MM/yyyy");
    private int num_pedido;
    private int resposta;
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    /** Creates new form NewJInternalFrame */
    public SMAN028scrManutencaoOrdemProducao() {
        initComponents();
        btnDesselecionar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnSelecionar.setEnabled(false);
    }

    //Formata os campos char!!
    private String formataCampo(String c, int t) {

        String r;
        r = c;

        for (int i = c.length(); i < t; i++) {
            r += " ";
        }
        return r;

    }

    public void preencheTela(String numDocum, String codItem, String iesSituacao, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {

        AlbNecessidade dto = new AlbNecessidade();
        AlbNecessidadeDAO dao = new AlbNecessidadeDAO();
        List<AlbNecessidade> lista = new LinkedList<AlbNecessidade>();

        lista = dao.getNecessidades(numDocum, codItem, iesSituacao, codEmpresa);
         

        if (!(lista.isEmpty())) {
            JCheckBox[] rbtOrdens = new JCheckBox[lista.size()];

            for (int i = 0; i < lista.size(); i++) {
                dto = lista.get(i);

                String grade = dto.getCod_grade_1().toUpperCase().trim() + " " + dto.getCod_grade_2().toUpperCase().trim() + " "
                        + dto.getCod_grade_3().toUpperCase().trim() + " " + dto.getCod_grade_4().toUpperCase().trim() + " "
                        + dto.getCod_grade_5().toUpperCase().trim();

                String texto = " " + dto.getNum_docum().trim() + "   -   "
                        + dto.getCod_item_pai().toUpperCase() + "   -   "
                        + dto.getCod_item().toUpperCase() + "   -   "
                        + formata.format(dto.getDat_entrega()).toString() + "  -  "
                        + formataCampo(Double.toString(dto.getQtd_planej()), 7) + "  -  "
                        + formataCampo(grade, 13) + "  -  "
                        + dto.getIes_situa().toUpperCase();

                rbtOrdens[i] = new JCheckBox();
                rbtOrdens[i].setFont(new Font("Courier New", 0, 12));
                rbtOrdens[i].setBackground(Color.white);
                rbtOrdens[i].setForeground(new Color(43, 124, 251));
                rbtOrdens[i].setText(texto);
                rbtOrdens[i].setName(dto.getNum_docum());

                if ("A".equals(dto.getIes_situa().toString().toUpperCase())) {
                    rbtOrdens[i].setForeground(new Color(0, 153, 0));
                }

                if ("F".equals(dto.getIes_situa().toString().toUpperCase())) {
                    rbtOrdens[i].setForeground(new Color(247, 57, 73));
                }


                rbtOrdens[i].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                rbtOrdens[i].setMargin(new java.awt.Insets(0, 0, 0, 0));
                rbtOrdens[i].setMaximumSize(new java.awt.Dimension(1100, 20));
                rbtOrdens[i].setMinimumSize(new java.awt.Dimension(30, 20));
                rbtOrdens[i].setPreferredSize(new java.awt.Dimension(30, 20));

                pnlAlbNecessidade.add(rbtOrdens[i]);

            }

            updatePainel();

        } else {
            JOptionPane.showMessageDialog(null, "Não foi localizado nenhuma Ordem!");
        }

    }

    public void selecionarComponentePainel() {
        for (int i = 0; i < pnlAlbNecessidade.getComponentCount(); i++) {
            if (pnlAlbNecessidade.getComponent(i) instanceof JCheckBox) {
                ((JCheckBox) pnlAlbNecessidade.getComponent(i)).setSelected(true);
            }
        }
    }

    public void desselecionarComponentePainel() {
        for (int i = 0; i < pnlAlbNecessidade.getComponentCount(); i++) {
            if (pnlAlbNecessidade.getComponent(i) instanceof JCheckBox) {
                ((JCheckBox) pnlAlbNecessidade.getComponent(i)).setSelected(false);
            }
        }
    }

    public void desabilitaBotao() {
        btnDesselecionar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnSelecionar.setEnabled(false);
    }

    public void habilitaBotao() {
        btnDesselecionar.setEnabled(true);
        btnExcluir.setEnabled(true);      
        btnSelecionar.setEnabled(true);
    }

    public void updatePainel() {
        pnlAlbNecessidade.repaint();
        pnlAlbNecessidade.updateUI();
        pnlAlbNecessidade.revalidate();
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlPrincipal = new javax.swing.JPanel();
        pnlControle = new javax.swing.JPanel();
        btnConsultar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnDesselecionar = new javax.swing.JButton();
        btnSelecionar = new javax.swing.JButton();
        btnVoltar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlAlbNecessidade = new javax.swing.JPanel();
        pnlFiltro = new javax.swing.JPanel();
        txtPedido = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCodItem = new javax.swing.JTextField();
        txtSituacao = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.HIDE_ON_CLOSE);
        setTitle("SMAN028 - Manutenção nas Ordens de Produção");

        pnlPrincipal.setBackground(new java.awt.Color(255, 255, 255));
        pnlPrincipal.setLayout(null);

        pnlControle.setBackground(new java.awt.Color(208, 224, 246));
        pnlControle.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        pnlControle.setLayout(null);

        btnConsultar.setBackground(new java.awt.Color(255, 255, 255));
        btnConsultar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnConsultar.setContentAreaFilled(false);
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        pnlControle.add(btnConsultar);
        btnConsultar.setBounds(20, 20, 40, 45);

        btnExcluir.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir.setFont(new java.awt.Font("Verdana", 0, 10));
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExcluir.setContentAreaFilled(false);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        pnlControle.add(btnExcluir);
        btnExcluir.setBounds(200, 20, 40, 45);

        btnDesselecionar.setBackground(new java.awt.Color(255, 255, 255));
        btnDesselecionar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnDesselecionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/desmarcar.gif"))); // NOI18N
        btnDesselecionar.setContentAreaFilled(false);
        btnDesselecionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDesselecionarActionPerformed(evt);
            }
        });
        pnlControle.add(btnDesselecionar);
        btnDesselecionar.setBounds(140, 20, 40, 45);

        btnSelecionar.setBackground(new java.awt.Color(255, 255, 255));
        btnSelecionar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnSelecionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/marcar.gif"))); // NOI18N
        btnSelecionar.setContentAreaFilled(false);
        btnSelecionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSelecionarActionPerformed(evt);
            }
        });
        pnlControle.add(btnSelecionar);
        btnSelecionar.setBounds(80, 20, 40, 45);

        btnVoltar.setBackground(new java.awt.Color(255, 255, 255));
        btnVoltar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/773_32x32.png"))); // NOI18N
        btnVoltar.setContentAreaFilled(false);
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });
        pnlControle.add(btnVoltar);
        btnVoltar.setBounds(260, 20, 40, 45);

        pnlPrincipal.add(pnlControle);
        pnlControle.setBounds(500, 10, 320, 90);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setBorder(javax.swing.BorderFactory.createTitledBorder("      Num. Pedido                  Cód. Item Pai                              Cód. Item                       Dat_ Entrega         Qtd_Planej                Grades                   Situação "));

        pnlAlbNecessidade.setBackground(new java.awt.Color(255, 255, 255));
        pnlAlbNecessidade.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 10))); // NOI18N
        pnlAlbNecessidade.setLayout(new javax.swing.BoxLayout(pnlAlbNecessidade, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane1.setViewportView(pnlAlbNecessidade);

        pnlPrincipal.add(jScrollPane1);
        jScrollPane1.setBounds(10, 120, 830, 300);

        pnlFiltro.setBackground(new java.awt.Color(208, 224, 246));
        pnlFiltro.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        txtPedido.setFont(new java.awt.Font("Verdana", 0, 10));
        txtPedido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPedidoKeyTyped(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel1.setText("Pedido:.");

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel2.setText("Cód. Item:.");

        txtCodItem.setFont(new java.awt.Font("Verdana", 0, 10));
        txtCodItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodItemKeyTyped(evt);
            }
        });

        txtSituacao.setFont(new java.awt.Font("Verdana", 0, 10));
        txtSituacao.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSituacaoKeyTyped(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel3.setText("Situação:.");

        javax.swing.GroupLayout pnlFiltroLayout = new javax.swing.GroupLayout(pnlFiltro);
        pnlFiltro.setLayout(pnlFiltroLayout);
        pnlFiltroLayout.setHorizontalGroup(
            pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFiltroLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                .addGroup(pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCodItem, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSituacao, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19))
        );
        pnlFiltroLayout.setVerticalGroup(
            pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFiltroLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlFiltroLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(6, 6, 6)
                        .addComponent(txtSituacao, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(pnlFiltroLayout.createSequentialGroup()
                            .addComponent(jLabel2)
                            .addGap(6, 6, 6)
                            .addComponent(txtCodItem, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(pnlFiltroLayout.createSequentialGroup()
                            .addComponent(jLabel1)
                            .addGap(6, 6, 6)
                            .addComponent(txtPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        pnlPrincipal.add(pnlFiltro);
        pnlFiltro.setBounds(10, 10, 470, 90);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 840, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 441, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        try {
            SMAN022scrOrdemProdutos scrOrdemProdutos = new SMAN022scrOrdemProdutos();
            scrOrdemProdutos.setVisible(true);
            getParent().add(scrOrdemProdutos);
            scrOrdemProdutos.toFront();
            dispose();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SMAN028scrManutencaoOrdemProducao.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SMAN028scrManutencaoOrdemProducao.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnVoltarActionPerformed

    private void txtPedidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPedidoKeyTyped
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
            txtPedido.setDocument(new LimitaJTextField(6));
        }
    }//GEN-LAST:event_txtPedidoKeyTyped

    private void txtCodItemKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodItemKeyTyped
        txtCodItem.setText(txtCodItem.getText().toUpperCase());
    }//GEN-LAST:event_txtCodItemKeyTyped

    private void txtSituacaoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSituacaoKeyTyped
        txtSituacao.setText(txtSituacao.getText().toUpperCase());
        txtSituacao.setDocument(new LimitaJTextField(1));
    }//GEN-LAST:event_txtSituacaoKeyTyped

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        try {
            pnlAlbNecessidade.removeAll();
            updatePainel();

            if ("".equals(txtPedido.getText()) &&
                "".equals(txtCodItem.getText()) &&
                "".equals(txtSituacao.getText())) {
                JOptionPane.showMessageDialog(null, "Por favor informar algum campo!");
            } else {
                    preencheTela(txtPedido.getText(),
                            txtCodItem.getText(),
                            txtSituacao.getText(),
                            codEmpresa);
            }
            
            habilitaBotao();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SMAN028scrManutencaoOrdemProducao.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SMAN028scrManutencaoOrdemProducao.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(SMAN028scrManutencaoOrdemProducao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnSelecionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelecionarActionPerformed
        selecionarComponentePainel();
    }//GEN-LAST:event_btnSelecionarActionPerformed

    private void btnDesselecionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDesselecionarActionPerformed
        desselecionarComponentePainel();
    }//GEN-LAST:event_btnDesselecionarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        try {
            AlbNecessidade dto = new AlbNecessidade();
            AlbNecessidadeDAO dao = new AlbNecessidadeDAO();
            boolean ok = false;

            for (int i = 0; i < pnlAlbNecessidade.getComponentCount(); i++) {
                if (pnlAlbNecessidade.getComponent(i) instanceof JCheckBox) {
                    if (((JCheckBox) pnlAlbNecessidade.getComponent(i)).isSelected()) {
                        num_pedido = (new Integer(((JCheckBox) pnlAlbNecessidade.getComponent(i)).getName().trim()));
                        ok = true;
                    }
                }
            }
            if (ok) {
                selecionarComponentePainel();
                String[] botoes = {"Sim", "Não"};
                resposta = JOptionPane.showOptionDialog(null,
                        " Tem certeza que deseja excluir? ",
                        " Manutenção das Ordens",
                        JOptionPane.NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        botoes,
                        botoes[0]);


                if (resposta == 0) {
                    if (dao.removeAlbNecessidade(Integer.toString(num_pedido), codEmpresa)) {
                        JOptionPane.showMessageDialog(null, "A ordem foi excluida con sucesso!");
                        pnlAlbNecessidade.removeAll();
                        txtCodItem.setText("");
                        txtPedido.setText("");
                        txtSituacao.setText("");
                        desabilitaBotao();
                    } else {
                        JOptionPane.showMessageDialog(null, "A ordem não pode ser excluida" + "\r\n"
                                + " pois a situção da ordem é 'F'.");
                        pnlAlbNecessidade.removeAll();
                        txtCodItem.setText("");
                        txtPedido.setText("");
                        txtSituacao.setText("");
                        desabilitaBotao();
                    }

                } else {
                    pnlAlbNecessidade.removeAll();
                    txtCodItem.setText("");
                    txtPedido.setText("");
                    txtSituacao.setText("");
                    desabilitaBotao();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Por favor selecionar todos os campos desejados!");
            }
            //pnlAlbNecessidade.removeAll();
            updatePainel();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SMAN028scrManutencaoOrdemProducao.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SMAN028scrManutencaoOrdemProducao.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(SMAN028scrManutencaoOrdemProducao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnDesselecionar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnSelecionar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlAlbNecessidade;
    private javax.swing.JPanel pnlControle;
    private javax.swing.JPanel pnlFiltro;
    private javax.swing.JPanel pnlPrincipal;
    private javax.swing.JTextField txtCodItem;
    private javax.swing.JTextField txtPedido;
    private javax.swing.JTextField txtSituacao;
    // End of variables declaration//GEN-END:variables
}
