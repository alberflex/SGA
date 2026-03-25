/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Vendas;

import API.sysVariaveis;
import Screen.SegurancaTrabalho.RCBM002srcListagemAcesso;
import br.com.alberflex.model.dao.AlbLiberacaoCarregamentoDAO;
import br.com.alberflex.model.dao.ProgramacaoMontagemPedidosDAO;
import br.com.alberflex.model.dto.AlbLiberacaoCarregamentoDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.PrintJob;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import util.Data;

/**
 *
 * @author ppereira
 */
public class SVEN013scrLiberacaoCarregamento2 extends javax.swing.JFrame implements Runnable {

    /**
     * Creates new form SVEN013scrLiberacaoCarregamento2
     */
    private List<String> textoImpressao = new ArrayList<String>();
    public static boolean moveisCX;
    public static boolean estofadosCX;
    public static boolean suspensosCX;
    public static boolean aguardandovendasCX;
    public static boolean aguardandofinaceiroCX;
    public static boolean liberadoCX;
    public static boolean bloqueadoCX;
    public static boolean montadosCX;
    public static boolean naomontadosCX;
    public static boolean agruparRepreCX;
    public static boolean agruparClienteCX;
    public static boolean agruparPedidoCX;
    public static boolean aprovarExpedCX;
    public static boolean steelcaseCX;
    public static boolean busca;

    public String Status;
    public String Montado;
    public String tipo;
    public String pedido;
    public String dataIni;
    public String dataFin;
    public String dataunlock;
    public int qtdPedido;
    public int pedidonovo;
    public int pedidovelho;
    public String String_comparar;
    public static String dataPrevisaoCarregamento;
    public String PedidosArray;
    //private static LocalDate formatter = LocalDate.ofPattern("dd.MM.uuuu HH;mm;ss");

    public SVEN013scrLiberacaoCarregamento2() {
        initComponents();
        TablePedidos.setAutoCreateRowSorter(true);
        CorNaLinha();
//        CorNaLinha2();
        moveisCX = true;
        estofadosCX = true;
        steelcaseCX = true;
        suspensosCX = false;
        aguardandovendasCX = false;
        aguardandofinaceiroCX = false;
        liberadoCX = false;
        bloqueadoCX = false;
        montadosCX = true;
        naomontadosCX = true;
        agruparRepreCX = false;
        aprovarExpedCX = false;
        busca = false;

        SimpleDateFormat formatador = new SimpleDateFormat("dd.MM.yyyy");
//        Data dataHoje = new Data();
//        TxDataFin1.setText(formatador.format(new Data().getDate2Timestamp(new java.util.Date())));
//        TxDataFin.setDate(new Data().getDate2Timestamp(new java.util.Date()));
//        TxDataIni.setDate(new Data().getDate2Timestamp(new java.util.Date()));

//        LocalDate hoje = LocalDate.now();
//        Date hoje1 = Date.from(hoje.atStartOfDay(ZoneId.systemDefault()).toInstant());
//        TxDataIni.setDate(hoje1);
        LocalDate localDate1 = LocalDate.now(); // Obtém a data atual
        LocalDate umAnoAtras = localDate1.minusYears(1);
        Date dataUmAnoAtras = Date.from(umAnoAtras.atStartOfDay(ZoneId.systemDefault()).toInstant());
        TxDataIni.setDate(dataUmAnoAtras);

        // Um ano à frente
        LocalDate umAnoFrente = localDate1.plusYears(1);
        Date dataUmAnoFrente = Date.from(umAnoFrente.atStartOfDay(ZoneId.systemDefault()).toInstant());
        TxDataFin.setDate(dataUmAnoFrente);
    }

