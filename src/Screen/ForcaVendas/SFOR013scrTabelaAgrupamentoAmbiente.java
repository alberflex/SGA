package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dao.AlbTabelaAgrupAmbDAO;
import br.com.alberflex.model.dto.AlbCidades;
import br.com.alberflex.model.dto.AlbConsultaItemForcaVendaDTO;
import br.com.alberflex.model.dto.AlbRepFamiliaDTO;
import br.com.alberflex.model.dto.AlbTabelaAgrupAmbDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

public class SFOR013scrTabelaAgrupamentoAmbiente extends javax.swing.JInternalFrame {

    AlbTabelaAgrupAmbDAO dao = new AlbTabelaAgrupAmbDAO();

    public SFOR013scrTabelaAgrupamentoAmbiente() {
        initComponents();
        CorNaLinha();
    }

    public void CorNaLinha() {
        tbListaAmb.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                Object text1 = table.getValueAt(row, 3).toString().trim();
                Object text2 = table.getValueAt(row, 4).toString().trim();
//                if (text1.equals("Novo Item")) {
//                    c1 = new Color(255, 224, 224); //vermelho claro
//                    //c2 = new Color(0,110,0);
//                }
                if (!text1.equals(text2)) {
                    //c1 = new Color(255, 253, 224); //amarelo claro
                    c1 = new Color(255, 224, 224); //vermelho claro
                    //c2 = new Color(0,110,0);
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
        DefaultTableModel model = (DefaultTableModel) tbListaAmb.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        txCliente.setText("");
        if (txPedido.getText().equals("")) {
        } else {
            List<AlbTabelaAgrupAmbDTO> list = new LinkedList<AlbTabelaAgrupAmbDTO>();
            list = dao.BuscaPedidos("01", txPedido.getText());
            for (int i = 0; i < list.size(); i++) {
                model.addRow(new Object[]{
                    false,
                    list.get(i).getNum_pedido().trim(),
                    list.get(i).getSeq().trim(),
                    list.get(i).getCod_item_amb().trim(),
                    list.get(i).getCod_item().trim(),
                    list.get(i).getQtd_pecas_solic(),
                    list.get(i).getQtd_pecas_atend(),
                    list.get(i).getQtd_pecas_cancel(),
                    list.get(i).getAmbiente().trim(),
                    list.get(i).getAgrupamento().trim(),
                    list.get(i).getCod_grade_1().trim(),
                    list.get(i).getCod_grade_2().trim(),
                    list.get(i).getCod_grade_3().trim(),
                    list.get(i).getCod_grade_4().trim(),
                    list.get(i).getCod_grade_5().trim(),
                    dao.BuscaTextoPedidos(list.get(i).getNum_pedido().trim(),list.get(i).getSeq().trim())
                });
            }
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
        jScrollPane2 = new javax.swing.JScrollPane();
        tbListaAmb = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        cadastrar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txAmbiente = new javax.swing.JTextField();
        txPedido = new javax.swing.JTextField();
        consulta = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        cadastrar1 = new javax.swing.JButton();
        txAgrupamento = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cadastrar2 = new javax.swing.JButton();
        txTexto = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        cadastrar3 = new javax.swing.JButton();
        txCliente = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("Tabela de Ambiente e Agrupamentos");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbListaAmb.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbListaAmb.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Pedido", "Seq", "Item Orç.", "Item Ped.", "Qtd Solic.", "Qtd Atend.", "Qtd Canc.", "Ambiente", "Agrupamento", "Grade 1 Ped.", "Grade 2 Ped.", "Grade 3 Ped.", "Grade 4 Ped.", "Grade 5 Ped.", "Texto"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbListaAmb.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbListaAmb.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tbListaAmb);
        if (tbListaAmb.getColumnModel().getColumnCount() > 0) {
            tbListaAmb.getColumnModel().getColumn(0).setMinWidth(30);
            tbListaAmb.getColumnModel().getColumn(0).setMaxWidth(30);
            tbListaAmb.getColumnModel().getColumn(1).setMinWidth(80);
            tbListaAmb.getColumnModel().getColumn(1).setMaxWidth(80);
            tbListaAmb.getColumnModel().getColumn(2).setMinWidth(40);
            tbListaAmb.getColumnModel().getColumn(2).setMaxWidth(40);
            tbListaAmb.getColumnModel().getColumn(3).setMinWidth(150);
            tbListaAmb.getColumnModel().getColumn(3).setMaxWidth(150);
            tbListaAmb.getColumnModel().getColumn(4).setMinWidth(150);
            tbListaAmb.getColumnModel().getColumn(4).setMaxWidth(150);
            tbListaAmb.getColumnModel().getColumn(5).setMinWidth(80);
            tbListaAmb.getColumnModel().getColumn(5).setMaxWidth(80);
            tbListaAmb.getColumnModel().getColumn(6).setMinWidth(80);
            tbListaAmb.getColumnModel().getColumn(6).setMaxWidth(80);
            tbListaAmb.getColumnModel().getColumn(7).setMinWidth(80);
            tbListaAmb.getColumnModel().getColumn(7).setMaxWidth(80);
            tbListaAmb.getColumnModel().getColumn(8).setMinWidth(140);
            tbListaAmb.getColumnModel().getColumn(8).setMaxWidth(140);
            tbListaAmb.getColumnModel().getColumn(9).setMinWidth(140);
            tbListaAmb.getColumnModel().getColumn(9).setMaxWidth(140);
            tbListaAmb.getColumnModel().getColumn(10).setMinWidth(60);
            tbListaAmb.getColumnModel().getColumn(10).setMaxWidth(60);
            tbListaAmb.getColumnModel().getColumn(11).setMinWidth(60);
            tbListaAmb.getColumnModel().getColumn(11).setMaxWidth(60);
            tbListaAmb.getColumnModel().getColumn(12).setMinWidth(60);
            tbListaAmb.getColumnModel().getColumn(12).setMaxWidth(60);
            tbListaAmb.getColumnModel().getColumn(13).setMinWidth(60);
            tbListaAmb.getColumnModel().getColumn(13).setMaxWidth(60);
            tbListaAmb.getColumnModel().getColumn(14).setMinWidth(60);
            tbListaAmb.getColumnModel().getColumn(14).setMaxWidth(60);
            tbListaAmb.getColumnModel().getColumn(15).setMinWidth(200);
            tbListaAmb.getColumnModel().getColumn(15).setMaxWidth(200);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 1000, 410);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 70, 1020, 430);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        cadastrar.setBackground(new java.awt.Color(255, 255, 255));
        cadastrar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cadastrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        cadastrar.setToolTipText("");
        cadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrarActionPerformed(evt);
            }
        });
        jPanel3.add(cadastrar);
        cadastrar.setBounds(420, 20, 40, 40);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Pedido");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(20, 10, 70, 20);

        txAmbiente.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txAmbiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txAmbienteActionPerformed(evt);
            }
        });
        txAmbiente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txAmbienteKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txAmbienteKeyTyped(evt);
            }
        });
        jPanel3.add(txAmbiente);
        txAmbiente.setBounds(220, 30, 200, 30);

        txPedido.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txPedido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txPedidoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txPedidoKeyTyped(evt);
            }
        });
        jPanel3.add(txPedido);
        txPedido.setBounds(10, 30, 120, 30);

        consulta.setBackground(new java.awt.Color(255, 255, 255));
        consulta.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        consulta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        consulta.setToolTipText("");
        consulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                consultaActionPerformed(evt);
            }
        });
        jPanel3.add(consulta);
        consulta.setBounds(140, 20, 40, 40);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Atualizar Ambiente");
        jPanel3.add(jLabel8);
        jLabel8.setBounds(230, 10, 170, 17);

        cadastrar1.setBackground(new java.awt.Color(255, 255, 255));
        cadastrar1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cadastrar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        cadastrar1.setToolTipText("");
        cadastrar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrar1ActionPerformed(evt);
            }
        });
        jPanel3.add(cadastrar1);
        cadastrar1.setBounds(670, 20, 40, 40);

        txAgrupamento.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txAgrupamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txAgrupamentoActionPerformed(evt);
            }
        });
        txAgrupamento.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txAgrupamentoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txAgrupamentoKeyTyped(evt);
            }
        });
        jPanel3.add(txAgrupamento);
        txAgrupamento.setBounds(470, 30, 200, 30);

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Atualizar Agrupamento");
        jPanel3.add(jLabel9);
        jLabel9.setBounds(480, 10, 180, 17);

        cadastrar2.setBackground(new java.awt.Color(255, 255, 255));
        cadastrar2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cadastrar2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/estrutura32x32.png"))); // NOI18N
        cadastrar2.setToolTipText("");
        cadastrar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrar2ActionPerformed(evt);
            }
        });
        jPanel3.add(cadastrar2);
        cadastrar2.setBounds(720, 20, 40, 40);

        txTexto.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txTexto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txTextoActionPerformed(evt);
            }
        });
        txTexto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txTextoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txTextoKeyTyped(evt);
            }
        });
        jPanel3.add(txTexto);
        txTexto.setBounds(770, 30, 200, 30);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Atualizar Texto");
        jPanel3.add(jLabel10);
        jLabel10.setBounds(780, 10, 170, 17);

        cadastrar3.setBackground(new java.awt.Color(255, 255, 255));
        cadastrar3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cadastrar3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        cadastrar3.setToolTipText("");
        cadastrar3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrar3ActionPerformed(evt);
            }
        });
        jPanel3.add(cadastrar3);
        cadastrar3.setBounds(970, 20, 40, 40);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 1020, 70);

        txCliente.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txCliente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txClienteKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txClienteKeyTyped(evt);
            }
        });
        getContentPane().add(txCliente);
        txCliente.setBounds(880, 160, 170, 30);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Nome Cliente");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(880, 140, 160, 17);

        setBounds(0, 0, 1036, 530);
    }// </editor-fold>//GEN-END:initComponents

    private void cadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarActionPerformed
        boolean item = false;
        for (int i = 0; i < tbListaAmb.getRowCount(); i++) {
            if (tbListaAmb.getValueAt(i, 0) == null || tbListaAmb.getValueAt(i, 0).equals(false)) {
            } else {
                item = true;
            }
        }
        if (item) {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Alterar esse ambiente?");
            if (input == 0) {// 0=yes, 1=no, 2=cancel
                try {
                    for (int i = 0; i < tbListaAmb.getRowCount(); i++) {
                        if (tbListaAmb.getValueAt(i, 0) == null || tbListaAmb.getValueAt(i, 0).equals(false)) {
                        } else {
                            if (tbListaAmb.getValueAt(i, 3).toString().trim().equals("Novo Item")) {
                                if (dao.GravarNovoItem("01", tbListaAmb.getValueAt(i, 1).toString(), tbListaAmb.getValueAt(i, 4).toString(), tbListaAmb.getValueAt(i, 2).toString(), txAgrupamento.getText(), txAmbiente.getText())) {
                                }
                            } else {
                                if (dao.AlterarAmbiente("01", tbListaAmb.getValueAt(i, 1).toString(), tbListaAmb.getValueAt(i, 4).toString(), tbListaAmb.getValueAt(i, 2).toString(), txAmbiente.getText())) {
                                }
                            }
                        }
                    }
                    txAmbiente.setText("");
                    atulizarTabela();
                } catch (Exception ex) {
                    System.out.println("ERRO excluir " + ex);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Nao existe item selecionado, por favor selecione um item.");
        }
    }//GEN-LAST:event_cadastrarActionPerformed

    private void consultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consultaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_consultaActionPerformed

    private void txAmbienteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txAmbienteKeyPressed

    }//GEN-LAST:event_txAmbienteKeyPressed

    private void txAmbienteKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txAmbienteKeyTyped

    }//GEN-LAST:event_txAmbienteKeyTyped

    private void txPedidoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txPedidoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txPedidoKeyPressed

    private void txPedidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txPedidoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txPedidoKeyTyped

    private void txClienteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txClienteKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txClienteKeyPressed

    private void txClienteKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txClienteKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txClienteKeyTyped

    private void txAmbienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txAmbienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txAmbienteActionPerformed

    private void cadastrar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrar1ActionPerformed
        boolean item = false;
        for (int i = 0; i < tbListaAmb.getRowCount(); i++) {
            if (tbListaAmb.getValueAt(i, 0) == null || tbListaAmb.getValueAt(i, 0).equals(false)) {
            } else {
                item = true;
            }
        }
        if (item) {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Alterar esse agrupamento?");
            if (input == 0) {// 0=yes, 1=no, 2=cancel
                try {
                    for (int i = 0; i < tbListaAmb.getRowCount(); i++) {
                        if (tbListaAmb.getValueAt(i, 0) == null || tbListaAmb.getValueAt(i, 0).equals(false)) {
                        } else {
                            if (tbListaAmb.getValueAt(i, 3).toString().trim().equals("Novo Item")) {
                                if (dao.GravarNovoItem("01", tbListaAmb.getValueAt(i, 1).toString(), tbListaAmb.getValueAt(i, 4).toString(), tbListaAmb.getValueAt(i, 2).toString(), txAgrupamento.getText(), txAmbiente.getText())) {
                                }
                            } else {
                                if (dao.AlterarAgrupamento("01", tbListaAmb.getValueAt(i, 1).toString(), tbListaAmb.getValueAt(i, 4).toString(), tbListaAmb.getValueAt(i, 2).toString(), txAgrupamento.getText())) {
                                }
                            }

                        }
                    }
                    txAgrupamento.setText("");
                    atulizarTabela();
                } catch (Exception ex) {
                    System.out.println("ERRO excluir " + ex);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Nao existe item selecionado, por favor selecione um item.");
        }
    }//GEN-LAST:event_cadastrar1ActionPerformed

    private void txAgrupamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txAgrupamentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txAgrupamentoActionPerformed

    private void txAgrupamentoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txAgrupamentoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txAgrupamentoKeyPressed

    private void txAgrupamentoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txAgrupamentoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txAgrupamentoKeyTyped

    private void cadastrar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrar2ActionPerformed
        if (txPedido.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Informe um pedido.");
        } else {
            if (dao.PedidoJaFoiProcessado("01", txPedido.getText())) {
                JOptionPane.showMessageDialog(null, "Pedido ja foi processado 1 vez.");
            } else {
                int input = JOptionPane.showConfirmDialog(null, "Deseja renomear todo os agrupamento em ordem sequencial? esse processo ira apagar todos os nomes atuais dos agrupamento e substituir por uma ordem sequencial.");
                if (input == 0) {// 0=yes, 1=no, 2=cancel
                    int Sequencia = 0;
                    String ultimoTexto = "";
                    String atualTexto = "";
                    for (int i = 0; i < tbListaAmb.getRowCount(); i++) {
                        atualTexto = tbListaAmb.getValueAt(i, 6).toString();
                        if (tbListaAmb.getRowCount() == 0) {
                            ultimoTexto = tbListaAmb.getValueAt(i, 6).toString();
                        }
                        if (ultimoTexto.equals(atualTexto)) {
                        } else {
                            Sequencia = Sequencia + 1;
                        }
                        if (tbListaAmb.getValueAt(i, 3).toString().trim().equals("Novo Item")) {
                            if (dao.GravarNovoItem("01", tbListaAmb.getValueAt(i, 1).toString(), tbListaAmb.getValueAt(i, 4).toString(), tbListaAmb.getValueAt(i, 2).toString(),Integer.toString(Sequencia), "")) {
                            }
                        } else {
                            // if (dao.AlterarAgrupamento("01", tbListaAmb.getValueAt(i, 1).toString(), tbListaAmb.getValueAt(i, 3).toString(), tbListaAmb.getValueAt(i, 2).toString(), txAgrupamento.getText())) {
                                dao.AlterarAgrupamento("01", tbListaAmb.getValueAt(i, 1).toString(), tbListaAmb.getValueAt(i, 4).toString(), tbListaAmb.getValueAt(i, 2).toString(), Integer.toString(Sequencia));
                            //}
                        }
                        ultimoTexto = tbListaAmb.getValueAt(i, 6).toString();
                    }
                    dao.PedidoProcessado("01", txPedido.getText());
                    atulizarTabela();
                }
            }
        }
    }//GEN-LAST:event_cadastrar2ActionPerformed

    private void txTextoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txTextoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTextoActionPerformed

    private void txTextoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTextoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTextoKeyPressed

    private void txTextoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTextoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txTextoKeyTyped

    private void cadastrar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrar3ActionPerformed
      boolean item = false;
        for (int i = 0; i < tbListaAmb.getRowCount(); i++) {
            if (tbListaAmb.getValueAt(i, 0) == null || tbListaAmb.getValueAt(i, 0).equals(false)) {
            } else {
                item = true;
            }
        }
        if (item) {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Alterar esse Texto?");
            if (input == 0) {// 0=yes, 1=no, 2=cancel
                try {
                    for (int i = 0; i < tbListaAmb.getRowCount(); i++) {
                        if (tbListaAmb.getValueAt(i, 0) == null || tbListaAmb.getValueAt(i, 0).equals(false)) {
                        } else {
                        if (dao.AlterarTexto(tbListaAmb.getValueAt(i, 1).toString(), tbListaAmb.getValueAt(i, 2).toString(), txTexto.getText())) {
                        }
                        }
                    }
                    txTexto.setText("");
                    atulizarTabela();
                } catch (Exception ex) {
                    System.out.println("ERRO excluir " + ex);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Nao existe item selecionado, por favor selecione um item.");
        }
    }//GEN-LAST:event_cadastrar3ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cadastrar;
    private javax.swing.JButton cadastrar1;
    private javax.swing.JButton cadastrar2;
    private javax.swing.JButton cadastrar3;
    private javax.swing.JButton consulta;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbListaAmb;
    private javax.swing.JTextField txAgrupamento;
    private javax.swing.JTextField txAmbiente;
    private javax.swing.JTextField txCliente;
    private javax.swing.JTextField txPedido;
    private javax.swing.JTextField txTexto;
    // End of variables declaration//GEN-END:variables
}
