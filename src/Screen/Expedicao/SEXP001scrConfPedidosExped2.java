/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Expedicao;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AlbLiberacaoCarregamentoDAO;
import br.com.alberflex.model.dto.AlbLiberacaoCarregamentoDTO;
import java.awt.Color;
import java.awt.Component;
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
public class SEXP001scrConfPedidosExped2 extends javax.swing.JFrame {
    
    private List<String> textoImpressao = new ArrayList<String>();
    public String dataIni;
    public String dataFin;
    public String DataCompara;
    public String DataPrevCarr;
    public String DataEntrega;
    public String dataEntregaCX;
    public String faturado;
    public int soma;
    public int pedidonew;
    public int pedidoold;
    public static boolean naoFaturadoCX;
    public static boolean corCX;
    public static boolean FaturadoCX;
    public static boolean orderRepreCX;
    public static boolean orderDataCX;
    public static boolean entregaRealizadaCX;
    public static boolean entregaNaoRealizadaCX;
    public static String carros;
//    public static boolean moveisCX2;
//    public static boolean estofadosCX2; 
//    public static boolean steelcaseCX2; 

    /**
     * Creates new form SEXP001scrConfPedidosExped2
     */
    public SEXP001scrConfPedidosExped2() {
        initComponents();
        jTablePedidosExp.setAutoCreateRowSorter(true); 
        //CorNaLinha();
        carros = "AND (pc.carro IN( pc.carro ) OR  pc.carro IS null )";
        FaturadoCX = false;
        naoFaturadoCX = true;
        orderRepreCX = false;
        orderDataCX = false;
        entregaNaoRealizadaCX = true;
        entregaRealizadaCX = false;
        corCX = false;

        SimpleDateFormat formatador = new SimpleDateFormat("dd.MM.yyyy");
        
        LocalDate localDate1 = LocalDate.of(2018,01,01);
        Date date1 = Date.from(localDate1.atStartOfDay(ZoneId.systemDefault()).toInstant());
        TxDataIniExp.setDate(date1);
  
        LocalDate localDate = LocalDate.of(2030,12,31);
        Date date11 = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        TxDataFinExp.setDate(date11);
        
//        TxDataFinExp.setDate(new Data().getDate2Timestamp(new java.util.Date()));
//        TxDataIniExp.setDate(new Data().getDate2Timestamp(new java.util.Date()));
        TxDataEntregaExp.setDate(new Data().getDate2Timestamp(new java.util.Date()));
        
            
            if (sysVariaveis.getUserGrant("CONFPEDEXPED", "I")){
                    btnLiberar.setEnabled(true);
            }
//            if (sysVariaveis.getUserGrant("CONFPEDEXPED", "E")){
//                    btnReverter.setEnabled(true);
//            }
    }
    
