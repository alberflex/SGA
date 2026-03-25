/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Expedicao;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AlbConfPedidosFaturadosDAO;
import br.com.alberflex.model.dao.AlbLiberacaoCarregamentoDAO;
import br.com.alberflex.model.dto.AlbConfPedidosFaturadosDTO;
import br.com.alberflex.model.dto.AlbLiberacaoCarregamentoDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.PrintJob;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import util.Data;
import java.io.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFRow;

/**
 *
 * @author ppereira
 */
public class SEXP003scrConfPedidosFaturados extends javax.swing.JFrame {

    AlbConfPedidosFaturadosDAO dao = new AlbConfPedidosFaturadosDAO();

    public SEXP003scrConfPedidosFaturados() {
        initComponents();
        CorNaLinha();
        Date date = new Date();
        TxDataIni.setDate(date);
        TxDataFin.setDate(date);
        jtable2.setAutoCreateRowSorter(true); 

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
        jtable2.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtable2 = new javax.swing.JTable();
        jCheckBox1 = new javax.swing.JCheckBox();
        btnExportar = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        txObsGrava = new javax.swing.JTextField();
        btnLiberar10 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        TxDataIni = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        TxDataFin = new com.toedter.calendar.JDateChooser();
        jLabel5 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txDocumento = new javax.swing.JTextField();
        txCNPJ = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txCliente = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txTransportadora = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txRepre = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txCodRepre = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txObs = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txPedido = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        CxCteNaoRealizada = new javax.swing.JCheckBox();
        CxCteRealizada = new javax.swing.JCheckBox();
        CxCanhatoNaoRealizada = new javax.swing.JCheckBox();
        CxCanhatoRealizada = new javax.swing.JCheckBox();
        CxEntregaNaoRealizada = new javax.swing.JCheckBox();
        CxEntregaRealizada = new javax.swing.JCheckBox();
        jPanel6 = new javax.swing.JPanel();
        btnLiberar5 = new javax.swing.JButton();
        btnReverter5 = new javax.swing.JButton();
        btnLiberar7 = new javax.swing.JButton();
        btnLiberar9 = new javax.swing.JButton();
        btnLiberar8 = new javax.swing.JButton();
        btnLiberar6 = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        btnBusca = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jtable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Nota Fiscal", "Emissão", "CNPJ", "Cliente", "UF", "Cidade", "Transportadora", "Cte", "Canhoto", "Entrega", "Pedido", "Obs", "Cod Repre", "Repreentante"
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
        jtable2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jtable2.setRowHeight(20);
        jtable2.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jtable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jtable2MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jtable2);
        if (jtable2.getColumnModel().getColumnCount() > 0) {
            jtable2.getColumnModel().getColumn(0).setResizable(false);
            jtable2.getColumnModel().getColumn(0).setPreferredWidth(10);
            jtable2.getColumnModel().getColumn(1).setPreferredWidth(80);
            jtable2.getColumnModel().getColumn(2).setPreferredWidth(80);
            jtable2.getColumnModel().getColumn(3).setPreferredWidth(130);
            jtable2.getColumnModel().getColumn(4).setPreferredWidth(170);
            jtable2.getColumnModel().getColumn(5).setPreferredWidth(30);
            jtable2.getColumnModel().getColumn(6).setPreferredWidth(120);
            jtable2.getColumnModel().getColumn(7).setPreferredWidth(150);
            jtable2.getColumnModel().getColumn(8).setPreferredWidth(60);
            jtable2.getColumnModel().getColumn(9).setPreferredWidth(60);
            jtable2.getColumnModel().getColumn(10).setPreferredWidth(60);
            jtable2.getColumnModel().getColumn(11).setPreferredWidth(60);
            jtable2.getColumnModel().getColumn(12).setPreferredWidth(250);
            jtable2.getColumnModel().getColumn(13).setPreferredWidth(60);
            jtable2.getColumnModel().getColumn(14).setPreferredWidth(120);
        }

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 1070, 330));

        jCheckBox1.setText("Selecionar Todos");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });
        jPanel1.add(jCheckBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 130, 20));

        btnExportar.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/ultimo.png"))); // NOI18N
        btnExportar.setText("Excel");
        btnExportar.setToolTipText("Exportar");
        btnExportar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel1.add(btnExportar, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 10, 100, 20));

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel13.setText("OBJ:");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 40, 30));

        txObsGrava.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txObsGrava.setForeground(new java.awt.Color(0, 0, 204));
        txObsGrava.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txObsGravaActionPerformed(evt);
            }
        });
        txObsGrava.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txObsGravaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txObsGravaKeyTyped(evt);
            }
        });
        jPanel1.add(txObsGrava, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 360, 1000, 30));

        btnLiberar10.setBackground(new java.awt.Color(255, 255, 255));
        btnLiberar10.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLiberar10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4044_16x16.png"))); // NOI18N
        btnLiberar10.setToolTipText("Remover Entrega");
        btnLiberar10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLiberar10ActionPerformed(evt);
            }
        });
        jPanel1.add(btnLiberar10, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 360, 30, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 1090, 400));

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder()));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TxDataIni.setForeground(new java.awt.Color(0, 0, 204));
        TxDataIni.setToolTipText("");
        TxDataIni.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TxDataIni.addContainerListener(new java.awt.event.ContainerAdapter() {
            public void componentAdded(java.awt.event.ContainerEvent evt) {
                TxDataIniComponentAdded(evt);
            }
        });
        TxDataIni.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                TxDataIniAncestorAdded(evt);
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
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
        jPanel4.add(TxDataIni, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 40, 140, 30));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setText("Emissão Final");
        jPanel4.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 20, -1, -1));

        TxDataFin.setForeground(new java.awt.Color(0, 0, 204));
        TxDataFin.setToolTipText("");
        TxDataFin.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TxDataFin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxDataFinKeyPressed(evt);
            }
        });
        jPanel4.add(TxDataFin, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 40, 140, 30));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setText("Emissão Inicial");
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 20, -1, -1));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel9.setText("Nota Fiscal");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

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
        jPanel4.add(txDocumento, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 140, 30));

        txCNPJ.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txCNPJ.setForeground(new java.awt.Color(0, 0, 204));
        txCNPJ.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txCNPJActionPerformed(evt);
            }
        });
        txCNPJ.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txCNPJKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txCNPJKeyTyped(evt);
            }
        });
        jPanel4.add(txCNPJ, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 140, 30));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel8.setText("CNPJ");
        jPanel4.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        txCliente.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txCliente.setForeground(new java.awt.Color(0, 0, 204));
        txCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txClienteActionPerformed(evt);
            }
        });
        txCliente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txClienteKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txClienteKeyTyped(evt);
            }
        });
        jPanel4.add(txCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 100, 140, 30));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel7.setText("Nome Cliente");
        jPanel4.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 80, 120, -1));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel10.setText("Nome Transp.");
        jPanel4.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 80, 100, -1));

        txTransportadora.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txTransportadora.setForeground(new java.awt.Color(0, 0, 204));
        txTransportadora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txTransportadoraActionPerformed(evt);
            }
        });
        txTransportadora.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txTransportadoraKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txTransportadoraKeyTyped(evt);
            }
        });
        jPanel4.add(txTransportadora, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 100, 110, 30));

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel11.setText("Nome Repre.");
        jPanel4.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 80, 100, -1));

        txRepre.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txRepre.setForeground(new java.awt.Color(0, 0, 204));
        txRepre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txRepreActionPerformed(evt);
            }
        });
        txRepre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRepreKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txRepreKeyTyped(evt);
            }
        });
        jPanel4.add(txRepre, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 100, 130, 30));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel12.setText("Cod Repre.");
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 80, 70, -1));

        txCodRepre.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txCodRepre.setForeground(new java.awt.Color(0, 0, 204));
        txCodRepre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txCodRepreActionPerformed(evt);
            }
        });
        txCodRepre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txCodRepreKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txCodRepreKeyTyped(evt);
            }
        });
        jPanel4.add(txCodRepre, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 100, 80, 30));

        jLabel14.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel14.setText("Obs:");
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 80, 60, -1));

        txObs.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txObs.setForeground(new java.awt.Color(0, 0, 204));
        txObs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txObsActionPerformed(evt);
            }
        });
        txObs.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txObsKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txObsKeyTyped(evt);
            }
        });
        jPanel4.add(txObs, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 100, 140, 30));

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel15.setText("Pedido:");
        jPanel4.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 80, 60, -1));

        txPedido.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txPedido.setForeground(new java.awt.Color(0, 0, 204));
        txPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txPedidoActionPerformed(evt);
            }
        });
        txPedido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txPedidoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txPedidoKeyTyped(evt);
            }
        });
        jPanel4.add(txPedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 100, 90, 30));

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Filtro"));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CxCteNaoRealizada.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxCteNaoRealizada.setSelected(true);
        CxCteNaoRealizada.setText("CTe não recebido");
        CxCteNaoRealizada.setOpaque(false);
        CxCteNaoRealizada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxCteNaoRealizadaActionPerformed(evt);
            }
        });
        jPanel5.add(CxCteNaoRealizada, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 140, -1));

        CxCteRealizada.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxCteRealizada.setSelected(true);
        CxCteRealizada.setText("CTe recebido");
        CxCteRealizada.setOpaque(false);
        CxCteRealizada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxCteRealizadaActionPerformed(evt);
            }
        });
        jPanel5.add(CxCteRealizada, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 140, -1));

        CxCanhatoNaoRealizada.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxCanhatoNaoRealizada.setSelected(true);
        CxCanhatoNaoRealizada.setText("Canhoto não recebido");
        CxCanhatoNaoRealizada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxCanhatoNaoRealizadaActionPerformed(evt);
            }
        });
        jPanel5.add(CxCanhatoNaoRealizada, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 20, 160, 20));

        CxCanhatoRealizada.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxCanhatoRealizada.setSelected(true);
        CxCanhatoRealizada.setText("Canhoto recebido");
        CxCanhatoRealizada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxCanhatoRealizadaActionPerformed(evt);
            }
        });
        jPanel5.add(CxCanhatoRealizada, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 40, 160, 20));

        CxEntregaNaoRealizada.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxEntregaNaoRealizada.setSelected(true);
        CxEntregaNaoRealizada.setText("Entrega Não Realizada");
        CxEntregaNaoRealizada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxEntregaNaoRealizadaActionPerformed(evt);
            }
        });
        jPanel5.add(CxEntregaNaoRealizada, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 20, 160, 20));

        CxEntregaRealizada.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxEntregaRealizada.setSelected(true);
        CxEntregaRealizada.setText("Entrega Realizada");
        CxEntregaRealizada.setOpaque(false);
        CxEntregaRealizada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxEntregaRealizadaActionPerformed(evt);
            }
        });
        jPanel5.add(CxEntregaRealizada, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 40, 160, 20));

        jPanel4.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 10, 490, 70));

        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Ações"));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnLiberar5.setBackground(new java.awt.Color(255, 255, 255));
        btnLiberar5.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLiberar5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnLiberar5.setToolTipText("Remover Entrega");
        btnLiberar5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLiberar5ActionPerformed(evt);
            }
        });
        jPanel6.add(btnLiberar5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 70, 30, 30));

        btnReverter5.setBackground(new java.awt.Color(255, 255, 255));
        btnReverter5.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnReverter5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4044_16x16.png"))); // NOI18N
        btnReverter5.setToolTipText("Entrega OK");
        btnReverter5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReverter5ActionPerformed(evt);
            }
        });
        jPanel6.add(btnReverter5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 40, 30, 30));

        btnLiberar7.setBackground(new java.awt.Color(255, 255, 255));
        btnLiberar7.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLiberar7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4044_16x16.png"))); // NOI18N
        btnLiberar7.setToolTipText("Canhoto OK");
        btnLiberar7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLiberar7ActionPerformed(evt);
            }
        });
        jPanel6.add(btnLiberar7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 30, 30));

        btnLiberar9.setBackground(new java.awt.Color(255, 255, 255));
        btnLiberar9.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLiberar9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnLiberar9.setToolTipText("Remover Canhoto");
        btnLiberar9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLiberar9ActionPerformed(evt);
            }
        });
        jPanel6.add(btnLiberar9, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 70, 30, 30));

        btnLiberar8.setBackground(new java.awt.Color(255, 255, 255));
        btnLiberar8.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLiberar8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnLiberar8.setToolTipText("Remover Cte");
        btnLiberar8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLiberar8ActionPerformed(evt);
            }
        });
        jPanel6.add(btnLiberar8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 30, 30));

        btnLiberar6.setBackground(new java.awt.Color(255, 255, 255));
        btnLiberar6.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLiberar6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4044_16x16.png"))); // NOI18N
        btnLiberar6.setToolTipText("Cte OK");
        btnLiberar6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLiberar6ActionPerformed(evt);
            }
        });
        jPanel6.add(btnLiberar6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 30, 30));

        jLabel16.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel16.setText("ENT");
        jPanel6.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 20, -1, -1));

        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel17.setText("CTE");
        jPanel6.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        jLabel18.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel18.setText("CAN");
        jPanel6.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, -1, -1));

        jPanel4.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 10, 130, 120));

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setToolTipText("Consultar");
        btnBusca.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel4.add(btnBusca, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 90, 50, 40));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1090, 140));

        setSize(new java.awt.Dimension(1122, 594));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public void atulizarTabela() {
        cursorProcessando();
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                DefaultTableModel model = (DefaultTableModel) jtable2.getModel();
                while (model.getRowCount() > 0) {
                    model.removeRow(0);
                }
                List<AlbConfPedidosFaturadosDTO> ListaFOR = new LinkedList<AlbConfPedidosFaturadosDTO>();
                ListaFOR = dao.Busca(txDocumento.getText(),
                         TxDataIni.getDate(),
                         TxDataFin.getDate(),
                         txCNPJ.getText(),
                         txCliente.getText(),
                         txTransportadora.getText(),
                         txCodRepre.getText(),
                         txRepre.getText(),
                         CxEntregaNaoRealizada.isSelected(),
                         CxEntregaRealizada.isSelected(),
                         CxCanhatoNaoRealizada.isSelected(),
                         CxCanhatoRealizada.isSelected(),
                         CxCteNaoRealizada.isSelected(),
                         CxCteRealizada.isSelected(),
                         txObs.getText(),
                         txPedido.getText()
                );
                for (int i = 0; i < ListaFOR.size(); i++) {
                    model.addRow(new Object[]{
                        false,
                        ListaFOR.get(i).getNota_fiscal(),
                        ListaFOR.get(i).getDat_hor_emissao(),
                        ListaFOR.get(i).getCliente(),
                        ListaFOR.get(i).getRaz_social(),
                        ListaFOR.get(i).getCod_uni_feder().substring(0,2),
                        ListaFOR.get(i).getDen_cidade(),
                        ListaFOR.get(i).getNome_trans(),
                        ListaFOR.get(i).getCte(),
                        ListaFOR.get(i).getCanhoto(),
                        ListaFOR.get(i).getEntrega(),
                        ListaFOR.get(i).getPedido(),
                        ListaFOR.get(i).getObs(),
                        ListaFOR.get(i).getCod_repres(),
                        ListaFOR.get(i).getNome_repres()
                    });
                }
                cursorNormal();
            }
        });
        t2.start();

    }


    private void jtable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jtable2MouseClicked

    }//GEN-LAST:event_jtable2MouseClicked

    private void TxDataFinKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxDataFinKeyPressed

    }//GEN-LAST:event_TxDataFinKeyPressed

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

    private void txClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txClienteActionPerformed

    private void txClienteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txClienteKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txClienteKeyPressed

    private void txClienteKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txClienteKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txClienteKeyTyped

    private void txCNPJActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txCNPJActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCNPJActionPerformed

    private void txCNPJKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCNPJKeyPressed

    }//GEN-LAST:event_txCNPJKeyPressed

    private void txCNPJKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCNPJKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txCNPJKeyTyped

    private void txDocumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txDocumentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txDocumentoActionPerformed

    private void txDocumentoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txDocumentoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txDocumentoKeyPressed

    private void txDocumentoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txDocumentoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txDocumentoKeyTyped

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_btnBuscaActionPerformed

    private void btnLiberar5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLiberar5ActionPerformed
        int cont = 0;
        for (int i = 0; i < jtable2.getRowCount(); i++) {
            if (jtable2.getValueAt(i, 0) == null || jtable2.getValueAt(i, 0).equals(false)) {
            } else {
                jtable2.setValueAt(" ", i, 10);
                dao.updateAlbconfPedidosFaturados(jtable2.getValueAt(i, 1).toString(), jtable2.getValueAt(i, 8).toString(), jtable2.getValueAt(i, 9).toString(), " ");
                cont = cont + 1;
            }
        }
        if (cont > 0) {
        } else {
            JOptionPane.showMessageDialog(null, "Nenhuma alteracao foi Realizada. Selecione qual linha voce quer excluir o CTE.");
        }

    }//GEN-LAST:event_btnLiberar5ActionPerformed

    private void btnReverter5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReverter5ActionPerformed
        int cont = 0;
        for (int i = 0; i < jtable2.getRowCount(); i++) {
            if (jtable2.getValueAt(i, 0) == null || jtable2.getValueAt(i, 0).equals(false)) {
            } else {
                jtable2.setValueAt("OK", i, 10);
                dao.insertAlbconfPedidosFaturados(jtable2.getValueAt(i, 1).toString(), jtable2.getValueAt(i, 8).toString(), jtable2.getValueAt(i, 9).toString(), "OK");
                cont = cont + 1;
            }
        }
        if (cont > 0) {
        } else {
            JOptionPane.showMessageDialog(null, "Nenhuma alteracao foi Realizada. Selecione qual linha voce quer excluir o CTE.");
        }
    }//GEN-LAST:event_btnReverter5ActionPerformed

    private void btnLiberar6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLiberar6ActionPerformed
        int cont = 0;
        for (int i = 0; i < jtable2.getRowCount(); i++) {
            if (jtable2.getValueAt(i, 0) == null || jtable2.getValueAt(i, 0).equals(false)) {
            } else {
                jtable2.setValueAt("OK", i, 8);
                dao.insertAlbconfPedidosFaturados(jtable2.getValueAt(i, 1).toString(), "OK", jtable2.getValueAt(i, 9).toString(), jtable2.getValueAt(i, 10).toString());
                cont = cont + 1;
            }
        }
        if (cont > 0) {
        } else {
            JOptionPane.showMessageDialog(null, "Nenhuma alteracao foi Realizada. Selecione qual linha voce quer excluir o CTE.");
        }
    }//GEN-LAST:event_btnLiberar6ActionPerformed

    private void btnLiberar7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLiberar7ActionPerformed
        int cont = 0;
        for (int i = 0; i < jtable2.getRowCount(); i++) {
            if (jtable2.getValueAt(i, 0) == null || jtable2.getValueAt(i, 0).equals(false)) {
            } else {
                jtable2.setValueAt("OK", i, 9);
                dao.insertAlbconfPedidosFaturados(jtable2.getValueAt(i, 1).toString(), jtable2.getValueAt(i, 8).toString(), "OK", jtable2.getValueAt(i, 10).toString());
                cont = cont + 1;
            }
        }
        if (cont > 0) {
        } else {
            JOptionPane.showMessageDialog(null, "Nenhuma alteracao foi Realizada. Selecione qual linha voce quer excluir o CTE.");
        }
    }//GEN-LAST:event_btnLiberar7ActionPerformed

    private void btnLiberar8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLiberar8ActionPerformed
        int cont = 0;
        for (int i = 0; i < jtable2.getRowCount(); i++) {
            if (jtable2.getValueAt(i, 0) == null || jtable2.getValueAt(i, 0).equals(false)) {
            } else {
                jtable2.setValueAt(" ", i, 8);
                dao.updateAlbconfPedidosFaturados(jtable2.getValueAt(i, 1).toString(), " ", jtable2.getValueAt(i, 9).toString(), jtable2.getValueAt(i, 10).toString());
                cont = cont + 1;
            }
        }
        if (cont > 0) {
        } else {
            JOptionPane.showMessageDialog(null, "Nenhuma alteracao foi Realizada. Selecione qual linha voce quer excluir o CTE.");
        }
    }//GEN-LAST:event_btnLiberar8ActionPerformed

    private void btnLiberar9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLiberar9ActionPerformed
        int cont = 0;
        for (int i = 0; i < jtable2.getRowCount(); i++) {
            if (jtable2.getValueAt(i, 0) == null || jtable2.getValueAt(i, 0).equals(false)) {
            } else {
                jtable2.setValueAt(" ", i, 9);
                dao.updateAlbconfPedidosFaturados(jtable2.getValueAt(i, 1).toString(), jtable2.getValueAt(i, 8).toString(), " ", jtable2.getValueAt(i, 10).toString());
                cont = cont + 1;
            }
        }
        if (cont > 0) {
        } else {
            JOptionPane.showMessageDialog(null, "Nenhuma alteracao foi Realizada. Selecione qual linha voce quer excluir o CTE.");
        }
    }//GEN-LAST:event_btnLiberar9ActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        for (int i = 0; i < jtable2.getRowCount(); i++) {
            if (jtable2.getValueAt(i, 0) == null || jtable2.getValueAt(i, 0).equals(false)) {
                jtable2.setValueAt(true, i, 0);
            } else {
                jtable2.setValueAt(false, i, 0);
            }
        }
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void txTransportadoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txTransportadoraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTransportadoraActionPerformed

    private void txTransportadoraKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTransportadoraKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTransportadoraKeyPressed

    private void txTransportadoraKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTransportadoraKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txTransportadoraKeyTyped

    private void CxEntregaNaoRealizadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxEntregaNaoRealizadaActionPerformed
