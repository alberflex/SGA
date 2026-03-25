/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Screen.Financeiro;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dto.AlbGenericoDTO;
import br.com.alberflex.model.dao.AlbVinculoPagamentoDAO;
import br.com.alberflex.model.dto.AlbConsultaOrçamentoForcaVendaDTO;
import br.com.alberflex.model.dto.AlbVinculoPagamentoDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ppereira
 */
public class SFIN004scrVinculoPagamento extends javax.swing.JInternalFrame {

    AlbVinculoPagamentoDAO dao = new AlbVinculoPagamentoDAO();
    DecimalFormat formato = new DecimalFormat("#,##0.00");
    DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

    public SFIN004scrVinculoPagamento() {
        initComponents();
        CorNaLinha();
        CorNaLinha2();
        Date date = new Date();
        TxDataIni.setDate(date);
        TxDataFin.setDate(date);
        txDataPG.setDate(date);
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

    public void CorNaLinha() {
        jtable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                // Object ck = table.getValueAt(row, 4).toString().trim();
//                if (ck.equals("OK")){ 
//                    c1 = new Color(154,255,154); //verde claro
//                    //c2 = new Color(0,110,0);
//                }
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
        jTable1.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                // Object ck = table.getValueAt(row, 4).toString().trim();
//                if (ck.equals("OK")){ 
//                    c1 = new Color(154,255,154); //verde claro
//                    //c2 = new Color(0,110,0);
//                }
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
        //bloqueioBotao(false);
        cursorProcessando();
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                DefaultTableModel model = (DefaultTableModel) jtable.getModel();
                while (model.getRowCount() > 0) {
                    model.removeRow(0);
                }
                BigDecimal totalLiq = BigDecimal.ZERO;
                BigDecimal totalpag = BigDecimal.ZERO;
                BigDecimal totalserv = BigDecimal.ZERO;
                int reg = 0;
                totalReg.setText("");
                totalValLiq.setText("");
                totalValPagto.setText("");
                totalValServ.setText("");
                List<AlbVinculoPagamentoDTO> ListaFOR = new LinkedList<AlbVinculoPagamentoDTO>();
                ListaFOR = dao.Busca(txDocumento.getText(), TxDataIni.getDate(), TxDataFin.getDate(), txTipo.getText(), txRepresentante.getText());
                for (int i = 0; i < ListaFOR.size(); i++) {
                    if (jcOcultar.isSelected() && ListaFOR.get(i).getNf_pagto()!= null) {
                    } else {
                        totalLiq = totalLiq.add((ListaFOR.get(i).getVal_liquido() == null ? new BigDecimal(0) : new BigDecimal(ListaFOR.get(i).getVal_liquido())));
                        totalpag = totalpag.add((ListaFOR.get(i).getVal_pago() == null ? new BigDecimal(0) : new BigDecimal(ListaFOR.get(i).getVal_pago())));
                        totalserv = totalserv.add((ListaFOR.get(i).getVal_servico_pago() == null ? new BigDecimal(0) : new BigDecimal(ListaFOR.get(i).getVal_servico_pago())));
                        reg = reg + 1;
                        model.addRow(new Object[]{
                            false,
                            ListaFOR.get(i).getNum_docum(),
                            ListaFOR.get(i).getDat_emis(),
                            ListaFOR.get(i).getIes_tip_docum(),
                            (ListaFOR.get(i).getVal_liquido() == null ? new BigDecimal(0) : formato.format(new BigDecimal(ListaFOR.get(i).getVal_liquido()))),
                            ListaFOR.get(i).getNum_pedido().trim(),
                            ListaFOR.get(i).getNum_seq_docum(),
                            ListaFOR.get(i).getDat_pgto(),
                            (ListaFOR.get(i).getVal_pago() == null ? new BigDecimal(0) : formato.format(new BigDecimal(ListaFOR.get(i).getVal_pago()))),
                            (ListaFOR.get(i).getComissao() == null ? new BigDecimal(0) : formato.format(new BigDecimal(ListaFOR.get(i).getComissao()))),
                            (ListaFOR.get(i).getVal_servico_pago() == null ? new BigDecimal(0) : formato.format(new BigDecimal(ListaFOR.get(i).getVal_servico_pago()))),
                            ListaFOR.get(i).getDat_pagto_serv(),
                            ListaFOR.get(i).getAd_pagto(),
                            ListaFOR.get(i).getNf_pagto(),
                            ListaFOR.get(i).getCod_repres_1()
                        });
                    }
                }
                totalReg.setText(Integer.toString(reg));
                totalValLiq.setText(formato.format(totalLiq));
                totalValPagto.setText(formato.format(totalpag));
                totalValServ.setText(formato.format(totalserv));
                cursorNormal();
                //bloqueioBotao(true);
            }
        });
        t2.start();

    }

    public void atulizarTabela2() {
        cursorProcessando();
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                while (model.getRowCount() > 0) {
                    model.removeRow(0);
                }
                List<AlbGenericoDTO> ListaFOR = new LinkedList<AlbGenericoDTO>();
                ListaFOR = dao.BuscaNota(txNotaFiscal.getText());
                for (int i = 0; i < ListaFOR.size(); i++) {
                    model.addRow(new Object[]{
                        ListaFOR.get(i).getColuna1(),
                        ListaFOR.get(i).getColuna2(),
                        ListaFOR.get(i).getColuna3(),
                        ListaFOR.get(i).getColuna4(),
                        ListaFOR.get(i).getColuna5()
                    });
                }
                cursorNormal();
            }
        });
        t2.start();

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        btnBusca = new javax.swing.JButton();
        TxDataFin = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();
        TxDataIni = new com.toedter.calendar.JDateChooser();
        jLabel1 = new javax.swing.JLabel();
        txRepresentante = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txDocumento = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txTipo = new javax.swing.JTextField();
        jcOcultar = new javax.swing.JCheckBox();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtable = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        txNotaFiscal = new javax.swing.JTextField();
        btnBusca1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        txDataPG = new com.toedter.calendar.JDateChooser();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        totalValServ1 = new javax.swing.JTextField();
        totalValPagto1 = new javax.swing.JTextField();
        totalValLiq1 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        totalReg1 = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        totalValServ = new javax.swing.JTextField();
        totalValPagto = new javax.swing.JTextField();
        totalValLiq = new javax.swing.JTextField();
        totalReg = new javax.swing.JTextField();
        btnBusca2 = new javax.swing.JButton();
        jCheckBox1 = new javax.swing.JCheckBox();
        btnBusca3 = new javax.swing.JButton();

        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Vinculo Pagamento");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setText("Busca");
        btnBusca.setToolTipText("Busca");
        btnBusca.setContentAreaFilled(false);
        btnBusca.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnBusca.setMargin(new java.awt.Insets(2, 0, 2, 14));
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca);
        btnBusca.setBounds(660, 10, 140, 50);

        TxDataFin.setForeground(new java.awt.Color(0, 0, 204));
        TxDataFin.setToolTipText("");
        TxDataFin.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TxDataFin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxDataFinKeyPressed(evt);
            }
        });
        jPanel3.add(TxDataFin);
        TxDataFin.setBounds(510, 30, 150, 30);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("Data Final");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(510, 10, 70, 20);

        TxDataIni.setForeground(new java.awt.Color(0, 0, 204));
        TxDataIni.setToolTipText("");
        TxDataIni.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TxDataIni.addContainerListener(new java.awt.event.ContainerAdapter() {
            public void componentAdded(java.awt.event.ContainerEvent evt) {
                TxDataIniComponentAdded(evt);
            }
        });
        TxDataIni.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                TxDataIniAncestorAdded(evt);
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        TxDataIni.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TxDataIniMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TxDataIniMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                TxDataIniMouseReleased(evt);
            }
        });
        TxDataIni.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxDataIniKeyPressed(evt);
            }
        });
        jPanel3.add(TxDataIni);
        TxDataIni.setBounds(350, 30, 150, 30);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel1.setText("Data Inicial");
        jPanel3.add(jLabel1);
        jLabel1.setBounds(350, 10, 70, 20);

        txRepresentante.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txRepresentante.setForeground(new java.awt.Color(0, 0, 204));
        txRepresentante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txRepresentanteActionPerformed(evt);
            }
        });
        txRepresentante.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepresentanteKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txRepresentanteKeyTyped(evt);
            }
        });
        jPanel3.add(txRepresentante);
        txRepresentante.setBounds(140, 30, 110, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setText("Representante");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(140, 10, 120, 20);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel7.setText("Documento");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(10, 10, 120, 20);

        txDocumento.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txDocumento.setForeground(new java.awt.Color(0, 0, 204));
        txDocumento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txDocumentoActionPerformed(evt);
            }
        });
        txDocumento.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txDocumentoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txDocumentoKeyTyped(evt);
            }
        });
        jPanel3.add(txDocumento);
        txDocumento.setBounds(10, 30, 120, 30);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setText("Tipo");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(260, 10, 60, 20);

        txTipo.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txTipo.setForeground(new java.awt.Color(0, 0, 204));
        txTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txTipoActionPerformed(evt);
            }
        });
        txTipo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txTipoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txTipoKeyTyped(evt);
            }
        });
        jPanel3.add(txTipo);
        txTipo.setBounds(260, 30, 80, 30);

        jcOcultar.setBackground(new java.awt.Color(208, 224, 246));
        jcOcultar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jcOcultar.setText("Ocultar Documentos vinculados");
        jcOcultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcOcultarActionPerformed(evt);
            }
        });
        jPanel3.add(jcOcultar);
        jcOcultar.setBounds(860, 10, 250, 20);

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1110, 70));

        jPanel5.setBackground(new java.awt.Color(208, 224, 246));
        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel5.setLayout(null);

        jtable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Documento", "Data Emis.", "Tipo", "Val. Liquido", "Pedido", "Seq", "Data Pagto", "Val. Pago", "Comissao", "Val. Serv Pagto", "Data Pagto Serv", "Ad Pagto", "Nf Pagto", "Repr."
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jtable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jtable.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                jtableAncestorAdded(evt);
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        jtable.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jtableMouseDragged(evt);
            }
        });
        jtable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jtableMouseClicked(evt);
            }
        });
        jtable.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtableKeyPressed(evt);
            }
        });
        jScrollPane1.setViewportView(jtable);
        if (jtable.getColumnModel().getColumnCount() > 0) {
            jtable.getColumnModel().getColumn(0).setResizable(false);
            jtable.getColumnModel().getColumn(0).setPreferredWidth(15);
            jtable.getColumnModel().getColumn(1).setPreferredWidth(100);
            jtable.getColumnModel().getColumn(2).setPreferredWidth(80);
            jtable.getColumnModel().getColumn(3).setPreferredWidth(30);
            jtable.getColumnModel().getColumn(4).setPreferredWidth(80);
            jtable.getColumnModel().getColumn(5).setPreferredWidth(70);
            jtable.getColumnModel().getColumn(6).setPreferredWidth(30);
            jtable.getColumnModel().getColumn(7).setPreferredWidth(80);
            jtable.getColumnModel().getColumn(8).setPreferredWidth(80);
            jtable.getColumnModel().getColumn(9).setPreferredWidth(70);
            jtable.getColumnModel().getColumn(10).setPreferredWidth(80);
            jtable.getColumnModel().getColumn(11).setPreferredWidth(80);
            jtable.getColumnModel().getColumn(12).setPreferredWidth(60);
            jtable.getColumnModel().getColumn(13).setPreferredWidth(60);
            jtable.getColumnModel().getColumn(14).setPreferredWidth(50);
        }

        jPanel5.add(jScrollPane1);
        jScrollPane1.setBounds(10, 30, 1090, 240);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nota Fiscal", "Serie", "CNPJ", "Nome", "AD"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setPreferredWidth(70);
            jTable1.getColumnModel().getColumn(1).setPreferredWidth(30);
            jTable1.getColumnModel().getColumn(2).setPreferredWidth(110);
            jTable1.getColumnModel().getColumn(3).setMinWidth(100);
            jTable1.getColumnModel().getColumn(3).setPreferredWidth(250);
            jTable1.getColumnModel().getColumn(4).setPreferredWidth(40);
        }

        jPanel5.add(jScrollPane2);
        jScrollPane2.setBounds(10, 280, 600, 140);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel5.setText("Total Registros");
        jPanel5.add(jLabel5);
        jLabel5.setBounds(810, 390, 90, 20);

        txNotaFiscal.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txNotaFiscal.setForeground(new java.awt.Color(0, 0, 204));
        txNotaFiscal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txNotaFiscalActionPerformed(evt);
            }
        });
        txNotaFiscal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txNotaFiscalKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txNotaFiscalKeyTyped(evt);
            }
        });
        jPanel5.add(txNotaFiscal);
        txNotaFiscal.setBounds(620, 300, 130, 30);

        btnBusca1.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnBusca1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_find.gif"))); // NOI18N
        btnBusca1.setToolTipText("Consultar");
        btnBusca1.setContentAreaFilled(false);
        btnBusca1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusca1ActionPerformed(evt);
            }
        });
        jPanel5.add(btnBusca1);
        btnBusca1.setBounds(750, 300, 30, 30);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("Data Pagto");
        jPanel5.add(jLabel3);
        jLabel3.setBounds(620, 330, 70, 20);

        txDataPG.setForeground(new java.awt.Color(0, 0, 204));
        txDataPG.setToolTipText("");
        txDataPG.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txDataPG.addContainerListener(new java.awt.event.ContainerAdapter() {
            public void componentAdded(java.awt.event.ContainerEvent evt) {
                txDataPGComponentAdded(evt);
            }
        });
        txDataPG.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                txDataPGAncestorAdded(evt);
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        txDataPG.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txDataPGMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                txDataPGMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                txDataPGMouseReleased(evt);
            }
        });
        txDataPG.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txDataPGKeyPressed(evt);
            }
        });
        jPanel5.add(txDataPG);
        txDataPG.setBounds(620, 350, 150, 30);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel8.setText("Nota Fiscal");
        jPanel5.add(jLabel8);
        jLabel8.setBounds(620, 280, 120, 20);

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel9.setText("Selecionado:");
        jPanel5.add(jLabel9);
        jLabel9.setBounds(900, 280, 100, 20);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel10.setText("Total Pago");
        jPanel5.add(jLabel10);
        jLabel10.setBounds(810, 330, 90, 20);

        totalValServ1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalValServ1ActionPerformed(evt);
            }
        });
        totalValServ1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalValServ1KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalValServ1KeyTyped(evt);
            }
        });
        jPanel5.add(totalValServ1);
        totalValServ1.setBounds(900, 300, 100, 25);

        totalValPagto1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalValPagto1ActionPerformed(evt);
            }
        });
        totalValPagto1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalValPagto1KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalValPagto1KeyTyped(evt);
            }
        });
        jPanel5.add(totalValPagto1);
        totalValPagto1.setBounds(900, 330, 100, 25);

        totalValLiq1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalValLiq1ActionPerformed(evt);
            }
        });
        totalValLiq1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalValLiq1KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalValLiq1KeyTyped(evt);
            }
        });
        jPanel5.add(totalValLiq1);
        totalValLiq1.setBounds(900, 360, 100, 25);

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel11.setText("Total Serviço");
        jPanel5.add(jLabel11);
        jLabel11.setBounds(810, 300, 90, 20);

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel13.setText("Total Liquido");
        jPanel5.add(jLabel13);
        jLabel13.setBounds(810, 360, 90, 20);

        totalReg1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalReg1ActionPerformed(evt);
            }
        });
        totalReg1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalReg1KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalReg1KeyTyped(evt);
            }
        });
        jPanel5.add(totalReg1);
        totalReg1.setBounds(900, 390, 100, 25);

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel12.setText("Total da Tela:");
        jPanel5.add(jLabel12);
        jLabel12.setBounds(1000, 280, 100, 20);

        totalValServ.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalValServActionPerformed(evt);
            }
        });
        totalValServ.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalValServKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalValServKeyTyped(evt);
            }
        });
        jPanel5.add(totalValServ);
        totalValServ.setBounds(1000, 300, 100, 25);

        totalValPagto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalValPagtoActionPerformed(evt);
            }
        });
        totalValPagto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalValPagtoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalValPagtoKeyTyped(evt);
            }
        });
        jPanel5.add(totalValPagto);
        totalValPagto.setBounds(1000, 330, 100, 25);

        totalValLiq.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalValLiqActionPerformed(evt);
            }
        });
        totalValLiq.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalValLiqKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalValLiqKeyTyped(evt);
            }
        });
        jPanel5.add(totalValLiq);
        totalValLiq.setBounds(1000, 360, 100, 25);

        totalReg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                totalRegActionPerformed(evt);
            }
        });
        totalReg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalRegKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalRegKeyTyped(evt);
            }
        });
        jPanel5.add(totalReg);
        totalReg.setBounds(1000, 390, 100, 25);

        btnBusca2.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca2.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnBusca2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnBusca2.setText("Vincular Pagto");
        btnBusca2.setToolTipText("Vincular Pagto");
        btnBusca2.setContentAreaFilled(false);
        btnBusca2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnBusca2.setMargin(new java.awt.Insets(2, 0, 2, 14));
        btnBusca2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusca2ActionPerformed(evt);
            }
        });
        jPanel5.add(btnBusca2);
        btnBusca2.setBounds(610, 380, 190, 40);

        jCheckBox1.setBackground(new java.awt.Color(208, 224, 246));
        jCheckBox1.setText("Selecionar Todos");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        jPanel5.add(jCheckBox1);
        jCheckBox1.setBounds(10, 10, 130, 20);

        btnBusca3.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca3.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        btnBusca3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_cross.gif"))); // NOI18N
        btnBusca3.setText("Excluir Vinculos Selecionados");
        btnBusca3.setToolTipText("Excluir Vinculos Selecionados");
        btnBusca3.setContentAreaFilled(false);
        btnBusca3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnBusca3.setMargin(new java.awt.Insets(2, 0, 2, 14));
        btnBusca3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusca3ActionPerformed(evt);
            }
        });
        jPanel5.add(btnBusca3);
        btnBusca3.setBounds(860, 10, 250, 20);

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1110, 430));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txRepresentanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txRepresentanteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepresentanteActionPerformed

    private void txRepresentanteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepresentanteKeyPressed

    }//GEN-LAST:event_txRepresentanteKeyPressed

    private void txRepresentanteKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepresentanteKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepresentanteKeyTyped

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_btnBuscaActionPerformed

    private void TxDataIniComponentAdded(java.awt.event.ContainerEvent evt) {//GEN-FIRST:event_TxDataIniComponentAdded

    }//GEN-LAST:event_TxDataIniComponentAdded

    private void TxDataIniAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_TxDataIniAncestorAdded

    }//GEN-LAST:event_TxDataIniAncestorAdded

    private void TxDataIniMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxDataIniMouseClicked

    }//GEN-LAST:event_TxDataIniMouseClicked

    private void TxDataIniMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxDataIniMouseExited

    }//GEN-LAST:event_TxDataIniMouseExited

    private void TxDataIniMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxDataIniMouseReleased

    }//GEN-LAST:event_TxDataIniMouseReleased

    private void TxDataIniKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxDataIniKeyPressed

    }//GEN-LAST:event_TxDataIniKeyPressed

    private void TxDataFinKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxDataFinKeyPressed

    }//GEN-LAST:event_TxDataFinKeyPressed

    private void txNotaFiscalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txNotaFiscalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txNotaFiscalActionPerformed

    private void txNotaFiscalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txNotaFiscalKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txNotaFiscalKeyPressed

    private void txNotaFiscalKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txNotaFiscalKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txNotaFiscalKeyTyped

    private void txDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txDocumentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txDocumentoActionPerformed

    private void txDocumentoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txDocumentoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txDocumentoKeyPressed

    private void txDocumentoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txDocumentoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txDocumentoKeyTyped

    private void btnBusca1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusca1ActionPerformed
        atulizarTabela2();
    }//GEN-LAST:event_btnBusca1ActionPerformed

    private void btnBusca2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusca2ActionPerformed
        if (jTable1.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(null, "Favor Selecione uma nova na Tabela.");
        } else {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Vincular Pagamentos Selecionados?");
            if (input == 0) {// 0=yes, 1=no, 2=cancel
                int cont = 0;
                for (int i = 0; i < jtable.getRowCount(); i++) {
                    if (jtable.getValueAt(i, 0) == null || jtable.getValueAt(i, 0).equals(false)) {
                    } else {
                        dao.insertAlbDocumServ(
                                jtable.getValueAt(i, 1).toString(),//num_docum
                                jtable.getValueAt(i, 6).toString(),//num_seq_docum
                                jtable.getValueAt(i, 3).toString(),//tipo_docum
                                jtable.getValueAt(i, 5).toString(),//num_pedido
                                jtable.getValueAt(i, 7).toString(),//dat_pagto_docum 01.01.2023 ou 01/01/2023
                                jtable.getValueAt(i, 8).toString().replace(".", "").replace(",", "."),//val_pagto_docum
                                jtable.getValueAt(i, 4).toString().replace(".", "").replace(",", "."),//val_base_servico
                                jtable.getValueAt(i, 10).toString().replace(".", "").replace(",", "."),//val_servico_pag
                                dateFormat.format(txDataPG.getDate()),//dat_pagto_serv 01.01.2023 ou 01/01/2023
                                jTable1.getValueAt(jTable1.getSelectedRow(), 4).toString(),//ad_pagto
                                jTable1.getValueAt(jTable1.getSelectedRow(), 0).toString())//nf_pagto
                                ;
                        cont = cont + 1;
                    }
                }
                if (cont > 0) {
                    JOptionPane.showMessageDialog(null, "Vinculo realizado com sucesso.");
                } else {
                    JOptionPane.showMessageDialog(null, "Nenhuma alteracao foi Realizada. Selecione qual linha voce quer fazer o vinculo.");
                }
                atulizarTabela();
            }
        }
    }//GEN-LAST:event_btnBusca2ActionPerformed

    private void txDataPGComponentAdded(java.awt.event.ContainerEvent evt) {//GEN-FIRST:event_txDataPGComponentAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_txDataPGComponentAdded

    private void txDataPGAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_txDataPGAncestorAdded
        // TODO add your handling code here:
    }//GEN-LAST:event_txDataPGAncestorAdded

    private void txDataPGMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txDataPGMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_txDataPGMouseClicked

    private void txDataPGMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txDataPGMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_txDataPGMouseExited

    private void txDataPGMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txDataPGMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_txDataPGMouseReleased

    private void txDataPGKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txDataPGKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txDataPGKeyPressed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        for (int i = 0; i < jtable.getRowCount(); i++) {
            if (jtable.getValueAt(i, 0) == null || jtable.getValueAt(i, 0).equals(false)) {
                jtable.setValueAt(true, i, 0);
            } else {
                jtable.setValueAt(false, i, 0);
            }
        }
        atualiza();
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void totalValLiqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalValLiqActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValLiqActionPerformed

    private void totalValLiqKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValLiqKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValLiqKeyPressed

    private void totalValLiqKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValLiqKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValLiqKeyTyped

    private void totalValPagtoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalValPagtoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValPagtoActionPerformed

    private void totalValPagtoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValPagtoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValPagtoKeyPressed

    private void totalValPagtoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValPagtoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValPagtoKeyTyped

    private void totalValServActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalValServActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValServActionPerformed

    private void totalValServKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValServKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValServKeyPressed

    private void totalValServKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValServKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValServKeyTyped

    private void txTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txTipoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTipoActionPerformed

    private void txTipoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTipoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTipoKeyPressed

    private void txTipoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTipoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txTipoKeyTyped

    private void totalValServ1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalValServ1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValServ1ActionPerformed

    private void totalValServ1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValServ1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValServ1KeyPressed

    private void totalValServ1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValServ1KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValServ1KeyTyped

    private void totalValPagto1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalValPagto1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValPagto1ActionPerformed

    private void totalValPagto1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValPagto1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValPagto1KeyPressed

    private void totalValPagto1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValPagto1KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValPagto1KeyTyped

    private void totalValLiq1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalValLiq1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValLiq1ActionPerformed

    private void totalValLiq1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValLiq1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValLiq1KeyPressed

    private void totalValLiq1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalValLiq1KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_totalValLiq1KeyTyped

    private void totalRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalRegActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalRegActionPerformed

    private void totalRegKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalRegKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalRegKeyPressed

    private void totalRegKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalRegKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_totalRegKeyTyped

    private void totalReg1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_totalReg1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalReg1ActionPerformed

    private void totalReg1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalReg1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalReg1KeyPressed

    private void totalReg1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalReg1KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_totalReg1KeyTyped

    private void jtableKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtableKeyPressed
        atualiza();
    }//GEN-LAST:event_jtableKeyPressed

    private void jtableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jtableMouseClicked
        atualiza();
    }//GEN-LAST:event_jtableMouseClicked

    private void jtableAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_jtableAncestorAdded

    }//GEN-LAST:event_jtableAncestorAdded

    private void jtableMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jtableMouseDragged
        atualiza();
    }//GEN-LAST:event_jtableMouseDragged

    private void jcOcultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcOcultarActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_jcOcultarActionPerformed

    private void btnBusca3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusca3ActionPerformed
            int input = JOptionPane.showConfirmDialog(null, "Deseja Excluir Vinculo de Pagamentos Selecionados?");
            if (input == 0) {// 0=yes, 1=no, 2=cancel
                int cont = 0;
                for (int i = 0; i < jtable.getRowCount(); i++) {
                    if (jtable.getValueAt(i, 0) == null || jtable.getValueAt(i, 0).equals(false)) {
                    } else {
                        dao.deleteAlbDocumServ(
                                jtable.getValueAt(i, 1).toString(),//num_docum
                                jtable.getValueAt(i, 6).toString()//num_seq_docum
                                );
                        cont = cont + 1;
                    }
                }
                if (cont > 0) {
                    JOptionPane.showMessageDialog(null, "Vinculo excluidos com sucesso.");
                } else {
                    JOptionPane.showMessageDialog(null, "Nenhuma alteracao foi Realizada. Selecione qual linha voce quer excluir o vinculo.");
                }
                atulizarTabela();
            }

    }//GEN-LAST:event_btnBusca3ActionPerformed
    private void atualiza() {
        BigDecimal totalLiq = BigDecimal.ZERO;
        BigDecimal totalpag = BigDecimal.ZERO;
        BigDecimal totalserv = BigDecimal.ZERO;
        int reg = 0;
        totalReg1.setText("");
        totalValLiq1.setText("");
        totalValPagto1.setText("");
        totalValServ1.setText("");
        for (int i = 0; i < jtable.getRowCount(); i++) {
            if (jtable.getValueAt(i, 0) == null || jtable.getValueAt(i, 0).equals(false)) {
            } else {
                totalLiq = totalLiq.add((jtable.getValueAt(i, 4).toString() == "" ? new BigDecimal(0) : new BigDecimal(jtable.getValueAt(i, 4).toString().replace(".", "").replace(",", "."))));
                totalpag = totalpag.add((jtable.getValueAt(i, 8).toString() == "" ? new BigDecimal(0) : new BigDecimal(jtable.getValueAt(i, 8).toString().replace(".", "").replace(",", "."))));
                totalserv = totalserv.add((jtable.getValueAt(i, 10).toString() == "" ? new BigDecimal(0) : new BigDecimal(jtable.getValueAt(i, 10).toString().replace(".", "").replace(",", "."))));
                reg = reg + 1;
            }
        }
        totalReg1.setText(Integer.toString(reg));
        totalValLiq1.setText(formato.format(totalLiq));
        totalValPagto1.setText(formato.format(totalpag));
        totalValServ1.setText(formato.format(totalserv));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser TxDataFin;
    private com.toedter.calendar.JDateChooser TxDataIni;
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnBusca1;
    private javax.swing.JButton btnBusca2;
    private javax.swing.JButton btnBusca3;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JCheckBox jcOcultar;
    private javax.swing.JTable jtable;
    private javax.swing.JTextField totalReg;
    private javax.swing.JTextField totalReg1;
    private javax.swing.JTextField totalValLiq;
    private javax.swing.JTextField totalValLiq1;
    private javax.swing.JTextField totalValPagto;
    private javax.swing.JTextField totalValPagto1;
    private javax.swing.JTextField totalValServ;
    private javax.swing.JTextField totalValServ1;
    private com.toedter.calendar.JDateChooser txDataPG;
    private javax.swing.JTextField txDocumento;
    private javax.swing.JTextField txNotaFiscal;
    private javax.swing.JTextField txRepresentante;
    private javax.swing.JTextField txTipo;
    // End of variables declaration//GEN-END:variables
}