        public void CorNaLinha(){      
        jTablePedidosExp.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){           
        @Override
         public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
             JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
             if(corCX){
             Color c1 = new Color(240,240,240); //COR ATRAZ DA FONTE
             Color c2 = Color.BLACK;  //COR DA FONTE
             //Font font = new Font("tahoma",Font.PLAIN, 12);

             Object text11 = table.getValueAt(row,11);
             if(text11.toString().equals("")){
                 c1 = new Color(255,204,204);  
             }else{
                 c1 = new Color(204,255,204);
             }
             
             Object text12 = table.getValueAt(row,12);
             if(text12.toString().equals("Sim")){
                 c2 = new Color(204,0,0);  
             }else{
                 c2 = new Color(0,102,0);
             }
             
             if (isSelected){
                    c1 = new Color(51,153,255);
                    c2 = Color.WHITE; 
             }
             
                 label.setBackground(c1); //COR ATRAZ DA FONTE
                 label.setForeground(c2); //COR DA FONTE
                 //label.setFont(font);
                 //label.setFont(new java.awt.Font("tahoma",1,6)); 
             }
         return label; 
             
     }});     
    }
        
  public void CorNaLinhaNormal(){      
        jTablePedidosExp.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){           
        @Override
         public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
             JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

             
         return label; 
             
     }});     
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
        CxNaoFaturado = new javax.swing.JCheckBox();
        CxFaturado = new javax.swing.JCheckBox();
        CxAgruparData = new javax.swing.JCheckBox();
        CxEntregaNaoRealizada = new javax.swing.JCheckBox();
        CxEntregaRealizada = new javax.swing.JCheckBox();
        cbCarros = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTablePedidosExp = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        TxPedidoExp = new javax.swing.JTextField();
        btnBusca = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        TxDataIniExp = new com.toedter.calendar.JDateChooser();
        TxDataFinExp = new com.toedter.calendar.JDateChooser();
        TxRepreExp = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnLimpar1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        TxDataEntregaExp = new com.toedter.calendar.JDateChooser();
        jLabel5 = new javax.swing.JLabel();
        btnReverter = new javax.swing.JButton();
        btnLiberar = new javax.swing.JButton();
        btnExportar = new javax.swing.JButton();
        btnExportar1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Filtro"));
        jPanel3.setOpaque(false);
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CxNaoFaturado.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxNaoFaturado.setSelected(true);
        CxNaoFaturado.setText("Pedido Não Faturado");
        CxNaoFaturado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxNaoFaturadoActionPerformed(evt);
            }
        });
        jPanel3.add(CxNaoFaturado, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 150, 20));

        CxFaturado.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxFaturado.setText("Pedido Faturado");
        CxFaturado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxFaturadoActionPerformed(evt);
            }
        });
        jPanel3.add(CxFaturado, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 150, 20));

        CxAgruparData.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxAgruparData.setText("Ordenar  Prev. Carreg");
        CxAgruparData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxAgruparDataActionPerformed(evt);
            }
        });
        jPanel3.add(CxAgruparData, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 150, 20));

        CxEntregaNaoRealizada.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxEntregaNaoRealizada.setSelected(true);
        CxEntregaNaoRealizada.setText("Entrega Não Realizada");
        CxEntregaNaoRealizada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxEntregaNaoRealizadaActionPerformed(evt);
            }
        });
        jPanel3.add(CxEntregaNaoRealizada, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 60, 160, 20));

        CxEntregaRealizada.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxEntregaRealizada.setText("Entrega Realizada");
        CxEntregaRealizada.setOpaque(false);
        CxEntregaRealizada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxEntregaRealizadaActionPerformed(evt);
            }
        });
        jPanel3.add(CxEntregaRealizada, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 90, 160, 20));

        cbCarros.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        cbCarros.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Carro 1", "Carro 2", "Carro 3", "Carro 4", "Carro 5" }));
        cbCarros.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbCarrosItemStateChanged(evt);
            }
        });
        cbCarros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbCarrosActionPerformed(evt);
            }
        });
        jPanel3.add(cbCarros, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 20, 140, 30));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 0, 350, 130));

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTablePedidosExp.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jTablePedidosExp.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pedido", "Cliente", "Cidade", "UF", "Prev. Carreg..", "Carro", "Obs.", "Data Cliente", "Cod. Repre.", "Nome Repre.", "Data Exp.", "Usuario Exp.", "Data Recebimento"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTablePedidosExp.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTablePedidosExp.setRowHeight(20);
        jTablePedidosExp.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTablePedidosExp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTablePedidosExpMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTablePedidosExp);
        if (jTablePedidosExp.getColumnModel().getColumnCount() > 0) {
            jTablePedidosExp.getColumnModel().getColumn(0).setPreferredWidth(80);
            jTablePedidosExp.getColumnModel().getColumn(1).setPreferredWidth(120);
            jTablePedidosExp.getColumnModel().getColumn(2).setPreferredWidth(120);
            jTablePedidosExp.getColumnModel().getColumn(3).setPreferredWidth(50);
            jTablePedidosExp.getColumnModel().getColumn(4).setPreferredWidth(90);
            jTablePedidosExp.getColumnModel().getColumn(5).setPreferredWidth(80);
            jTablePedidosExp.getColumnModel().getColumn(6).setPreferredWidth(200);
            jTablePedidosExp.getColumnModel().getColumn(7).setPreferredWidth(90);
            jTablePedidosExp.getColumnModel().getColumn(8).setPreferredWidth(70);
            jTablePedidosExp.getColumnModel().getColumn(9).setPreferredWidth(120);
            jTablePedidosExp.getColumnModel().getColumn(10).setPreferredWidth(80);
            jTablePedidosExp.getColumnModel().getColumn(11).setPreferredWidth(80);
            jTablePedidosExp.getColumnModel().getColumn(12).setPreferredWidth(90);
        }

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 990, 350));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 1010, 370));

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Filtro"));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel1.setText("Data Inicial");
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 70, 20));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("Data Final");
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 70, 70, 20));

        TxPedidoExp.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TxPedidoExp.setForeground(new java.awt.Color(0, 0, 204));
        TxPedidoExp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxPedidoExpActionPerformed(evt);
            }
        });
        TxPedidoExp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxPedidoExpKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxPedidoExpKeyTyped(evt);
            }
        });
        jPanel4.add(TxPedidoExp, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 190, 30));

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setToolTipText("Consultar");
        btnBusca.setContentAreaFilled(false);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel4.add(btnBusca, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 80, 40, 40));

        btnLimpar.setBackground(new java.awt.Color(255, 255, 255));
        btnLimpar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/editdelete.png"))); // NOI18N
        btnLimpar.setToolTipText("Limpar");
        btnLimpar.setContentAreaFilled(false);
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });
        jPanel4.add(btnLimpar, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, 20, 20));

        TxDataIniExp.setToolTipText("");
        TxDataIniExp.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        TxDataIniExp.addContainerListener(new java.awt.event.ContainerAdapter() {
            public void componentAdded(java.awt.event.ContainerEvent evt) {
                TxDataIniExpComponentAdded(evt);
            }
        });
        TxDataIniExp.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                TxDataIniExpAncestorAdded(evt);
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        TxDataIniExp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TxDataIniExpMouseClicked(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TxDataIniExpMouseExited(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                TxDataIniExpMouseReleased(evt);
            }
        });
        TxDataIniExp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxDataIniExpKeyPressed(evt);
            }
        });
        jPanel4.add(TxDataIniExp, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 130, 30));

        TxDataFinExp.setToolTipText("");
        TxDataFinExp.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        TxDataFinExp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxDataFinExpKeyPressed(evt);
            }
        });
        jPanel4.add(TxDataFinExp, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 90, 130, 30));

        TxRepreExp.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TxRepreExp.setForeground(new java.awt.Color(0, 0, 204));
        TxRepreExp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxRepreExpActionPerformed(evt);
            }
        });
        TxRepreExp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxRepreExpKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxRepreExpKeyTyped(evt);
            }
        });
        jPanel4.add(TxRepreExp, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 40, 100, 30));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setText("Pedido");
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 80, 20));

        btnLimpar1.setBackground(new java.awt.Color(255, 255, 255));
        btnLimpar1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLimpar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/editdelete.png"))); // NOI18N
        btnLimpar1.setToolTipText("Limpar");
        btnLimpar1.setContentAreaFilled(false);
        btnLimpar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpar1ActionPerformed(evt);
            }
        });
        jPanel4.add(btnLimpar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 20, 20, 20));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("Cod. Repre.");
        jPanel4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 20, 80, 20));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 320, 130));

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Ações"));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TxDataEntregaExp.setToolTipText("");
        TxDataEntregaExp.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        TxDataEntregaExp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxDataEntregaExpKeyPressed(evt);
            }
        });
        jPanel5.add(TxDataEntregaExp, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 130, 30));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setText("Data Recebimento");
        jPanel5.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 140, 20));

        btnReverter.setBackground(new java.awt.Color(255, 255, 255));
        btnReverter.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnReverter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnReverter.setText("Reverter");
        btnReverter.setToolTipText("Reverter");
        btnReverter.setContentAreaFilled(false);
        btnReverter.setEnabled(false);
        btnReverter.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnReverter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReverterActionPerformed(evt);
            }
        });
        jPanel5.add(btnReverter, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 40, 140, 40));

        btnLiberar.setBackground(new java.awt.Color(255, 255, 255));
        btnLiberar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLiberar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnLiberar.setText("Recebido");
        btnLiberar.setToolTipText("Consultar");
        btnLiberar.setContentAreaFilled(false);
        btnLiberar.setEnabled(false);
        btnLiberar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnLiberar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLiberarActionPerformed(evt);
            }
        });
        jPanel5.add(btnLiberar, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 80, 140, 40));
        btnLiberar.getAccessibleContext().setAccessibleDescription("Liberar");

        btnExportar.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar.setToolTipText("Exportar");
        btnExportar.setContentAreaFilled(false);
        btnExportar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel5.add(btnExportar, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 50, 40));

        btnExportar1.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/9629_32x32.png"))); // NOI18N
        btnExportar1.setToolTipText("Exportar");
        btnExportar1.setContentAreaFilled(false);
        btnExportar1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportar1ActionPerformed(evt);
            }
        });
        jPanel5.add(btnExportar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 50, 40));

        getContentPane().add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 0, 340, 130));

        setSize(new java.awt.Dimension(1046, 600));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void TxPedidoExpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxPedidoExpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxPedidoExpActionPerformed

    private void TxPedidoExpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxPedidoExpKeyPressed
       if (evt.getKeyCode()==KeyEvent.VK_ENTER){
        buscar();
       }   
    }//GEN-LAST:event_TxPedidoExpKeyPressed

    private void TxPedidoExpKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxPedidoExpKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_TxPedidoExpKeyTyped

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        buscar();
    }//GEN-LAST:event_btnBuscaActionPerformed

    public void buscar(){
        dataIni = ((JTextField)TxDataIniExp.getDateEditor().getUiComponent()).getText().replace("/", ".");
        dataFin = ((JTextField)TxDataFinExp.getDateEditor().getUiComponent()).getText().replace("/", ".");
        
        SimpleDateFormat formatador = new SimpleDateFormat("DD-MM-YYYY");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DefaultTableModel model = (DefaultTableModel) jTablePedidosExp.getModel();
            while (model.getRowCount() > 0) {
                model.removeRow(0);
            }
        AlbLiberacaoCarregamentoDAO dao = new AlbLiberacaoCarregamentoDAO();
        List<AlbLiberacaoCarregamentoDTO> list = new LinkedList<AlbLiberacaoCarregamentoDTO>();

        dao.V_pedidoEXP = TxPedidoExp.getText();
        dao.V_repreEXP = TxRepreExp.getText();
        
        list = dao.SQLBuscaEXP001(dataIni,dataFin);
                  
            for (int i = 0; i < list.size(); i++) {
               
//                //FATURADO SIM OU NAO    
//                soma = list.get(i).getQtd_pecas_solic() - list.get(i).getQtd_pecas_cancel();
//                if(soma > list.get(i).getQtd_pecas_atend()){faturado = "Sim";}else{faturado = "Não";}
            
                DataCompara = "";
                DataCompara =  list.get(i).getData_prev().format(formatter).toString();
                if (DataCompara.equals("01/01/9999")){DataPrevCarr = "";}else{DataPrevCarr =  list.get(i).getData_prev().format(formatter);}
                DataCompara = "";
                DataCompara =  list.get(i).getData_entrega().format(formatter).toString();
                if (DataCompara.equals("01/01/9999")){DataEntrega = "";}else{DataEntrega =  list.get(i).getData_entrega().format(formatter);}
                
//                    pedidonew = list.get(i).getNum_pedido();
//                    // NAO LEVAR PEDIDO COM O NUMERO IGUAL DEVIDO O FILTRO Qtd_pecas_solic - Qtd_pecas_cancel > Qtd_pecas_atend
//                    if (pedidonew == pedidoold){
//                    }else{
                        model.addRow(new Object[]{
                            list.get(i).getNum_pedido(),
                            list.get(i).getNom_cliente().trim(),    
                            list.get(i).getDen_cidade().trim(), 
                            list.get(i).getCod_uni_feder().trim(), 
                            DataPrevCarr,
                            list.get(i).getCarro().trim(),
                            list.get(i).getObs().trim(),
                            list.get(i).getPrz_entrega().format(formatter),
                            list.get(i).getCod_repres(),
                            list.get(i).getRaz_social().trim(),
                            list.get(i).getDat_aprova_exped(),
                            list.get(i).getUsu_aprova_exped(),
                            DataEntrega
                            //faturado
                        });
//                    }
//                    //MEMORIA O PEDIDO ANTERIOR
//                    pedidoold = pedidonew;
               
            }   
    }
    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        TxPedidoExp.setText("");
    }//GEN-LAST:event_btnLimparActionPerformed

    private void TxDataIniExpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxDataIniExpKeyPressed
        if (evt.getKeyCode()==KeyEvent.VK_ENTER){
   
        }

    }//GEN-LAST:event_TxDataIniExpKeyPressed

    private void TxDataFinExpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxDataFinExpKeyPressed
        if (evt.getKeyCode()==KeyEvent.VK_ENTER){
         
        }
    }//GEN-LAST:event_TxDataFinExpKeyPressed

    private void TxRepreExpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxRepreExpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxRepreExpActionPerformed

    private void TxRepreExpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxRepreExpKeyPressed
       if (evt.getKeyCode()==KeyEvent.VK_ENTER){
        buscar();
       }   
    }//GEN-LAST:event_TxRepreExpKeyPressed

    private void TxRepreExpKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxRepreExpKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_TxRepreExpKeyTyped

    private void btnLimpar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpar1ActionPerformed
        TxRepreExp.setText("");
    }//GEN-LAST:event_btnLimpar1ActionPerformed

    private void CxNaoFaturadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxNaoFaturadoActionPerformed
        CxFaturado.setSelected(false);
        cxbox();
    }//GEN-LAST:event_CxNaoFaturadoActionPerformed

   public void cxbox(){
        naoFaturadoCX = CxNaoFaturado.isSelected();
        FaturadoCX = CxFaturado.isSelected();
       // orderRepreCX = CxAgruparRepre1.isSelected();
        orderDataCX = CxAgruparData.isSelected();
        entregaRealizadaCX = CxEntregaRealizada.isSelected();
        entregaNaoRealizadaCX = CxEntregaNaoRealizada.isSelected();
//        moveisCX2 = CxMoveis.isSelected();
//        estofadosCX2 = CxEstofados.isSelected();
//        steelcaseCX2 = CxSteelcase.isSelected();
        buscar();
   }
    
    private void CxAgruparDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxAgruparDataActionPerformed
        jTablePedidosExp.setAutoCreateRowSorter(true);
        cxbox();
    }//GEN-LAST:event_CxAgruparDataActionPerformed

    private void CxEntregaRealizadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxEntregaRealizadaActionPerformed
            if (sysVariaveis.getUserGrant("CONFPEDEXPED", "E")){
                if (CxEntregaRealizada.isSelected()){
                    btnReverter.setEnabled(true);
                    btnLiberar.setEnabled(false);
                }else{
                    btnReverter.setEnabled(false);
                    btnLiberar.setEnabled(false);
                }
            }
        CxEntregaNaoRealizada.setSelected(false);
        cxbox();
    }//GEN-LAST:event_CxEntregaRealizadaActionPerformed

    private void TxDataEntregaExpKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxDataEntregaExpKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxDataEntregaExpKeyPressed

    private void btnReverterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReverterActionPerformed
        DefaultTableModel model = (DefaultTableModel) this.jTablePedidosExp.getModel();
        if (jTablePedidosExp.getSelectedRow()==-1){
            JOptionPane.showMessageDialog(this, "Selecione um pedido!");
        }else{
        int input1 = JOptionPane.showConfirmDialog(null, "Deseja reverter o pedido: "+model.getValueAt(this.jTablePedidosExp.convertRowIndexToModel(jTablePedidosExp.getSelectedRow()), 0).toString()+" ?");
        if (input1==0){
            AlbLiberacaoCarregamentoDAO dao = new AlbLiberacaoCarregamentoDAO();          
        try{
            dao.UPDATEdataCarregamento(model.getValueAt(this.jTablePedidosExp.convertRowIndexToModel(jTablePedidosExp.getSelectedRow()), 0).toString(), null);
            JOptionPane.showMessageDialog(this, "Pedido :"+model.getValueAt(this.jTablePedidosExp.convertRowIndexToModel(jTablePedidosExp.getSelectedRow()), 0).toString()+" foi revertido com sucesso!"); 
            buscar();
        } catch (Exception e) {} 
        }}
    }//GEN-LAST:event_btnReverterActionPerformed

    private void btnLiberarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLiberarActionPerformed
            DefaultTableModel model = (DefaultTableModel) this.jTablePedidosExp.getModel();
        if (jTablePedidosExp.getSelectedRow()==-1){
            JOptionPane.showMessageDialog(this, "Selecione um pedido!");
        }else{
        int input1 = JOptionPane.showConfirmDialog(null, "Deseja receber o pedido: "+model.getValueAt(this.jTablePedidosExp.convertRowIndexToModel(jTablePedidosExp.getSelectedRow()), 0).toString()+" ?");
        if (input1==0){
            AlbLiberacaoCarregamentoDAO dao = new AlbLiberacaoCarregamentoDAO();
            dataEntregaCX = ((JTextField)TxDataEntregaExp.getDateEditor().getUiComponent()).getText().replace("/", ".");
        try{
            dao.UPDATEdataCarregamento(model.getValueAt(this.jTablePedidosExp.convertRowIndexToModel(jTablePedidosExp.getSelectedRow()), 0).toString(), dataEntregaCX);
            JOptionPane.showMessageDialog(this, "Pedido "+model.getValueAt(this.jTablePedidosExp.convertRowIndexToModel(jTablePedidosExp.getSelectedRow()), 0).toString()+" foi recebido com sucesso na data "+dataEntregaCX); 
            buscar();
        } catch (Exception e) {} 
        }}
    }//GEN-LAST:event_btnLiberarActionPerformed

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try{
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx= file.showSaveDialog(null);
        if (xx==1){
            System.out.println("ARQUIVO NAO SELECIONADO");
        }else{    
            DefaultTableModel model = (DefaultTableModel) jTablePedidosExp.getModel();
            File arquivo = file.getSelectedFile();
            System.out.println(arquivo.getPath());

            // local do arquivo
            String filename= arquivo.getPath()+".xls" ;
            HSSFWorkbook workbook=new HSSFWorkbook();
            HSSFSheet sheet =  workbook.createSheet("SEXP001");
            // criando as linhas
            HSSFRow rowhead =   sheet.createRow((short)0);
            rowhead.createCell(0).setCellValue("Pedido");
            rowhead.createCell(1).setCellValue("Cliente");
            rowhead.createCell(2).setCellValue("Cidade");
            rowhead.createCell(3).setCellValue("UF");
            rowhead.createCell(4).setCellValue("Prev. Carreg.");
            rowhead.createCell(5).setCellValue("Carro");
            rowhead.createCell(6).setCellValue("Obs.");
            rowhead.createCell(7).setCellValue("Data Cliente");
            rowhead.createCell(8).setCellValue("Cod Rep.");
            rowhead.createCell(9).setCellValue("Nome Repre.");
            rowhead.createCell(10).setCellValue("Data Exp.");
            rowhead.createCell(11).setCellValue("Usuario Exp.");
            rowhead.createCell(12).setCellValue("Data Receb.");
            // definindo seus valores

            for (int i = 0; i < jTablePedidosExp.getRowCount(); i++) {
                HSSFRow row =   sheet.createRow((short)i+1);
                row.createCell(0).setCellValue(model.getValueAt(i, 0).toString());
                row.createCell(1).setCellValue(model.getValueAt(i, 1).toString());
                row.createCell(2).setCellValue(model.getValueAt(i, 2).toString());
                row.createCell(3).setCellValue(model.getValueAt(i, 3).toString());
                row.createCell(4).setCellValue(model.getValueAt(i, 4).toString());
                row.createCell(5).setCellValue(model.getValueAt(i, 5).toString());
                row.createCell(6).setCellValue(model.getValueAt(i, 6).toString());
                row.createCell(7).setCellValue(model.getValueAt(i, 7).toString());
                row.createCell(8).setCellValue(model.getValueAt(i, 8).toString());
                row.createCell(9).setCellValue(model.getValueAt(i, 9).toString());
                row.createCell(10).setCellValue(model.getValueAt(i,10).toString());
                row.createCell(11).setCellValue(model.getValueAt(i,11).toString());
                row.createCell(12).setCellValue(model.getValueAt(i,12).toString());
            }

            FileOutputStream fileOut =  new FileOutputStream(filename);
            workbook.write(fileOut);

            fileOut.close();
            JOptionPane.showMessageDialog(this, "Seu arquivo excel foi gerado!");
        }
        } catch ( Exception ex ) {System.out.println(ex);}
        
        
    }//GEN-LAST:event_btnExportarActionPerformed

    private void CxFaturadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxFaturadoActionPerformed
        CxNaoFaturado.setSelected(false);
        cxbox();
    }//GEN-LAST:event_CxFaturadoActionPerformed

    private void jTablePedidosExpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTablePedidosExpMouseClicked
            if (evt.getClickCount() == 2) {
                DefaultTableModel model = (DefaultTableModel) this.jTablePedidosExp.getModel();
                if(TxPedidoExp.getText().equals("")){
                    TxPedidoExp.setText(model.getValueAt(jTablePedidosExp.convertRowIndexToModel(jTablePedidosExp.getSelectedRow()), 0).toString());
                }else{
                    TxPedidoExp.setText(TxPedidoExp.getText()+","+model.getValueAt(jTablePedidosExp.convertRowIndexToModel(jTablePedidosExp.getSelectedRow()), 0).toString());
                }
           }
    }//GEN-LAST:event_jTablePedidosExpMouseClicked

    private void TxDataIniExpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxDataIniExpMouseClicked

    }//GEN-LAST:event_TxDataIniExpMouseClicked

    private void TxDataIniExpMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxDataIniExpMouseExited

    }//GEN-LAST:event_TxDataIniExpMouseExited

    private void TxDataIniExpMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxDataIniExpMouseReleased

    }//GEN-LAST:event_TxDataIniExpMouseReleased

    private void TxDataIniExpComponentAdded(java.awt.event.ContainerEvent evt) {//GEN-FIRST:event_TxDataIniExpComponentAdded

    }//GEN-LAST:event_TxDataIniExpComponentAdded

    private void TxDataIniExpAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_TxDataIniExpAncestorAdded

    }//GEN-LAST:event_TxDataIniExpAncestorAdded

    private void CxEntregaNaoRealizadaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxEntregaNaoRealizadaActionPerformed
            if (sysVariaveis.getUserGrant("CONFPEDEXPED", "I")){
                if (CxEntregaNaoRealizada.isSelected()){
                    btnLiberar.setEnabled(true);
                    btnReverter.setEnabled(false);
                }else{
                    btnLiberar.setEnabled(false);
                    btnReverter.setEnabled(false);
                }
            }
        CxEntregaRealizada.setSelected(false);
        cxbox();
    }//GEN-LAST:event_CxEntregaNaoRealizadaActionPerformed

    private void btnExportar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportar1ActionPerformed
       imprimir();
    }//GEN-LAST:event_btnExportar1ActionPerformed

    private void cbCarrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbCarrosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbCarrosActionPerformed

    private void cbCarrosItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbCarrosItemStateChanged
     
        if (cbCarros.getSelectedItem().toString().equals("Todos")){
             carros = "AND (pc.carro IN( pc.carro ) OR  pc.carro IS null )";
        }else{
            carros = "AND pc.carro IN( '"+cbCarros.getSelectedItem().toString()+"' )"; 
        }
        buscar();

    }//GEN-LAST:event_cbCarrosItemStateChanged

    public void imprimir(){
     DefaultTableModel model = (DefaultTableModel) jTablePedidosExp.getModel();
        String tex = "Pedido"+"|"
            +"Cliente             "+"|"
            +"Cidade      "+"|"
            +"UF"+"|"
            +"Prev. Car."+"|"
            +"Data Clie."+"|"
            +"Cod."+"|"
            +"Nome Repre.         "+"|"
            +"Carro     "+"|"
            +"Obs:                "+"|";
        String lin = "------"+"|"
            +"--------------------"+"|"
            +"------------"+"|"
            +"--"+"|"
            +"----------"+"|"
            +"----------"+"|"
            +"----"+"|"
            +"--------------------"+"|"
            +"----------"+"|"
            +"--------------------"+"|";
        String espacos50 = "                                                  ";
    for (int i = 0; i < jTablePedidosExp.getRowCount(); i++) {
        String tex0 = model.getValueAt(i, 0).toString()+espacos50; //6 pedido
        String tex1 = model.getValueAt(i, 1).toString()+espacos50; //20 cliente
        String tex2 = model.getValueAt(i, 2).toString()+espacos50; //12 cidade
        String tex3 = model.getValueAt(i, 3).toString()+espacos50; //2 uf
        String tex4 = model.getValueAt(i, 4).toString()+espacos50; // 10 prev      
        String tex5 = model.getValueAt(i, 7).toString()+espacos50; // 10 data
        String tex6 = model.getValueAt(i, 8).toString()+espacos50; // 4 cod
        String tex7 = model.getValueAt(i, 9).toString()+espacos50; // 20 nome
        String tex8 = model.getValueAt(i, 5).toString()+espacos50; // 10 carro
        String tex9 = model.getValueAt(i, 6).toString()+espacos50; //20 obs

        
        textoImpressao.add(tex0.substring(0, 6)+"|"
                +tex1.substring(0, 20)+"|"
                +tex2.substring(0, 12)+"|"
                +tex3.substring(0, 2)+"|"
                +tex4.substring(0, 10)+"|"
                +tex5.substring(0, 10)+"|"
                +tex6.substring(0, 4)+"|"
                +tex7.substring(0, 20)+"|"
                +tex8.substring(0, 10)+"|"
                +tex9.substring(0, 20)+"|"

        );
    }
    
            int LinhasPagina;
            int EspacoLinhas;
            int Pagina = 1;
            int Fonte = 7;
            int Espacamento = 30;
            LinhasPagina = 56;
            EspacoLinhas = 12;            
            
            Frame f = new Frame("Frame temporário");
            f.pack();
            
            Toolkit tk = f.getToolkit();           
            PrintJob pj = tk.getPrintJob(f, "print" , null); 
            
            if (pj != null) {
                for(int i = 0; i < textoImpressao.size(); i += LinhasPagina) {
                    Graphics g = pj.getGraphics();
                    g.setFont(new Font("Courier New", Font.BOLD, Fonte + 2));
                    g.setColor(Color.BLUE);
                    g.drawString( "[SISTEMA DE GESTÃO ALBERFLEX | " + "SGA - EXPEDIÇÃO - CONFERÊNCIA DE PEDIDOS", Espacamento, 20);
                    g.setFont(new Font("Courier New", Font.BOLD, Fonte));
                    g.setColor(Color.BLACK);
                    g.drawString( tex, Espacamento, 60);
                    g.setFont(new Font("Courier New", Font.PLAIN, Fonte));
                    g.drawString( lin, Espacamento, 65);
                    int y = 75;
                    for(int j = i; j < i + LinhasPagina; j++) {
                        if(j < textoImpressao.size()) {
                            g.drawString(textoImpressao.get(j).toString(), Espacamento, y);                        
                            y += EspacoLinhas;                            
                        }
                    }
                    g.drawString("pagina " + Pagina, Espacamento, y + Espacamento);
                    Pagina++;
                    g.dispose();
                }
                pj.end();
            }
            f.dispose();
   
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox CxAgruparData;
    private javax.swing.JCheckBox CxEntregaNaoRealizada;
    private javax.swing.JCheckBox CxEntregaRealizada;
    private javax.swing.JCheckBox CxFaturado;
    private javax.swing.JCheckBox CxNaoFaturado;
    private com.toedter.calendar.JDateChooser TxDataEntregaExp;
    private com.toedter.calendar.JDateChooser TxDataFinExp;
    private com.toedter.calendar.JDateChooser TxDataIniExp;
    private javax.swing.JTextField TxPedidoExp;
    private javax.swing.JTextField TxRepreExp;
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnExportar1;
    private javax.swing.JButton btnLiberar;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnLimpar1;
    private javax.swing.JButton btnReverter;
    private javax.swing.JComboBox<String> cbCarros;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTablePedidosExp;
    // End of variables declaration//GEN-END:variables
}
