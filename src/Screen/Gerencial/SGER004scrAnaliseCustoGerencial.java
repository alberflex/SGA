/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * SGER004scrAnaliseCustoGerencial.java
 *
 * Created on 13/06/2012, 15:40:48
 */
package Screen.Gerencial;

import API.AnaliseCustoGerencialTree;
import API.sysVariaveis;
import br.com.alberflex.model.bo.AnaliseCustoGerencialBO;
import br.com.alberflex.model.thread.thrAnaliseCustoGerencial;
import br.com.alberflex.model.dao.AnaliseCustoGerencialDAO;
import br.com.alberflex.model.dao.AnaliseCustoGerencialTblCustoDAO;
import br.com.alberflex.model.dto.AnaliseCustoGerencial;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import org.hsqldb.lib.HashMap;

/**
 *
 * @author ddalalibera
 */
public class SGER004scrAnaliseCustoGerencial extends javax.swing.JInternalFrame implements Observer {

    Thread thr;
    AnaliseCustoGerencialDAO dao1 = new AnaliseCustoGerencialDAO();
    AnaliseCustoGerencial dto = new AnaliseCustoGerencial();
    List<AnaliseCustoGerencial> listDTO = new LinkedList<AnaliseCustoGerencial>();
    List<String> grades;
    private DefaultMutableTreeNode dmtGrupos;
    private DefaultTreeModel dtm;
    private String grade1 = " ";
    private String grade2 = " ";
    private String grade3 = " ";
    private String grade4 = " ";
    private String grade5 = " ";
    private Object ObjetoDoNo;
    private String codItem;
    private String tabela = "ALB_TMP_" + sysVariaveis.getUser().toUpperCase() + "_GER004";
    private DefaultTableModel modelo;
    private TableColumnModel colunaModelo;
    private DefaultTableCellRenderer direta = new DefaultTableCellRenderer();
    private HashMap valorItem = new HashMap();
    private BigDecimal valorAlterado;
    private String codItemtree;

    public void setValorItem(String codItem, BigDecimal valor) {
        codItemtree = codItem;
        if (valorItem.containsKey(codItem)) {
            if (valorItem.get(codItem).equals(valor)) {
                btnAlteraValor.setEnabled(false);
            } else {
                valorAlterado = valor;
                btnAlteraValor.setEnabled(sysVariaveis.getUserGrant("ANALISECUSTO", "A"));
            }
        } else {
            valorItem.put(codItem, valor);
            btnAlteraValor.setEnabled(false);
        }
    }

    public void setCbxValor(int valor) {
        cbxValor.setSelectedIndex(valor);
    }

    public String getCodItem() {
        return codItem;
    }

    public void setCodItem(String codItem) {
        this.codItem = codItem;
    }

    public String getGrade1() {
        return grade1;
    }

    public void setGrade1(String grade1) {
        this.grade1 = grade1;
    }

    public String getGrade2() {
        return grade2;
    }

    public void setGrade2(String grade2) {
        this.grade2 = grade2;
    }

    public String getGrade3() {
        return grade3;
    }

    public void setGrade3(String grade3) {
        this.grade3 = grade3;
    }

    public String getGrade4() {
        return grade4;
    }

    public void setGrade4(String grade4) {
        this.grade4 = grade4;
    }

    public String getGrade5() {
        return grade5;
    }

    public void setGrade5(String grade5) {
        this.grade5 = grade5;
    }

    public void setTxtCodigo(String codigo) {
        txtCodigo.setText(codigo);
    }

    public void setTxtDesc(String desc) {
        txtDesc.setText(desc);
    }

