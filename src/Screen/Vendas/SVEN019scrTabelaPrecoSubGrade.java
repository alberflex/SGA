/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Vendas;

import API.sysVariaveis;
import Screen.Vendas.Tables.TabelaPrecoModel;
import br.com.alberflex.model.dao.AlbTabelaGradeCompDAO;
import br.com.alberflex.model.dto.AlbTabelaGradeComp;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import util.FormatarNumero;

/**
 *
 * @author fveloso
 */
public class SVEN019scrTabelaPrecoSubGrade extends javax.swing.JInternalFrame {

    private String codItem;
    private AlbTabelaGradeCompDAO gradeDAO;
    private DefaultTableModel[] dtm;
    private FormatarNumero fmtNumero;
    private TabelaPrecoModel dtmTabela;

    public SVEN019scrTabelaPrecoSubGrade(String codItem, TabelaPrecoModel dtmTabela) {
        gradeDAO = new AlbTabelaGradeCompDAO();
        fmtNumero = new FormatarNumero();
        this.dtmTabela = dtmTabela;
        this.codItem = codItem;
        initComponents();
        dtm = new DefaultTableModel[5];
        dtm[0] = (DefaultTableModel) tblGrade1.getModel();
        dtm[1] = (DefaultTableModel) tblGrade2.getModel();
        dtm[2] = (DefaultTableModel) tblGrade3.getModel();
        dtm[3] = (DefaultTableModel) tblGrade4.getModel();
        dtm[4] = (DefaultTableModel) tblGrade5.getModel();

        DefaultTableCellRenderer alinhaDireita = new DefaultTableCellRenderer();
        alinhaDireita.setHorizontalAlignment(JLabel.RIGHT);

        tblGrade1.getColumnModel().getColumn(1).setCellRenderer(alinhaDireita);
        tblGrade2.getColumnModel().getColumn(1).setCellRenderer(alinhaDireita);
        tblGrade3.getColumnModel().getColumn(1).setCellRenderer(alinhaDireita);
        tblGrade4.getColumnModel().getColumn(1).setCellRenderer(alinhaDireita);
        tblGrade5.getColumnModel().getColumn(1).setCellRenderer(alinhaDireita);

        carregarConteudo();
    }