    public void imprimir() {
        DefaultTableModel model = (DefaultTableModel) TablePedidos.getModel();
        String tex = "Pedido" + "|"
                + "Cliente                 " + "|"
                + "Cidade      " + "|"
                + "UF" + "|"
                + "Prev. Car." + "|"
                + "Data Clie." + "|"
                + "Cod." + "|"
                + "Nome Repre.             " + "|"
                + "Tipo" + "|"
                + "Status" + "|"
                + "Apon" + "|"
                + "Susp" + "|"
                + "Bloq" + "|";
        String lin = "------" + "|"
                + "------------------------" + "|"
                + "------------" + "|"
                + "--" + "|"
                + "----------" + "|"
                + "----------" + "|"
                + "----" + "|"
                + "------------------------" + "|"
                + "----" + "|"
                + "------" + "|"
                + "----" + "|"
                + "----" + "|"
                + "----" + "|";
        String espacos50 = "                                                  ";
        for (int i = 0; i < TablePedidos.getRowCount(); i++) {
            String tex0 = model.getValueAt(i, 0).toString() + espacos50; //6 pedido
            String tex1 = model.getValueAt(i, 1).toString() + espacos50; //20 cliente
            String tex2 = model.getValueAt(i, 2).toString() + espacos50; //12 cidade
            String tex3 = model.getValueAt(i, 3).toString() + espacos50; //2 uf
            String tex4 = model.getValueAt(i, 4).toString() + espacos50; // 10 prev      
            String tex5 = model.getValueAt(i, 5).toString() + espacos50; // 10 data
            String tex6 = model.getValueAt(i, 6).toString() + espacos50; // 4 cod
            String tex7 = model.getValueAt(i, 7).toString() + espacos50; // 20 nome 
            String tex8 = model.getValueAt(i, 9).toString() + espacos50; // 10 carro
            String tex9 = model.getValueAt(i, 10).toString() + espacos50; //20 obs
            String tex10 = model.getValueAt(i, 11).toString() + espacos50; //20 obs
            String tex11 = model.getValueAt(i, 17).toString() + espacos50; //20 obs
            String tex12 = model.getValueAt(i, 18).toString() + espacos50; //20 obs

            textoImpressao.add(tex0.substring(0, 6) + "|"
                    + tex1.substring(0, 24) + "|"
                    + tex2.substring(0, 12) + "|"
                    + tex3.substring(0, 2) + "|"
                    + tex4.substring(0, 10) + "|"
                    + tex5.substring(0, 10) + "|"
                    + tex6.substring(0, 4) + "|"
                    + tex7.substring(0, 24) + "|"
                    + tex8.substring(0, 4) + "|"
                    + tex9.substring(0, 6) + "|"
                    + tex10.substring(0, 4) + "|"
                    + tex11.substring(0, 4) + "|"
                    + tex12.substring(0, 4) + "|"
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
        PrintJob pj = tk.getPrintJob(f, "print", null);

        if (pj != null) {
            for (int i = 0; i < textoImpressao.size(); i += LinhasPagina) {
                Graphics g = pj.getGraphics();
                g.setFont(new Font("Courier New", Font.BOLD, Fonte + 2));
                g.setColor(Color.BLUE);
                g.drawString("[SISTEMA DE GESTÃO ALBERFLEX | " + "SGA - EXPEDIÇÃO - CONFERÊNCIA DE PEDIDOS", Espacamento, 20);
                g.setFont(new Font("Courier New", Font.BOLD, Fonte));
                g.setColor(Color.BLACK);
                g.drawString(tex, Espacamento, 60);
                g.setFont(new Font("Courier New", Font.PLAIN, Fonte));
                g.drawString(lin, Espacamento, 65);
                int y = 75;
                for (int j = i; j < i + LinhasPagina; j++) {
                    if (j < textoImpressao.size()) {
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

    public void CorNaLinha2() {
        TablePedidos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
                if (column == 4) {
                    LocalDate data2 = LocalDate.parse(value.toString(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                    // String formattedDateTime = ((LocalDate) data2);
                    Component c = renderer.getTableCellRendererComponent(table, data2, isSelected, hasFocus, row, column);
                }
                if (column == 3) {
                    String data2 = "ddd";
                    // String formattedDateTime = ((LocalDate) data2);
                    Component c = renderer.getTableCellRendererComponent(table, data2, isSelected, hasFocus, row, column);
                }
                Component c = renderer.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                Color c1 = table.getBackground();
                //Color c1 = new Color(240,240,240); //COR ATRAZ DA FONTE
                Color c2 = Color.BLACK;  //COR DA FONTE
                //Font font = new Font("tahoma",Font.PLAIN, 12);
                Object text = table.getValueAt(row, 10);
                Object text1 = table.getValueAt(row, 11);
                Object OrgPublico = table.getValueAt(row, 29);

                if (OrgPublico.toString().equals("05")) {
                    c1 = new Color(255, 255, 0); //COR ATRAZ DA FONTE
                }
                if (text.toString().equals("LI")) {
                    c2 = new Color(0, 102, 0);  //COR DA FONTE
                }
                if (text.toString().equals("BL")) {
                    c2 = new Color(204, 0, 0);  //COR DA FONTE
                }
                if (text.toString().equals("SU")) {
                    c2 = new Color(255, 0, 255);  //COR DA FONTE
                }
                if (text.toString().equals("AF")) {
                    c2 = new Color(0, 0, 204);  //COR DA FONTE
                }
                if (text.toString().equals("AV")) {
                    c2 = new Color(255, 102, 0);  //COR DA FONTE
                }
                if (text.toString().equals("AE")) {
                    c1 = new Color(102, 255, 102);  //COR DA FONTE
                }
                //MONTAGEM
                if (text1.toString().equals("Sim")) {
                    //c1 = new Color(255,255,204);
                    //font = new Font("tahoma", Font.BOLD, 12);     
                }
                if (isSelected) {
                    c1 = new Color(51, 153, 255);
                    c2 = Color.WHITE;
                }
                if (text.toString().equals("CF")) {
                    c1 = new Color(100, 100, 100); //COR ATRAZ DA FONTE
                    c2 = new Color(255, 255, 255);  //COR DA FONTE
                }
                c.setBackground(c1); //COR ATRAZ DA FONTE
                c.setForeground(c2); //COR DA FONTE
                //label.setFont(font);
                //label.setFont(new java.awt.Font("tahoma",1,6)); 
                return c;
            }
        });
    }

    public void CorNaLinha() {
        TablePedidos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                //Color c1 = new Color(240,240,240); //COR ATRAZ DA FONTE
                Color c2 = Color.BLACK;  //COR DA FONTE
                //Font font = new Font("tahoma",Font.PLAIN, 12);
                Object text = table.getValueAt(row, 10);
                Object text1 = table.getValueAt(row, 11);
                Object OrgPublico = table.getValueAt(row, 29);

                if (OrgPublico.toString().equals("05")) {
                    c1 = new Color(255, 255, 0); //COR ATRAZ DA FONTE
                }
                if (text.toString().equals("LI")) {
                    c2 = new Color(0, 102, 0);  //COR DA FONTE
                }
                if (text.toString().equals("BL")) {
                    c2 = new Color(204, 0, 0);  //COR DA FONTE
                }
                if (text.toString().equals("SU")) {
                    c2 = new Color(255, 0, 255);  //COR DA FONTE
                }
                if (text.toString().equals("AF")) {
                    c2 = new Color(0, 0, 204);  //COR DA FONTE
                }
                if (text.toString().equals("AV")) {
                    c2 = new Color(255, 102, 0);  //COR DA FONTE
                }
                if (text.toString().equals("AE")) {
                    c1 = new Color(102, 255, 102);  //COR DA FONTE
                }
                //MONTAGEM
                if (text1.toString().equals("Sim")) {
                    //c1 = new Color(255,255,204);
                    //font = new Font("tahoma", Font.BOLD, 12);     
                }
                if (isSelected) {
                    c1 = new Color(51, 153, 255);
                    c2 = Color.WHITE;
                }
                if (text.toString().equals("CF")) {
                    c1 = new Color(100, 100, 100); //COR ATRAZ DA FONTE
                    c2 = new Color(255, 255, 255);  //COR DA FONTE
                }
                label.setBackground(c1); //COR ATRAZ DA FONTE
                label.setForeground(c2); //COR DA FONTE
                //label.setFont(font);
                //label.setFont(new java.awt.Font("tahoma",1,6)); 
                return label;
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablePedidos = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        CxAgruparRepre = new javax.swing.JCheckBox();
        CxAgruparCliente = new javax.swing.JCheckBox();
        CxAgruparPedidos = new javax.swing.JCheckBox();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        TxPedido = new javax.swing.JTextField();
        btnBusca = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        TxDataFin = new com.toedter.calendar.JDateChooser();
        TxRepre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnLimpar1 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        TxDataIni = new com.toedter.calendar.JDateChooser();
        jPanel6 = new javax.swing.JPanel();
        CxMoveis = new javax.swing.JCheckBox();
        CxEstofados = new javax.swing.JCheckBox();
        CxSteelcase = new javax.swing.JCheckBox();
        jPanel5 = new javax.swing.JPanel();
        CxLiberado = new javax.swing.JCheckBox();
        CxSuspenso = new javax.swing.JCheckBox();
        CxAprovaExped = new javax.swing.JCheckBox();
        CxBloqueado = new javax.swing.JCheckBox();
        CxAguardandoFinanceiro = new javax.swing.JCheckBox();
        CxAguardandoVendas = new javax.swing.JCheckBox();
        jPanel7 = new javax.swing.JPanel();
        btnConfirma = new javax.swing.JButton();
        btnReversao = new javax.swing.JButton();
        btnExportar = new javax.swing.JButton();
        btnExportar1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        TxValorSaldo = new javax.swing.JTextField();
        TxValorTotal = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        TxQtd = new javax.swing.JTextField();
        jPanel8 = new javax.swing.JPanel();
        CxMontados = new javax.swing.JCheckBox();
        CxNaoMontados = new javax.swing.JCheckBox();
        CxCargaFeita = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Liberação Carregamento");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder()));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        TablePedidos.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        TablePedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pedido", "Cliente", "Cidade", "UF", "Prev. Carreg.", "Data Cliente", "Cod Repres.", "Nome Repres.", "Nat. Oper.", "Tipo", "Status", "Apontamento", "Data Apont.", "Versão Atual", "Aprov. Comis.", "Data Comis.", "Aprov. Fin", "Suspenso", "Bloqueio", "Mot. Bloqueio", "Data Desbloq.", "Mot. Desbloqueio", "Usuário Rev. Fin.", "Aprov. Exp.", "Usuário Exp.", "Data Exp.", "Prazo Prod.", "Dias Frete", "Frete", "Tipo Cliente"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TablePedidos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        TablePedidos.setMinimumSize(new java.awt.Dimension(300, 32));
        TablePedidos.setName(""); // NOI18N
        TablePedidos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        TablePedidos.getTableHeader().setReorderingAllowed(false);
        TablePedidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablePedidosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TablePedidos);
        if (TablePedidos.getColumnModel().getColumnCount() > 0) {
            TablePedidos.getColumnModel().getColumn(0).setPreferredWidth(70);
            TablePedidos.getColumnModel().getColumn(1).setPreferredWidth(190);
            TablePedidos.getColumnModel().getColumn(2).setPreferredWidth(130);
            TablePedidos.getColumnModel().getColumn(3).setPreferredWidth(40);
            TablePedidos.getColumnModel().getColumn(4).setPreferredWidth(85);
            TablePedidos.getColumnModel().getColumn(5).setPreferredWidth(85);
            TablePedidos.getColumnModel().getColumn(6).setPreferredWidth(70);
            TablePedidos.getColumnModel().getColumn(7).setPreferredWidth(130);
            TablePedidos.getColumnModel().getColumn(8).setPreferredWidth(70);
            TablePedidos.getColumnModel().getColumn(9).setPreferredWidth(55);
            TablePedidos.getColumnModel().getColumn(10).setPreferredWidth(55);
            TablePedidos.getColumnModel().getColumn(11).setPreferredWidth(60);
            TablePedidos.getColumnModel().getColumn(12).setPreferredWidth(90);
            TablePedidos.getColumnModel().getColumn(13).setPreferredWidth(80);
            TablePedidos.getColumnModel().getColumn(14).setPreferredWidth(80);
            TablePedidos.getColumnModel().getColumn(15).setPreferredWidth(90);
            TablePedidos.getColumnModel().getColumn(16).setPreferredWidth(80);
            TablePedidos.getColumnModel().getColumn(17).setPreferredWidth(80);
            TablePedidos.getColumnModel().getColumn(18).setPreferredWidth(80);
            TablePedidos.getColumnModel().getColumn(19).setPreferredWidth(200);
            TablePedidos.getColumnModel().getColumn(20).setPreferredWidth(80);
            TablePedidos.getColumnModel().getColumn(21).setPreferredWidth(200);
            TablePedidos.getColumnModel().getColumn(22).setPreferredWidth(80);
            TablePedidos.getColumnModel().getColumn(23).setPreferredWidth(80);
            TablePedidos.getColumnModel().getColumn(24).setPreferredWidth(100);
            TablePedidos.getColumnModel().getColumn(25).setPreferredWidth(90);
            TablePedidos.getColumnModel().getColumn(26).setPreferredWidth(90);
            TablePedidos.getColumnModel().getColumn(27).setPreferredWidth(90);
            TablePedidos.getColumnModel().getColumn(28).setPreferredWidth(60);
            TablePedidos.getColumnModel().getColumn(29).setPreferredWidth(60);
        }

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1040, 360));

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Ordenar"));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CxAgruparRepre.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxAgruparRepre.setText("Repres.");
        CxAgruparRepre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxAgruparRepreActionPerformed(evt);
            }
        });
        jPanel3.add(CxAgruparRepre, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 80, 20));