    /**
     * Creates new form SGER004scrAnaliseCustoGerencial
     */
    public SGER004scrAnaliseCustoGerencial() {
        modelo = new DefaultTableModel() {
            boolean[] canEdit = new boolean[]{false, false, true, true, false, true, false, false, false};

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }

            @Override
            public void setValueAt(Object aValue, int row, int column) {
                ////// - Alterado em 05/11/2020 - icorrea - #51678
                ////// - Nesta forma alterava apenas o MARKUP
                //if (rbtnEngenharia.isSelected()) {
                //  (new AnaliseCustoGerencialDAO()).updateMarkup(getValueAt(row, 0).toString(), new BigDecimal(aValue.toString()));
                //} else {
                //  (new AnaliseCustoGerencialTblCustoDAO()).updateMarkup(getValueAt(row, 0).toString(), new BigDecimal(aValue.toString()));
                //}
                //super.setValueAt(Double.valueOf(aValue.toString()) * Double.valueOf(getValueAt(row, 4).toString()), row, 6);
                //super.setValueAt(aValue, row, column);
                AnaliseCustoGerencial dtoAnalise = null;
                switch (column) {
                    case 2:
                        dtoAnalise = (AnaliseCustoGerencial)getValueAt(row, 8);
                        dtoAnalise.setQtdNecessaria(new BigDecimal(aValue.toString()));
                        break;
                    case 3:
                        dtoAnalise = (AnaliseCustoGerencial)getValueAt(row, 8);
                        dtoAnalise.setVr_unit(new BigDecimal(aValue.toString()));
                        break;
                    case 5:
                        dtoAnalise = (AnaliseCustoGerencial)getValueAt(row, 8);
                        dtoAnalise.setMarkup(new BigDecimal(aValue.toString()));
                        break;
                    default:
                        break;
                }
                if (dtoAnalise instanceof AnaliseCustoGerencial) {
                    // Recalcula de acordo com o tipo
                    if (rbtnEngenharia.isSelected()) {
                        dtoAnalise = new AnaliseCustoGerencialBO().recalcular(dtoAnalise, AnaliseCustoGerencial.TiposAnalise.ENGENHARIA);
                    } else if (rbtnCustos.isSelected()) {
                        dtoAnalise = new AnaliseCustoGerencialBO().recalcular(dtoAnalise, AnaliseCustoGerencial.TiposAnalise.CUSTOS);
                    }
                    // Atualiza os dados no JTable.
                    super.setValueAt(dtoAnalise.getQtdNecessaria(), row, 2);
                    super.setValueAt(dtoAnalise.getVr_unit(), row, 3);
                    super.setValueAt(dtoAnalise.getVr_total(), row, 4);
                    super.setValueAt(dtoAnalise.getMarkup(), row, 5);
                    super.setValueAt(dtoAnalise.getVr_final(), row, 6);
                }
            }
        };

        modelo.setColumnIdentifiers(new String[]{"Código", "Descrição", "Qtd.", "Unit", "Total", "Markup", "Final", "Data", "DTO"});
        initComponents();
        tblItensCompon.getTableHeader().setReorderingAllowed(false);

        colunaModelo = tblItensCompon.getColumnModel();
        //colunaModelo.getColumn(0).setMinWidth(110);
        //colunaModelo.getColumn(0).setMaxWidth(110);
        colunaModelo.getColumn(0).setMinWidth(105);
        colunaModelo.getColumn(0).setMaxWidth(105);
        colunaModelo.getColumn(2).setMaxWidth(85);
        colunaModelo.getColumn(3).setMaxWidth(85);
        colunaModelo.getColumn(3).setMinWidth(85);
        colunaModelo.getColumn(4).setMaxWidth(50);
        colunaModelo.getColumn(5).setMaxWidth(50);
        colunaModelo.getColumn(6).setMaxWidth(50);
        colunaModelo.getColumn(7).setMaxWidth(60);
        colunaModelo.getColumn(8).setMaxWidth(0);
        colunaModelo.getColumn(8).setMinWidth(0);
        colunaModelo.getColumn(8).setPreferredWidth(0);

        direta.setHorizontalAlignment(SwingConstants.RIGHT);
        tblItensCompon.getColumnModel().getColumn(2).setCellRenderer(direta);
        tblItensCompon.getColumnModel().getColumn(3).setCellRenderer(direta);
        tblItensCompon.getColumnModel().getColumn(4).setCellRenderer(direta);
        tblItensCompon.getColumnModel().getColumn(5).setCellRenderer(direta);
        tblItensCompon.getColumnModel().getColumn(6).setCellRenderer(direta);
        btnGrade.setEnabled(false);
        btnProcessar.setEnabled(false);
        btnRefresh.setEnabled(false);