//        if (sysVariaveis.getUserGrant("CONFPEDEXPED", "I")){
//            if (CxEntregaNaoRealizada.isSelected()){
//                btnLiberar.setEnabled(true);
//                btnReverter.setEnabled(false);
//            }else{
//                btnLiberar.setEnabled(false);
//                btnReverter.setEnabled(false);
//            }
//        }
//        CxEntregaRealizada.setSelected(false);
//        cxbox();
    }//GEN-LAST:event_CxEntregaNaoRealizadaActionPerformed

    private void CxEntregaRealizadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxEntregaRealizadaActionPerformed
//        if (sysVariaveis.getUserGrant("CONFPEDEXPED", "E")){
//            if (CxEntregaRealizada.isSelected()){
//                btnReverter.setEnabled(true);
//                btnLiberar.setEnabled(false);
//            }else{
//                btnReverter.setEnabled(false);
//                btnLiberar.setEnabled(false);
//            }
//        }
//        CxEntregaNaoRealizada.setSelected(false);
//        cxbox();
    }//GEN-LAST:event_CxEntregaRealizadaActionPerformed

    private void CxCanhatoRealizadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxCanhatoRealizadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CxCanhatoRealizadaActionPerformed

    private void CxCteRealizadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxCteRealizadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CxCteRealizadaActionPerformed

    private void CxCanhatoNaoRealizadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxCanhatoNaoRealizadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CxCanhatoNaoRealizadaActionPerformed

    private void CxCteNaoRealizadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxCteNaoRealizadaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CxCteNaoRealizadaActionPerformed

    private void txRepreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txRepreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreActionPerformed

    private void txRepreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreKeyPressed

    private void txRepreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRepreKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txRepreKeyTyped

    private void txCodRepreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txCodRepreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodRepreActionPerformed

    private void txCodRepreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodRepreKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodRepreKeyPressed

    private void txCodRepreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodRepreKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txCodRepreKeyTyped

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try {
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx = file.showSaveDialog(null);
            if (xx == 1) {
                System.out.println("ARQUIVO NAO SELECIONADO");
            } else {
                DefaultTableModel model = (DefaultTableModel) jtable2.getModel();
                File arquivo = file.getSelectedFile();
                System.out.println(arquivo.getPath());

                // local do arquivo
                String filename = arquivo.getPath() + ".xls";
                HSSFWorkbook workbook = new HSSFWorkbook();
                HSSFSheet sheet = workbook.createSheet("Lista");
                // criando as linhas
                HSSFRow rowhead = sheet.createRow((short) 0);
                //QUANTIDADE DE COLUNAS DA TABELA
                int QuantidadeDeColunas = 14;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                    rowhead.createCell(i).setCellValue(jtable2.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < jtable2.getRowCount(); i++) {
                    HSSFRow row = sheet.createRow((short) i + 1);
                    String var = "";
                    for (int p = 0; p < QuantidadeDeColunas + 1; p++) {
                        if (model.getValueAt(i, p) == null) {
                            var = "";
                        } else {
                            var = model.getValueAt(i, p).toString();
                        }
                        row.createCell(p).setCellValue(var.trim());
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

    private void txObsGravaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txObsGravaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txObsGravaActionPerformed

    private void txObsGravaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txObsGravaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txObsGravaKeyPressed

    private void txObsGravaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txObsGravaKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txObsGravaKeyTyped

    private void txObsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txObsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txObsActionPerformed

    private void txObsKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txObsKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txObsKeyPressed

    private void txObsKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txObsKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txObsKeyTyped

    private void txPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txPedidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txPedidoActionPerformed

    private void txPedidoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txPedidoKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txPedidoKeyPressed

    private void txPedidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txPedidoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txPedidoKeyTyped

    private void btnLiberar10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLiberar10ActionPerformed
        int cont = 0;
        for (int i = 0; i < jtable2.getRowCount(); i++) {
            if (jtable2.getValueAt(i, 0) == null || jtable2.getValueAt(i, 0).equals(false)) {
            } else {
                jtable2.setValueAt(txObsGrava.getText(), i, 12);
                dao.insertAlbconfPedidosFaturadosObs(jtable2.getValueAt(i, 1).toString(), txObsGrava.getText());
                cont = cont + 1;
            }
        }
        if (cont > 0) {
        } else {
            JOptionPane.showMessageDialog(null, "Nenhuma alteracao foi Realizada. Selecione qual linha voce quer excluir o CTE.");
        }
    }//GEN-LAST:event_btnLiberar10ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox CxCanhatoNaoRealizada;
    private javax.swing.JCheckBox CxCanhatoRealizada;
    private javax.swing.JCheckBox CxCteNaoRealizada;
    private javax.swing.JCheckBox CxCteRealizada;
    private javax.swing.JCheckBox CxEntregaNaoRealizada;
    private javax.swing.JCheckBox CxEntregaRealizada;
    private com.toedter.calendar.JDateChooser TxDataFin;
    private com.toedter.calendar.JDateChooser TxDataIni;
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnLiberar10;
    private javax.swing.JButton btnLiberar5;
    private javax.swing.JButton btnLiberar6;
    private javax.swing.JButton btnLiberar7;
    private javax.swing.JButton btnLiberar8;
    private javax.swing.JButton btnLiberar9;
    private javax.swing.JButton btnReverter5;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jtable2;
    private javax.swing.JTextField txCNPJ;
    private javax.swing.JTextField txCliente;
    private javax.swing.JTextField txCodRepre;
    private javax.swing.JTextField txDocumento;
    private javax.swing.JTextField txObs;
    private javax.swing.JTextField txObsGrava;
    private javax.swing.JTextField txPedido;
    private javax.swing.JTextField txRepre;
    private javax.swing.JTextField txTransportadora;
    // End of variables declaration//GEN-END:variables
}