        CxAgruparCliente.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxAgruparCliente.setText("Clientes");
        CxAgruparCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxAgruparClienteActionPerformed(evt);
            }
        });
        jPanel3.add(CxAgruparCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 80, 20));

        CxAgruparPedidos.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxAgruparPedidos.setText("Pedidos");
        CxAgruparPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxAgruparPedidosActionPerformed(evt);
            }
        });
        jPanel3.add(CxAgruparPedidos, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 80, 20));

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Filtro"));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("Data Final");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("Cod. Repre.");

        TxPedido.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TxPedido.setForeground(new java.awt.Color(0, 0, 204));
        TxPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxPedidoActionPerformed(evt);
            }
        });
        TxPedido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxPedidoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxPedidoKeyTyped(evt);
            }
        });

        btnBusca.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBusca.setToolTipText("Consultar");
        btnBusca.setContentAreaFilled(false);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });

        btnLimpar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/editdelete.png"))); // NOI18N
        btnLimpar.setToolTipText("Limpar");
        btnLimpar.setContentAreaFilled(false);
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });

        TxDataFin.setToolTipText("");
        TxDataFin.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        TxDataFin.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxDataFinKeyPressed(evt);
            }
        });

        TxRepre.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TxRepre.setForeground(new java.awt.Color(0, 0, 204));
        TxRepre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxRepreActionPerformed(evt);
            }
        });
        TxRepre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxRepreKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxRepreKeyTyped(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setText("Pedido");

        btnLimpar1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnLimpar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/editdelete.png"))); // NOI18N
        btnLimpar1.setToolTipText("Limpar");
        btnLimpar1.setContentAreaFilled(false);
        btnLimpar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpar1ActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel9.setText("Data Inicial");

        TxDataIni.setToolTipText("");
        TxDataIni.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        TxDataIni.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                TxDataIniKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(4, 4, 4)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(TxPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(TxRepre))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(90, 90, 90)
                                .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(btnLimpar1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TxDataIni, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(10, 10, 10)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(TxDataFin, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(0, 6, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(2, 2, 2)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpar, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpar1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TxPedido, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxRepre, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(TxDataIni, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TxDataFin, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBusca, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Tipo"));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CxMoveis.setSelected(true);
        CxMoveis.setText("Moveis");
        CxMoveis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxMoveisActionPerformed(evt);
            }
        });
        jPanel6.add(CxMoveis, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 80, 20));

        CxEstofados.setSelected(true);
        CxEstofados.setText("Estofados");
        CxEstofados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxEstofadosActionPerformed(evt);
            }
        });
        jPanel6.add(CxEstofados, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 80, 20));

        CxSteelcase.setSelected(true);
        CxSteelcase.setText("SteelCase");
        CxSteelcase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxSteelcaseActionPerformed(evt);
            }
        });
        jPanel6.add(CxSteelcase, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 80, 20));

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Status (Apenas)"));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CxLiberado.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxLiberado.setForeground(new java.awt.Color(0, 102, 0));
        CxLiberado.setText("Liberados (LI)");
        CxLiberado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxLiberadoActionPerformed(evt);
            }
        });
        jPanel5.add(CxLiberado, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 120, 20));

        CxSuspenso.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxSuspenso.setForeground(new java.awt.Color(255, 0, 255));
        CxSuspenso.setText("Suspensos (SU)");
        CxSuspenso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxSuspensoActionPerformed(evt);
            }
        });
        jPanel5.add(CxSuspenso, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 120, 20));

        CxAprovaExped.setBackground(new java.awt.Color(102, 255, 102));
        CxAprovaExped.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxAprovaExped.setText("Aprov. Exped. (AE)");
        CxAprovaExped.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxAprovaExpedActionPerformed(evt);
            }
        });
        jPanel5.add(CxAprovaExped, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 100, 140, 20));

        CxBloqueado.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxBloqueado.setForeground(new java.awt.Color(204, 0, 0));
        CxBloqueado.setText("Bloqueados (BL)");
        CxBloqueado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxBloqueadoActionPerformed(evt);
            }
        });
        jPanel5.add(CxBloqueado, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 120, 20));

        CxAguardandoFinanceiro.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxAguardandoFinanceiro.setForeground(new java.awt.Color(0, 0, 204));
        CxAguardandoFinanceiro.setText("Aguar. Financ. (AF)");
        CxAguardandoFinanceiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxAguardandoFinanceiroActionPerformed(evt);
            }
        });
        jPanel5.add(CxAguardandoFinanceiro, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 60, 140, 20));

        CxAguardandoVendas.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxAguardandoVendas.setForeground(new java.awt.Color(255, 102, 0));
        CxAguardandoVendas.setText("Aguar. Vendas (AV)");
        CxAguardandoVendas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxAguardandoVendasActionPerformed(evt);
            }
        });
        jPanel5.add(CxAguardandoVendas, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 30, 140, 20));

        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Ação"));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnConfirma.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnConfirma.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirma.setText("Liberar");
        btnConfirma.setToolTipText("Liberar");
        btnConfirma.setContentAreaFilled(false);
        btnConfirma.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnConfirma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmaActionPerformed(evt);
            }
        });
        jPanel7.add(btnConfirma, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 120, 40));

        btnReversao.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnReversao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnReversao.setText("Reverter");
        btnReversao.setToolTipText("Reverter");
        btnReversao.setContentAreaFilled(false);
        btnReversao.setEnabled(false);
        btnReversao.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnReversao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReversaoActionPerformed(evt);
            }
        });
        jPanel7.add(btnReversao, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 130, 30));

        btnExportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar.setText("Exportar Excel");
        btnExportar.setToolTipText("Exportar");
        btnExportar.setContentAreaFilled(false);
        btnExportar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel7.add(btnExportar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, 50, 40));

        btnExportar1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/9629_32x32.png"))); // NOI18N
        btnExportar1.setText("Imprimir");
        btnExportar1.setToolTipText("Exportar");
        btnExportar1.setContentAreaFilled(false);
        btnExportar1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportar1ActionPerformed(evt);
            }
        });
        jPanel7.add(btnExportar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 20, 50, 40));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setText("Valor Saldo");

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Totais Pedidos");

        TxValorSaldo.setEditable(false);
        TxValorSaldo.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        TxValorSaldo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxValorSaldoActionPerformed(evt);
            }
        });

        TxValorTotal.setEditable(false);
        TxValorTotal.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Valor Total");

        TxQtd.setEditable(false);
        TxQtd.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N

        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Filtro"));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        CxMontados.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxMontados.setSelected(true);
        CxMontados.setText("Montados");
        CxMontados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxMontadosActionPerformed(evt);
            }
        });
        jPanel8.add(CxMontados, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 110, 20));

        CxNaoMontados.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxNaoMontados.setSelected(true);
        CxNaoMontados.setText("Não Montados");
        CxNaoMontados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxNaoMontadosActionPerformed(evt);
            }
        });
        jPanel8.add(CxNaoMontados, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 110, 20));

        CxCargaFeita.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        CxCargaFeita.setText("Carga Feita");
        CxCargaFeita.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CxCargaFeitaActionPerformed(evt);
            }
        });
        jPanel8.add(CxCargaFeita, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 110, 20));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(346, 346, 346)
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(TxQtd, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(80, 80, 80)
                                        .addComponent(TxValorTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(20, 20, 20)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(TxValorSaldo, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1068, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxQtd, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxValorTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxValorSaldo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        setSize(new java.awt.Dimension(1109, 601));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void TxPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxPedidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxPedidoActionPerformed

    private void TxPedidoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxPedidoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            thread();
            //buscar();
        }
    }//GEN-LAST:event_TxPedidoKeyPressed

    private void TxPedidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxPedidoKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_TxPedidoKeyTyped

    public void cxbox() {

        moveisCX = CxMoveis.isSelected();
        estofadosCX = CxEstofados.isSelected();
        montadosCX = CxMontados.isSelected();
        naomontadosCX = CxNaoMontados.isSelected();
        liberadoCX = CxLiberado.isSelected();
        bloqueadoCX = CxBloqueado.isSelected();
        agruparRepreCX = CxAgruparRepre.isSelected();
        agruparClienteCX = CxAgruparCliente.isSelected();
        agruparPedidoCX = CxAgruparPedidos.isSelected();
        suspensosCX = CxSuspenso.isSelected();
        aguardandofinaceiroCX = CxAguardandoFinanceiro.isSelected();
        aguardandovendasCX = CxAguardandoVendas.isSelected();
        steelcaseCX = CxSteelcase.isSelected();
        aprovarExpedCX = CxAprovaExped.isSelected();

        if (sysVariaveis.getUserGrant("LIBCARREGAMENTO", "A")) {
            if (CxAprovaExped.isSelected()) {
                btnConfirma.setEnabled(false);
            } else {
                btnConfirma.setEnabled(true);
            }
        }
        if (sysVariaveis.getUserGrant("LIBCARREGAMENTO", "I")) {
            if (CxAprovaExped.isSelected()) {
                btnConfirma.setEnabled(false);
                btnReversao.setEnabled(true);
            } else {
                btnConfirma.setEnabled(true);
                btnReversao.setEnabled(false);
            }
        }
        thread();
        //buscar();
    }


    private void CxMoveisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxMoveisActionPerformed
        cxbox();

    }//GEN-LAST:event_CxMoveisActionPerformed

    private void CxEstofadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxEstofadosActionPerformed
        cxbox();

    }//GEN-LAST:event_CxEstofadosActionPerformed

    private void CxMontadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxMontadosActionPerformed
        if (CxMontados.isSelected()) {
            // CxNaoMontados.setSelected(false);
            // cxbox();
        }
        cxbox();
    }//GEN-LAST:event_CxMontadosActionPerformed

    private void CxNaoMontadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxNaoMontadosActionPerformed
        if (CxNaoMontados.isSelected()) {
            //CxMontados.setSelected(false);
            //cxbox();
        }
        cxbox();

    }//GEN-LAST:event_CxNaoMontadosActionPerformed

    private void CxLiberadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxLiberadoActionPerformed
        if (CxLiberado.isSelected()) {
            CxBloqueado.setSelected(false);
            CxSuspenso.setSelected(false);
            CxAguardandoFinanceiro.setSelected(false);
            CxAguardandoVendas.setSelected(false);
            CxAprovaExped.setSelected(false);
        }
        cxbox();

    }//GEN-LAST:event_CxLiberadoActionPerformed

    private void CxBloqueadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxBloqueadoActionPerformed
        if (CxBloqueado.isSelected()) {
            CxLiberado.setSelected(false);
            CxSuspenso.setSelected(false);
            CxAguardandoFinanceiro.setSelected(false);
            CxAguardandoVendas.setSelected(false);
            CxAprovaExped.setSelected(false);
        }
        cxbox();

    }//GEN-LAST:event_CxBloqueadoActionPerformed

    private void CxAgruparRepreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxAgruparRepreActionPerformed
        TablePedidos.setAutoCreateRowSorter(true);
        if (CxAgruparRepre.isSelected()) {
            CxAgruparCliente.setSelected(false);
            CxAgruparPedidos.setSelected(false);
        }

        cxbox();

    }//GEN-LAST:event_CxAgruparRepreActionPerformed

    private void CxSuspensoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxSuspensoActionPerformed
        if (CxSuspenso.isSelected()) {
            CxLiberado.setSelected(false);
            CxBloqueado.setSelected(false);
            CxAguardandoFinanceiro.setSelected(false);
            CxAguardandoVendas.setSelected(false);
            CxAprovaExped.setSelected(false);
        }

        cxbox();

    }//GEN-LAST:event_CxSuspensoActionPerformed

    private void CxAguardandoFinanceiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxAguardandoFinanceiroActionPerformed

        if (CxAguardandoFinanceiro.isSelected()) {
            CxLiberado.setSelected(false);
            CxBloqueado.setSelected(false);
            CxSuspenso.setSelected(false);
            CxAguardandoVendas.setSelected(false);
            CxAprovaExped.setSelected(false);
        }
        cxbox();

    }//GEN-LAST:event_CxAguardandoFinanceiroActionPerformed

    private void CxAguardandoVendasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxAguardandoVendasActionPerformed
        if (CxAguardandoVendas.isSelected()) {
            CxLiberado.setSelected(false);
            CxBloqueado.setSelected(false);
            CxSuspenso.setSelected(false);
            CxAguardandoFinanceiro.setSelected(false);
            CxAprovaExped.setSelected(false);
        }
        cxbox();

    }//GEN-LAST:event_CxAguardandoVendasActionPerformed

    private void btnConfirmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmaActionPerformed
        if (TablePedidos.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um pedido para aprovação!");
        } else {
            DefaultTableModel model = (DefaultTableModel) this.TablePedidos.getModel();
            int input1 = JOptionPane.showConfirmDialog(null, "Deseja aprovar o pedido: " + model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 0).toString() + " ?");
            if (input1 == 0) {

                if (model.getValueAt(TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 10).toString().equals("LI") && model.getValueAt(TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 11).toString().equals("Sim")) {
                    new SVEN013scrLiberacaoCarregamento2Liberacao().setVisible(true);
                    SVEN013scrLiberacaoCarregamento2Liberacao.pedido = model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 0).toString();
                    //while (model.getRowCount() > 0) {model.removeRow(0);}
                } else {
                    if (model.getValueAt(TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 10).toString().equals("BL")) {
                        JOptionPane.showMessageDialog(this, "Pedido Bloquado.");
                    }
                    if (model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 11).toString().equals("Não")) {
                        JOptionPane.showMessageDialog(this, "Pedido não montado.");
                    }
                    if (model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 10).toString().equals("AF")) {
                        JOptionPane.showMessageDialog(this, "Pedido Aguardando Financeiro.");
                    }
                    if (model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 10).toString().equals("AV")) {
                        JOptionPane.showMessageDialog(this, "Pedido Aguardando Vendas.");
                    }
                    if (model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 10).toString().equals("SU")) {
                        JOptionPane.showMessageDialog(this, "Pedido Suspenso:");
                    }

                }
            }
        }
    }//GEN-LAST:event_btnConfirmaActionPerformed

    private void CxAprovaExpedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxAprovaExpedActionPerformed
        if (CxAprovaExped.isSelected()) {
            CxLiberado.setSelected(false);
            CxBloqueado.setSelected(false);
            CxSuspenso.setSelected(false);
            CxAguardandoFinanceiro.setSelected(false);
            CxAguardandoVendas.setSelected(false);
        }
        cxbox();

    }//GEN-LAST:event_CxAprovaExpedActionPerformed


    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed
        TxPedido.setText("");
    }//GEN-LAST:event_btnLimparActionPerformed

    private void CxSteelcaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxSteelcaseActionPerformed
        cxbox();
    }//GEN-LAST:event_CxSteelcaseActionPerformed

    private void TablePedidosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablePedidosMouseClicked
        if (evt.getClickCount() == 2) {
            DefaultTableModel model = (DefaultTableModel) this.TablePedidos.getModel();
            if (TxPedido.getText().equals("")) {
                TxPedido.setText(model.getValueAt(TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 0).toString());
            } else {
                TxPedido.setText(TxPedido.getText() + "," + model.getValueAt(TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 0).toString());
            }
        }
    }//GEN-LAST:event_TablePedidosMouseClicked

    private void btnReversaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReversaoActionPerformed

        if (TablePedidos.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um pedido para reverção!");
        } else {
            DefaultTableModel model = (DefaultTableModel) this.TablePedidos.getModel();
            int input1 = JOptionPane.showConfirmDialog(null, "Deseja reverter o pedido: " + model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 0).toString() + " ?");
            if (input1 == 0) {
                if (model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 10).toString().equals("AE")) {
                    AlbLiberacaoCarregamentoDAO dao = new AlbLiberacaoCarregamentoDAO();
                    try {
                        dao.UPDATEReverterExped(model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 0).toString());
                        dao.DELETEdataCarregamento(model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 0).toString());
                        JOptionPane.showMessageDialog(this, "Pedido :" + model.getValueAt(this.TablePedidos.convertRowIndexToModel(TablePedidos.getSelectedRow()), 0).toString() + " foi revertido com sucesso!");
                        thread();
                        //buscar();
                    } catch (Exception e) {
                    }
                }
            }
        }
    }//GEN-LAST:event_btnReversaoActionPerformed

    private void TxDataFinKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxDataFinKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            thread();
            //buscar();
        }
    }//GEN-LAST:event_TxDataFinKeyPressed

    private void TxRepreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxRepreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxRepreActionPerformed

    private void TxRepreKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxRepreKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            thread();
            //buscar();
        }
    }//GEN-LAST:event_TxRepreKeyPressed

    private void TxRepreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxRepreKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_TxRepreKeyTyped

    private void btnLimpar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpar1ActionPerformed
        TxRepre.setText("");
    }//GEN-LAST:event_btnLimpar1ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