        this.dmtGrupos = new DefaultMutableTreeNode("");
        this.dtm = new DefaultTreeModel(this.dmtGrupos);
        treeComponItem.setModel(dtm);

        this.dmtGrupos.removeAllChildren();

        btnAlteraValor.setEnabled(false);

        List<String> lstVersoes;
        if (rbtnEngenharia.isSelected()) {
            lstVersoes = (new AnaliseCustoGerencialDAO()).selectVersoesCusto();
        } else {
            lstVersoes = (new AnaliseCustoGerencialTblCustoDAO()).selectVersoesCusto();
        }

        cbxVersoes.removeAllItems();

        for (int i = 0; i < lstVersoes.size(); i++) {
            cbxVersoes.addItem(lstVersoes.get(i));
        }

        cbxVersoes.setVisible(false);
        lblVersao.setVisible(false);

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grpValor = new javax.swing.ButtonGroup();
        grpEstrut = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        txtCodigo = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        txtDesc = new javax.swing.JTextField();
        btnItem = new javax.swing.JButton();
        btnGrade = new javax.swing.JButton();
        btnProcessar = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        btnAlteraValor = new javax.swing.JButton();
        cbxValor = new javax.swing.JComboBox();
        btnPrint = new javax.swing.JButton();
        cbxVersoes = new javax.swing.JComboBox();
        lblVersao = new javax.swing.JLabel();
        rbtnEngenharia = new javax.swing.JRadioButton();
        rbtnCustos = new javax.swing.JRadioButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        txtQtd = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtDesc2 = new javax.swing.JTextField();
        txtCodItem = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtMarkup = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        txtVrUnit = new javax.swing.JTextField();
        txtVrTotal = new javax.swing.JTextField();
        txtVrFinal = new javax.swing.JTextField();
        txtData = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblItensCompon = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        treeComponItem = new javax.swing.JTree();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SGER004 - Análise de Custo Gerencial");
        setMinimumSize(new java.awt.Dimension(906, 628));
        setPreferredSize(new java.awt.Dimension(906, 628));
        setRequestFocusEnabled(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        txtCodigo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtCodigo.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtCodigoFocusLost(evt);
            }
        });
        jPanel2.add(txtCodigo);
        txtCodigo.setBounds(60, 10, 130, 25);

        jLabel1.setText("Codigo:");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(10, 10, 50, 25);

        txtDesc.setEditable(false);
        txtDesc.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.add(txtDesc);
        txtDesc.setBounds(230, 10, 360, 25);

        btnItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnItem.setContentAreaFilled(false);
        btnItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnItemActionPerformed(evt);
            }
        });
        jPanel2.add(btnItem);
        btnItem.setBounds(200, 10, 20, 20);

        btnGrade.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/table.gif"))); // NOI18N
        btnGrade.setContentAreaFilled(false);
        btnGrade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGradeActionPerformed(evt);
            }
        });
        jPanel2.add(btnGrade);
        btnGrade.setBounds(600, 10, 20, 20);

        btnProcessar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4044_16x16.png"))); // NOI18N
        btnProcessar.setContentAreaFilled(false);
        btnProcessar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProcessarActionPerformed(evt);
            }
        });
        jPanel2.add(btnProcessar);
        btnProcessar.setBounds(620, 10, 20, 20);

        btnRefresh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_refresh.gif"))); // NOI18N
        btnRefresh.setContentAreaFilled(false);
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });
        jPanel2.add(btnRefresh);
        btnRefresh.setBounds(640, 10, 20, 20);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setText("Valor:");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(700, 10, 40, 17);

        btnAlteraValor.setText("Confirm");
        btnAlteraValor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlteraValorActionPerformed(evt);
            }
        });
        jPanel2.add(btnAlteraValor);
        btnAlteraValor.setBounds(310, 10, 69, 23);

        cbxValor.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxValor.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Contábil Médio", "Contábil Reposição", "Última Compra", "Custo Gerencial" }));
        cbxValor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxValorActionPerformed(evt);
            }
        });
        jPanel2.add(cbxValor);
        cbxValor.setBounds(740, 10, 130, 20);

        btnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_print.gif"))); // NOI18N
        btnPrint.setContentAreaFilled(false);
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
            }
        });
        jPanel2.add(btnPrint);
        btnPrint.setBounds(670, 10, 20, 20);

        cbxVersoes.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxVersoes.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " " }));
        cbxVersoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxVersoesActionPerformed(evt);
            }
        });
        jPanel2.add(cbxVersoes);
        cbxVersoes.setBounds(620, 40, 250, 20);

        lblVersao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblVersao.setText("Versões:");
        jPanel2.add(lblVersao);
        lblVersao.setBounds(560, 40, 60, 17);

        grpEstrut.add(rbtnEngenharia);
        rbtnEngenharia.setSelected(true);
        rbtnEngenharia.setText("Estrutura Engenharia");
        rbtnEngenharia.setContentAreaFilled(false);
        jPanel2.add(rbtnEngenharia);
        rbtnEngenharia.setBounds(60, 40, 140, 23);

        grpEstrut.add(rbtnCustos);
        rbtnCustos.setText("Estrutura Custos");
        rbtnCustos.setContentAreaFilled(false);
        rbtnCustos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbtnCustosActionPerformed(evt);
            }
        });
        jPanel2.add(rbtnCustos);
        rbtnCustos.setBounds(220, 40, 140, 23);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 890, 70);

        jPanel5.setBackground(new java.awt.Color(208, 224, 246));
        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel5.setLayout(null);

        jLabel8.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel8.setText("Qtd:");
        jPanel5.add(jLabel8);
        jLabel8.setBounds(10, 10, 40, 25);

        txtQtd.setEditable(false);
        txtQtd.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtQtd.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel5.add(txtQtd);
        txtQtd.setBounds(70, 10, 70, 25);

        jLabel9.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel9.setText("Descrição:");
        jPanel5.add(jLabel9);
        jLabel9.setBounds(10, 40, 60, 25);

        txtDesc2.setEditable(false);
        txtDesc2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel5.add(txtDesc2);
        txtDesc2.setBounds(70, 40, 670, 25);

        txtCodItem.setEditable(false);
        txtCodItem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel5.add(txtCodItem);
        txtCodItem.setBounds(200, 10, 130, 25);

        jLabel10.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel10.setText("Codigo:");
        jPanel5.add(jLabel10);
        jLabel10.setBounds(150, 10, 60, 25);

        jLabel11.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel11.setText("Markup:");
        jPanel5.add(jLabel11);
        jLabel11.setBounds(630, 10, 50, 25);

        txtMarkup.setEditable(false);
        txtMarkup.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtMarkup.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel5.add(txtMarkup);
        txtMarkup.setBounds(680, 10, 60, 25);

        jLabel12.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel12.setText("Data:");
        jPanel5.add(jLabel12);
        jLabel12.setBounds(750, 40, 50, 25);

        jLabel13.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel13.setText("Vr. Unit:");
        jPanel5.add(jLabel13);
        jLabel13.setBounds(340, 10, 50, 25);

        jLabel14.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel14.setText("Vr. Total:");
        jPanel5.add(jLabel14);
        jLabel14.setBounds(480, 10, 60, 25);

        jLabel15.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel15.setText("Vr. Final:");
        jPanel5.add(jLabel15);
        jLabel15.setBounds(750, 10, 60, 25);

        txtVrUnit.setEditable(false);
        txtVrUnit.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtVrUnit.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel5.add(txtVrUnit);
        txtVrUnit.setBounds(390, 10, 80, 25);

        txtVrTotal.setEditable(false);
        txtVrTotal.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtVrTotal.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel5.add(txtVrTotal);
        txtVrTotal.setBounds(540, 10, 80, 25);

        txtVrFinal.setEditable(false);
        txtVrFinal.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtVrFinal.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel5.add(txtVrFinal);
        txtVrFinal.setBounds(800, 10, 80, 25);

        txtData.setEditable(false);
        txtData.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtData.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jPanel5.add(txtData);
        txtData.setBounds(800, 40, 80, 25);

        jPanel1.add(jPanel5);
        jPanel5.setBounds(0, 520, 890, 80);

        jPanel6.setBackground(new java.awt.Color(208, 224, 246));
        jPanel6.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel6.setLayout(null);

        tblItensCompon.setModel(modelo
        );
        tblItensCompon.setGridColor(new java.awt.Color(255, 255, 255));
        jScrollPane2.setViewportView(tblItensCompon);

        jPanel6.add(jScrollPane2);
        jScrollPane2.setBounds(10, 290, 870, 150);

        treeComponItem.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                treeComponItemMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(treeComponItem);

        jPanel6.add(jScrollPane1);
        jScrollPane1.setBounds(10, 10, 870, 270);

        jPanel1.add(jPanel6);
        jPanel6.setBounds(0, 70, 890, 450);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 890, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 599, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnItemActionPerformed
        SGER004s01scrAnaliseCustoGerencial scr = new SGER004s01scrAnaliseCustoGerencial(this);
        getParent().add(scr);
        scr.setVisible(true);
        scr.toFront();
    }//GEN-LAST:event_btnItemActionPerformed

    private void treeComponItemMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_treeComponItemMouseClicked
        Object teste = recuperaArvore(evt);
        if (teste != null && !teste.toString().contains("SERVICO")) {
            if (teste instanceof AnaliseCustoGerencial) {
                atualizarjtable((AnaliseCustoGerencial) teste);
                atualizarTabelaComponentes((AnaliseCustoGerencial) teste);
            }
        }
    }//GEN-LAST:event_treeComponItemMouseClicked
    private void txtCodigoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtCodigoFocusLost
        setDescricao();
        btn(true);
    }//GEN-LAST:event_txtCodigoFocusLost

    private void btnGradeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGradeActionPerformed
        setCodItem(txtCodigo.getText());
        SGER004s02scrAnaliseCustoGerencial scr = new SGER004s02scrAnaliseCustoGerencial(this);
        getParent().add(scr);
        scr.setVisible(true);
        scr.toFront();
    }//GEN-LAST:event_btnGradeActionPerformed

    private void btnProcessarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProcessarActionPerformed
        btnProcessar.setEnabled(false);
        thr = new Thread(new thrAnaliseCustoGerencial(getParent(), this, dmtGrupos, dtm, treeComponItem, txtCodigo.getText().trim(), grade1, grade2, grade3, grade4, grade5, false, cbxValor.getSelectedIndex(), cbxVersoes.getSelectedItem().toString(),rbtnEngenharia.isSelected()));
        thr.start();
        /*thr = new Thread(new thrAnaliseCustoGerencial(getParent(), this, dmtGrupos, dtm, treeComponItem, txtCodigo.getText().trim(), grade1, grade2, grade3, grade4, grade5, true, cbxValor.getSelectedIndex(),cbxVersoes.getSelectedItem().toString()));
         thr.start();*/
    }//GEN-LAST:event_btnProcessarActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        /*thr = new Thread(new thrAnaliseCustoGerencial(getParent(), this, dmtGrupos, dtm, treeComponItem, txtCodigo.getText().trim(), grade1, grade2, grade3, grade4, grade5, txtCodItem.getText().trim(), true));
         thr.start();*/
        thr = new Thread(new thrAnaliseCustoGerencial(getParent(), this, dmtGrupos, dtm, treeComponItem, txtCodigo.getText().trim(), grade1, grade2, grade3, grade4, grade5, true, cbxValor.getSelectedIndex(), cbxVersoes.getSelectedItem().toString(),rbtnEngenharia.isSelected()));
        thr.start();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnAlteraValorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlteraValorActionPerformed
        String grade = "";
        String tabela = JOptionPane.showInputDialog("Informe a tabela de preço");
        if (tabela != null) {
            if (!grade1.trim().equals("")) {
                grade += "_" + grade1;
            }
            if (!grade2.trim().equals("")) {
                grade += "_" + grade2;
            }
            if (!grade3.trim().equals("")) {
                grade += "_" + grade3;
            }
            if (!grade4.trim().equals("")) {
                grade += "_" + grade4;
            }
            if (!grade5.trim().equals("")) {
                grade += "_" + grade5;
            }
            try {

                if (rbtnEngenharia.isSelected()) {
                    (new AnaliseCustoGerencialDAO()).insertAlbTabelaPrecoAprov(codItem, grade, (BigDecimal) valorItem.get(codItem), valorAlterado, tabela, (new AnaliseCustoGerencialDAO()).buscaItemDesc(codItem, sysVariaveis.getCodEmpresa())[0]);
                } else {
                    (new AnaliseCustoGerencialTblCustoDAO()).insertAlbTabelaPrecoAprov(codItem, grade, (BigDecimal) valorItem.get(codItem), valorAlterado, tabela, (new AnaliseCustoGerencialTblCustoDAO()).buscaItemDesc(codItem, sysVariaveis.getCodEmpresa())[0]);
                }
            } catch (Exception ex) {
                Logger.getLogger(SGER004scrAnaliseCustoGerencial.class
                        .getName()).log(Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_btnAlteraValorActionPerformed

    private void cbxValorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxValorActionPerformed
        btnProcessar.setEnabled(false);
        // 3 - Custo Gerencial
        if (cbxValor.getSelectedIndex() == 3) {
            cbxVersoes.setVisible(true);
            lblVersao.setVisible(true);
            btnProcessar.setEnabled(true);
        } else {
            cbxVersoes.setVisible(false);
            lblVersao.setVisible(false);
            thr = new Thread(new thrAnaliseCustoGerencial(getParent(), this, dmtGrupos, dtm, treeComponItem, txtCodigo.getText().trim(), grade1, grade2, grade3, grade4, grade5, false, cbxValor.getSelectedIndex(), cbxVersoes.getSelectedItem().toString(),rbtnEngenharia.isSelected()));
            thr.start();
        }
        repaint();
    }//GEN-LAST:event_cbxValorActionPerformed

    private void btnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintActionPerformed
        SGER004s04AnaliseCustoGerencialPrint scr = new SGER004s04AnaliseCustoGerencialPrint(txtCodigo.getText(), grade1, grade2, grade3, grade4, grade5, cbxValor.getSelectedIndex());
        getParent().add(scr);
        scr.setVisible(true);
        scr.toFront();

    }//GEN-LAST:event_btnPrintActionPerformed

    private void cbxVersoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxVersoesActionPerformed
        /*thr = new Thread(new thrAnaliseCustoGerencial(getParent(), this, dmtGrupos, dtm, treeComponItem, txtCodigo.getText().trim(), grade1, grade2, grade3, grade4, grade5, false, cbxValor.getSelectedIndex(), cbxVersoes.getSelectedItem().toString()));
         thr.start();*/
    }//GEN-LAST:event_cbxVersoesActionPerformed

    private void rbtnCustosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbtnCustosActionPerformed
    }//GEN-LAST:event_rbtnCustosActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlteraValor;
    private javax.swing.JButton btnGrade;
    private javax.swing.JButton btnItem;
    private javax.swing.JButton btnPrint;
    private javax.swing.JButton btnProcessar;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JComboBox cbxValor;
    private javax.swing.JComboBox cbxVersoes;
    private javax.swing.ButtonGroup grpEstrut;
    private javax.swing.ButtonGroup grpValor;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblVersao;
    private javax.swing.JRadioButton rbtnCustos;
    private javax.swing.JRadioButton rbtnEngenharia;
    private javax.swing.JTable tblItensCompon;
    private javax.swing.JTree treeComponItem;
    private javax.swing.JTextField txtCodItem;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtData;
    private javax.swing.JTextField txtDesc;
    private javax.swing.JTextField txtDesc2;
    private javax.swing.JTextField txtMarkup;
    private javax.swing.JTextField txtQtd;
    private javax.swing.JTextField txtVrFinal;
    private javax.swing.JTextField txtVrTotal;
    private javax.swing.JTextField txtVrUnit;
    // End of variables declaration//GEN-END:variables

    public Object recuperaArvore(MouseEvent evt) {

        TreePath tp = treeComponItem.getPathForLocation(evt.getX(), evt.getY());
        if (tp != null) {
            Object obj = tp.getPath()[tp.getPathCount() - 1];
            if (obj instanceof AnaliseCustoGerencialTree) {
                ObjetoDoNo = ((AnaliseCustoGerencialTree) obj).getObjeto();
            } else {
                ObjetoDoNo = obj;
            }
        }
        return ObjetoDoNo;
    }

    private void atualizarTabelaComponentes(AnaliseCustoGerencial itemCusto) {
        /*
         if (linha.indexOf("]") > 0) {
         cod_item = linha.split("]")[1].split("_")[0].replace(" ", "");
         } else {
         if (dao.utilizaGrades(codItem)) {
         cod_item = linha.split("_")[0];
         } else {
         cod_item = linha.split(" ")[0];
         }
         }
         */
        if (!itemCusto.getCodItemCompon().equals(codItem)) {
            if (rbtnEngenharia.isSelected()) {
                if ((new AnaliseCustoGerencialDAO()).IES_TIP_ITEM(itemCusto.getCodItemCompon()).equals("C")) {
                    dto = (new AnaliseCustoGerencialDAO()).selectCompon(itemCusto.getCodItemCompon(), itemCusto.getQtdNecessaria());
                } else {
                    dto = (new AnaliseCustoGerencialDAO()).selectCompon(itemCusto.getCodItemCompon());
                }
            } else {
                if ((new AnaliseCustoGerencialTblCustoDAO()).IES_TIP_ITEM(itemCusto.getCodItemCompon()).equals("C")) {
                    dto = (new AnaliseCustoGerencialTblCustoDAO()).selectCompon(itemCusto.getCodItemCompon(), itemCusto.getQtdNecessaria());
                } else {
                    dto = (new AnaliseCustoGerencialTblCustoDAO()).selectCompon(itemCusto.getCodItemCompon());
                }
            }


            txtQtd.setText(dto.getQtdNecessaria() == null ? "" : dto.getQtdNecessaria().setScale(6, BigDecimal.ROUND_UP).toString());
            txtDesc2.setText(dto.getDescItem() == null ? "" : dto.getDescItem());
            txtCodItem.setText(dto.getCodItemCompon() == null ? "" : dto.getCodItemCompon());
            txtVrUnit.setText(dto.getVr_unit() == null ? "" : dto.getVr_unit().setScale(6, BigDecimal.ROUND_UP).toString());
            txtVrTotal.setText(dto.getVr_total()== null ? "" : dto.getVr_total().setScale(4, BigDecimal.ROUND_UP).toString());
            txtVrFinal.setText(dto.getVr_final() == null ? "" : dto.getVr_final().setScale(2, BigDecimal.ROUND_UP).toString());
            txtMarkup.setText(dto.getMarkup() == null ? "" : String.valueOf(dto.getMarkup()));
            txtData.setText(dto.getDataRef() == null ? "" : dto.getDataRef().substring(4, 6) + "/" + dto.getDataRef().substring(0, 4));
        } else {
            String vr;
            String minData;
            if (rbtnEngenharia.isSelected()) {
                vr = (new AnaliseCustoGerencialDAO()).sumItemPai_path("_" + txtCodigo.getText()).setScale(2, BigDecimal.ROUND_UP).toString();
                minData = (new AnaliseCustoGerencialDAO()).minDataRef();
            } else {
                vr = (new AnaliseCustoGerencialTblCustoDAO()).sumItemPai_path("_" + txtCodigo.getText()).setScale(2, BigDecimal.ROUND_UP).toString();
                minData = (new AnaliseCustoGerencialTblCustoDAO()).minDataRef();
            }
            txtQtd.setText("1");
            txtDesc2.setText(txtDesc.getText());
            txtCodItem.setText(txtCodigo.getText());
            txtVrUnit.setText(vr);
            txtVrTotal.setText(vr);
            txtVrFinal.setText(vr);
            txtMarkup.setText("1");
            txtData.setText(minData.substring(4, 6) + "/" + minData.substring(0, 4));
        }
    }

    private void atualizarjtable(AnaliseCustoGerencial itemCusto) {
        String cod_item;
        modelo.setRowCount(0);
        /*
         if (itemCusto instanceof AnaliseCustoGerencial) {
         cod_item = ((AnaliseCustoGerencial) itemCusto).getCodItemCompon();
         listDTO = dao.selectComponList_path(((AnaliseCustoGerencial)itemCusto).getLinkPai() + "_" + cod_item.trim());
         }
         if (itemCusto instanceof AnaliseCustoGerencialTree) {
         cod_item = ((AnaliseCustoGerencialTree) itemCusto).toString();
         //listDTO = dao.selectComponList_path(itemCusto.getLinkPai() + "_" + cod_item.trim());
         }
         */
        if (itemCusto.getLinkPai().equals("")) {
            cod_item = itemCusto.getCodItem();
        } else {
            cod_item = itemCusto.getCodItemCompon();
        }
        if (rbtnEngenharia.isSelected()) {
            listDTO = (new AnaliseCustoGerencialDAO()).selectComponList_path(itemCusto.getLinkPai() + "_" + cod_item.trim());
        } else {
            listDTO = (new AnaliseCustoGerencialTblCustoDAO()).selectComponList_path(itemCusto.getLinkPai() + "_" + cod_item.trim());
        }


        for (int i = 0; i < listDTO.size(); i++) {
            dto = listDTO.get(i);
            modelo.addRow(new Object[]{
                dto.getCodItemCompon(), dto.getDescItem(), dto.getQtdNecessaria(), 
                dto.getVr_unit().setScale(6, RoundingMode.UP), dto.getVr_total().setScale(2, BigDecimal.ROUND_UP), 
                dto.getMarkup(), dto.getVr_final().setScale(2, BigDecimal.ROUND_UP), 
                dto.getDataRef().substring(4, 6) + "/" + dto.getDataRef().substring(0, 4),
                dto
            });
        }
    }

    public void btn(boolean executa) {
        boolean utilizaGrade;
        if (executa) {
            if (rbtnEngenharia.isSelected()) {
                utilizaGrade = (new AnaliseCustoGerencialDAO()).utilizaGrades(txtCodigo.getText());
            } else {
                utilizaGrade = (new AnaliseCustoGerencialTblCustoDAO()).utilizaGrades(txtCodigo.getText());
            }

            btnGrade.setEnabled(utilizaGrade);
            btnProcessar.setEnabled(!utilizaGrade);
            btnRefresh.setEnabled(!utilizaGrade);
            if (utilizaGrade) {
                btnGrade.doClick();
            } else {
                grade1 = " ";
                grade2 = " ";
                grade3 = " ";
                grade4 = " ";
                grade5 = " ";
            }
        } else {
            btnGrade.setEnabled(true);
            btnProcessar.setEnabled(true);
            btnRefresh.setEnabled(true);
        }
    }

    public void processar() {
        btnProcessar.doClick();
        btnProcessar.requestFocus();
    }

    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof Integer) {
            if ((Integer) arg == 100) {
                thr.stop();
            }
        }
    }

    public void setDescricao() {
        txtCodigo.setText(txtCodigo.getText().toUpperCase().trim());
        if (!txtCodigo.getText().equals("")) {
            if (rbtnEngenharia.isSelected()) {
                txtDesc.setText((new AnaliseCustoGerencialDAO()).codItem(txtCodigo.getText()));
            } else {
                txtDesc.setText((new AnaliseCustoGerencialTblCustoDAO()).codItem(txtCodigo.getText()));
            }

            setCodItem(txtCodigo.getText());
        }
    }
}
