/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

 /*
 * SVEN025scrAprovacaoTabelaPreco.java
 *
 * Created on 10/04/2012, 12:09:53
 */
package Screen.Vendas;

import API.sysVariaveis;
import Screen.Gerencial.SGER004scrAnaliseCustoGerencial;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dao.AlbTabelaPrecoAprovDAO;
import br.com.alberflex.model.dao.AlbTabelaPrecoHDAO;
import br.com.alberflex.model.dao.AlbTabelaPrecoReprovDAO;
import br.com.alberflex.model.dao.AnaliseCustoGerencialDAO;
import br.com.alberflex.model.dao.MoedaDAO;
import br.com.alberflex.model.dto.AlbTabelaPrecoAprov;
import br.com.alberflex.model.dto.AlbTabelaPrecoH;
import br.com.alberflex.model.dto.AlbTabelaPrecoReprov;
import br.com.alberflex.model.exception.NegocioException;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.KeyEvent;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;
import org.apache.batik.dom.util.HashTable;
import util.Data;
import util.FormatarNumero;

/**
 *
 * @author ddalalibera
 */
public class SVEN025scrAprovacaoTabelaPreco extends javax.swing.JInternalFrame {

    HashTable moeda = (new MoedaDAO()).getListaAbrev();
    FormatarNumero fmt = new FormatarNumero();
    Data data = new Data();
    DefaultTableModel modelo;
    DefaultTableModel dtmSimilares;
    DefaultTableModel dtmHistorico;
    DefaultTableModel dtmReprovados; // Vinicius Bignardi 01/12/2020 - #51739
    private TableColumnModel colunaModelo;
    DefaultTableCellRenderer direta = new DefaultTableCellRenderer();
    DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
    boolean selecionados;