//        if (busca){
//                            thread();
//                //buscar();
//            busca = false;
//        }
    }//GEN-LAST:event_formWindowActivated

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try {
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx = file.showSaveDialog(null);
            if (xx == 1) {
                System.out.println("ARQUIVO NAO SELECIONADO");
            } else {
                DefaultTableModel model = (DefaultTableModel) TablePedidos.getModel();
                File arquivo = file.getSelectedFile();
                System.out.println(arquivo.getPath());

                // local do arquivo
                String filename = arquivo.getPath() + ".xls";
                HSSFWorkbook workbook = new HSSFWorkbook();
                HSSFSheet sheet = workbook.createSheet("SEXP001");
                // criando as linhas
                HSSFRow rowhead = sheet.createRow((short) 0);
                //QUANTIDADE DE COLUNAS DA TABELA
                int QuantidadeDeColunas = 29;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                    rowhead.createCell(i).setCellValue(TablePedidos.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < TablePedidos.getRowCount(); i++) {
                    HSSFRow row = sheet.createRow((short) i + 1);
                    for (int p = 0; p < QuantidadeDeColunas + 1; p++) {
                        row.createCell(p).setCellValue(model.getValueAt(i, p).toString());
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

    private void CxAgruparPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxAgruparPedidosActionPerformed
        TablePedidos.setAutoCreateRowSorter(true);
        if (CxAgruparPedidos.isSelected()) {
            CxAgruparRepre.setSelected(false);
            CxAgruparCliente.setSelected(false);
        }
        cxbox();
    }//GEN-LAST:event_CxAgruparPedidosActionPerformed

    private void CxAgruparClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxAgruparClienteActionPerformed
        TablePedidos.setAutoCreateRowSorter(true);
        if (CxAgruparCliente.isSelected()) {
            CxAgruparRepre.setSelected(false);
            CxAgruparPedidos.setSelected(false);
        }
        cxbox();
    }//GEN-LAST:event_CxAgruparClienteActionPerformed

    private void btnExportar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportar1ActionPerformed
        imprimir();
    }//GEN-LAST:event_btnExportar1ActionPerformed

    private void CxCargaFeitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CxCargaFeitaActionPerformed
        cxbox();
    }//GEN-LAST:event_CxCargaFeitaActionPerformed

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        thread();
        //buscar();
    }//GEN-LAST:event_btnBuscaActionPerformed


    private void TxDataIniKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxDataIniKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxDataIniKeyPressed

    private void TxValorSaldoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxValorSaldoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxValorSaldoActionPerformed

    public void run() {
        try {
            buscar();
        } catch (Exception ex) {
            Logger.getLogger(SVEN013scrLiberacaoCarregamento2.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void thread() {
        btnBusca.setEnabled(false);
        CxMoveis.setEnabled(false);
        CxEstofados.setEnabled(false);
        CxSteelcase.setEnabled(false);
        CxAgruparRepre.setEnabled(false);
        CxAgruparCliente.setEnabled(false);
        CxAgruparPedidos.setEnabled(false);
        CxMontados.setEnabled(false);
        CxNaoMontados.setEnabled(false);
        CxLiberado.setEnabled(false);
        CxSuspenso.setEnabled(false);
        CxBloqueado.setEnabled(false);
        CxAguardandoVendas.setEnabled(false);
        CxAguardandoFinanceiro.setEnabled(false);
        CxAprovaExped.setEnabled(false);
        btnExportar1.setEnabled(false);
        btnExportar.setEnabled(false);
        btnConfirma.setEnabled(false);
        btnReversao.setEnabled(false);
        TxPedido.setEnabled(false);
        TxRepre.setEnabled(false);
        TxDataIni.setEnabled(false);
        TxDataFin.setEnabled(false);

        Thread Thread = new Thread(this);
        Thread.start();
    }

    public void buscar() throws ClassNotFoundException, IOException, SQLException, Exception {
        dataIni = ((JTextField) TxDataIni.getDateEditor().getUiComponent()).getText().replace("/", ".");
        dataFin = ((JTextField) TxDataFin.getDateEditor().getUiComponent()).getText().replace("/", ".");
        qtdPedido = 0;
        pedidovelho = 0;
        pedidonovo = 0;
        TxValorSaldo.setText("");
        TxValorTotal.setText("");
        TxQtd.setText("");

        SimpleDateFormat formatador = new SimpleDateFormat("DD-MM-YYYY");

        DefaultTableModel model = (DefaultTableModel) TablePedidos.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }

        AlbLiberacaoCarregamentoDAO dao = new AlbLiberacaoCarregamentoDAO();
        List<AlbLiberacaoCarregamentoDTO> list = new LinkedList<AlbLiberacaoCarregamentoDTO>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        dao.V_pedido = TxPedido.getText();
        dao.V_repre = TxRepre.getText();
        PedidosArray = "";

        System.out.println(dataIni);
        System.out.println(dataFin);

        list = dao.SQLBusca(dataIni, dataFin);

        for (int i = 0; i < list.size(); i++) {
            Status = "";
            Montado = "";
            tipo = "";

            //MOTANDO
            if (dao.isMontagem(list.get(i).getNum_pedido(), list.get(i).getTipo_item())) {
                Montado = "Sim";
            } else {
                Montado = "Não";
            }

            //STEEL CASE
            if (list.get(i).getCod_familia().equals("STC")) {
                Montado = "Sim";
                tipo = "S";
            } else {
                tipo = list.get(i).getTipo_item();
            }

            try {
                //SUSPENSO 
                //if (list.get(i).getIes_sit_pedido().equals("S")){Status = "SU";}else{
                //LIBERADO   dat_unlock IS NOT NULL
                if (list.get(i).getVersao_atual().equals("S") && list.get(i).getAprovado().equals("S") && list.get(i).getAprova_financ().equals("S")) {
                    Status = "LI";
                } else {
                    //AGUARDANDO FINANCEIRO
                    if (list.get(i).getVersao_atual().equals("S") && list.get(i).getAprovado().equals("S") && list.get(i).getAprova_financ().equals(" ")) {
                        Status = "AF";
                    } else {
                        //AGUARDANDO VENDAS
                        if (list.get(i).getVersao_atual().equals("S") && list.get(i).getAprovado().equals("N")) {
                            Status = "AV";
                        } else {
                            // Status = "XX";
                        }
                    }
                }
                //} 
            } catch (Exception e) {
                System.out.println("erro 1 " + list.get(i).getNum_pedido());
            }

            try { //LIBERADO EXPEDICAO
                if (list.get(i).getAprova_exped().equals("S")) {
                    Status = "AE";
                }
            } catch (Exception e) {
                System.out.println("erro 2 " + list.get(i).getNum_pedido());
            }

            dataunlock = "";
            String_comparar = "";
            String_comparar = list.get(i).getDat_unlock().format(formatter).toString();

            try {//BLOQUEADO
                if (list.get(i).getTip_lock().equals("P") && String_comparar.equals("01/01/9999")) {
                    Status = "BL";
                }
                if (String_comparar.equals("01/01/9999")) {
                    dataunlock = "";
                } else {
                    dataunlock = String_comparar;
                }
            } catch (Exception e) {
                System.out.println("erro 3 " + list.get(i).getNum_pedido());
            }

            //SUSPENSO
            if (list.get(i).getIes_sit_pedido().equals("S")) {
                Status = "SU";
            }

            System.out.println(list.get(i).getNum_pedido());

            if (montadosCX && Montado.equals("Sim")) {
                //VERIFICA SE EXISTE ITEM MONTADO PARCIAL

                if (!dao.isFaltaMontagem(list.get(i).getNum_pedido()) || tipo.equals("S")) {

                    //CRIA A STRING QUE VAI APLICAR NO FILTRO PARA PEGAR O VALORTOTAL E VALORSALDO
                    if (PedidosArray.equals("")) {
                        PedidosArray = Integer.toString(list.get(i).getNum_pedido());
                    } else {
                        PedidosArray = PedidosArray + ", " + Integer.toString(list.get(i).getNum_pedido());
                    }
                    //QUANTIDADE DE PEDIDOS SEM REPETICÇÃO
                    pedidonovo = list.get(i).getNum_pedido();
                    if (pedidovelho == pedidonovo) {
                    } else {
                        qtdPedido = qtdPedido + 1;
                    }
                    pedidovelho = pedidonovo;

                    //DATA A APROV. COMIS
                    String data = "";
                    if (list.get(i).getAprovado().equals("S")) {
                        data = list.get(i).getData();
                    } else {
                        data = "";
                    }
                    if (CxCargaFeita.isSelected()) {
                        AlbLiberacaoCarregamentoDAO dao1 = new AlbLiberacaoCarregamentoDAO();
                        if (dao1.existeMontagemDeCarga(list.get(i).getNum_pedido())) {
                            Status = "CF";
                        }
                    }
                    ProgramacaoMontagemPedidosDAO pmdao = new ProgramacaoMontagemPedidosDAO();
                    Date date = java.sql.Date.valueOf(list.get(i).getPrz_entrega());

                    DateFormat df = new SimpleDateFormat("dd/MM/yyyy");

                    model.addRow(new Object[]{
                        list.get(i).getNum_pedido(),
                        list.get(i).getNom_cliente().trim(),
                        list.get(i).getDen_cidade().trim(),
                        list.get(i).getCod_uni_feder().trim(),
                        list.get(i).getPrevisaoCarregamento(),// df.format(pmdao.getDataPrazoFrete(date, list.get(i).getNum_pedido(), "-")) //dao.DataMenosFrete(list.get(i).getNum_pedido()),
                        list.get(i).getPrz_entrega(),//list.get(i).getPrz_entrega().format(formatter),
                        list.get(i).getCod_repres(),
                        list.get(i).getRaz_social().trim(),
                        list.get(i).getCod_nat_oper(),
                        tipo,
                        Status,
                        Montado,
                        (dao.data_montagem.equals("") || data == null ? "" : LocalDate.parse(dao.data_montagem, DateTimeFormatter.ofPattern("dd/MM/yyyy"))),
                        list.get(i).getVersao_atual(),
                        list.get(i).getAprovado(),
                        (data.equals("") || data == null ? "" : LocalDate.parse(data.substring(0, 10), DateTimeFormatter.ofPattern("dd/MM/yyyy"))),
                        list.get(i).getAprova_financ(),
                        list.get(i).getIes_sit_pedido(),
                        list.get(i).getTip_lock().replace("null", ""),
                        list.get(i).getMotivo_lock().replace("null", ""),
                        dataunlock, //dataunlock
                        list.get(i).getMotivo_unlock().replace("null", ""),
                        list.get(i).getRev_fin_user().replace("null", ""),
                        list.get(i).getAprova_exped().replace("null", ""),
                        list.get(i).getUsu_aprova_exped().replace("null", ""),
                        list.get(i).getDat_aprova_exped().replace("null", ""),
                        list.get(i).getDataProducao(),// df.format(pmdao.getDataPrazoFrete(date, list.get(i).getNum_pedido(), "-")) //dao.DataMenosFrete(list.get(i).getNum_pedido()),
                        dao.DiasFreteUf(list.get(i).getNum_pedido()),
                        list.get(i).getIes_frete().replace("null", ""),
                        list.get(i).getCod_tip_cli()

                    });
                }
            }
            if (naomontadosCX && Montado.equals("Não")) {

                //CRIA A STRING QUE VAI APLICAR NO FILTRO PARA PEGAR O VALORTOTAL E VALORSALDO    
                if (PedidosArray.equals("")) {
                    PedidosArray = Integer.toString(list.get(i).getNum_pedido());
                } else {
                    PedidosArray = PedidosArray + ", " + Integer.toString(list.get(i).getNum_pedido());
                }
                //QUANTIDADE DE PEDIDOS SEM REPETICÇÃO
                pedidonovo = list.get(i).getNum_pedido();
                if (pedidovelho == pedidonovo) {
                } else {
                    qtdPedido = qtdPedido + 1;
                }
                pedidovelho = pedidonovo;

                //DATA A APROV. COMIS
                String data = "";
                if (list.get(i).getAprovado().equals("S")) {
                    data = list.get(i).getData();
                } else {
                    data = "";
                }
                if (CxCargaFeita.isSelected()) {
                    AlbLiberacaoCarregamentoDAO dao1 = new AlbLiberacaoCarregamentoDAO();
                    if (dao1.existeMontagemDeCarga(list.get(i).getNum_pedido())) {
                        Status = "CF";
                    }
                }
                ProgramacaoMontagemPedidosDAO pmdao = new ProgramacaoMontagemPedidosDAO();
                Date date = java.sql.Date.valueOf(list.get(i).getPrz_entrega());

                DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
                model.addRow(new Object[]{
                    list.get(i).getNum_pedido(),
                    list.get(i).getNom_cliente().trim(),
                    list.get(i).getDen_cidade().trim(),
                    list.get(i).getCod_uni_feder().trim(),
                    list.get(i).getPrevisaoCarregamento(),//df.format(pmdao.getDataPrazoFrete(date, list.get(i).getNum_pedido(), "-")),//dao.DataMenosFrete(list.get(i).getNum_pedido()),
                    list.get(i).getPrz_entrega(),//list.get(i).getPrz_entrega().format(formatter),
                    list.get(i).getCod_repres(),
                    list.get(i).getRaz_social().trim(),
                    list.get(i).getCod_nat_oper(),
                    tipo,
                    Status,
                    Montado,
                    (dao.data_montagem.equals("") || data == null ? "" : LocalDate.parse(dao.data_montagem, DateTimeFormatter.ofPattern("dd/MM/yyyy"))),
                    list.get(i).getVersao_atual(),
                    list.get(i).getAprovado(),
                    (data.equals("") || data == null ? "" : LocalDate.parse(data.substring(0, 10), DateTimeFormatter.ofPattern("dd/MM/yyyy"))),
                    list.get(i).getAprova_financ(),
                    list.get(i).getIes_sit_pedido(),
                    list.get(i).getTip_lock().replace("null", ""),
                    list.get(i).getMotivo_lock().replace("null", ""),
                    dataunlock, //dataunlock
                    list.get(i).getMotivo_unlock().replace("null", ""),
                    list.get(i).getRev_fin_user().replace("null", ""),
                    list.get(i).getAprova_exped().replace("null", ""),
                    list.get(i).getUsu_aprova_exped().replace("null", ""),
                    list.get(i).getDat_aprova_exped().replace("null", ""),
                    list.get(i).getDataProducao(),//dao.DataProducao(list.get(i).getNum_pedido()),
                    dao.DiasFreteUf(list.get(i).getNum_pedido()),
                    list.get(i).getIes_frete().replace("null", ""),
                    list.get(i).getCod_tip_cli()

                });
            }
        }

        try {
            dao.V_PedidoString = "";
            dao.V_PedidoString = PedidosArray;
            System.out.println(PedidosArray);
            System.out.println(PedidosArray);
            System.out.println(PedidosArray);
            System.out.println(PedidosArray);
            DecimalFormat formato = new DecimalFormat("#,###.00");
            BigDecimal valortotalBig = new BigDecimal(dao.SELECTValorTotal());
            BigDecimal valorsaldoBig = new BigDecimal(dao.SELECTValorSaldo());
            // System.out.println(valortotalBig);
            //  System.out.println(valorsaldoBig);

            TxQtd.setText(Integer.toString(qtdPedido));
            TxValorTotal.setText(formato.format(valortotalBig.setScale(2, RoundingMode.HALF_EVEN)).toString());
            TxValorSaldo.setText(formato.format(valorsaldoBig.setScale(2, RoundingMode.HALF_EVEN)).toString());
        } catch (Exception e) {
            System.out.println(e);
        }

        btnBusca.setEnabled(true);
        CxMoveis.setEnabled(true);
        CxEstofados.setEnabled(true);
        CxSteelcase.setEnabled(true);
        CxAgruparRepre.setEnabled(true);
        CxAgruparCliente.setEnabled(true);
        CxAgruparPedidos.setEnabled(true);
        CxMontados.setEnabled(true);
        CxNaoMontados.setEnabled(true);
        CxLiberado.setEnabled(true);
        CxSuspenso.setEnabled(true);
        CxBloqueado.setEnabled(true);
        CxAguardandoVendas.setEnabled(true);
        CxAguardandoFinanceiro.setEnabled(true);
        CxAprovaExped.setEnabled(true);
        btnExportar1.setEnabled(true);
        btnExportar.setEnabled(true);
        TxPedido.setEnabled(true);
        TxRepre.setEnabled(true);
        TxDataIni.setEnabled(true);
        TxDataFin.setEnabled(true);

        if (sysVariaveis.getUserGrant("LIBCARREGAMENTO", "A")) {
            if (CxAprovaExped.isSelected()) {
                btnConfirma.setEnabled(false);
            } else {
                btnConfirma.setEnabled(true);
            }
        }
        if (sysVariaveis.getUserGrant("LIBCARREGAMENTO", "I")) {
            if (CxAprovaExped.isSelected()) {
                btnConfirma.setEnabled(false);
                btnReversao.setEnabled(true);
            } else {
                btnConfirma.setEnabled(true);
                btnReversao.setEnabled(false);
            }
        }

    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox CxAgruparCliente;
    private javax.swing.JCheckBox CxAgruparPedidos;
    private javax.swing.JCheckBox CxAgruparRepre;
    private javax.swing.JCheckBox CxAguardandoFinanceiro;
    private javax.swing.JCheckBox CxAguardandoVendas;
    private javax.swing.JCheckBox CxAprovaExped;
    private javax.swing.JCheckBox CxBloqueado;
    private javax.swing.JCheckBox CxCargaFeita;
    public javax.swing.JCheckBox CxEstofados;
    private javax.swing.JCheckBox CxLiberado;
    private javax.swing.JCheckBox CxMontados;
    public javax.swing.JCheckBox CxMoveis;
    private javax.swing.JCheckBox CxNaoMontados;
    public javax.swing.JCheckBox CxSteelcase;
    private javax.swing.JCheckBox CxSuspenso;
    private javax.swing.JTable TablePedidos;
    private com.toedter.calendar.JDateChooser TxDataFin;
    private com.toedter.calendar.JDateChooser TxDataIni;
    private javax.swing.JTextField TxPedido;
    private javax.swing.JTextField TxQtd;
    private javax.swing.JTextField TxRepre;
    private javax.swing.JTextField TxValorSaldo;
    private javax.swing.JTextField TxValorTotal;
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnConfirma;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnExportar1;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnLimpar1;
    private javax.swing.JButton btnReversao;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
