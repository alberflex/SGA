package Screen.Vendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dao.AlbRelacaoPedidosFaturamentoProcucaoDAO;
import br.com.alberflex.model.dto.AlbRelacaoPedidosFaturamentoProducaoDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.KeyEvent;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class SVEN036scrRelacaoComPedidoFaturamentoPoducao extends javax.swing.JInternalFrame {

    AlbRelacaoPedidosFaturamentoProcucaoDAO dao = new AlbRelacaoPedidosFaturamentoProcucaoDAO();

    public SVEN036scrRelacaoComPedidoFaturamentoPoducao() {
        initComponents();
        atulizarTabela();
        CorNaLinha();
        CorNaLinha1();
        CorNaLinha2();

    }

    public void CorNaLinha() {
        tbVinculos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                Object ck = table.getValueAt(row, 3).toString().trim();
                if (ck.equals("S")) {
                    c1 = new Color(154, 255, 154); //verde claro
                    //c2 = new Color(154, 255, 154);
                }
                if (isSelected) {
                    c1 = new Color(72, 118, 255);
                    c2 = Color.WHITE;
                }
                label.setForeground(c2); //COR DA FONTE
                label.setBackground(c1); //COR ATRAZ DA FONTE
                return label;
            }
        });
    }

    public void CorNaLinha1() {
        tbFat.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                Object ck4 = table.getValueAt(row, 4).toString().trim();
                Object ck5 = table.getValueAt(row, 5).toString().trim();
                if (ck4.equals(ck5)) {
                    c1 = new Color(154, 255, 154); //verde claro
                    //c2 = new Color(154, 255, 154);
                }
                if (isSelected) {
                    c1 = new Color(72, 118, 255);
                    c2 = Color.WHITE;
                }
                label.setForeground(c2); //COR DA FONTE
                label.setBackground(c1); //COR ATRAZ DA FONTE
                return label;
            }
        });
    }

    public void CorNaLinha2() {
        tbPro.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                Object ck4 = table.getValueAt(row, 4).toString().trim();
                Object ck5 = table.getValueAt(row, 5).toString().trim();
                if (ck4.equals(ck5)) {
                    c1 = new Color(154, 255, 154); //verde claro
                    //c2 = new Color(154, 255, 154);
                }
                if (isSelected) {
                    c1 = new Color(72, 118, 255);
                    c2 = Color.WHITE;
                }
                label.setForeground(c2); //COR DA FONTE
                label.setBackground(c1); //COR ATRAZ DA FONTE
                return label;
            }
        });
    }

    public void atulizarTabela() {
        DefaultTableModel model = (DefaultTableModel) tbVinculos.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        DefaultTableModel modelFat = (DefaultTableModel) tbFat.getModel();
        while (modelFat.getRowCount() > 0) {
            modelFat.removeRow(0);
        }
        DefaultTableModel modelPro = (DefaultTableModel) tbPro.getModel();
        while (modelPro.getRowCount() > 0) {
            modelPro.removeRow(0);
        }
        List<AlbRelacaoPedidosFaturamentoProducaoDTO> list = new LinkedList<AlbRelacaoPedidosFaturamentoProducaoDTO>();
        list = dao.BuscaVinculo(ckMostrarPedidosJaFinalizados.isSelected());
        for (int i = 0; i < list.size(); i++) {
            if (ckMostrarPedidosJaFinalizados.isSelected()) {
                int fat = dao.ConsultaPedFaturamento(list.get(i).getPedido_fat());
                int pro = dao.ConsultaPedProducao(list.get(i).getPedido_pro());
                String cor = "N";
                if (fat == 0 && pro == 0) {
                    cor = "S";
                }

                model.addRow(new Object[]{
                    list.get(i).getPedido_fat(),
                    list.get(i).getPedido_pro(),
                    list.get(i).getCliente(),
                    cor
                });
            } else {
                int fat = dao.ConsultaPedFaturamento(list.get(i).getPedido_fat());
                int pro = dao.ConsultaPedProducao(list.get(i).getPedido_pro());
                String cor = "N";
                if (fat == 0 && pro == 0) {
                    cor = "S";
                }
                if (fat == 0 && pro == 0) {
                } else {
                    model.addRow(new Object[]{
                        list.get(i).getPedido_fat(),
                        list.get(i).getPedido_pro(),
                        list.get(i).getCliente(),
                        cor
                    });
                }
            }
        }
    }

    public void atulizarTabelaPedidos() {
        DefaultTableModel modelFat = (DefaultTableModel) tbFat.getModel();
        while (modelFat.getRowCount() > 0) {
            modelFat.removeRow(0);
        }
        DefaultTableModel modelPro = (DefaultTableModel) tbPro.getModel();
        while (modelPro.getRowCount() > 0) {
            modelPro.removeRow(0);
        }

        List<AlbRelacaoPedidosFaturamentoProducaoDTO> list1 = new LinkedList<AlbRelacaoPedidosFaturamentoProducaoDTO>();
        list1 = dao.BuscaItemPedidoVinculo(tbVinculos.getValueAt(tbVinculos.getSelectedRow(), 0).toString());
        for (int i = 0; i < list1.size(); i++) {
            modelFat.addRow(new Object[]{
                list1.get(i).getPedido(),
                list1.get(i).getSeq(),
                list1.get(i).getCod_item(),
                list1.get(i).getPre_unit(),
                list1.get(i).getQtd_solic(),
                list1.get(i).getQtd_atend()
            });
        }
        List<AlbRelacaoPedidosFaturamentoProducaoDTO> list2 = new LinkedList<AlbRelacaoPedidosFaturamentoProducaoDTO>();
        list2 = dao.BuscaItemPedidoVinculo(tbVinculos.getValueAt(tbVinculos.getSelectedRow(), 1).toString());
        for (int i = 0; i < list2.size(); i++) {
            modelPro.addRow(new Object[]{
                list2.get(i).getPedido(),
                list2.get(i).getSeq(),
                list2.get(i).getCod_item(),
                list2.get(i).getPre_unit(),
                list2.get(i).getQtd_solic(),
                list2.get(i).getQtd_cancel()
            });
        }
    }

    //Altera o curso do mouse para Ampuleta
    public void cursorProcessando() {
        Cursor cursor = new Cursor(Cursor.WAIT_CURSOR);
        setCursor(cursor);
    }

    //Altera o curso do mouse para Seta
    public void cursorNormal() {
        Cursor cursor = new Cursor(Cursor.DEFAULT_CURSOR);
        setCursor(cursor);
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        btnExcluir = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        txFat = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txPro = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbPro = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        ckMostrarPedidosJaFinalizados = new javax.swing.JCheckBox();
        btnCadastrar = new javax.swing.JButton();
        btnRemoverLinha1 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tbVinculos = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbFat = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SVEN036 - RelacaoComPedidoFaturamentoPoducao");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        btnExcluir.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnExcluir.setToolTipText("Consultar Datas Solicitadas");
        btnExcluir.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        jPanel2.add(btnExcluir);
        btnExcluir.setBounds(10, 30, 60, 40);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(1090, 10, 80, 90);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        txFat.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txFat.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txFatCaretUpdate(evt);
            }
        });
        txFat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txFatActionPerformed(evt);
            }
        });
        txFat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txFatKeyPressed(evt);
            }
        });
        jPanel3.add(txFat);
        txFat.setBounds(10, 30, 100, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Itens Producao:");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(490, 290, 210, 17);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Pedido Prod:");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(120, 10, 90, 17);

        txPro.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txPro.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txProCaretUpdate(evt);
            }
        });
        txPro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txProActionPerformed(evt);
            }
        });
        txPro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txProKeyPressed(evt);
            }
        });
        jPanel3.add(txPro);
        txPro.setBounds(120, 30, 100, 30);

        tbPro.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pedido", "Seq", "Cod Item", "Pre Unit", "Qtd solic.", "Qtd Canc."
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbPro.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tbPro);
        if (tbPro.getColumnModel().getColumnCount() > 0) {
            tbPro.getColumnModel().getColumn(0).setPreferredWidth(80);
            tbPro.getColumnModel().getColumn(1).setPreferredWidth(50);
            tbPro.getColumnModel().getColumn(2).setPreferredWidth(150);
            tbPro.getColumnModel().getColumn(3).setPreferredWidth(100);
            tbPro.getColumnModel().getColumn(4).setPreferredWidth(100);
            tbPro.getColumnModel().getColumn(5).setPreferredWidth(100);
        }

        jPanel3.add(jScrollPane1);
        jScrollPane1.setBounds(490, 310, 590, 210);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Pedido Fat:");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(10, 10, 90, 17);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Itens Faturamento:");
        jPanel3.add(jLabel8);
        jLabel8.setBounds(490, 50, 210, 17);

        ckMostrarPedidosJaFinalizados.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        ckMostrarPedidosJaFinalizados.setText("Mostar Vinculos Ja Finalizados");
        ckMostrarPedidosJaFinalizados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ckMostrarPedidosJaFinalizadosActionPerformed(evt);
            }
        });
        jPanel3.add(ckMostrarPedidosJaFinalizados);
        ckMostrarPedidosJaFinalizados.setBounds(280, 10, 200, 23);

        btnCadastrar.setBackground(new java.awt.Color(255, 255, 255));
        btnCadastrar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnCadastrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnCadastrar.setToolTipText("Consultar Datas Solicitadas");
        btnCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCadastrarActionPerformed(evt);
            }
        });
        jPanel3.add(btnCadastrar);
        btnCadastrar.setBounds(230, 20, 40, 40);

        btnRemoverLinha1.setBackground(new java.awt.Color(255, 255, 255));
        btnRemoverLinha1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        btnRemoverLinha1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/table_delete.gif"))); // NOI18N
        btnRemoverLinha1.setText("Excluir Vinculo Selecionado");
        btnRemoverLinha1.setToolTipText("Consultar Datas Solicitadas");
        btnRemoverLinha1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverLinha1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnRemoverLinha1);
        btnRemoverLinha1.setBounds(270, 500, 210, 20);

        tbVinculos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Ped Fat.", "Ped. Prod.", "Cliente", "cor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbVinculos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tbVinculos.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                tbVinculosMouseDragged(evt);
            }
        });
        tbVinculos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbVinculosMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tbVinculos);
        if (tbVinculos.getColumnModel().getColumnCount() > 0) {
            tbVinculos.getColumnModel().getColumn(0).setPreferredWidth(60);
            tbVinculos.getColumnModel().getColumn(1).setPreferredWidth(60);
            tbVinculos.getColumnModel().getColumn(2).setPreferredWidth(280);
            tbVinculos.getColumnModel().getColumn(3).setMinWidth(0);
            tbVinculos.getColumnModel().getColumn(3).setMaxWidth(0);
        }

        jPanel3.add(jScrollPane4);
        jScrollPane4.setBounds(10, 70, 470, 420);

        tbFat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pedido", "Seq", "Cod Item", "Pre unit", "Qtd Solic.", "Qtd Atend."
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbFat.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tbFat);
        if (tbFat.getColumnModel().getColumnCount() > 0) {
            tbFat.getColumnModel().getColumn(0).setPreferredWidth(80);
            tbFat.getColumnModel().getColumn(1).setPreferredWidth(50);
            tbFat.getColumnModel().getColumn(2).setPreferredWidth(150);
            tbFat.getColumnModel().getColumn(3).setPreferredWidth(100);
            tbFat.getColumnModel().getColumn(4).setPreferredWidth(100);
            tbFat.getColumnModel().getColumn(5).setPreferredWidth(100);
        }

        jPanel3.add(jScrollPane2);
        jScrollPane2.setBounds(490, 70, 590, 210);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 1090, 530);

        setBounds(0, 0, 1105, 559);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadastrarActionPerformed
        if (txFat.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Coloque um Pedido de Faturamento. ");
        } else {
            if (txPro.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Coloque um Pedido de Produção. ");
            } else {
                boolean ok = false;
                String msg = "";
                String fat[];
                String pro[];
                fat = txFat.getText().split(",");
                pro = txPro.getText().split(",");
                for (int i = 0; i < fat.length; i++) {
                    for (int y = 0; y < pro.length; y++) {
                        if (dao.isPedido(fat[i]) == 0) {
                            JOptionPane.showMessageDialog(null, "Pedido "+fat[i]+" não existe.");
                        } else {
                            if (dao.isPedido(pro[y]) == 0) {
                                JOptionPane.showMessageDialog(null, "Pedido "+pro[y]+" não existe.");
                            } else {
                                if (dao.GravarCombincao(fat[i], pro[y]).equals("OK")) {
                                    ok = true;
                                    msg = msg + "Pedido de Faturamento "+fat[i]+" e Pedido Producao "+pro[y]+" Gravado! \n";
                                }
                            }
                        }
                    }
                }
                JOptionPane.showMessageDialog(null, msg);
                atulizarTabela();
                txFat.setText("");
                txPro.setText("");

            }

        }
    }//GEN-LAST:event_btnCadastrarActionPerformed

    private void txFatCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txFatCaretUpdate