    /**
     * Creates new form SVEN025scrAprovacaoTabelaPreco
     */
    public SVEN025scrAprovacaoTabelaPreco() {
        initComponents();
        selecionados = false;

        txtDescricao.setLineWrap(true);

        modelo = (DefaultTableModel) tblPrecos.getModel();
        tblPrecos.getTableHeader().setBackground(new Color(208, 224, 246));
        tblPrecos.setBackground(Color.white);

        // Colunas
        //*********************************************************
        colunaModelo = tblPrecos.getColumnModel();
        colunaModelo.getColumn(0).setPreferredWidth(20);

        colunaModelo.getColumn(1).setPreferredWidth(110);
        colunaModelo.getColumn(2).setPreferredWidth(60);
        colunaModelo.getColumn(3).setPreferredWidth(60);
        colunaModelo.getColumn(4).setPreferredWidth(60);
        colunaModelo.getColumn(5).setPreferredWidth(60);
        colunaModelo.getColumn(6).setPreferredWidth(60);

        centro.setHorizontalAlignment(SwingConstants.CENTER);
        colunaModelo.getColumn(7).setPreferredWidth(60);
        tblPrecos.getColumnModel().getColumn(7).setCellRenderer(centro);

        colunaModelo.getColumn(8).setPreferredWidth(150);
        colunaModelo.getColumn(9).setPreferredWidth(150);

        colunaModelo.getColumn(10).setPreferredWidth(90);

        colunaModelo.getColumn(11).setPreferredWidth(350);
        colunaModelo.getColumn(12).setPreferredWidth(100);
        colunaModelo.getColumn(13).setPreferredWidth(90);
        colunaModelo.getColumn(14).setPreferredWidth(90);
        colunaModelo.getColumn(15).setPreferredWidth(0);
        colunaModelo.getColumn(15).setMaxWidth(0);

        direta.setHorizontalAlignment(SwingConstants.RIGHT);
        tblPrecos.getColumnModel().getColumn(8).setCellRenderer(direta);
        tblPrecos.getColumnModel().getColumn(9).setCellRenderer(direta);
        tblPrecos.getColumnModel().getColumn(10).setCellRenderer(direta);
        //************************************************************

        dtmHistorico = (DefaultTableModel) tblHistorico.getModel();
        tblHistorico.getColumnModel().getColumn(2).setCellRenderer(direta);

        dtmSimilares = (DefaultTableModel) tblSimilares.getModel();
        /*
         colunaSim = tblSimilares.getColumnModel();
         colunaSim.getColumn(1).setPreferredWidth(110);
         colunaSim.getColumn(2).setPreferredWidth(60);
         colunaSim.getColumn(3).setPreferredWidth(60);
         colunaModelo.getColumn(4).setPreferredWidth(60);
         colunaModelo.getColumn(5).setPreferredWidth(60);
         colunaModelo.getColumn(6).setPreferredWidth(60);
         */
        
        // Vinicius Bignardi 01/12/2020 - #51739
        dtmReprovados = (DefaultTableModel) tblReprovados.getModel();
        tblReprovados.getColumnModel().getColumn(2).setCellRenderer(direta);
        
        //**************************
        jButton1.setEnabled(sysVariaveis.getUserGrant("TABPRECOAPROV") > 8);
        buttonAprov.setEnabled(sysVariaveis.getUserGrant("TABPRECOAPROV") > 8);
        try {
            tabela(false);
        } catch (NegocioException ex) {
            Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        //*****************
        
        // Cabeçalho de checkbox
        /* Retirado por icorrea - 02/03/2018
        colunaModelo.getColumn(0).setHeaderRenderer(new APICheckBoxTableHeader(new ItemListener() {
        public void itemStateChanged(ItemEvent e) {
        Object source = e.getSource();
        if (source instanceof AbstractButton == false) {
        return;
        }
        boolean check = e.getStateChange() == ItemEvent.SELECTED;
        int coluna = 0;
        for (int i = 0; i < tblPrecos.getRowCount(); i++) {
        tblPrecos.setValueAt(new Boolean(check), i, coluna);
        }
        }
        }));*/
    }
    
    public void tabela(boolean aprov) throws NegocioException {
        HashTable moeda = (new MoedaDAO()).getListaAbrev();
        FormatarNumero fmt = new FormatarNumero();
        AlbTabelaPrecoAprov dto = new AlbTabelaPrecoAprov();
        AlbTabelaPrecoAprovDAO tabelaDAO = new AlbTabelaPrecoAprovDAO();
        List<AlbTabelaPrecoAprov> listTabelaPreco = new LinkedList<AlbTabelaPrecoAprov>();

        listTabelaPreco = tabelaDAO.tabelaPreco();

        modelo.setRowCount(0);

        for (int i = 0; i < listTabelaPreco.size(); i++) {
            dto = listTabelaPreco.get(i);
            modelo.addRow(new Object[]{
                aprov,
                dto.getItem(),
                dto.getItem().substring(0, 2).equals("PE") ? dto.getGradeEsp1() : dto.getGrade1(),
                dto.getItem().substring(0, 2).equals("PE") ? dto.getGradeEsp2() : dto.getGrade2(),
                dto.getItem().substring(0, 2).equals("PE") ? dto.getGradeEsp3() : dto.getGrade3(),
                dto.getItem().substring(0, 2).equals("PE") ? dto.getGradeEsp4() : dto.getGrade4(),
                dto.getItem().substring(0, 2).equals("PE") ? dto.getGradeEsp5() : dto.getGrade5(),
                dto.getTabela(),
                moeda.get(dto.getMoeda()) + fmt.getValor(dto.getValAnt().setScale(2), "###,##0.00"),
                moeda.get(dto.getMoedaNovo()) + fmt.getValor(dto.getValNovoIpi().setScale(2), "###,##0.00"),
                dto.getPercentual() == null ? " " : dto.getPercentual() + "%",
                dto.getDescricao(),
                dto.getUsuario(),
                (new Data()).getData(dto.getData().getTime(), "dd/MM/yyyy"),
                dto.getSisGerador(),
                dto
            });
        }

        if (tblPrecos.getRowCount() > 0) {
            tblPrecos.setRowSelectionInterval(0, 0);
        }
        if (modelo.getRowCount() > 0) {
            CarregarHistorico();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPrecos = new javax.swing.JTable(){

            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    if (vColIndex>1 && vColIndex<7) {
                        //Coloca em vermelho item especial
                        String texto = String.valueOf(vColIndex-1);
                        if ( ((AlbTabelaPrecoAprov)getValueAt(rowIndex, getColumnCount()-1)).getEspeciais().contains(texto) ) {
                            c.setForeground(Color.RED);
                        } else {
                            c.setForeground(Color.BLACK);
                        }
                    }else{
                        c.setForeground(Color.BLACK);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }
        }
        ;
        jPanel2 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        buttonAprov = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        btnReprov = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtDescricao = new javax.swing.JTextArea();
        jTabbedPane3 = new javax.swing.JTabbedPane();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblHistorico = new javax.swing.JTable();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblSimilares = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblReprovados = new javax.swing.JTable();
        txtPreco = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setClosable(true);
        setTitle("SVEN025 - Aprovação de Preços");
        setMaximumSize(new java.awt.Dimension(752, 440));
        setMinimumSize(new java.awt.Dimension(752, 440));
        setPreferredSize(new java.awt.Dimension(752, 440));
        setVisible(true);
        addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                formKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                formKeyReleased(evt);
            }
        });

