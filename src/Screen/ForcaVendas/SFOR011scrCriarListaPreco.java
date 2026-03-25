package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbControleIntegracaoDAO;
import br.com.alberflex.model.dao.AlbGravaTabelaPrecoDAO;
import br.com.alberflex.model.dto.AlbCombinacaoTabelaDTO;
import br.com.alberflex.model.dto.AlbGravaTabelaPrecoDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

public class SFOR011scrCriarListaPreco extends javax.swing.JInternalFrame {

    public class grade {

        String codItem;
        String grade;
        String codigo;
        String valor;

        public String getCodItem() {
            return codItem;
        }

        public void setCodItem(String codItem) {
            this.codItem = codItem;
        }

        public String getGrade() {
            return grade;
        }

        public void setGrade(String grade) {
            this.grade = grade;
        }

        public String getCodigo() {
            return codigo;
        }

        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }

        public String getValor() {
            return valor;
        }

        public void setValor(String valor) {
            this.valor = valor;
        }

    }

    AlbGravaTabelaPrecoDAO dao = new AlbGravaTabelaPrecoDAO();

    public SFOR011scrCriarListaPreco() {
        initComponents();
        CorNaLinha();
        tbGrades.getRowSorter().toggleSortOrder(1);
        tbGrades.getRowSorter().toggleSortOrder(0);
    }

    public void CorNaLinha() {
        tbGrades.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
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

    public void bloquear() {
        btnRemoverLinha.setEnabled(false);

    }

    public void desBloquear() {
        btnRemoverLinha.setEnabled(true);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        btnExportar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbPossibilidade = new javax.swing.JTable();
        qtdLinhas = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        codItem = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        grade = new javax.swing.JTextField();
        codigo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        valor = new javax.swing.JTextField();
        nome = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbGrades = new javax.swing.JTable();
        btnRemoverLinha = new javax.swing.JButton();
        btnGravarCombinação = new javax.swing.JButton();
        btnRemoverLinha1 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR011 - CriarListaPreco");
        setToolTipText("");
        getContentPane().setLayout(null);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);
        getContentPane().add(jPanel3);
        jPanel3.setBounds(1030, 50, 370, 70);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setLayout(null);

        btnExportar.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar.setText("Exportar");
        btnExportar.setToolTipText("Exportar");
        btnExportar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel4.add(btnExportar);
        btnExportar.setBounds(390, 10, 140, 40);

        tbPossibilidade.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cod Item", "Grade 1", "Grade 2", "Grade 3", "Grade 4", "Grade 5", "Moeda", "Valor", "Tabela"
            }
        ));
        tbPossibilidade.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tbPossibilidade);
        if (tbPossibilidade.getColumnModel().getColumnCount() > 0) {
            tbPossibilidade.getColumnModel().getColumn(0).setMinWidth(100);
            tbPossibilidade.getColumnModel().getColumn(0).setMaxWidth(100);
            tbPossibilidade.getColumnModel().getColumn(1).setMinWidth(80);
            tbPossibilidade.getColumnModel().getColumn(1).setMaxWidth(80);
            tbPossibilidade.getColumnModel().getColumn(2).setMinWidth(80);
            tbPossibilidade.getColumnModel().getColumn(2).setMaxWidth(80);
            tbPossibilidade.getColumnModel().getColumn(3).setMinWidth(80);
            tbPossibilidade.getColumnModel().getColumn(3).setMaxWidth(80);
            tbPossibilidade.getColumnModel().getColumn(4).setMinWidth(80);
            tbPossibilidade.getColumnModel().getColumn(4).setMaxWidth(80);
            tbPossibilidade.getColumnModel().getColumn(5).setMinWidth(80);
            tbPossibilidade.getColumnModel().getColumn(5).setMaxWidth(80);
            tbPossibilidade.getColumnModel().getColumn(6).setMinWidth(0);
            tbPossibilidade.getColumnModel().getColumn(6).setMaxWidth(0);
            tbPossibilidade.getColumnModel().getColumn(7).setMinWidth(100);
            tbPossibilidade.getColumnModel().getColumn(7).setMaxWidth(100);
            tbPossibilidade.getColumnModel().getColumn(8).setMinWidth(0);
            tbPossibilidade.getColumnModel().getColumn(8).setMaxWidth(0);
        }

        jPanel4.add(jScrollPane2);
        jScrollPane2.setBounds(10, 60, 600, 480);

        qtdLinhas.setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        qtdLinhas.setText("0");
        qtdLinhas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                qtdLinhasActionPerformed(evt);
            }
        });
        qtdLinhas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                qtdLinhasKeyPressed(evt);
            }
        });
        jPanel4.add(qtdLinhas);
        qtdLinhas.setBounds(540, 30, 70, 20);

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel12.setText("Linhas:");
        jPanel4.add(jLabel12);
        jLabel12.setBounds(540, 10, 70, 20);

        jButton2.setBackground(new java.awt.Color(255, 255, 255));
        jButton2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/tabela32x32.png"))); // NOI18N
        jButton2.setText("Gerar Combinaçãos");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton2);
        jButton2.setBounds(10, 10, 220, 40);

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        jButton1.setText("Consultar Log");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton1);
        jButton1.setBounds(230, 10, 160, 40);

        getContentPane().add(jPanel4);
        jPanel4.setBounds(370, 0, 620, 550);

        jPanel5.setBackground(new java.awt.Color(208, 224, 246));
        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel5.setLayout(null);

        codItem.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        codItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                codItemActionPerformed(evt);
            }
        });
        codItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                codItemKeyPressed(evt);
            }
        });
        jPanel5.add(codItem);
        codItem.setBounds(10, 30, 120, 25);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("Item");
        jPanel5.add(jLabel2);
        jLabel2.setBounds(10, 10, 100, 20);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("Grade");
        jPanel5.add(jLabel3);
        jLabel3.setBounds(130, 10, 50, 20);

        grade.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        grade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                gradeActionPerformed(evt);
            }
        });
        grade.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                gradeKeyPressed(evt);
            }
        });
        jPanel5.add(grade);
        grade.setBounds(130, 30, 60, 25);

        codigo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        codigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                codigoActionPerformed(evt);
            }
        });
        codigo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                codigoKeyPressed(evt);
            }
        });
        jPanel5.add(codigo);
        codigo.setBounds(190, 30, 80, 25);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setText("Cod. Grade");
        jPanel5.add(jLabel4);
        jLabel4.setBounds(190, 10, 90, 20);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setText("Valor");
        jPanel5.add(jLabel5);
        jLabel5.setBounds(270, 10, 50, 20);

        valor.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        valor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                valorActionPerformed(evt);
            }
        });
        valor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                valorKeyPressed(evt);
            }
        });
        jPanel5.add(valor);
        valor.setBounds(270, 30, 70, 25);

        nome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nomeActionPerformed(evt);
            }
        });
        nome.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nomeKeyPressed(evt);
            }
        });
        jPanel5.add(nome);
        nome.setBounds(50, 520, 310, 25);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setText("Nome:");
        jPanel5.add(jLabel6);
        jLabel6.setBounds(10, 520, 80, 20);

        btnAdd.setBackground(new java.awt.Color(255, 255, 255));
        btnAdd.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnAdd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/add_16x16.png"))); // NOI18N
        btnAdd.setToolTipText("Consultar Datas Solicitadas");
        btnAdd.setContentAreaFilled(false);
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        jPanel5.add(btnAdd);
        btnAdd.setBounds(340, 30, 30, 20);

        tbGrades.setAutoCreateRowSorter(true);
        tbGrades.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"TB2", "1", "A", "10"},
                {"TB2", "1", "B", "15"},
                {"TB2", "1", "C", "20"},
                {"TB2", "2", "D", "5.50"},
                {"TB2", "2", "E", "8.25"},
                {"TB2", "4", "F", "2.00"},
                {"TB2", "4", "G", "3"}
            },
            new String [] {
                "Cod Item", "Grade", "Codigo", "Valor"
            }
        ));
        tbGrades.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tbGrades);
        if (tbGrades.getColumnModel().getColumnCount() > 0) {
            tbGrades.getColumnModel().getColumn(0).setMinWidth(100);
            tbGrades.getColumnModel().getColumn(0).setMaxWidth(100);
            tbGrades.getColumnModel().getColumn(1).setMinWidth(80);
            tbGrades.getColumnModel().getColumn(1).setMaxWidth(80);
            tbGrades.getColumnModel().getColumn(2).setMinWidth(80);
            tbGrades.getColumnModel().getColumn(2).setMaxWidth(80);
            tbGrades.getColumnModel().getColumn(3).setMinWidth(100);
            tbGrades.getColumnModel().getColumn(3).setMaxWidth(100);
        }

        jPanel5.add(jScrollPane1);
        jScrollPane1.setBounds(10, 60, 350, 440);

        btnRemoverLinha.setBackground(new java.awt.Color(255, 255, 255));
        btnRemoverLinha.setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        btnRemoverLinha.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/table_delete.gif"))); // NOI18N
        btnRemoverLinha.setText("Tabela");
        btnRemoverLinha.setToolTipText("Consultar Datas Solicitadas");
        btnRemoverLinha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverLinhaActionPerformed(evt);
            }
        });
        jPanel5.add(btnRemoverLinha);
        btnRemoverLinha.setBounds(160, 500, 100, 20);

        btnGravarCombinação.setBackground(new java.awt.Color(255, 255, 255));
        btnGravarCombinação.setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        btnGravarCombinação.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_save.gif"))); // NOI18N
        btnGravarCombinação.setText("Gravar Combinação");
        btnGravarCombinação.setToolTipText("Consultar Datas Solicitadas");
        btnGravarCombinação.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnGravarCombinação.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravarCombinaçãoActionPerformed(evt);
            }
        });
        jPanel5.add(btnGravarCombinação);
        btnGravarCombinação.setBounds(10, 500, 150, 20);

        btnRemoverLinha1.setBackground(new java.awt.Color(255, 255, 255));
        btnRemoverLinha1.setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        btnRemoverLinha1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/table_delete.gif"))); // NOI18N
        btnRemoverLinha1.setText("Linha");
        btnRemoverLinha1.setToolTipText("Consultar Datas Solicitadas");
        btnRemoverLinha1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverLinha1ActionPerformed(evt);
            }
        });
        jPanel5.add(btnRemoverLinha1);
        btnRemoverLinha1.setBounds(260, 500, 100, 20);

        getContentPane().add(jPanel5);
        jPanel5.setBounds(0, 0, 370, 550);

        setBounds(0, 0, 1007, 580);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRemoverLinhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverLinhaActionPerformed
        int input = JOptionPane.showConfirmDialog(null, "Deseja Deletar todas as linha?");
        if (input == 0) { // 0=yes, 1=no, 2=cancel
            DefaultTableModel model = (DefaultTableModel) tbGrades.getModel();
            while (model.getRowCount() > 0) {
                model.removeRow(0);
            }
        }
        nome.setText("");
    }//GEN-LAST:event_btnRemoverLinhaActionPerformed

    private void valorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_valorKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            gravar();
        }
    }//GEN-LAST:event_valorKeyPressed

    private void valorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_valorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_valorActionPerformed

    private void codigoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_codigoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            gravar();
        }
    }//GEN-LAST:event_codigoKeyPressed

    private void codigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codigoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_codigoActionPerformed

    private void gradeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_gradeKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            gravar();
        }
    }//GEN-LAST:event_gradeKeyPressed

    private void gradeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_gradeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_gradeActionPerformed

    private void codItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_codItemKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            gravar();
        }
    }//GEN-LAST:event_codItemKeyPressed

    private void codItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codItemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_codItemActionPerformed

    private void nomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nomeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nomeActionPerformed

    private void nomeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nomeKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_nomeKeyPressed
    public void gravar() {
        boolean ok = false;

        if (codItem.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Informe um Item.");
        } else {
            if (codigo.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Informe um Codigo de uma Grade.");
            } else {
                if (valor.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Informe um Valor.");
                } else {
                    if (grade.getText().equals("1") || grade.getText().equals("2") || grade.getText().equals("3") || grade.getText().equals("4") || grade.getText().equals("5")) {
                        ok = true;
                        for (int i = 0; i < tbGrades.getRowCount(); i++) {
                            if (codItem.getText().trim().toUpperCase().equals(tbGrades.getValueAt(i, 0).toString().trim().toUpperCase())
                                    && grade.getText().trim().toUpperCase().equals(tbGrades.getValueAt(i, 1).toString().trim().toUpperCase())
                                    && codigo.getText().trim().toUpperCase().equals(tbGrades.getValueAt(i, 2).toString().trim().toUpperCase())) {
                                ok = false;
                            }
                        }
                        if (ok) {
                            DefaultTableModel model = (DefaultTableModel) tbGrades.getModel();
                            model.addRow(new Object[]{
                                codItem.getText().trim(),
                                grade.getText().trim(),
                                codigo.getText().trim(),
                                valor.getText().trim().replace(",", ".")
                            });
                            tbGrades.getRowSorter().toggleSortOrder(1);
                            tbGrades.getRowSorter().toggleSortOrder(0);
                        } else {
                            JOptionPane.showMessageDialog(null, "Ja Cadastrado.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Grade nao existe.");

                    }
                }
            }
        }
    }
    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        gravar();
    }//GEN-LAST:event_btnAddActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int input = JOptionPane.showConfirmDialog(null, "Deseja Gravar Combinação?");
        if (input == 0) { // 0=yes, 1=no, 2=cancel
            DefaultTableModel model = (DefaultTableModel) tbPossibilidade.getModel();
            while (model.getRowCount() > 0) {
                model.removeRow(0);
            }
            Map<Integer, String> map0 = new HashMap<Integer, String>();
            Map<Integer, String> map1 = new HashMap<Integer, String>();
            Map<Integer, String> map2 = new HashMap<Integer, String>();
            Map<Integer, String> map3 = new HashMap<Integer, String>();
            Map<Integer, String> map4 = new HashMap<Integer, String>();
            Map<Integer, String> map5 = new HashMap<Integer, String>();
            Map<Integer, String> val0 = new HashMap<Integer, String>();
            Map<Integer, String> val1 = new HashMap<Integer, String>();
            Map<Integer, String> val2 = new HashMap<Integer, String>();
            Map<Integer, String> val3 = new HashMap<Integer, String>();
            Map<Integer, String> val4 = new HashMap<Integer, String>();
            Map<Integer, String> val5 = new HashMap<Integer, String>();
            int v = 0;
            int contadorLinhas = 0;
            int item = v;
            int g1 = v;
            int g2 = v;
            int g3 = v;
            int g4 = v;
            int g5 = v;

            for (int a = 0; a < tbGrades.getRowCount(); a++) {
                if (map0.containsValue(tbGrades.getValueAt(a, 0).toString().trim().toUpperCase())) {
                } else {
                    map0.put(item, tbGrades.getValueAt(a, 0).toString().trim().toUpperCase());
                    val0.put(item, tbGrades.getValueAt(a, 3).toString().trim());
                    item++;

                }
                if (tbGrades.getValueAt(a, 1).toString().trim().toUpperCase().equals("1")) {
                    map1.put(g1, tbGrades.getValueAt(a, 2).toString().trim().toUpperCase());
                    val1.put(g1, tbGrades.getValueAt(a, 3).toString().trim());
                    //map.remove(3);
                    //map.get("Geeks")
                    g1++;
                }
                if (tbGrades.getValueAt(a, 1).toString().trim().toUpperCase().equals("2")) {
                    map2.put(g2, tbGrades.getValueAt(a, 2).toString().trim().toUpperCase());
                    val2.put(g2, tbGrades.getValueAt(a, 3).toString().trim());
                    g2++;
                }
                if (tbGrades.getValueAt(a, 1).toString().trim().toUpperCase().equals("3")) {
                    map3.put(g3, tbGrades.getValueAt(a, 2).toString().trim().toUpperCase());
                    val3.put(g3, tbGrades.getValueAt(a, 3).toString().trim());
                    g3++;
                }
                if (tbGrades.getValueAt(a, 1).toString().trim().toUpperCase().equals("4")) {
                    map4.put(g4, tbGrades.getValueAt(a, 2).toString().trim().toUpperCase());
                    val4.put(g4, tbGrades.getValueAt(a, 3).toString().trim());
                    g4++;
                }
                if (tbGrades.getValueAt(a, 1).toString().trim().toUpperCase().equals("5")) {
                    map5.put(g5, tbGrades.getValueAt(a, 2).toString().trim().toUpperCase());
                    val5.put(g5, tbGrades.getValueAt(a, 3).toString().trim());
                    g5++;
                }
            }
            System.out.println(map0);
            if (item == 0) {
                item = 1;
                map0.put(0, "-");
                val0.put(0, "0");
            }
            for (int i = 0; i < item; i++) {
                if (g1 == 0) {
                    g1 = 1;
                    map1.put(0, "-");
                    val1.put(0, "0");
                }
                for (int a = 0; a < g1; a++) {
                    if (g2 == 0) {
                        g2 = 1;
                        map2.put(0, "-");
                        val2.put(0, "0");
                    }
                    for (int b = 0; b < g2; b++) {
                        if (g3 == 0) {
                            g3 = 1;
                            map3.put(0, "-");
                            val3.put(0, "0");
                        }
                        for (int c = 0; c < g3; c++) {
                            if (g4 == 0) {
                                g4 = 1;
                                map4.put(0, "-");
                                val4.put(0, "0");
                            }
                            for (int d = 0; d < g4; d++) {
                                if (g5 == 0) {
                                    g5 = 1;
                                    map5.put(0, "-");
                                    val5.put(0, "0");
                                }
                                for (int e = 0; e < g5; e++) {
                                    contadorLinhas++;
                                    model.addRow(new Object[]{
                                        map0.get(i).trim().toUpperCase(),
                                        map1.get(a).trim().toUpperCase(),
                                        map2.get(b).trim().toUpperCase(),
                                        map3.get(c).trim().toUpperCase(),
                                        map4.get(d).trim().toUpperCase(),
                                        map5.get(e).trim().toUpperCase(),
                                        "",
                                        new BigDecimal(val1.get(a)).add(new BigDecimal(val2.get(b)).add(new BigDecimal(val3.get(c)).add(new BigDecimal(val4.get(d)).add(new BigDecimal(val5.get(e)))))),
                                        ""
                                    });
                                }
                            }
                        }
                    }
                }
            }
            qtdLinhas.setText(Integer.toString(contadorLinhas));
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try {
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx = file.showSaveDialog(null);
            if (xx == 1) {
                System.out.println("ARQUIVO NAO SELECIONADO");
            } else {
                DefaultTableModel model = (DefaultTableModel) tbPossibilidade.getModel();
                File arquivo = file.getSelectedFile();
                System.out.println(arquivo.getPath());

                // local do arquivo
                String filename = arquivo.getPath() + ".xls";
                HSSFWorkbook workbook = new HSSFWorkbook();
                HSSFSheet sheet = workbook.createSheet("Lista");
                // criando as linhas
                HSSFRow rowhead = sheet.createRow((short) 0);
                //QUANTIDADE DE COLUNAS DA TABELA
                int QuantidadeDeColunas = 8;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                    rowhead.createCell(i).setCellValue(tbPossibilidade.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < tbPossibilidade.getRowCount(); i++) {
                    HSSFRow row = sheet.createRow((short) i + 1);
                    for (int p = 0; p < QuantidadeDeColunas + 1; p++) {
                        row.createCell(p).setCellValue(model.getValueAt(i, p).toString().trim());
                    }
                }
                FileOutputStream fileOut = new FileOutputStream(filename);
                workbook.write(fileOut);

                fileOut.close();
                JOptionPane.showMessageDialog(this, "Seu arquivo excel foi gerado!");
            }
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }//GEN-LAST:event_btnExportarActionPerformed

    private void qtdLinhasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qtdLinhasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_qtdLinhasActionPerformed

    private void qtdLinhasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_qtdLinhasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_qtdLinhasKeyPressed

    private void btnGravarCombinaçãoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravarCombinaçãoActionPerformed
        DefaultTableModel model = (DefaultTableModel) tbGrades.getModel();
        boolean erro = false;
        if (nome.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Coleque um nome");
        } else {
            if (model.getRowCount() == 0) {
            } else {
                int input = JOptionPane.showConfirmDialog(null, "Deseja Gravar esta combinação?");
                if (input == 0) { // 0=yes, 1=no, 2=cancel
                    String id = dao.conusltaID();
                    for (int a = 0; a < tbGrades.getRowCount(); a++) {
                        if (dao.InsertCombinação(tbGrades.getValueAt(a, 0).toString().trim().toUpperCase(),
                                tbGrades.getValueAt(a, 1).toString().trim().toUpperCase(),
                                tbGrades.getValueAt(a, 2).toString().trim().toUpperCase(),
                                tbGrades.getValueAt(a, 3).toString().trim().toUpperCase(),
                                nome.getText(), id).equals("OK")) {
                        } else {
                            erro = true;
                        }
                    }
                    if (erro) {
                        JOptionPane.showMessageDialog(null, "Erro ao gravar.");
                    } else {
                        JOptionPane.showMessageDialog(null, "Combinação gravado com Sucesso.");
                    }
                }
            }
        }
    }//GEN-LAST:event_btnGravarCombinaçãoActionPerformed

    private void btnRemoverLinha1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverLinha1ActionPerformed

        DefaultTableModel model = (DefaultTableModel) tbGrades.getModel();
        if (tbGrades.getSelectedRow() == -1) {
        } else {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Deletar esta linha?");
            if (input == 0) { // 0=yes, 1=no, 2=cancel
                model.removeRow(tbGrades.getSelectedRow());
                tbGrades.getRowSorter().toggleSortOrder(1);
                tbGrades.getRowSorter().toggleSortOrder(0);
            }
        }
    }//GEN-LAST:event_btnRemoverLinha1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        SFOR011scrLogCombinacao scr = new SFOR011scrLogCombinacao(this);
        scr.requestFocus();
        scr.toFront();
        scr.setLocation(180, 200);
        getParent().add(scr);
        scr.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    public void limpar(List<AlbCombinacaoTabelaDTO> ListaFOR) {
        DefaultTableModel model = (DefaultTableModel) tbGrades.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        for (int i = 0; i < ListaFOR.size(); i++) {
            model.addRow(new Object[]{
                ListaFOR.get(i).getItem().trim(),
                ListaFOR.get(i).getSecGrade().trim(),
                ListaFOR.get(i).getCodGrade().trim(),
                ListaFOR.get(i).getValor().trim()
            });
        }
        nome.setText(ListaFOR.get(0).getNome().trim());

    }

    private void carregarPlanilha(String arquivo) throws IOException {
        DefaultTableModel model = (DefaultTableModel) tbPossibilidade.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        FileInputStream inputStream = new FileInputStream(new File(arquivo));
        HSSFWorkbook workbook = new HSSFWorkbook(inputStream);
        Sheet firstSheet = workbook.getSheet("Lista");
        Iterator<Row> iterator = firstSheet.iterator();
        int linha = 1;
        String erro = "";
        while (iterator.hasNext()) {
            Row row = iterator.next();
            if (linha > 1) {
                try {
                    //=====.getCellType();======
                    //CELL_TYPE_NUMERIC = 0;
                    //CELL_TYPE_STRING = 1;
                    //CELL_TYPE_FORMULA = 2;
                    //CELL_TYPE_BLANK = 3;
                    //CELL_TYPE_BOOLEAN = 4;
                    //CELL_TYPE_ERROR = 5;
                    String conteudo = "";

                    Object[] tabela = new String[9];
                    for (int i = 0; i < 9; i++) {
                        if (row.getCell(i) == null) {
                            conteudo = "";
                        } else {
                            if (row.getCell(i).getCellType() == 0) {
                                // coluna0 = Double.toString(row.getCell(0).getNumericCellValue());
                                //BigDecimal ied = new BigDecimal(row.getCell(6).getNumericCellValue()).setScale(2, RoundingMode.HALF_EVEN);
                                Double d = row.getCell(i).getNumericCellValue();
                                conteudo = Double.toString(d);
                            }
                            if (row.getCell(i).getCellType() == 1) {
                                conteudo = row.getCell(i).getStringCellValue().trim();
                            }
                            if (row.getCell(i).getCellType() == 2) {
                                //conteudo = row.getCell(i).getCellFormula().trim();
                                conteudo = "#Formula";
                            }
                            if (row.getCell(i).getCellType() == 3) {
                                conteudo = "";
                            }
                        }
                        tabela[i] = conteudo;
                    }
                    model.addRow(tabela);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                    erro = erro + e.getMessage() + "\n";
                }
            }
            linha++;
        }
        inputStream.close();
        qtdLinhas.setText(Integer.toString(linha - 2));
        if (erro.equals("")) {
        } else {
            JOptionPane.showMessageDialog(this, erro);
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnGravarCombinação;
    private javax.swing.JButton btnRemoverLinha;
    private javax.swing.JButton btnRemoverLinha1;
    private javax.swing.JTextField codItem;
    private javax.swing.JTextField codigo;
    private javax.swing.JTextField grade;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField nome;
    private javax.swing.JTextField qtdLinhas;
    private javax.swing.JTable tbGrades;
    private javax.swing.JTable tbPossibilidade;
    private javax.swing.JTextField valor;
    // End of variables declaration//GEN-END:variables
}