//        atulizarTabela();
    }//GEN-LAST:event_txFatCaretUpdate

    private void txFatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txFatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txFatActionPerformed

    private void txFatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txFatKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txFatKeyPressed

    private void txProCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txProCaretUpdate
        // TODO add your handling code here:
    }//GEN-LAST:event_txProCaretUpdate

    private void txProActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txProActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txProActionPerformed

    private void txProKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txProKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txProKeyPressed

    private void btnRemoverLinha1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverLinha1ActionPerformed
        DefaultTableModel model = (DefaultTableModel) tbVinculos.getModel();
        if (tbVinculos.getSelectedRow() == -1) {
        } else {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Deletar esta linha?");
            if (input == 0) { // 0=yes, 1=no, 2=cancel
                if (dao.DeletarCombinacao(tbVinculos.getValueAt(tbVinculos.getSelectedRow(), 0).toString(), tbVinculos.getValueAt(tbVinculos.getSelectedRow(), 1).toString(), tbVinculos.getValueAt(tbVinculos.getSelectedRow(), 2).toString()).equals("OK")) {
                    JOptionPane.showMessageDialog(null, "Vincula deletado com sucesso.");
                    atulizarTabela();
                }
            }
        }
    }//GEN-LAST:event_btnRemoverLinha1ActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed

        //        for (int i = 0; i < jTable2.getRowCount(); i++) {
    }//GEN-LAST:event_btnExcluirActionPerformed


    private void ckMostrarPedidosJaFinalizadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ckMostrarPedidosJaFinalizadosActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_ckMostrarPedidosJaFinalizadosActionPerformed

    private void tbVinculosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbVinculosMouseClicked
        if (tbVinculos.getSelectedRow() == -1) {
        } else {
            atulizarTabelaPedidos();
        }
    }//GEN-LAST:event_tbVinculosMouseClicked

    private void tbVinculosMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbVinculosMouseDragged
        if (tbVinculos.getSelectedRow() == -1) {
        } else {
            atulizarTabelaPedidos();
        }
    }//GEN-LAST:event_tbVinculosMouseDragged

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadastrar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnRemoverLinha1;
    private javax.swing.JCheckBox ckMostrarPedidosJaFinalizados;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable tbFat;
    private javax.swing.JTable tbPro;
    private javax.swing.JTable tbVinculos;
    private javax.swing.JTextField txFat;
    private javax.swing.JTextField txPro;
    // End of variables declaration//GEN-END:variables
}