        jPanel4.setLayout(null);

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(new java.awt.BorderLayout());

        tblPrecos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblPrecos.setModel(
            new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{
                    " ", "Item", "Grade 1", "Grade 2", "Grade 3", "Grade 4", "Grade 5", "Tabela", "De", "Para", "Percentual", "Descrição", "Usuario", "Data", "Gerador", " "
                }) {
                    Class[] types = new Class[]{
                        java.lang.Boolean.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class,
                        java.lang.Object.class
                    };
                    boolean[] canEdit = new boolean[]{
                        (sysVariaveis.getUserGrant("TABPRECOAPROV") > 8), false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
                    };

                    public Class getColumnClass(int columnIndex) {
                        return types[columnIndex];
                    }

                    public boolean isCellEditable(int rowIndex, int columnIndex) {
                        return canEdit[columnIndex];
                    }
                });
                tblPrecos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
                tblPrecos.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseClicked(java.awt.event.MouseEvent evt) {
                        tblPrecosMouseClicked(evt);
                    }
                });
                tblPrecos.addKeyListener(new java.awt.event.KeyAdapter() {
                    public void keyPressed(java.awt.event.KeyEvent evt) {
                        tblPrecosKeyPressed(evt);
                    }
                    public void keyReleased(java.awt.event.KeyEvent evt) {
                        tblPrecosKeyReleased(evt);
                    }
                    public void keyTyped(java.awt.event.KeyEvent evt) {
                        tblPrecosKeyTyped(evt);
                    }
                });
                jScrollPane1.setViewportView(tblPrecos);

                jPanel1.add(jScrollPane1, java.awt.BorderLayout.CENTER);

                jPanel4.add(jPanel1);
                jPanel1.setBounds(0, 50, 900, 230);

                jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
                jPanel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                jPanel2.setLayout(null);

                jButton1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
                jButton1.setText("Atualizar");
                jButton1.setContentAreaFilled(false);
                jButton1.setMargin(new java.awt.Insets(0, 0, 0, 0));
                jButton1.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        jButton1ActionPerformed(evt);
                    }
                });
                jPanel2.add(jButton1);
                jButton1.setBounds(600, 5, 130, 40);

                buttonAprov.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                buttonAprov.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
                buttonAprov.setText("Aprovar");
                buttonAprov.setAlignmentY(0.0F);
                buttonAprov.setContentAreaFilled(false);
                buttonAprov.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
                buttonAprov.setMargin(new java.awt.Insets(0, 0, 0, 0));
                buttonAprov.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        buttonAprovActionPerformed(evt);
                    }
                });
                jPanel2.add(buttonAprov);
                buttonAprov.setBounds(10, 5, 120, 40);

                jButton2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/Log Out.png"))); // NOI18N
                jButton2.setText("Sair Sem Gravar");
                jButton2.setContentAreaFilled(false);
                jButton2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
                jButton2.setMargin(new java.awt.Insets(0, 0, 0, 0));
                jButton2.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        jButton2ActionPerformed(evt);
                    }
                });
                jPanel2.add(jButton2);
                jButton2.setBounds(730, 5, 160, 40);

                btnReprov.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                btnReprov.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
                btnReprov.setText("Reprovar");
                btnReprov.setAlignmentY(0.0F);
                btnReprov.setContentAreaFilled(false);
                btnReprov.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
                btnReprov.setMargin(new java.awt.Insets(0, 0, 0, 0));
                btnReprov.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        btnReprovActionPerformed(evt);
                    }
                });
                jPanel2.add(btnReprov);
                btnReprov.setBounds(130, 5, 120, 40);

                jPanel4.add(jPanel2);
                jPanel2.setBounds(0, 0, 900, 50);

                jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
                jPanel3.setLayout(null);

                jLabel1.setText("Item");
                jPanel3.add(jLabel1);
                jLabel1.setBounds(640, 5, 130, 16);

                txtDescricao.setEditable(false);
                txtDescricao.setColumns(20);
                txtDescricao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                txtDescricao.setRows(5);
                txtDescricao.setWrapStyleWord(true);
                txtDescricao.setMaximumSize(new java.awt.Dimension(224, 74));
                jScrollPane3.setViewportView(txtDescricao);

                jPanel3.add(jScrollPane3);
                jScrollPane3.setBounds(636, 20, 260, 120);

                jTabbedPane3.setBackground(new java.awt.Color(204, 204, 204));
                jTabbedPane3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

                jPanel5.setLayout(null);

                tblHistorico.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                tblHistorico.setModel(new javax.swing.table.DefaultTableModel(
                    new Object [][] {

                    },
                    new String [] {
                        "Data", "Tabela", "Valor", "Usuário", "Aprovador", "Aprovação"
                    }
                ) {
                    Class[] types = new Class [] {
                        java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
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
                tblHistorico.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
                jScrollPane2.setViewportView(tblHistorico);
                if (tblHistorico.getColumnModel().getColumnCount() > 0) {
                    tblHistorico.getColumnModel().getColumn(0).setPreferredWidth(90);
                    tblHistorico.getColumnModel().getColumn(1).setPreferredWidth(60);
                    tblHistorico.getColumnModel().getColumn(3).setPreferredWidth(120);
                    tblHistorico.getColumnModel().getColumn(4).setPreferredWidth(120);
                    tblHistorico.getColumnModel().getColumn(5).setPreferredWidth(100);
                }

                jPanel5.add(jScrollPane2);
                jScrollPane2.setBounds(0, 0, 600, 160);

                jTabbedPane3.addTab("Histórico", jPanel5);

                tblSimilares.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                tblSimilares.setModel(new javax.swing.table.DefaultTableModel(
                    new Object [][] {

                    },
                    new String [] {
                        "Código", "Grade 1", "Grade 2", "Grade 3", "Grade 4", "Grade 5", "Valor"
                    }
                ) {
                    boolean[] canEdit = new boolean [] {
                        false, false, false, false, false, false, false
                    };

                    public boolean isCellEditable(int rowIndex, int columnIndex) {
                        return canEdit [columnIndex];
                    }
                });
                jScrollPane5.setViewportView(tblSimilares);
                if (tblSimilares.getColumnModel().getColumnCount() > 0) {
                    tblSimilares.getColumnModel().getColumn(0).setMinWidth(50);
                    tblSimilares.getColumnModel().getColumn(0).setPreferredWidth(110);
                    tblSimilares.getColumnModel().getColumn(0).setMaxWidth(200);
                    tblSimilares.getColumnModel().getColumn(1).setMinWidth(40);
                    tblSimilares.getColumnModel().getColumn(1).setPreferredWidth(60);
                    tblSimilares.getColumnModel().getColumn(1).setMaxWidth(100);
                    tblSimilares.getColumnModel().getColumn(2).setMinWidth(40);
                    tblSimilares.getColumnModel().getColumn(2).setPreferredWidth(60);
                    tblSimilares.getColumnModel().getColumn(2).setMaxWidth(100);
                    tblSimilares.getColumnModel().getColumn(3).setMinWidth(40);
                    tblSimilares.getColumnModel().getColumn(3).setPreferredWidth(60);
                    tblSimilares.getColumnModel().getColumn(3).setMaxWidth(100);
                    tblSimilares.getColumnModel().getColumn(4).setMinWidth(40);
                    tblSimilares.getColumnModel().getColumn(4).setPreferredWidth(60);
                    tblSimilares.getColumnModel().getColumn(4).setMaxWidth(100);
                    tblSimilares.getColumnModel().getColumn(5).setMinWidth(40);
                    tblSimilares.getColumnModel().getColumn(5).setPreferredWidth(60);
                    tblSimilares.getColumnModel().getColumn(5).setMaxWidth(100);
                    tblSimilares.getColumnModel().getColumn(6).setMinWidth(60);
                    tblSimilares.getColumnModel().getColumn(6).setPreferredWidth(110);
                    tblSimilares.getColumnModel().getColumn(6).setMaxWidth(200);
                }

                jTabbedPane3.addTab("Similares", jScrollPane5);

                tblReprovados.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                tblReprovados.setModel(new javax.swing.table.DefaultTableModel(
                    new Object [][] {

                    },
                    new String [] {
                        "Item", "Tabela", "Valor", "Usuário", "Reprovador", "Reprovação"
                    }
                ) {
                    Class[] types = new Class [] {
                        java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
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
                tblReprovados.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
                jScrollPane4.setViewportView(tblReprovados);
                if (tblReprovados.getColumnModel().getColumnCount() > 0) {
                    tblReprovados.getColumnModel().getColumn(0).setPreferredWidth(90);
                    tblReprovados.getColumnModel().getColumn(1).setPreferredWidth(60);
                    tblReprovados.getColumnModel().getColumn(3).setPreferredWidth(120);
                    tblReprovados.getColumnModel().getColumn(4).setPreferredWidth(120);
                    tblReprovados.getColumnModel().getColumn(5).setPreferredWidth(100);
                }

                jTabbedPane3.addTab("Reprovados", jScrollPane4);

                jPanel3.add(jTabbedPane3);
                jTabbedPane3.setBounds(0, 0, 630, 190);

                txtPreco.setEditable(false);
                txtPreco.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
                txtPreco.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
                txtPreco.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        txtPrecoActionPerformed(evt);
                    }
                });
                jPanel3.add(txtPreco);
                txtPreco.setBounds(770, 150, 100, 22);

                jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
                jButton3.setContentAreaFilled(false);
                jButton3.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        jButton3ActionPerformed(evt);
                    }
                });
                jPanel3.add(jButton3);
                jButton3.setBounds(870, 150, 20, 20);

                jLabel2.setText("Preço calculado:");
                jPanel3.add(jLabel2);
                jLabel2.setBounds(640, 150, 100, 20);

                jPanel4.add(jPanel3);
                jPanel3.setBounds(0, 280, 900, 190);

                getContentPane().add(jPanel4, java.awt.BorderLayout.CENTER);

                setBounds(0, 0, 913, 502);
            }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            tabela(false);
        } catch (NegocioException ex) {
            Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void CarregarHistorico() throws NegocioException {
        try {
            setCursor(new Cursor(Cursor.WAIT_CURSOR));
            boolean statusLinha = (Boolean) tblPrecos.getValueAt(tblPrecos.getSelectedRow(), 0);
            if (statusLinha) {
                tblPrecos.setValueAt(false, tblPrecos.getSelectedRow(), 0);
            }
            List<AlbTabelaPrecoAprov> listTabelaSimilares = new LinkedList<AlbTabelaPrecoAprov>();
            AlbTabelaPrecoAprov dto = new AlbTabelaPrecoAprov();
            AlbTabelaPrecoAprovDAO tabelaDAO = new AlbTabelaPrecoAprovDAO();
            List<AlbTabelaPrecoH> listaHist = new LinkedList<AlbTabelaPrecoH>();
            AlbTabelaPrecoH tabH;
            AlbTabelaPrecoAprov tabTmp = (AlbTabelaPrecoAprov) tblPrecos.getValueAt(tblPrecos.getSelectedRow(), tblPrecos.getColumnCount() - 1);
            listaHist = (new AlbTabelaPrecoHDAO()).getHistorico(
                    tabTmp.getItem(),
                    tabTmp.getGrade1(),
                    tabTmp.getGrade2(),
                    tabTmp.getGrade3(),
                    tabTmp.getGrade4(),
                    tabTmp.getGrade5());
            
            dtmHistorico.setRowCount(0);
            dtmSimilares.setRowCount(0);
            dtmReprovados.setRowCount(0); // Vinicius Bignardi 01/12/2020 - #51739
            
            for (int i = 0; i < listaHist.size(); i++) {
                tabH = new AlbTabelaPrecoH();
                tabH = listaHist.get(i);
                
                dtmHistorico.addRow(new Object[]{
                    data.getData(tabH.getData().getTime(), "dd/MM/yyyy"),
                    tabH.getTabela(),
                    moeda.get(tabH.getCodMoeda()) + fmt.getValor(tabH.getValor_ipi().setScale(2), "###,##0.00"),
                    tabH.getUsuario().trim(),
                    tabH.getAprovador() == null ? " " : tabH.getAprovador(),
                    tabH.getAprovacao() == null ? " " : data.getData(tabH.getAprovacao().getTime(), "dd/MM/yyyy")
                });
            }
            
            // Vinicius Bignardi 01/12/2020 - #51739
            List<AlbTabelaPrecoReprov> listReprov = new LinkedList<AlbTabelaPrecoReprov>();
            AlbTabelaPrecoReprov tabReprov = new AlbTabelaPrecoReprov();
            AlbTabelaPrecoAprov tabAprov = (AlbTabelaPrecoAprov) tblPrecos.getValueAt(tblPrecos.getSelectedRow(), tblPrecos.getColumnCount() - 1);
            listReprov = (new AlbTabelaPrecoReprovDAO()).listarReprovados(
                    tabAprov.getItem(),
                    tabAprov.getGrade1(),
                    tabAprov.getGrade2(),
                    tabAprov.getGrade3(),
                    tabAprov.getGrade4(),
                    tabAprov.getGrade5(),
                    tabAprov.getTabela());
            
            for (int i = 0; i < listReprov.size(); i++) {
                tabReprov = listReprov.get(i);
                
                dtmReprovados.addRow(new Object[]{
                    tabReprov.getItem().trim(),
                    tabReprov.getTabela(),
                    tabAprov.getValNovo(),
                    tabAprov.getUsuario().trim(),
                    tabReprov.getReprovador()== null ? " " : tabReprov.getReprovador(),
                    tabReprov.getReprovacao()== null ? " " : data.getData(tabReprov.getReprovacao().getTime(), "dd/MM/yyyy")
                });
            }
            
            txtDescricao.setText(((AlbTabelaPrecoAprov) tblPrecos.getValueAt(tblPrecos.getSelectedRow(), tblPrecos.getColumnCount() - 1)).getDescricao());
            
            List<Integer> numGrades = new ArrayList<Integer>();
            
            numGrades = tabelaDAO.numGrades(tabTmp.getCodigoSimilar());
            
            List<String> grades = new ArrayList<String>();
            grades.add(tabTmp.getGrade1());
            grades.add(tabTmp.getGrade2());
            grades.add(tabTmp.getGrade3());
            grades.add(tabTmp.getGrade4());
            grades.add(tabTmp.getGrade5());
            
            List<String> gradesPadrao = tabelaDAO.grades(numGrades, grades, tabTmp.getEspeciais());
            
            listTabelaSimilares = tabelaDAO.tabelaSimilares(tabTmp.getCodigoSimilar(), tabTmp.getTabela(), gradesPadrao, tabTmp.getEspeciais());
            
            for (int i = 0; i < listTabelaSimilares.size(); i++) {
                dto = listTabelaSimilares.get(i);
                dtmSimilares.addRow(new Object[]{
                    dto.getItem(),
                    dto.getGrade1(),
                    dto.getGrade2(),
                    dto.getGrade3(),
                    dto.getGrade4(),
                    dto.getGrade5(),
                    moeda.get(dto.getMoedaNovo()) + fmt.getValor(dto.getValNovo().setScale(2), "###,##0.00")
                });
            }
            
            carregarValorEstrutura();
            setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            if (statusLinha) {
                tblPrecos.setValueAt(true, tblPrecos.getSelectedRow(), 0);
            }
        } catch (NegocioException ex) {
            Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
            throw new NegocioException("Erro ao carregar histórico: " + ex.getMessage());
        }
    }

    private void selecionarTodos() {
        selecionados = !selecionados;
        for (int i = 0; i < tblPrecos.getRowCount(); i++) {
            tblPrecos.setValueAt(selecionados, i, 0);
        }

    }

    private void buttonAprovActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonAprovActionPerformed

        if (sysVariaveis.getUserGrant("TABPRECOAPROV", "I")) {
            try {
                AlbTabelaPrecoAprovDAO tabelaDAO = new AlbTabelaPrecoAprovDAO();
                AlbTabelaPrecoAprov tabAprov = new AlbTabelaPrecoAprov();
                
                for (int i = 0; i < tblPrecos.getRowCount(); i++) {
                    if ((Boolean) tblPrecos.getValueAt(i, 0)) {
                        tabAprov = (AlbTabelaPrecoAprov) tblPrecos.getValueAt(i, tblPrecos.getColumnCount() - 1);
                        tabAprov.setAprovador(sysVariaveis.getUser());
                        tabelaDAO.AtualizarTabela(tabAprov);
                    }
                }
                tabela(false);
            } catch (NegocioException ex) {
                Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "NÃO POSSUI PERMISSÃO PARA ISSO");
        }
        dtmHistorico.setRowCount(0);
    }//GEN-LAST:event_buttonAprovActionPerformed

    private void tblPrecosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPrecosMouseClicked
        try {
            CarregarHistorico();
        } catch (NegocioException ex) {
            Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Erro ao carregar histórico: " + ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tblPrecosMouseClicked

    private void tblPrecosKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tblPrecosKeyPressed
        try {
            CarregarHistorico();
            if ( evt.getKeyCode()== KeyEvent.VK_F12) {
                selecionarTodos();
            }
        } catch (NegocioException ex) {
            Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Erro ao carregar histórico: " + ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_tblPrecosKeyPressed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (JOptionPane.showConfirmDialog(null, "Confirma Saída?", "Sair SEM GRAVAR", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION) {
            dispose();
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txtPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPrecoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPrecoActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        SGER004scrAnaliseCustoGerencial scr = new SGER004scrAnaliseCustoGerencial();
        scr.setVisible(true);
        getParent().add(scr);
        scr.toFront();

        AlbTabelaPrecoAprov tabTmp = (AlbTabelaPrecoAprov) tblPrecos.getValueAt(tblPrecos.getSelectedRow(), tblPrecos.getColumnCount() - 1);

        scr.setTxtCodigo(tabTmp.getItem().trim());
        scr.setGrade1(tabTmp.getGrade1().trim());
        scr.setGrade2(tabTmp.getGrade2().trim());
        scr.setGrade3(tabTmp.getGrade3().trim());
        scr.setGrade4(tabTmp.getGrade4().trim());
        scr.setGrade5(tabTmp.getGrade5().trim());

        scr.btn(false);
        scr.setCbxValor(2);

        scr.setDescricao();

        scr.processar();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void formKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_formKeyReleased
        
    }//GEN-LAST:event_formKeyReleased

    private void formKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_formKeyPressed
       
    }//GEN-LAST:event_formKeyPressed

    private void tblPrecosKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tblPrecosKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tblPrecosKeyReleased

    private void tblPrecosKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tblPrecosKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_tblPrecosKeyTyped

    // Adicionado opção de reprova do preço - Vinicius Bignardi 01/12/2020 - #51739 
    private void btnReprovActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReprovActionPerformed
        if (sysVariaveis.getUserGrant("TABPRECOAPROV", "I")) {
            if (JOptionPane.showConfirmDialog(null, "Confirmar reprovação?", "Atenção!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION) {
                AlbTabelaPrecoAprovDAO dao = new AlbTabelaPrecoAprovDAO();
                AlbTabelaPrecoReprovDAO daoReprov = new AlbTabelaPrecoReprovDAO();
                AlbTabelaPrecoAprov dtoAprov = new AlbTabelaPrecoAprov();
                AlbTabelaPrecoReprov dtoReprov = new AlbTabelaPrecoReprov();
                Connection con = DataBase.getConexao();
                boolean continuar = false;
                try {
                    con.setAutoCommit(false);
                    continuar = true;
                } catch (SQLException ex) {
                    Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
                }

                if (continuar) {
                    for (int i = 0; i < tblPrecos.getRowCount(); i++) {
                        if ((Boolean) tblPrecos.getValueAt(i, 0)) {
                            dtoAprov = (AlbTabelaPrecoAprov) tblPrecos.getValueAt(i, tblPrecos.getColumnCount() - 1);
                            dtoReprov.setItem(dtoAprov.getItem());
                            dtoReprov.setGrade1(dtoAprov.getGrade1());
                            dtoReprov.setGrade2(dtoAprov.getGrade2());
                            dtoReprov.setGrade3(dtoAprov.getGrade3());
                            dtoReprov.setGrade4(dtoAprov.getGrade4());
                            dtoReprov.setGrade5(dtoAprov.getGrade5());
                            dtoReprov.setMoeda(dtoAprov.getMoeda());
                            dtoReprov.setMoedaNovo(dtoAprov.getMoedaNovo());
                            dtoReprov.setValAnt(dtoAprov.getValAnt());
                            dtoReprov.setValNovo(dtoAprov.getValNovo());
                            dtoReprov.setTabela(dtoAprov.getTabela());
                            dtoReprov.setUsuario(dtoAprov.getUsuario());
                            dtoReprov.setReprovacao(dtoAprov.getAprovacao());
                            dtoReprov.setReprovador(dtoAprov.getAprovador());
                            dtoReprov.setReprovador(sysVariaveis.getUser());
                            try {
                                daoReprov.insertValorTabelaReprov(con, dtoReprov);
                                dao.deleteValorTabelaAprov(con, dtoAprov);
                                con.commit();
                            } catch (Exception ex) {
                                try {
                                    con.rollback();
                                } catch (SQLException ex1) {
                                    Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex1);
                                }
                                Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }
                    }
                }
                try {
                    tabela(false);
                } catch (NegocioException ex) {
                    Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
                }
                try {
                    con.setAutoCommit(true);
                } catch (SQLException ex) {
                    Logger.getLogger(SVEN025scrAprovacaoTabelaPreco.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            dtmReprovados.setRowCount(0);
        } else {
            JOptionPane.showMessageDialog(null, "NÃO POSSUI PERMISSÃO PARA ISSO");
        }
    }//GEN-LAST:event_btnReprovActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnReprov;
    private javax.swing.JButton buttonAprov;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTabbedPane jTabbedPane3;
    private javax.swing.JTable tblHistorico;
    private javax.swing.JTable tblPrecos;
    private javax.swing.JTable tblReprovados;
    private javax.swing.JTable tblSimilares;
    private javax.swing.JTextArea txtDescricao;
    private javax.swing.JTextField txtPreco;
    // End of variables declaration//GEN-END:variables

    private void carregarValorEstrutura() {
        txtPreco.setText("não encontrado");
        if (tblPrecos.getSelectedRow() >= 0) {
            AlbTabelaPrecoAprov tabTmp = (AlbTabelaPrecoAprov) tblPrecos.getValueAt(tblPrecos.getSelectedRow(), tblPrecos.getColumnCount() - 1);
            AnaliseCustoGerencialDAO dao = new AnaliseCustoGerencialDAO();

            dao.listComponItens(tabTmp.getItem(), tabTmp.getGrade1(), tabTmp.getGrade2(), tabTmp.getGrade3(),
                    tabTmp.getGrade4(), tabTmp.getGrade5(), 1, 1, 2, "");

            BigDecimal valorItemTree = dao.sumItemPai_path("_" + tabTmp.getItem().trim());
            if (valorItemTree != null) {
                FormatarNumero fmt = new FormatarNumero();
                txtPreco.setText("R$ " + fmt.getValor(valorItemTree.setScale(2, BigDecimal.ROUND_UP), "###,##0.00").toString());
            }
        }
    }
}