    private void carregarConteudo() {

        List<AlbTabelaGradeComp> contGrade = gradeDAO.getConteudoGrades(sysVariaveis.getCodEmpresa(), codItem);

        for (int i = 0; i < 5; i++) {
            dtm[i].setRowCount(0);
        }

        for (int i = 0; i < contGrade.size(); i++) {

            dtm[contGrade.get(i).getNumGrade() - 1].addRow(new Object[]{
                        contGrade.get(i).getConGrade().trim(),
                        contGrade.get(i).getValor(),
                        contGrade.get(i)
                    });
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnConfirmar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGrade1 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblGrade2 = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblGrade3 = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblGrade4 = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblGrade5 = new javax.swing.JTable();

        setTitle("Composição de Preço Por Grade");
        getContentPane().setLayout(null);

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnConfirmar.setMaximumSize(new java.awt.Dimension(50, 50));
        btnConfirmar.setMinimumSize(new java.awt.Dimension(50, 50));
        btnConfirmar.setPreferredSize(new java.awt.Dimension(50, 50));
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        jPanel1.add(btnConfirmar);
        btnConfirmar.setBounds(910, 10, 40, 40);

        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnCancelar.setMaximumSize(new java.awt.Dimension(50, 50));
        btnCancelar.setMinimumSize(new java.awt.Dimension(50, 50));
        btnCancelar.setPreferredSize(new java.awt.Dimension(50, 50));
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel1.add(btnCancelar);
        btnCancelar.setBounds(870, 10, 40, 40);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 960, 60);

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(new java.awt.BorderLayout());

        tblGrade1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblGrade1.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][]{},
            new String[]{
                "Código", "Valor", ""
            }) {
                Class[] types = new Class[]{
                    java.lang.String.class, java.lang.Object.class, java.lang.Object.class
                };
                boolean[] canEdit = new boolean[]{
                    false, true, false
                };

                public Class getColumnClass(int columnIndex) {
                    return types[columnIndex];
                }

                public boolean isCellEditable(int rowIndex, int columnIndex) {
                    return canEdit[columnIndex];
                }

                public void setValueAt(Object aValue, int row, int column) {
                    if (column == 1) {
                        super.setValueAt(new BigDecimal((String) aValue), row, column);
                        AlbTabelaGradeComp tabItem = new AlbTabelaGradeComp();
                        tabItem.setCodEmpresa(sysVariaveis.getCodEmpresa());
                        tabItem.setCodItem(codItem);
                        tabItem.setNumGrade(1);
                        tabItem.setConGrade((String)getValueAt(row,0));
                        tabItem.setValor(new BigDecimal((String) aValue));
                        gradeDAO.atualizarValor(tabItem);
                    } else {
                        super.setValueAt(aValue, row, column);
                    }
                }

                public Object getValueAt(int row, int column) {
                    if (column == 1) {
                        return fmtNumero.getValor((BigDecimal) super.getValueAt(row, column), "###,##0.00");
                    } else {
                        return super.getValueAt(row, column);
                    }
                }
            });
            tblGrade1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
            tblGrade1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
            tblGrade1.getTableHeader().setReorderingAllowed(false);
            jScrollPane1.setViewportView(tblGrade1);
            tblGrade1.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
            tblGrade1.getColumnModel().getColumn(0).setResizable(false);
            tblGrade1.getColumnModel().getColumn(0).setPreferredWidth(65);
            tblGrade1.getColumnModel().getColumn(1).setResizable(false);
            tblGrade1.getColumnModel().getColumn(1).setPreferredWidth(100);
            tblGrade1.getColumnModel().getColumn(2).setResizable(false);
            tblGrade1.getColumnModel().getColumn(2).setPreferredWidth(0);

            jPanel2.add(jScrollPane1, java.awt.BorderLayout.CENTER);

            getContentPane().add(jPanel2);
            jPanel2.setBounds(0, 60, 190, 270);

            jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
            jPanel3.setLayout(new java.awt.BorderLayout());

            tblGrade2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
            tblGrade2.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "Código", "Valor", ""
                }) {
                    Class[] types = new Class[]{
                        java.lang.String.class, java.lang.Object.class, java.lang.Object.class
                    };
                    boolean[] canEdit = new boolean[]{
                        false, true, false
                    };

                    public Class getColumnClass(int columnIndex) {
                        return types[columnIndex];
                    }

                    public boolean isCellEditable(int rowIndex, int columnIndex) {
                        return canEdit[columnIndex];
                    }

                    public void setValueAt(Object aValue, int row, int column) {
                        if (column == 1) {
                            super.setValueAt(new BigDecimal((String) aValue), row, column);
                            AlbTabelaGradeComp tabItem = new AlbTabelaGradeComp();
                            tabItem.setCodEmpresa(sysVariaveis.getCodEmpresa());
                            tabItem.setCodItem(codItem);
                            tabItem.setNumGrade(2);
                            tabItem.setConGrade((String) getValueAt(row, 0));
                            tabItem.setValor(new BigDecimal((String) aValue));
                            gradeDAO.atualizarValor(tabItem);
                        } else {
                            super.setValueAt(aValue, row, column);
                        }
                    }

                    public Object getValueAt(int row, int column) {
                        if (column == 1) {
                            return fmtNumero.getValor((BigDecimal) super.getValueAt(row, column), "###,##0.00");
                        } else {
                            return super.getValueAt(row, column);
                        }
                    }
                });
                tblGrade2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
                tblGrade2.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
                tblGrade2.getTableHeader().setReorderingAllowed(false);
                jScrollPane2.setViewportView(tblGrade2);
                tblGrade2.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
                tblGrade2.getColumnModel().getColumn(0).setResizable(false);
                tblGrade2.getColumnModel().getColumn(0).setPreferredWidth(65);
                tblGrade2.getColumnModel().getColumn(1).setResizable(false);
                tblGrade2.getColumnModel().getColumn(1).setPreferredWidth(100);
                tblGrade2.getColumnModel().getColumn(2).setResizable(false);
                tblGrade2.getColumnModel().getColumn(2).setPreferredWidth(0);

                jPanel3.add(jScrollPane2, java.awt.BorderLayout.CENTER);

                getContentPane().add(jPanel3);
                jPanel3.setBounds(191, 60, 190, 270);

                jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
                jPanel4.setLayout(new java.awt.BorderLayout());

                tblGrade3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                tblGrade3.setModel(new javax.swing.table.DefaultTableModel(
                    new Object[][]{},
                    new String[]{
                        "Código", "Valor", ""
                    }) {
                        Class[] types = new Class[]{
                            java.lang.String.class, java.lang.Object.class, java.lang.Object.class
                        };
                        boolean[] canEdit = new boolean[]{
                            false, true, false
                        };

                        public Class getColumnClass(int columnIndex) {
                            return types[columnIndex];
                        }

                        public boolean isCellEditable(int rowIndex, int columnIndex) {
                            return canEdit[columnIndex];
                        }

                        public void setValueAt(Object aValue, int row, int column) {
                            if (column == 1) {
                                super.setValueAt(new BigDecimal((String) aValue), row, column);
                                AlbTabelaGradeComp tabItem = new AlbTabelaGradeComp();
                                tabItem.setCodEmpresa(sysVariaveis.getCodEmpresa());
                                tabItem.setCodItem(codItem);
                                tabItem.setNumGrade(3);
                                tabItem.setConGrade((String) getValueAt(row, 0));
                                tabItem.setValor(new BigDecimal((String) aValue));
                                gradeDAO.atualizarValor(tabItem);
                            } else {
                                super.setValueAt(aValue, row, column);
                            }
                        }

                        public Object getValueAt(int row, int column) {
                            if (column == 1) {
                                return fmtNumero.getValor((BigDecimal) super.getValueAt(row, column), "###,##0.00");
                            } else {
                                return super.getValueAt(row, column);
                            }
                        }
                    });
                    tblGrade3.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
                    tblGrade3.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
                    tblGrade3.getTableHeader().setReorderingAllowed(false);
                    jScrollPane3.setViewportView(tblGrade3);
                    tblGrade3.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
                    tblGrade3.getColumnModel().getColumn(0).setResizable(false);
                    tblGrade3.getColumnModel().getColumn(0).setPreferredWidth(65);
                    tblGrade3.getColumnModel().getColumn(1).setResizable(false);
                    tblGrade3.getColumnModel().getColumn(1).setPreferredWidth(100);
                    tblGrade3.getColumnModel().getColumn(2).setResizable(false);
                    tblGrade3.getColumnModel().getColumn(2).setPreferredWidth(0);

                    jPanel4.add(jScrollPane3, java.awt.BorderLayout.CENTER);

                    getContentPane().add(jPanel4);
                    jPanel4.setBounds(382, 60, 190, 270);

                    jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
                    jPanel5.setLayout(new java.awt.BorderLayout());

                    tblGrade4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                    tblGrade4.setModel(new javax.swing.table.DefaultTableModel(
                        new Object[][]{},
                        new String[]{
                            "Código", "Valor", ""
                        }) {
                            Class[] types = new Class[]{
                                java.lang.String.class, java.lang.Object.class, java.lang.Object.class
                            };
                            boolean[] canEdit = new boolean[]{
                                false, true, false
                            };

                            public Class getColumnClass(int columnIndex) {
                                return types[columnIndex];
                            }

                            public boolean isCellEditable(int rowIndex, int columnIndex) {
                                return canEdit[columnIndex];
                            }

                            public void setValueAt(Object aValue, int row, int column) {
                                if (column == 1) {
                                    super.setValueAt(new BigDecimal((String) aValue), row, column);
                                    AlbTabelaGradeComp tabItem = new AlbTabelaGradeComp();
                                    tabItem.setCodEmpresa(sysVariaveis.getCodEmpresa());
                                    tabItem.setCodItem(codItem);
                                    tabItem.setNumGrade(4);
                                    tabItem.setConGrade((String) getValueAt(row, 0));
                                    tabItem.setValor(new BigDecimal((String) aValue));
                                    gradeDAO.atualizarValor(tabItem);
                                } else {
                                    super.setValueAt(aValue, row, column);
                                }
                            }

                            public Object getValueAt(int row, int column) {
                                if (column == 1) {
                                    return fmtNumero.getValor((BigDecimal) super.getValueAt(row, column), "###,##0.00");
                                } else {
                                    return super.getValueAt(row, column);
                                }
                            }
                        });
                        tblGrade4.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
                        tblGrade4.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
                        tblGrade4.getTableHeader().setReorderingAllowed(false);
                        jScrollPane4.setViewportView(tblGrade4);
                        tblGrade4.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
                        tblGrade4.getColumnModel().getColumn(0).setResizable(false);
                        tblGrade4.getColumnModel().getColumn(0).setPreferredWidth(65);
                        tblGrade4.getColumnModel().getColumn(1).setResizable(false);
                        tblGrade4.getColumnModel().getColumn(1).setPreferredWidth(100);
                        tblGrade4.getColumnModel().getColumn(2).setResizable(false);
                        tblGrade4.getColumnModel().getColumn(2).setPreferredWidth(0);

                        jPanel5.add(jScrollPane4, java.awt.BorderLayout.CENTER);

                        getContentPane().add(jPanel5);
                        jPanel5.setBounds(573, 60, 190, 270);

                        jPanel6.setBorder(javax.swing.BorderFactory.createEtchedBorder());
                        jPanel6.setLayout(new java.awt.BorderLayout());

                        tblGrade5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                        tblGrade5.setModel(new javax.swing.table.DefaultTableModel(
                            new Object [][] {

                            },
                            new String [] {
                                "Código", "Valor", ""
                            }
                        ) {
                            Class[] types = new Class [] {
                                java.lang.String.class, java.lang.Object.class, java.lang.Object.class
                            };
                            boolean[] canEdit = new boolean [] {
                                false, true, false
                            };

                            public Class getColumnClass(int columnIndex) {
                                return types [columnIndex];
                            }

                            public boolean isCellEditable(int rowIndex, int columnIndex) {
                                return canEdit [columnIndex];
                            }

                            public void setValueAt(Object aValue, int row, int column) {
                                if (column == 1) {
                                    super.setValueAt(new BigDecimal((String) aValue), row, column);
                                    AlbTabelaGradeComp tabItem = new AlbTabelaGradeComp();
                                    tabItem.setCodEmpresa(sysVariaveis.getCodEmpresa());
                                    tabItem.setCodItem(codItem);
                                    tabItem.setNumGrade(5);
                                    tabItem.setConGrade((String) getValueAt(row, 0));
                                    tabItem.setValor(new BigDecimal((String) aValue));
                                    gradeDAO.atualizarValor(tabItem);
                                } else {
                                    super.setValueAt(aValue, row, column);
                                }
                            }

                            public Object getValueAt(int row, int column) {
                                if (column == 1) {
                                    return fmtNumero.getValor((BigDecimal) super.getValueAt(row, column), "###,##0.00");
                                } else {
                                    return super.getValueAt(row, column);
                                }
                            }

                        });
                        tblGrade5.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
                        tblGrade5.setColumnSelectionAllowed(true);
                        tblGrade5.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
                        tblGrade5.getTableHeader().setReorderingAllowed(false);
                        jScrollPane5.setViewportView(tblGrade5);
                        tblGrade5.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
                        tblGrade5.getColumnModel().getColumn(0).setResizable(false);
                        tblGrade5.getColumnModel().getColumn(0).setPreferredWidth(65);
                        tblGrade5.getColumnModel().getColumn(1).setResizable(false);
                        tblGrade5.getColumnModel().getColumn(1).setPreferredWidth(100);
                        tblGrade5.getColumnModel().getColumn(2).setResizable(false);
                        tblGrade5.getColumnModel().getColumn(2).setPreferredWidth(0);

                        jPanel6.add(jScrollPane5, java.awt.BorderLayout.CENTER);

                        getContentPane().add(jPanel6);
                        jPanel6.setBounds(764, 60, 190, 270);

                        java.awt.Dimension screenSize = java.awt.Toolkit.getDefaultToolkit().getScreenSize();
                        setBounds((screenSize.width-971)/2, (screenSize.height-361)/2, 971, 361);
                    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        if (JOptionPane.showConfirmDialog(null, "O sistema recalculará os valores de tabela. Deseja continuar?", "CONFIRMAR", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.OK_OPTION) {

            //Zera valores
            for (int i = 0; i < dtmTabela.getRowCount(); i++) {
                BigDecimal vlrFinal = BigDecimal.ZERO;
                dtmTabela.setValueAt(vlrFinal.toString(), i, 8);
            }

            //Soma Grades
            for (int x = 1; x <= 5; x++) {
                int procGrade = x;
                for (int i = 0; i < dtmTabela.getRowCount(); i++) {
                    BigDecimal vlrFinal = (BigDecimal) dtmTabela.getValueAtReal(i, 8);

                    AlbTabelaGradeComp tabItem = new AlbTabelaGradeComp();
                    tabItem.setCodEmpresa(sysVariaveis.getCodEmpresa());
                    tabItem.setCodItem(codItem);
                    tabItem.setNumGrade(procGrade);
                    tabItem.setConGrade((String) dtmTabela.getValueAt(i, procGrade));

                    vlrFinal = vlrFinal.add(gradeDAO.getValor(tabItem));

                    dtmTabela.setValueAt(vlrFinal.toString(), i, 8);
                }
            }
            dispose();
        }
    }//GEN-LAST:event_btnConfirmarActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable tblGrade1;
    private javax.swing.JTable tblGrade2;
    private javax.swing.JTable tblGrade3;
    private javax.swing.JTable tblGrade4;
    private javax.swing.JTable tblGrade5;
    // End of variables declaration//GEN-END:variables
}
