/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Frete;

import API.sysVariaveis;
import static Screen.Frete.FV.SFRE0008MontagemDaCargaFV.cxNumId;
import static Screen.Frete.SFRE004ConsultaMontagem.atualizarTela;
import static Screen.Gerencial.SGER004s04AnaliseCustoGerencialPrint.switch_tables;
import Tabelas.tblAlbAvisoMail;
import br.com.alberflex.model.dao.CadastroCubagemPesoDAO;
import br.com.alberflex.model.dao.ConsultaMontagemDAO;
import br.com.alberflex.model.dao.MontagemDaCargaDAO;
import br.com.alberflex.model.dao.ParametrosFreteDAO;
import br.com.alberflex.model.dto.AlbFretePorPedidoDTO;
import br.com.alberflex.model.dto.ConsultaMontagemDTO;
import br.com.alberflex.model.dto.MontagemDaCargaDTO;
import br.com.alberflex.model.dto.ParametroFreteDTO;
import br.com.alberflex.model.dto.ParametroFreteMinMaxDTO;
import com.crystaldecisions.reports.sdk.ISubreportClientDocument;
import com.crystaldecisions.reports.sdk.ParameterFieldController;
import com.crystaldecisions.reports.sdk.ReportClientDocument;
import com.crystaldecisions.sdk.occa.report.lib.IStrings;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.sql.Date;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.text.MaskFormatter;
import static org.codehaus.groovy.runtime.DefaultGroovyMethods.isInteger;

/**
 *
 * @author ppereira
 */
public class SFRE0002MontagemDaCarga extends javax.swing.JFrame {

    public String NovoId;
    public DefaultTableModel logmodel;
    public DecimalFormat formato = new DecimalFormat("#,##0.00");
    BigDecimal v_TotalFreteCalculado = BigDecimal.ZERO;
    BigDecimal v_CubagemTotal = BigDecimal.ZERO;
    BigDecimal v_PesoTotal = BigDecimal.ZERO;
    BigDecimal v_ValorTotal = BigDecimal.ZERO;
    BigDecimal v_txtFixo1 = BigDecimal.ZERO;
    BigDecimal v_txtFixo2 = BigDecimal.ZERO;
    BigDecimal v_txtFixo3 = BigDecimal.ZERO;
    BigDecimal v_txtSuframa = BigDecimal.ZERO;
    BigDecimal v_txtMin = BigDecimal.ZERO;
    BigDecimal v_txtMax = BigDecimal.ZERO;
    BigDecimal v_txtMinMaxvalor = BigDecimal.ZERO;
    BigDecimal v_txtAcimakg = BigDecimal.ZERO;
    BigDecimal v_txtAcadakg = BigDecimal.ZERO;
    BigDecimal v_txtAcimavalor = BigDecimal.ZERO;
    BigDecimal v_txtAcadavalor = BigDecimal.ZERO;
    BigDecimal v_txtAcadaM3 = BigDecimal.ZERO;
    BigDecimal v_txtValorAcadaM3 = BigDecimal.ZERO;
    BigDecimal v_txtAcadaKgNF = BigDecimal.ZERO;
    BigDecimal v_txtPorcentagemNF = BigDecimal.ZERO;

    /**
     * Creates new form SFRE0002MontagemDaCarga
     */
    public SFRE0002MontagemDaCarga(String Novo, String id) {
        initComponents();
        formatarCampo(txtDataCarregamento);
        CorNaLinha();
        NovoId = Novo;
        txtNumId.setText(id);
        logmodel = (DefaultTableModel) tbTabelaLog.getModel();
        // DateFormat fmt = new SimpleDateFormat("dd/MM/yyyy");
        if (NovoId.equals("")) {
            btnGravaCarregamento.setText("Atualizar Montagem");
            atualizarTabelaLog();
            atualizaID();
        } else {
            btnGravaCarregamento.setText("Gravar Montagem");
        }
        esconderColunasJTable(tbTabela_pedidos, 11);

    }

    public void esconderColunasJTable(JTable tabela, int coluna) {
        TableColumn tableColumn = tabela.getColumnModel().getColumn(coluna);
        tableColumn.setMinWidth(0);
        tableColumn.setMaxWidth(0);
        tableColumn.setResizable(false);
    }

    public void CorNaLinha() {
        tbTabelaFreteAlber.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = new Color(255, 183, 216); //COR ATRAZ DA FONTE
                Color c2 = Color.BLACK;  //COR DA FONTE

                if (tbTabelaFreteAlber.getRowCount() > 0) {
                    BigDecimal valor1 = new BigDecimal(table.getValueAt(row, 6).toString().replace(".", "").replace(",", "."));
                    BigDecimal valor2 = new BigDecimal(table.getValueAt(row, 8).toString().replace(".", "").replace(",", "."));
                    if (valor1.intValue() > valor2.intValue()) {
                        c1 = new Color(153, 255, 153); //COR ATRAZ DA FONTE
                        c2 = Color.BLACK; //COR DA FONTE
                    }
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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtPedido = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtPlaca = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtDataCarregamento = new javax.swing.JFormattedTextField();
        btnAdicionarPed = new javax.swing.JButton();
        btnRemoverPed = new javax.swing.JButton();
        txtNumId = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnImprimir = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbTabela_pedidos = new javax.swing.JTable();
        btnRemoveItem = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        txtMin = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtAcadavalor = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        txtMinMaxvalor = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtAcimavalor = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtAcadakg = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtFixo2 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtFixo3 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtSuframa = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtFixo1 = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtAcimakg = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        txtMax = new javax.swing.JTextField();
        txtTotalvalor = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txtTotalpeso = new javax.swing.JTextField();
        txtTotalcubagem = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtTotalFreteCalculado = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        btnCalculadora = new javax.swing.JButton();
        jLabel35 = new javax.swing.JLabel();
        cxComboCidade = new javax.swing.JComboBox<>();
        cxComboTransportadora1 = new javax.swing.JComboBox<>();
        jLabel44 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        txtAcadaM3 = new javax.swing.JTextField();
        jLabel39 = new javax.swing.JLabel();
        txtAcadaKgNF = new javax.swing.JTextField();
        txtPorcentagemNF = new javax.swing.JTextField();
        jLabel45 = new javax.swing.JLabel();
        txtValorAcadaM3 = new javax.swing.JTextField();
        jLabel33 = new javax.swing.JLabel();
        btnGravaCarregamento = new javax.swing.JButton();
        btnExcluiMontagem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtMemoriaCalculo = new javax.swing.JTextArea();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbTabelaFreteAlber = new javax.swing.JTable();
        freteCalculado = new javax.swing.JLabel();
        freteAber = new javax.swing.JLabel();
        freteFracionado = new javax.swing.JLabel();
        btnRemoveItem1 = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tbTabelaLog = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        txtCodPadrao = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        txtCubagem = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        txtPeso = new javax.swing.JTextField();
        btnAtualizarCubagemPeso = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        btnGravaObs = new javax.swing.JButton();
        lbObsPedido1 = new javax.swing.JLabel();
        txtObs2 = new javax.swing.JTextField();
        lbObsPedido = new javax.swing.JLabel();
        txtObs1 = new javax.swing.JTextField();
        btnGravaObs1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Montagem da Carga");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel1.setText("Pedido:");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 50, 20));

        txtPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPedidoActionPerformed(evt);
            }
        });
        txtPedido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPedidoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPedidoKeyTyped(evt);
            }
        });
        jPanel2.add(txtPedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 110, 30));

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel12.setText("Placa:");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 10, 40, 20));

        txtPlaca.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtPlacaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPlacaKeyTyped(evt);
            }
        });
        jPanel2.add(txtPlaca, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 10, 110, 30));

        jLabel15.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel15.setText("Data Carreg:");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 50, 80, 40));

        txtDataCarregamento.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtDataCarregamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDataCarregamentoActionPerformed(evt);
            }
        });
        jPanel2.add(txtDataCarregamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 50, 110, 30));

        btnAdicionarPed.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnAdicionarPed.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnAdicionarPed.setToolTipText("Adicionar Pedido");
        btnAdicionarPed.setBorderPainted(false);
        btnAdicionarPed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarPedActionPerformed(evt);
            }
        });
        jPanel2.add(btnAdicionarPed, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, 50, 40));

        btnRemoverPed.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnRemoverPed.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnRemoverPed.setToolTipText("Remover pedido");
        btnRemoverPed.setBorderPainted(false);
        btnRemoverPed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverPedActionPerformed(evt);
            }
        });
        jPanel2.add(btnRemoverPed, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 50, 50, 40));

        txtNumId.setEditable(false);
        txtNumId.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtNumId.setEnabled(false);
        txtNumId.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtNumIdCaretUpdate(evt);
            }
        });
        txtNumId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNumIdActionPerformed(evt);
            }
        });
        txtNumId.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNumIdKeyTyped(evt);
            }
        });
        jPanel2.add(txtNumId, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, 110, 30));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("ID Carga:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 20));

        btnImprimir.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnImprimir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/9629_32x32.png"))); // NOI18N
        btnImprimir.setToolTipText("Imprimir");
        btnImprimir.setBorderPainted(false);
        btnImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirActionPerformed(evt);
            }
        });
        jPanel2.add(btnImprimir, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, 50, 40));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 470, 90));

        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbTabela_pedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pedido", "Seq.", "Item", "Qtd", "Qtd Env.", "Cubagem", "Cub. Total", "Peso", "Peso Total", "Valor Unit.", "Valor Total", "Cod Cid.", "Cidade", "Cliente", "Obs Carga", "Obs Pedido"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbTabela_pedidos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbTabela_pedidos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tbTabela_pedidos.getTableHeader().setReorderingAllowed(false);
        tbTabela_pedidos.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                tbTabela_pedidosMouseDragged(evt);
            }
        });
        tbTabela_pedidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbTabela_pedidosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbTabela_pedidos);
        if (tbTabela_pedidos.getColumnModel().getColumnCount() > 0) {
            tbTabela_pedidos.getColumnModel().getColumn(0).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(0).setPreferredWidth(80);
            tbTabela_pedidos.getColumnModel().getColumn(1).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(1).setPreferredWidth(40);
            tbTabela_pedidos.getColumnModel().getColumn(2).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(2).setPreferredWidth(120);
            tbTabela_pedidos.getColumnModel().getColumn(3).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(3).setPreferredWidth(60);
            tbTabela_pedidos.getColumnModel().getColumn(4).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(4).setPreferredWidth(60);
            tbTabela_pedidos.getColumnModel().getColumn(5).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(5).setPreferredWidth(60);
            tbTabela_pedidos.getColumnModel().getColumn(6).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(6).setPreferredWidth(80);
            tbTabela_pedidos.getColumnModel().getColumn(7).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(7).setPreferredWidth(60);
            tbTabela_pedidos.getColumnModel().getColumn(8).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(8).setPreferredWidth(80);
            tbTabela_pedidos.getColumnModel().getColumn(9).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(9).setPreferredWidth(80);
            tbTabela_pedidos.getColumnModel().getColumn(10).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(10).setPreferredWidth(100);
            tbTabela_pedidos.getColumnModel().getColumn(11).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(11).setPreferredWidth(30);
            tbTabela_pedidos.getColumnModel().getColumn(12).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(12).setPreferredWidth(180);
            tbTabela_pedidos.getColumnModel().getColumn(13).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(13).setPreferredWidth(200);
            tbTabela_pedidos.getColumnModel().getColumn(14).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(14).setPreferredWidth(300);
            tbTabela_pedidos.getColumnModel().getColumn(15).setResizable(false);
            tbTabela_pedidos.getColumnModel().getColumn(15).setPreferredWidth(300);
        }

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1050, 270));

        btnRemoveItem.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        btnRemoveItem.setForeground(new java.awt.Color(0, 51, 255));
        btnRemoveItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnRemoveItem.setText("Remover item");
        btnRemoveItem.setToolTipText("Remover Linha");
        btnRemoveItem.setBorderPainted(false);
        btnRemoveItem.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnRemoveItem.setMargin(new java.awt.Insets(2, 0, 2, 14));
        btnRemoveItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveItemActionPerformed(evt);
            }
        });
        jPanel3.add(btnRemoveItem, new org.netbeans.lib.awtextra.AbsoluteConstraints(910, 280, 150, 20));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 1070, 300));

        jTabbedPane1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jTabbedPane1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel22.setText("Min KG");
        jPanel1.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 140, -1, -1));

        txtMin.setEditable(false);
        txtMin.setBackground(new java.awt.Color(204, 255, 204));
        jPanel1.add(txtMin, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 140, 60, -1));

        jLabel10.setText("Valor a cada (KG)");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 120, -1, 20));

        txtAcadavalor.setEditable(false);
        txtAcadavalor.setBackground(new java.awt.Color(165, 198, 255));
        jPanel1.add(txtAcadavalor, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 140, 70, -1));

        jLabel23.setText("Valor");
        jPanel1.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 140, -1, -1));

        txtMinMaxvalor.setEditable(false);
        txtMinMaxvalor.setBackground(new java.awt.Color(204, 255, 204));
        jPanel1.add(txtMinMaxvalor, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 140, 60, -1));

        jLabel13.setText("Acima de (R$)");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 70, -1, 20));

        txtAcimavalor.setEditable(false);
        txtAcimavalor.setBackground(new java.awt.Color(165, 198, 255));
        jPanel1.add(txtAcimavalor, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 90, 70, -1));

        jLabel11.setText("A Cada (KG)");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 120, -1, 20));

        txtAcadakg.setEditable(false);
        txtAcadakg.setBackground(new java.awt.Color(165, 198, 255));
        jPanel1.add(txtAcadakg, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 140, 70, -1));

        jLabel5.setText("Fixo 2");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, -1, -1));

        txtFixo2.setEditable(false);
        txtFixo2.setBackground(new java.awt.Color(255, 255, 204));
        jPanel1.add(txtFixo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 110, 60, -1));

        jLabel7.setText("Fixo 3");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, -1, -1));

        txtFixo3.setEditable(false);
        txtFixo3.setBackground(new java.awt.Color(255, 255, 204));
        jPanel1.add(txtFixo3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 80, 60, -1));

        jLabel8.setText("Suframa");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 110, -1, -1));

        txtSuframa.setEditable(false);
        txtSuframa.setBackground(new java.awt.Color(255, 255, 204));
        jPanel1.add(txtSuframa, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 110, 60, -1));

        jLabel9.setText("Fixo 1");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        txtFixo1.setEditable(false);
        txtFixo1.setBackground(new java.awt.Color(255, 255, 204));
        jPanel1.add(txtFixo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 80, 60, -1));

        jLabel14.setText("Acima de (KG)");
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 70, -1, 20));

        txtAcimakg.setEditable(false);
        txtAcimakg.setBackground(new java.awt.Color(165, 198, 255));
        jPanel1.add(txtAcimakg, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 90, 70, -1));

        jLabel16.setText("Max KG");
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, -1, -1));

        txtMax.setEditable(false);
        txtMax.setBackground(new java.awt.Color(204, 255, 204));
        jPanel1.add(txtMax, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 60, -1));

        txtTotalvalor.setEditable(false);
        txtTotalvalor.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jPanel1.add(txtTotalvalor, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 130, 120, 30));

        jLabel21.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel21.setText("Valor Total");
        jPanel1.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 110, 90, 20));

        jLabel17.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel17.setText("Peso Total");
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 60, 100, 20));

        txtTotalpeso.setEditable(false);
        txtTotalpeso.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jPanel1.add(txtTotalpeso, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 80, 120, 30));

        txtTotalcubagem.setEditable(false);
        txtTotalcubagem.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jPanel1.add(txtTotalcubagem, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 30, 120, 30));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Cub. Total");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 10, -1, 20));

        txtTotalFreteCalculado.setEditable(false);
        txtTotalFreteCalculado.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txtTotalFreteCalculado.setForeground(new java.awt.Color(0, 0, 204));
        jPanel1.add(txtTotalFreteCalculado, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 30, 130, 30));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Frete Calculado");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(796, 10, 120, 20));

        btnCalculadora.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnCalculadora.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1326710419_calculator_add.png"))); // NOI18N
        btnCalculadora.setToolTipText("Calcular");
        btnCalculadora.setBorderPainted(false);
        btnCalculadora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalculadoraActionPerformed(evt);
            }
        });
        jPanel1.add(btnCalculadora, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 10, 50, 50));

        jLabel35.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel35.setText("Cidade/Região");
        jPanel1.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 10, 140, 20));

        cxComboCidade.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        cxComboCidade.setForeground(new java.awt.Color(0, 51, 255));
        cxComboCidade.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cxComboCidadeItemStateChanged(evt);
            }
        });
        cxComboCidade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cxComboCidadeActionPerformed(evt);
            }
        });
        jPanel1.add(cxComboCidade, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 30, 320, 30));

        cxComboTransportadora1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        cxComboTransportadora1.setForeground(new java.awt.Color(0, 51, 255));
        cxComboTransportadora1.setToolTipText("");
        cxComboTransportadora1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cxComboTransportadora1ItemStateChanged(evt);
            }
        });
        cxComboTransportadora1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cxComboTransportadora1ActionPerformed(evt);
            }
        });
        jPanel1.add(cxComboTransportadora1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 380, 30));

        jLabel44.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel44.setText("Transportadora");
        jPanel1.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 160, 20));

        jLabel36.setText("A cada (M3)");
        jPanel1.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 70, 70, 20));

        txtAcadaM3.setEditable(false);
        txtAcadaM3.setBackground(new java.awt.Color(165, 198, 255));
        txtAcadaM3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAcadaM3KeyTyped(evt);
            }
        });
        jPanel1.add(txtAcadaM3, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 90, 70, -1));

        jLabel39.setText("A cada (KG)");
        jPanel1.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 120, 70, 20));

        txtAcadaKgNF.setEditable(false);
        txtAcadaKgNF.setBackground(new java.awt.Color(165, 198, 255));
        txtAcadaKgNF.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtAcadaKgNFKeyTyped(evt);
            }
        });
        jPanel1.add(txtAcadaKgNF, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 140, 70, -1));

        txtPorcentagemNF.setEditable(false);
        txtPorcentagemNF.setBackground(new java.awt.Color(165, 198, 255));
        txtPorcentagemNF.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPorcentagemNFKeyTyped(evt);
            }
        });
        jPanel1.add(txtPorcentagemNF, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 140, 70, -1));

        jLabel45.setText("% do total NF");
        jPanel1.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 120, 100, 20));

        txtValorAcadaM3.setEditable(false);
        txtValorAcadaM3.setBackground(new java.awt.Color(165, 198, 255));
        txtValorAcadaM3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtValorAcadaM3KeyTyped(evt);
            }
        });
        jPanel1.add(txtValorAcadaM3, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 90, 70, -1));

        jLabel33.setText("Valor a cada (M3)");
        jPanel1.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 70, 100, 20));

        btnGravaCarregamento.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnGravaCarregamento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnGravaCarregamento.setText("Gravar Montagem");
        btnGravaCarregamento.setToolTipText("Gravar");
        btnGravaCarregamento.setBorderPainted(false);
        btnGravaCarregamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravaCarregamentoActionPerformed(evt);
            }
        });
        jPanel1.add(btnGravaCarregamento, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 70, 190, 40));

        btnExcluiMontagem.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExcluiMontagem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExcluiMontagem.setText("Excluir Montagem");
        btnExcluiMontagem.setToolTipText("Excluir");
        btnExcluiMontagem.setBorderPainted(false);
        btnExcluiMontagem.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExcluiMontagem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluiMontagemActionPerformed(evt);
            }
        });
        jPanel1.add(btnExcluiMontagem, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 120, 190, 40));

        jTabbedPane1.addTab("Cálculo do Frete", jPanel1);

        txtMemoriaCalculo.setEditable(false);
        txtMemoriaCalculo.setColumns(20);
        txtMemoriaCalculo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtMemoriaCalculo.setRows(5);
        jScrollPane1.setViewportView(txtMemoriaCalculo);

        jTabbedPane1.addTab("Histórico do Cálculo", jScrollPane1);

        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbTabelaFreteAlber.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pedido", "Cidade", "Total Valores", "Total Cubagem", "Total Peso", "% Frete Alber", "Frete Alber", "Frete Fracionado", "Frete Calculado", "Frete Cobrado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbTabelaFreteAlber.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane3.setViewportView(tbTabelaFreteAlber);
        if (tbTabelaFreteAlber.getColumnModel().getColumnCount() > 0) {
            tbTabelaFreteAlber.getColumnModel().getColumn(0).setPreferredWidth(40);
            tbTabelaFreteAlber.getColumnModel().getColumn(1).setPreferredWidth(40);
            tbTabelaFreteAlber.getColumnModel().getColumn(2).setPreferredWidth(90);
            tbTabelaFreteAlber.getColumnModel().getColumn(5).setPreferredWidth(40);
        }

        jPanel5.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1040, 140));

        freteCalculado.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        freteCalculado.setText("0");
        jPanel5.add(freteCalculado, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 150, 100, 20));

        freteAber.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        freteAber.setText("0");
        jPanel5.add(freteAber, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 150, 110, 20));

        freteFracionado.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        freteFracionado.setText("0");
        jPanel5.add(freteFracionado, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 150, 110, 20));

        btnRemoveItem1.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnRemoveItem1.setForeground(new java.awt.Color(0, 51, 255));
        btnRemoveItem1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_save.gif"))); // NOI18N
        btnRemoveItem1.setText("Atualizar Tabela");
        btnRemoveItem1.setToolTipText("Remover Linha");
        btnRemoveItem1.setBorderPainted(false);
        btnRemoveItem1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnRemoveItem1.setMargin(new java.awt.Insets(2, 0, 2, 14));
        btnRemoveItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveItem1ActionPerformed(evt);
            }
        });
        jPanel5.add(btnRemoveItem1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 190, 20));

        jTabbedPane1.addTab("Frete AlberFlex", jPanel5);

        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel6.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        tbTabelaLog.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Data", "Usuario", "Texto"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbTabelaLog.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane5.setViewportView(tbTabelaLog);
        if (tbTabelaLog.getColumnModel().getColumnCount() > 0) {
            tbTabelaLog.getColumnModel().getColumn(0).setPreferredWidth(200);
            tbTabelaLog.getColumnModel().getColumn(1).setPreferredWidth(150);
            tbTabelaLog.getColumnModel().getColumn(2).setPreferredWidth(800);
        }

        jPanel6.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 1040, 160));

        jTabbedPane1.addTab("Log da Montagem", jPanel6);

        jPanel8.setLayout(null);

        jLabel18.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel18.setText("Item:");
        jPanel8.add(jLabel18);
        jLabel18.setBounds(10, 10, 40, 20);

        txtCodPadrao.setEditable(false);
        txtCodPadrao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCodPadraoActionPerformed(evt);
            }
        });
        jPanel8.add(txtCodPadrao);
        txtCodPadrao.setBounds(50, 10, 210, 30);

        jLabel19.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel19.setText("Cubagem:");
        jPanel8.add(jLabel19);
        jLabel19.setBounds(270, 10, 70, 20);

        txtCubagem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCubagemKeyTyped(evt);
            }
        });
        jPanel8.add(txtCubagem);
        txtCubagem.setBounds(340, 10, 80, 30);

        jLabel20.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel20.setText("Peso:");
        jPanel8.add(jLabel20);
        jLabel20.setBounds(430, 10, 50, 20);

        txtPeso.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPesoKeyTyped(evt);
            }
        });
        jPanel8.add(txtPeso);
        txtPeso.setBounds(470, 10, 70, 30);

        btnAtualizarCubagemPeso.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAtualizarCubagemPeso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        btnAtualizarCubagemPeso.setToolTipText("Gravar Peso e Cubagem");
        btnAtualizarCubagemPeso.setBorderPainted(false);
        btnAtualizarCubagemPeso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarCubagemPesoActionPerformed(evt);
            }
        });
        jPanel8.add(btnAtualizarCubagemPeso);
        btnAtualizarCubagemPeso.setBounds(550, 10, 40, 40);

        jTabbedPane1.addTab("Atualziar Peso/Cubaem", jPanel8);

        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 1070, 210));

        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnGravaObs.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnGravaObs.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7663_32x32.png"))); // NOI18N
        btnGravaObs.setText("Gravar");
        btnGravaObs.setBorderPainted(false);
        btnGravaObs.setFocusable(false);
        btnGravaObs.setName(""); // NOI18N
        btnGravaObs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravaObsActionPerformed(evt);
            }
        });
        btnGravaObs.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnGravaObsKeyPressed(evt);
            }
        });
        jPanel4.add(btnGravaObs, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 10, 120, 30));

        lbObsPedido1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lbObsPedido1.setText("Obs Pedido:");
        jPanel4.add(lbObsPedido1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, -1, -1));

        txtObs2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtObs2.setForeground(new java.awt.Color(0, 0, 255));
        txtObs2.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtObs2CaretUpdate(evt);
            }
        });
        txtObs2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtObs2ActionPerformed(evt);
            }
        });
        txtObs2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtObs2KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtObs2KeyTyped(evt);
            }
        });
        jPanel4.add(txtObs2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 50, 380, 30));

        lbObsPedido.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        lbObsPedido.setText("Obs Carga:");
        jPanel4.add(lbObsPedido, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        txtObs1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        txtObs1.setForeground(new java.awt.Color(0, 0, 255));
        txtObs1.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtObs1CaretUpdate(evt);
            }
        });
        txtObs1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtObs1ActionPerformed(evt);
            }
        });
        txtObs1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtObs1KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtObs1KeyTyped(evt);
            }
        });
        jPanel4.add(txtObs1, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 10, 380, 30));

        btnGravaObs1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnGravaObs1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7663_32x32.png"))); // NOI18N
        btnGravaObs1.setText("Gravar");
        btnGravaObs1.setBorderPainted(false);
        btnGravaObs1.setFocusable(false);
        btnGravaObs1.setName(""); // NOI18N
        btnGravaObs1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravaObs1ActionPerformed(evt);
            }
        });
        btnGravaObs1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnGravaObs1KeyPressed(evt);
            }
        });
        jPanel4.add(btnGravaObs1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 50, 120, 30));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 10, 600, 90));

        setSize(new java.awt.Dimension(1104, 656));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAdicionarPedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarPedActionPerformed
        if (!txtPedido.getText().equals("")) {
            atualizaTabela();
            atualizarTotais();
            txtPedido.setText("");
        }
    }//GEN-LAST:event_btnAdicionarPedActionPerformed

    public void atualizaTabelaFreteAlberflex() {

        DefaultTableModel model2 = (DefaultTableModel) tbTabelaFreteAlber.getModel();
        DefaultTableModel model = (DefaultTableModel) tbTabela_pedidos.getModel();
        DecimalFormat formato = new DecimalFormat("###0.00");

        while (model2.getRowCount() > 0) {
            model2.removeRow(0);
        }

        boolean ItemRepetido = false;

        for (int i = 0; i < model.getRowCount(); i++) {
            ItemRepetido = false;
            for (int y = 0; y < model2.getRowCount(); y++) {
                if (model2.getValueAt(y, 0).equals(model.getValueAt(i, 0))) {
                    ItemRepetido = true;
                }
            }
            if (ItemRepetido == false) {
                model2.addRow(new Object[]{
                    model.getValueAt(i, 0),
                    model.getValueAt(i, 11),
                    "",
                    "",
                    ""});
            }
        }

        BigDecimal valorTotal = BigDecimal.ZERO;
        BigDecimal PesoTotal = BigDecimal.ZERO;
        BigDecimal CubagemTotal = BigDecimal.ZERO;
        for (int i = 0; i < model2.getRowCount(); i++) {
            valorTotal = BigDecimal.ZERO;
            PesoTotal = BigDecimal.ZERO;
            CubagemTotal = BigDecimal.ZERO;
            for (int y = 0; y < model.getRowCount(); y++) {
                if (model.getValueAt(y, 0).equals(model2.getValueAt(i, 0))) {
                    BigDecimal valorTabela = new BigDecimal(model.getValueAt(y, 10).toString().replace(",", "."));
                    valorTotal = valorTotal.add(valorTabela);
                    BigDecimal pesoTabela = new BigDecimal(model.getValueAt(y, 8).toString().replace(",", "."));
                    PesoTotal = PesoTotal.add(pesoTabela);
                    BigDecimal cubagemTabela = new BigDecimal(model.getValueAt(y, 6).toString().replace(",", "."));
                    CubagemTotal = CubagemTotal.add(cubagemTabela);

                }
            }
            model2.setValueAt(formato.format(valorTotal), i, 2);
            model2.setValueAt(formato.format(CubagemTotal), i, 3);
            model2.setValueAt(formato.format(PesoTotal), i, 4);

            try {
                MontagemDaCargaDAO dao = new MontagemDaCargaDAO();
                if (dao.ExisteConfiguraçaoPelaCidade(model2.getValueAt(i, 1).toString().trim())) {
                    model2.setValueAt(dao.SelectConfiguraçaoPelaCidade(model2.getValueAt(i, 1).toString().trim()), i, 5);
                }
                if (dao.ExisteConfiguraçaoPelaUF(model2.getValueAt(i, 1).toString().trim().substring(0, 2))) {
                    model2.setValueAt(dao.SelectConfiguraçaoPelaUF(model2.getValueAt(i, 1).toString().trim().substring(0, 2)), i, 5);
                } else {
                    model2.setValueAt("xx", i, 5);
                }
            } catch (IOException ex) {
            }

        }

        BigDecimal totalizadorfreteAber = BigDecimal.ZERO;
        BigDecimal totalizadorfreteFracionado = BigDecimal.ZERO;
        BigDecimal totalizadorfreteCalculado = BigDecimal.ZERO;
        freteAber.setText("0,00");
        freteFracionado.setText("0,00");
        freteCalculado.setText("0,00");
        for (int i = 0; i < model2.getRowCount(); i++) {

            BigDecimal FreteAlberflex = new BigDecimal(model2.getValueAt(i, 5).toString().replace(".", "").replace(",", "."));
            BigDecimal valorPedido = new BigDecimal(model2.getValueAt(i, 2).toString().replace(".", "").replace(",", "."));
            FreteAlberflex = new BigDecimal(100).subtract(FreteAlberflex);  //5 = 100-5=95
            FreteAlberflex = FreteAlberflex.divide(new BigDecimal(100), 3, RoundingMode.HALF_UP); //95/100=0,95 
            FreteAlberflex = valorPedido.divide(FreteAlberflex, 3, RoundingMode.HALF_UP);//500/0,95=526,31
            FreteAlberflex = FreteAlberflex.subtract(valorPedido);//526,31-500=26,31
            totalizadorfreteAber = totalizadorfreteAber.add(FreteAlberflex);
            model2.setValueAt(formato.format(FreteAlberflex), i, 6);

            BigDecimal valor = new BigDecimal(model2.getValueAt(i, 2).toString().replace(".", "").replace(",", "."));
            BigDecimal pesoPedido = new BigDecimal(model2.getValueAt(i, 4).toString().replace(".", "").replace(",", "."));
            BigDecimal pesoMontagem = new BigDecimal(txtTotalpeso.getText().replace(".", "").replace(",", "."));
            BigDecimal totalFreteCalculado = new BigDecimal(txtTotalFreteCalculado.getText().replace(".", "").replace(",", "."));
            BigDecimal totalValorNF = new BigDecimal(txtTotalvalor.getText().replace(".", "").replace(",", "."));

            model2.setValueAt(0, i, 7);
            BigDecimal valorFracionadoFrete = new BigDecimal(0);
            valorFracionadoFrete = valor.multiply(new BigDecimal(100)).divide(totalValorNF, 6, RoundingMode.HALF_UP);
            valorFracionadoFrete = valorFracionadoFrete.divide(new BigDecimal(100), 6, RoundingMode.HALF_UP).multiply(totalFreteCalculado);
            totalizadorfreteFracionado = totalizadorfreteFracionado.add(valorFracionadoFrete);
            model2.setValueAt(formato.format(valorFracionadoFrete), i, 7);

            BigDecimal calculo = calculoFrete(model2.getValueAt(i, 3).toString(), model2.getValueAt(i, 4).toString(), model2.getValueAt(i, 2).toString());
            totalizadorfreteCalculado = totalizadorfreteCalculado.add(calculo);
            model2.setValueAt(formato.format(calculo), i, 8);
            model2.setValueAt("0,00", i, 9);
        }
        freteAber.setText(formato.format(totalizadorfreteAber));
        freteFracionado.setText(formato.format(totalizadorfreteFracionado));
        freteCalculado.setText(formato.format(totalizadorfreteCalculado));
    }

    public void atualizaTabela() {
        DefaultTableModel model = (DefaultTableModel) tbTabela_pedidos.getModel();
        MontagemDaCargaDAO dao = new MontagemDaCargaDAO();

        List<MontagemDaCargaDTO> list = new LinkedList<MontagemDaCargaDTO>();
        list = dao.Busca(txtPedido.getText());
        System.out.print(list);
        for (int i = 0; i < list.size(); i++) {
            BigDecimal TotalCubagem = new BigDecimal(list.get(i).getQtdItem()).multiply(list.get(i).getCubagem());
            BigDecimal TotalPeso = new BigDecimal(list.get(i).getQtdItem()).multiply(list.get(i).getPeso());
            BigDecimal TotalValor = new BigDecimal(list.get(i).getQtdItem()).multiply(list.get(i).getValor());
            System.out.println(list.get(i).getPre_unit().setScale(2, RoundingMode.HALF_EVEN));
            model.addRow(new Object[]{
                list.get(i).getNumPedido(),
                list.get(i).getNum_sequencia(),
                list.get(i).getCodItem().trim(),
                list.get(i).getQtdItem(),
                list.get(i).getQtdItem(),
                list.get(i).getCubagem(),
                TotalCubagem.setScale(2, RoundingMode.HALF_EVEN),
                list.get(i).getPeso(),
                TotalPeso.setScale(2, RoundingMode.HALF_EVEN),
                list.get(i).getPre_unit().setScale(2, RoundingMode.HALF_EVEN),
                list.get(i).getValor().setScale(2, RoundingMode.HALF_EVEN),
                list.get(i).getCodCidade(),
                list.get(i).getDenCidade(),
                list.get(i).getNomCliente(),
                "",
                ""
            });
        }
        //ConsultaMontagemDAO dao2 = new ConsultaMontagemDAO();
        //dao2.InsertLogMontagem(Integer.parseInt(txtNumId.getText()), sysVariaveis.getUser(), "Pedido " + txtPedido.getText() + " INSERIDO na montagem.");
        //atualizarTabelaLog();
        logmodel.addRow(new Object[]{LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), sysVariaveis.getUser(), "Pedido " + txtPedido.getText() + " INSERIDO na montagem."});
        DefaultTableCellRenderer alinharDireita = new DefaultTableCellRenderer();
        alinharDireita.setHorizontalAlignment(JLabel.RIGHT);
        tbTabela_pedidos.getColumnModel().getColumn(2).setCellRenderer(alinharDireita);
        tbTabela_pedidos.getColumnModel().getColumn(3).setCellRenderer(alinharDireita);
        tbTabela_pedidos.getColumnModel().getColumn(4).setCellRenderer(alinharDireita);
        tbTabela_pedidos.getColumnModel().getColumn(5).setCellRenderer(alinharDireita);
        tbTabela_pedidos.getColumnModel().getColumn(6).setCellRenderer(alinharDireita);
        tbTabela_pedidos.getColumnModel().getColumn(7).setCellRenderer(alinharDireita);
        tbTabela_pedidos.getColumnModel().getColumn(8).setCellRenderer(alinharDireita);
        tbTabela_pedidos.getColumnModel().getColumn(9).setCellRenderer(alinharDireita);
        tbTabela_pedidos.getColumnModel().getColumn(10).setCellRenderer(alinharDireita);

    }
    private void btnRemoveItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveItemActionPerformed
        if (tbTabela_pedidos.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
        } else {
            int input1 = JOptionPane.showConfirmDialog(null, "Deseja Excluir a Linha Selecionada?");
            if (input1 == 0) {
                DefaultTableModel model = (DefaultTableModel) tbTabela_pedidos.getModel();
//                ConsultaMontagemDAO dao2 = new ConsultaMontagemDAO();
//                dao2.InsertLogMontagem(Integer.parseInt(txtNumId.getText()), sysVariaveis.getUser(), "Item " + tbTabela_pedidos.getValueAt(tbTabela_pedidos.getSelectedRow(), 2).toString() + " REMOVIDO da montagem.");
//                atualizarTabelaLog();
                logmodel.addRow(new Object[]{
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")),
                    sysVariaveis.getUser(),
                    "Item " + tbTabela_pedidos.getValueAt(tbTabela_pedidos.getSelectedRow(), 2).toString() + " REMOVIDO da montagem."});
                model.removeRow(tbTabela_pedidos.getSelectedRow());
                atualizarTotais();
            }
        }
    }//GEN-LAST:event_btnRemoveItemActionPerformed
    public void atualizarTabelaLog() {

        while (logmodel.getRowCount() > 0) {
            logmodel.removeRow(0);
        }
        ConsultaMontagemDAO dao = new ConsultaMontagemDAO();
        List<ConsultaMontagemDTO> list = new LinkedList<ConsultaMontagemDTO>();
        list = dao.BuscaLog(Integer.parseInt(txtNumId.getText()));
        for (int i = 0; i < list.size(); i++) {
            logmodel.addRow(new Object[]{
                list.get(i).getData(),
                list.get(i).getCod_usuario(),
                list.get(i).getAcao().trim()
            });
        }
    }

    public void atualizarTotais() {
        DefaultTableModel model = (DefaultTableModel) tbTabela_pedidos.getModel();
        BigDecimal cxTotalCubagem = BigDecimal.ZERO;
        BigDecimal cxTotalPeso = BigDecimal.ZERO;
        BigDecimal cxTotalValor = BigDecimal.ZERO;

        for (int i = 0; i < tbTabela_pedidos.getRowCount(); i++) {

            BigDecimal qtd = new BigDecimal(model.getValueAt(i, 4).toString());
            BigDecimal cub = new BigDecimal(model.getValueAt(i, 5).toString());
            BigDecimal pes = new BigDecimal(model.getValueAt(i, 7).toString());
            BigDecimal und = new BigDecimal(model.getValueAt(i, 9).toString());

            BigDecimal TotalCubagem = qtd.multiply(cub);
            BigDecimal TotalPeso = qtd.multiply(pes);
            BigDecimal TotalValor = qtd.multiply(und);

            model.setValueAt(TotalCubagem, i, 6);
            model.setValueAt(TotalPeso, i, 8);
            model.setValueAt(TotalValor, i, 10);

            cxTotalCubagem = cxTotalCubagem.add(TotalCubagem);
            cxTotalPeso = cxTotalPeso.add(TotalPeso);
            cxTotalValor = cxTotalValor.add(TotalValor);
        }

        DecimalFormat formato = new DecimalFormat("#,##0.00");
        txtTotalpeso.setText(formato.format(cxTotalPeso));
        txtTotalcubagem.setText(formato.format(cxTotalCubagem));
        txtTotalvalor.setText(formato.format(cxTotalValor));
        DefaultTableModel model2 = (DefaultTableModel) tbTabelaFreteAlber.getModel();
        while (model2.getRowCount() > 0) {
            model2.removeRow(0);
        }
        txtTotalFreteCalculado.setText("");
    }
    private void tbTabela_pedidosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTabela_pedidosMouseClicked
        DefaultTableModel model = (DefaultTableModel) this.tbTabela_pedidos.getModel();
        txtCodPadrao.setText("");
        txtCubagem.setText("");
        txtPeso.setText("");
        txtCodPadrao.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 2).toString());
        txtCubagem.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 5).toString());
        txtPeso.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 7).toString());
        txtObs1.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 14).toString());
        txtObs1.setCaretPosition(0);
        txtObs2.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 15).toString());
        txtObs2.setCaretPosition(0);
    }//GEN-LAST:event_tbTabela_pedidosMouseClicked

    private void tbTabela_pedidosMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTabela_pedidosMouseDragged
        DefaultTableModel model = (DefaultTableModel) this.tbTabela_pedidos.getModel();
        txtCodPadrao.setText("");
        txtCubagem.setText("");
        txtPeso.setText("");
        txtCodPadrao.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 2).toString());
        txtCubagem.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 5).toString());
        txtPeso.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 7).toString());
        txtObs1.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 14).toString());
        txtObs1.setCaretPosition(0);
        txtObs2.setText(model.getValueAt(this.tbTabela_pedidos.getSelectedRow(), 15).toString());
        txtObs2.setCaretPosition(0);
    }//GEN-LAST:event_tbTabela_pedidosMouseDragged
    public void calculadora() {
        try {
            txtMemoriaCalculo.setText("");
            txtTotalFreteCalculado.setText("");

            ParametrosFreteDAO dao = new ParametrosFreteDAO();
            int Id_parametro = dao.BuncaIdParametro(cxComboTransportadora1.getSelectedItem().toString().trim(), cxComboCidade.getSelectedItem().toString().trim());

            List<ParametroFreteMinMaxDTO> listMinMax = new LinkedList<ParametroFreteMinMaxDTO>();
            BigDecimal totalPeso = new BigDecimal(txtTotalpeso.getText().replace(".", "").replace(",", "."));
            listMinMax = dao.buscaParametrosMinMax(Id_parametro, totalPeso.intValue());
            txtMin.setText("0");
            txtMax.setText("0");
            txtMinMaxvalor.setText("0");
            for (int i = 0; i < listMinMax.size(); i++) {
                txtMin.setText(formato.format(listMinMax.get(i).getMinima()));
                txtMax.setText(formato.format(listMinMax.get(i).getMaxima()));
                txtMinMaxvalor.setText(formato.format(listMinMax.get(i).getValor()));
            }
            List<ParametroFreteDTO> list = new LinkedList<ParametroFreteDTO>();
            list = dao.buscaParametrosCalculo(Id_parametro);
            for (int i = 0; i < list.size(); i++) {
                v_txtFixo1 = list.get(i).getFixo_1();
                txtFixo1.setText(formato.format(v_txtFixo1));
                v_txtFixo2 = list.get(i).getFixo_2();
                txtFixo2.setText(formato.format(v_txtFixo2));
                v_txtFixo3 = list.get(i).getFixo_3();
                txtFixo3.setText(formato.format(v_txtFixo3));
                v_txtSuframa = list.get(i).getSuframa();
                txtSuframa.setText(formato.format(v_txtSuframa));
                v_txtAcimakg = list.get(i).getAcima_kg();
                txtAcimakg.setText(formato.format(v_txtAcimakg));
                v_txtAcadakg = list.get(i).getAcada_kg();
                txtAcadakg.setText(formato.format(v_txtAcadakg));
                v_txtAcimavalor = list.get(i).getAcima_valor();
                txtAcimavalor.setText(formato.format(v_txtAcimavalor));
                v_txtAcadavalor = list.get(i).getAcada_valor();
                txtAcadavalor.setText(formato.format(v_txtAcadavalor));
                v_txtAcadaM3 = list.get(i).getAcada_m3();
                txtAcadaM3.setText(formato.format(v_txtAcadaM3));
                v_txtValorAcadaM3 = list.get(i).getValor_acada_m3();
                txtValorAcadaM3.setText(formato.format(v_txtValorAcadaM3));
                v_txtAcadaKgNF = list.get(i).getAcada_kg_porc();
                txtAcadaKgNF.setText(formato.format(v_txtAcadaKgNF));
                v_txtPorcentagemNF = list.get(i).getPorc_total_nf();
                txtPorcentagemNF.setText(formato.format(v_txtPorcentagemNF));
            }
            txtMemoriaCalculo.setText("");
            txtTotalFreteCalculado.setText(formato.format(calculoFrete(txtTotalcubagem.getText(), txtTotalpeso.getText(), txtTotalvalor.getText())));
            atualizaTabelaFreteAlberflex();
            logmodel.addRow(new Object[]{LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), sysVariaveis.getUser(), "Calculo realizado TRANSPORTADORA: " + cxComboTransportadora1.getSelectedItem() + " CIDADE/REGIAO: " + cxComboCidade.getSelectedItem() + " Valor Frete = " + txtTotalFreteCalculado.getText()});
        } catch (Exception e) {
        }
    }

    public BigDecimal calculoFrete(String cubagem, String peso, String valor) {
        try {
            v_TotalFreteCalculado = BigDecimal.ZERO;
            v_CubagemTotal = new BigDecimal(cubagem.replace(".", "").replace(",", "."));
            v_PesoTotal = new BigDecimal(peso.replace(".", "").replace(",", "."));
            v_ValorTotal = new BigDecimal(valor.replace(".", "").replace(",", "."));

            List<ParametroFreteMinMaxDTO> listMinMax = new LinkedList<ParametroFreteMinMaxDTO>();
            BigDecimal totalPeso = new BigDecimal(peso.replace(".", "").replace(",", "."));
            ParametrosFreteDAO dao = new ParametrosFreteDAO();
            int Id_parametro = dao.BuncaIdParametro(cxComboTransportadora1.getSelectedItem().toString().trim(), cxComboCidade.getSelectedItem().toString().trim());
            listMinMax = dao.buscaParametrosMinMax(Id_parametro, totalPeso.intValue());
            v_txtMin = BigDecimal.ZERO;
            v_txtMax = BigDecimal.ZERO;
            v_txtMinMaxvalor = BigDecimal.ZERO;
            for (int i = 0; i < listMinMax.size(); i++) {
                v_txtMin = listMinMax.get(i).getMinima();
                v_txtMax = listMinMax.get(i).getMaxima();
                v_txtMinMaxvalor = listMinMax.get(i).getValor();
            }

            String Formula = "";
            Formula = Formula + "(FIXO 1 = " + v_txtFixo1 + ") \n";
            Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " + " + v_txtFixo1 + " = " + v_TotalFreteCalculado.add(v_txtFixo1) + " (FIXO 1 = " + v_txtFixo1 + ") \n";
            v_TotalFreteCalculado = v_TotalFreteCalculado.add(v_txtFixo1);

            Formula = Formula + "(FIXO 2 = " + v_txtFixo2 + ") \n";
            Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " + " + v_txtFixo2 + " = " + v_TotalFreteCalculado.add(v_txtFixo2) + " (FIXO 1 = " + v_txtFixo2 + ") \n";
            v_TotalFreteCalculado = v_TotalFreteCalculado.add(v_txtFixo2);

            Formula = Formula + "(FIXO 3 = " + v_txtFixo3 + ") \n";
            Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " + " + v_txtFixo2 + " = " + v_TotalFreteCalculado.add(v_txtFixo3) + " (FIXO 1 = " + v_txtFixo3 + ") \n";
            v_TotalFreteCalculado = v_TotalFreteCalculado.add(v_txtFixo3);

            Formula = Formula + "(SUFRAMA = " + v_txtSuframa + ") \n";
            Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " + " + v_txtSuframa + " = " + v_TotalFreteCalculado.add(v_txtSuframa) + "(SUFRAMA = " + v_txtSuframa + ") \n";
            v_TotalFreteCalculado = v_TotalFreteCalculado.add(v_txtSuframa);

            if (v_PesoTotal.intValue() > v_txtAcimakg.intValue() && v_txtAcimakg.compareTo(BigDecimal.ZERO) == 1) {
                Formula = Formula + "------------------------------------------------------\n";
                Formula = Formula + "***A CIMA DE " + v_txtAcimakg + " KG ACRECIMO DE R$ " + v_txtAcimavalor + " POR KG ***" + "\n";
                Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " CALCULO 1 (" + v_PesoTotal.intValue() + " - " + v_txtAcimakg.intValue() + ") * " + v_txtAcimavalor + "\n";
                Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " + " + v_TotalFreteCalculado.add(new BigDecimal((v_PesoTotal.intValue() - v_txtAcimakg.intValue())).multiply(v_txtAcimavalor)) + " \n";
                v_TotalFreteCalculado = v_TotalFreteCalculado.add(new BigDecimal((v_PesoTotal.intValue() - v_txtAcimakg.intValue())).multiply(v_txtAcimavalor));
            }
            if (v_PesoTotal.intValue() > v_txtAcadakg.intValue() && v_txtAcadakg.compareTo(BigDecimal.ZERO) == 1) {
                Formula = Formula + "------------------------------------------------------\n";
                Formula = Formula + "***A CADA " + v_txtAcadakg + " KG ACRECIMO DE R$ " + v_txtAcadavalor + " ***" + "\n";
                Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " CALCULO 2 (" + v_PesoTotal + " / " + v_txtAcadakg + " )trunc * " + v_txtAcadavalor + "\n";
                Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " + " + v_TotalFreteCalculado.add(new BigDecimal(v_PesoTotal.divide(v_txtAcadakg).intValue()).multiply(v_txtAcadavalor)) + " \n";
                v_TotalFreteCalculado = v_TotalFreteCalculado.add(new BigDecimal(v_PesoTotal.divide(v_txtAcadakg).intValue()).multiply(v_txtAcadavalor));
            }
            if (v_CubagemTotal.compareTo(v_txtAcadaM3) == 1 && v_txtAcadaM3.compareTo(BigDecimal.ZERO) == 1) { //0 :  igual 1 :  maior -1 : menor 
                Formula = Formula + "------------------------------------------------------\n";
                Formula = Formula + "***A CADA CUBAGEM " + v_txtAcadaM3 + " M3 ACRECIMO DE R$ " + v_txtValorAcadaM3 + " ***" + "\n";
                Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " CALCULO 3 (" + v_CubagemTotal + " / " + v_txtAcadaM3 + ") * " + v_txtValorAcadaM3 + "\n";
                Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " + " + v_TotalFreteCalculado.add(v_CubagemTotal.divide(v_txtAcadaM3).multiply(v_txtValorAcadaM3)) + " \n";
                v_TotalFreteCalculado = v_TotalFreteCalculado.add(v_CubagemTotal.divide(v_txtAcadaM3).multiply(v_txtValorAcadaM3));
            }
            if (v_PesoTotal.compareTo(v_txtAcadaKgNF) == 1 && v_txtAcadaKgNF.compareTo(BigDecimal.ZERO) == 1) { //0 :  igual 1 :  maior -1 : menor 
                Formula = Formula + "------------------------------------------------------\n";
                Formula = Formula + "***A CADA " + v_txtAcadaKgNF + " KG ACRECIMO DE " + v_txtPorcentagemNF + " % DO VALOR TOTAL DA NOTA***" + "\n";
                Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " CALCULO 4 ((" + v_PesoTotal + " / " + v_txtAcadaKgNF + " )trunc * (" + v_txtPorcentagemNF + " / 100)) * " + v_ValorTotal + "\n";
                Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " + " + v_TotalFreteCalculado.add(new BigDecimal(v_PesoTotal.divide(v_txtAcadaKgNF).intValue()).multiply(v_txtPorcentagemNF.divide(new BigDecimal(100))).multiply(v_ValorTotal)) + " \n";
                v_TotalFreteCalculado = v_TotalFreteCalculado.add(new BigDecimal(v_PesoTotal.divide(v_txtAcadaKgNF).intValue()).multiply(v_txtPorcentagemNF.divide(new BigDecimal(100))).multiply(v_ValorTotal));
            }

            Formula = Formula + "------------------------------------------------------\n";
            Formula = Formula + "*** O PESO TOTAL " + v_PesoTotal + " ESTA ENTRE O MIN " + v_txtMin + " E O MAX " + v_txtMax + " ***";
            Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " VALOR DE " + v_txtMinMaxvalor + "\n";
            Formula = Formula + "TotalFreteCalculado = " + v_TotalFreteCalculado + " \n";
            txtMemoriaCalculo.setText(txtMemoriaCalculo.getText() + "\n----------------------------\n" + Formula);
            v_TotalFreteCalculado = v_TotalFreteCalculado.add(v_txtMinMaxvalor);

        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
        return v_TotalFreteCalculado;
    }

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        atualizarComboTransportadora();
        atualizaID();
        atualizaFretePorPedido();
        //atualizarTabelaLog();

        txtObs1.setText("");
        if (tbTabela_pedidos.getRowCount() == 0) {
        } else {
            ConsultaMontagemDAO dao = new ConsultaMontagemDAO();
            txtObs1.setText(tbTabela_pedidos.getValueAt(0, 14).toString());
            txtObs1.setCaretPosition(0);
        }
    }//GEN-LAST:event_formWindowOpened

    public void atualizarComboTransportadora() {
        try {
            cxComboTransportadora1.removeAllItems();
            MontagemDaCargaDAO dao = new MontagemDaCargaDAO();
            List<String> list = new LinkedList<String>();
            list = dao.BuscaTransportadora();
            for (int i = 0; i < list.size(); i++) {
                cxComboTransportadora1.addItem(list.get(i).trim());
            }
        } catch (Exception e) {
        }
    }
    private void btnRemoverPedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverPedActionPerformed
        if (!txtPedido.getText().equals("")) {
            int input1 = JOptionPane.showConfirmDialog(null, "Deseja Excluir Todos os Itens deste Pedido?");
            if (input1 == 0) {
                DefaultTableModel model = (DefaultTableModel) tbTabela_pedidos.getModel();
                for (int i = 0; i < model.getRowCount(); i++) {
                    if (model.getValueAt(i, 0).toString().equals(txtPedido.getText())) {
                        model.removeRow(i);
                        i = i - 1;
                    }
                }
                //ConsultaMontagemDAO dao2 = new ConsultaMontagemDAO();
                //dao2.InsertLogMontagem(Integer.parseInt(txtNumId.getText()), sysVariaveis.getUser(), "Pedido " + txtPedido.getText() + " EXCLUIDO da montagem.");
                //atualizarTabelaLog();
                logmodel.addRow(new Object[]{LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), sysVariaveis.getUser(), "Pedido " + txtPedido.getText() + " EXCLUIDO da montagem."});
                atualizarTotais();

                txtPedido.setText("");
                DefaultTableModel model2 = (DefaultTableModel) tbTabelaFreteAlber.getModel();
                while (model2.getRowCount() > 0) {
                    model2.removeRow(0);
                }
            }
        }
    }//GEN-LAST:event_btnRemoverPedActionPerformed

    private void txtPedidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPedidoKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume();
        }
    }//GEN-LAST:event_txtPedidoKeyTyped

    private void txtNumIdKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNumIdKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumIdKeyTyped

    private void txtPedidoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPedidoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            if (!txtPedido.getText().equals("")) {
                atualizaTabela();
                atualizarTotais();
                txtPedido.setText("");
            }
        }
    }//GEN-LAST:event_txtPedidoKeyPressed

    private void btnImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirActionPerformed
        imprimirRelatorio();
    }//GEN-LAST:event_btnImprimirActionPerformed
    public void imprimirRelatorio() {
        if (txtNumId.getText().equals("")) {
        } else {
            try {
                JOptionPane.showMessageDialog(this, "O Relatorio esta em processamento, Aperte OK e Aguarde um momento.");
                ReportClientDocument rcd = new ReportClientDocument();
                rcd.open("L:\\Relatorio\\Crystal\\Simulação montagem da carga.rpt", 0);
                switch_tables(rcd.getDatabaseController(), sysVariaveis.getSID());

                IStrings subreportNames = rcd.getSubreportController().getSubreportNames();
                for (int i = 0; i < subreportNames.size(); i++) {
                    ISubreportClientDocument subreportClientDoc = rcd.getSubreportController().getSubreport(subreportNames.getString(i));
                    switch_tables(subreportClientDoc.getDatabaseController(), sysVariaveis.getSID());
                }

                // Parâmetros
                ParameterFieldController pfc = rcd.getDataDefController().getParameterFieldController();
                pfc.setCurrentValue("", "id", txtNumId.getText());

                new API.ReportViewerFrame(rcd);

            } catch (Exception exp) {
                exp.printStackTrace();
            }
        }
    }
    private void txtNumIdCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtNumIdCaretUpdate

    }//GEN-LAST:event_txtNumIdCaretUpdate
    public void atualizaID() {
        ConsultaMontagemDAO dao = new ConsultaMontagemDAO();
        if (txtNumId.getText().equals("")) {
        } else {
            //atualizarComboTransportadora();
            DefaultTableModel model = (DefaultTableModel) tbTabela_pedidos.getModel();
            while (model.getRowCount() > 0) {
                model.removeRow(0);
            }
            List<ConsultaMontagemDTO> list = new LinkedList<ConsultaMontagemDTO>();
            list = dao.BuscaPedidosDaMontagemDaCarga(txtNumId.getText());
            String trans = "";
            String cid = "";
            DecimalFormat formato = new DecimalFormat("#,##0.00");
            for (int i = 0; i < list.size(); i++) {
                model.addRow(new Object[]{
                    list.get(i).getNum_pedido(),
                    list.get(i).getNum_sequencia(),
                    list.get(i).getCod_item().trim(),
                    list.get(i).getQtd(),
                    list.get(i).getQtd_env(),
                    list.get(i).getCubagem(),
                    list.get(i).getC_total(),
                    list.get(i).getPeso(),
                    list.get(i).getP_total(),
                    list.get(i).getValor_und(),
                    list.get(i).getV_total(),
                    list.get(i).getCod_cidade(),
                    list.get(i).getDen_cidade(),
                    list.get(i).getNom_cliente(),
                    list.get(i).getObs1().trim(),
                    list.get(i).getObs2().trim()
                });
                txtFixo1.setText(formato.format(list.get(i).getFixo_1()));
                txtFixo2.setText(formato.format(list.get(i).getFixo_2()));
                txtFixo3.setText(formato.format(list.get(i).getFixo_3()));
                txtSuframa.setText(formato.format(list.get(i).getSuframa()));
                txtAcimakg.setText(formato.format(list.get(i).getAcima_kg()));
                txtAcimavalor.setText(formato.format(list.get(i).getAcima_valor()));
                txtAcadakg.setText(formato.format(list.get(i).getAcada_kg()));
                txtAcadavalor.setText(formato.format(list.get(i).getAcada_valor()));
                txtMax.setText(formato.format(list.get(i).getV_max()));
                txtMin.setText(formato.format(list.get(i).getV_min()));
                txtMinMaxvalor.setText(formato.format(list.get(i).getV_valor()));
                txtTotalFreteCalculado.setText(formato.format(list.get(i).getFrete_total()));
                txtTotalcubagem.setText(formato.format(list.get(i).getCubagem_toltal()));
                txtTotalpeso.setText(formato.format(list.get(i).getPeso_total()));
                txtTotalvalor.setText(formato.format(list.get(i).getValor_total()));
                txtPlaca.setText(list.get(i).getPlaca());
                txtDataCarregamento.setText(list.get(i).getData_carregamento());
                trans = list.get(i).getDen_transpor().toString().trim();
                cid = list.get(i).getDen_cidade2().toString().trim();
                txtAcadaM3.setText(formato.format(list.get(i).getAcada_m3()));
                txtValorAcadaM3.setText(formato.format(list.get(i).getAcada_valor_m3()));
                txtAcadaKgNF.setText(formato.format(list.get(i).getAcada_kg_porc()));
                txtPorcentagemNF.setText(formato.format(list.get(i).getPorc_valor_nf()));
                //txtMemoriaCalculo.setText(list.get(i).getText_formula());

            }

            cxComboTransportadora1.setSelectedItem(trans);
            cxComboCidade.setSelectedItem(cid);
        }
    }

    public void atualizaFretePorPedido() {
        ConsultaMontagemDAO dao = new ConsultaMontagemDAO();
        if (txtNumId.getText().equals("")) {
        } else {
            DefaultTableModel model = (DefaultTableModel) tbTabelaFreteAlber.getModel();
            while (model.getRowCount() > 0) {
                model.removeRow(0);
            }
            List<AlbFretePorPedidoDTO> list = new LinkedList<AlbFretePorPedidoDTO>();
            list = dao.BuscaFretePorPedido(Integer.parseInt(txtNumId.getText()));
            for (int i = 0; i < list.size(); i++) {
                model.addRow(new Object[]{
                    list.get(i).getPedido().trim(),
                    list.get(i).getCod_cidade().trim(),
                    list.get(i).getTotal_valor().trim(),
                    list.get(i).getTotal_cube().trim(),
                    list.get(i).getTotal_peso().trim(),
                    list.get(i).getPor_alber().trim(),
                    list.get(i).getFrete_alber().trim(),
                    list.get(i).getFrete_frac().trim(),
                    list.get(i).getFrete_calculado().trim(),
                    list.get(i).getFrete_cobrado().trim()
                });
            }
        }
    }

    public void formatarCampo(JFormattedTextField FormattedTextField) {
        try {
            MaskFormatter mask = new MaskFormatter("##/##/####");
            mask.install(FormattedTextField);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Mascara da data (dd/mm/aaaa) esta errada." + ex);
        }
    }
    private void txtNumIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNumIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNumIdActionPerformed

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        SFRE004ConsultaMontagem.SFRE002 = false;
    }//GEN-LAST:event_formWindowClosed

    private void txtPlacaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPlacaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPlacaKeyPressed

    private void txtPlacaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPlacaKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPlacaKeyTyped

    private void txtObs1CaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtObs1CaretUpdate
        // TODO add your handling code here:
    }//GEN-LAST:event_txtObs1CaretUpdate

    private void txtObs1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtObs1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtObs1ActionPerformed

    private void txtObs1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtObs1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtObs1KeyPressed

    private void txtObs1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtObs1KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txtObs1KeyTyped

    private void btnGravaObsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravaObsActionPerformed
        if (tbTabela_pedidos.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "Insere pelomenos um pedido para gravar uma observação na montatem.");
        } else {
            if (txtObs1.getText().length() > 99) {
                JOptionPane.showMessageDialog(null, "Obs maior que o permitido.");
            } else {
                ConsultaMontagemDAO dao = new ConsultaMontagemDAO();
                //dao.UpdateObs1(Integer.parseInt(txtNumId.getText()), txtObs.getText());
                for (int i = 0; i < tbTabela_pedidos.getRowCount(); i++) {
                    tbTabela_pedidos.setValueAt(txtObs1.getText(), i, 14);
                }
//                dao.InsertLogMontagem(Integer.parseInt(txtNumId.getText()), sysVariaveis.getUser(), "Observação da CARGA alteradada para [" + txtObs1.getText() + "]");
//                atualizarTabelaLog();
                logmodel.addRow(new Object[]{LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), sysVariaveis.getUser(), "Observação da CARGA alteradada para [" + txtObs1.getText() + "]"});

                JOptionPane.showMessageDialog(this, "Aviso gravado com Sucesso.");
            }
        }
    }//GEN-LAST:event_btnGravaObsActionPerformed

    private void btnGravaObsKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnGravaObsKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGravaObsKeyPressed

    private void txtDataCarregamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDataCarregamentoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDataCarregamentoActionPerformed

    private void txtPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPedidoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPedidoActionPerformed

    private void txtObs2CaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtObs2CaretUpdate
        // TODO add your handling code here:
    }//GEN-LAST:event_txtObs2CaretUpdate

    private void txtObs2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtObs2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtObs2ActionPerformed

    private void txtObs2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtObs2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtObs2KeyPressed

    private void txtObs2KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtObs2KeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txtObs2KeyTyped

    private void btnGravaObs1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravaObs1ActionPerformed
        if (tbTabela_pedidos.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um pedido.");
        } else {
            if (txtObs2.getText().length() > 99) {
                JOptionPane.showMessageDialog(null, "Obs maior que o permitido.");
            } else {
                tbTabela_pedidos.setValueAt(txtObs2.getText(), tbTabela_pedidos.getSelectedRow(), 15);
                for (int i = 0; i < tbTabela_pedidos.getRowCount(); i++) {
                    if (tbTabela_pedidos.getValueAt(i, 0).toString().equals(tbTabela_pedidos.getValueAt(tbTabela_pedidos.getSelectedRow(), 0).toString())) {
                        tbTabela_pedidos.setValueAt(txtObs2.getText(), i, 15);
                    }
                }
                logmodel.addRow(new Object[]{LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), sysVariaveis.getUser(), "Observação do PEDIDO alteradada para [" + txtObs2.getText() + "]"});
                JOptionPane.showMessageDialog(this, "Aviso gravado com Sucesso.");
            }
        }
    }//GEN-LAST:event_btnGravaObs1ActionPerformed

    private void btnGravaObs1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnGravaObs1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnGravaObs1KeyPressed

    private void btnAtualizarCubagemPesoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarCubagemPesoActionPerformed
        if (tbTabela_pedidos.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
        } else {
            if ((sysVariaveis.getUserGrant("SFRE001") > 0)) {
                DefaultTableModel model = (DefaultTableModel) tbTabela_pedidos.getModel();
                CadastroCubagemPesoDAO dao = new CadastroCubagemPesoDAO();
                BigDecimal cubragemBigDecimal = new BigDecimal("0");
                BigDecimal pesoBigDecimal = new BigDecimal("0");
                if (!txtCubagem.getText().equals("")) {
                    cubragemBigDecimal = new BigDecimal(txtCubagem.getText().replace(",", "."));
                }

                if (!txtPeso.getText().equals("")) {
                    pesoBigDecimal = new BigDecimal(txtPeso.getText().replace(",", "."));
                }

                try {
                    if (dao.ExisteCodItem(txtCodPadrao.getText().trim())) {
                        if (!dao.CodItemJaFoiGravado(txtCodPadrao.getText().trim())) {
                            dao.InsertCodItemCubagemPeso(txtCodPadrao.getText().trim(), cubragemBigDecimal, pesoBigDecimal);
                            for (int i = 0; i < tbTabela_pedidos.getRowCount(); i++) {
                                if (model.getValueAt(i, 2).equals(txtCodPadrao.getText())) {
                                    model.setValueAt(cubragemBigDecimal, i, 5);
                                    model.setValueAt(pesoBigDecimal, i, 7);
                                }
                            }
                            atualizarTotais();
                            txtCubagem.setText("");
                            txtPeso.setText("");
                            txtCodPadrao.setText("");
                            JOptionPane.showMessageDialog(this, "Item Gravado.");
                        } else {
                            dao.UpdadeCodItemCubagemPeso(cubragemBigDecimal, pesoBigDecimal, txtCodPadrao.getText().trim());
                            for (int i = 0; i < tbTabela_pedidos.getRowCount(); i++) {
                                if (model.getValueAt(i, 2).equals(txtCodPadrao.getText())) {
                                    model.setValueAt(cubragemBigDecimal, i, 5);
                                    model.setValueAt(pesoBigDecimal, i, 7);
                                }
                            }
                            atualizarTotais();
                            txtCubagem.setText("");
                            txtPeso.setText("");
                            txtCodPadrao.setText("");
                            JOptionPane.showMessageDialog(this, "Item Atualizado.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Item Nao Existe na tabela Item.");
                    }
                } catch (IOException ex) {
                }
            } else {
                JOptionPane.showMessageDialog(this, "Voce nao tem permissao para alterar as medidas do item.");
            }
        }
    }//GEN-LAST:event_btnAtualizarCubagemPesoActionPerformed

    private void txtPesoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPesoKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS E PONTO
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtPesoKeyTyped

    private void txtCubagemKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCubagemKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS E PONTO
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtCubagemKeyTyped

    private void txtCodPadraoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodPadraoActionPerformed

    }//GEN-LAST:event_txtCodPadraoActionPerformed

    private void btnExcluiMontagemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluiMontagemActionPerformed
        if (txtNumId.getText().equals("")) {
        } else {
            int input1 = JOptionPane.showConfirmDialog(null, "Deseja excluir esta montagem?");
            if (input1 == 0) {
                ConsultaMontagemDAO dao = new ConsultaMontagemDAO();
                //                dao.DeleteMontagemFrete(txtNumId.getText());
                //                dao.InsertLogMontagem(Integer.parseInt(txtNumId.getText()), sysVariaveis.getUser(), "Montagem EXCLUIDA!");
                //                atualizarTabelaLog();
                logmodel.addRow(new Object[]{LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), sysVariaveis.getUser(), "Montagem EXCLUIDA!"});
                dao.UpdateCodEmpresa(Integer.parseInt(txtNumId.getText()));

                try {
                    dao.DeletelOGMontagemFrete(txtNumId.getText());
                    dao.DeleteFreteProPedido(Integer.parseInt(txtNumId.getText()));
                } catch (IOException ex) {
                    Logger.getLogger(SFRE0002MontagemDaCarga.class.getName()).log(Level.SEVERE, null, ex);
                }
                //GRAVAR TABELA DE LOG NO BANCO PELO ID
                for (int i = 0; i < tbTabelaLog.getRowCount(); i++) {
                    try {
                        dao.InsertLogMontagem(Integer.parseInt(txtNumId.getText()), tbTabelaLog.getValueAt(i, 0).toString(), tbTabelaLog.getValueAt(i, 1).toString(), tbTabelaLog.getValueAt(i, 2).toString());
                    } catch (ParseException ex) {
                        Logger.getLogger(SFRE0002MontagemDaCarga.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
                JOptionPane.showMessageDialog(this, "Montagem " + txtNumId.getText() + " Excluida");
                dispose();
                SFRE004ConsultaMontagem.limparTela = "ok";
            }
        }
    }//GEN-LAST:event_btnExcluiMontagemActionPerformed

    private void btnGravaCarregamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravaCarregamentoActionPerformed
        if (tbTabela_pedidos.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Nao existe itens na tabela.");
        } else {
            if (txtTotalFreteCalculado.getText().equals("")) {
                JOptionPane.showMessageDialog(this, "Frete nao calculado.");
            } else {
                if (txtDataCarregamento.getText().equals("  /  /    ")) {
                    JOptionPane.showMessageDialog(this, "Data do carregamento vazia.");
                } else {
                    ConsultaMontagemDAO dao = new ConsultaMontagemDAO();
                    boolean qtdMaior = false;
                    boolean IsNumeroNaoInteiro = false;
                    String item = "";
                    for (int i = 0; i < tbTabela_pedidos.getRowCount(); i++) {
                        if (Integer.parseInt(tbTabela_pedidos.getValueAt(i, 4).toString()) > Integer.parseInt(tbTabela_pedidos.getValueAt(i, 3).toString())) {
                            qtdMaior = true;
                        }
                        List<String> ListaString = new LinkedList<String>();
                        ListaString = dao.buscaQtdNecessariaVdpEstrutGrade(tbTabela_pedidos.getValueAt(i, 2).toString());
                        for (int y = 0; y < ListaString.size(); y++) {
                            if (!isInteger(ListaString.get(y)) && Integer.parseInt(tbTabela_pedidos.getValueAt(i, 4).toString()) < Integer.parseInt(tbTabela_pedidos.getValueAt(i, 3).toString())) {
                                IsNumeroNaoInteiro = true;
                                item = tbTabela_pedidos.getValueAt(i, 4).toString();
                            }
                        }
                    }
                    if (qtdMaior) {
                        JOptionPane.showMessageDialog(this, "Existe item com a quantidade enviada maior que o saldo atual.");
                    } else {
                        if (IsNumeroNaoInteiro) {
                            JOptionPane.showMessageDialog(this, "Estrutura VDP (VDP10150) irregular, não permite quantidade parcial. Item = " + item);
                        } else {
                            int input1 = JOptionPane.showConfirmDialog(null, "Deseja Grava Montage da carga?");
                            if (input1 == 0) {
                                try {
                                    LocalDateTime now = LocalDateTime.now();
                                    String NOVOID = "";
                                    if (NovoId.equals("NOVO")) {
                                        //dao.DeleteMontagemFrete(txtNumId.getText());
                                        txtNumId.setText(dao.SelectIdNovo());
                                        NOVOID = txtNumId.getText();
                                        logmodel.addRow(new Object[]{LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), sysVariaveis.getUser(), "Pedido " + txtPedido.getText() + " GRAVADO na montagem."});
                                        String INICIO = "<table><thead><tr><th>ID_CARGA</th><th>DATA_CARREGAMENTO</th><th>PEDIDO</th><th>CLIENTE</th></tr></thead><tbody>";
                                        String MEIO = "";
                                        String FIM = "	</tbody></table>";
                                        for (int p = 0; p < tbTabelaFreteAlber.getRowCount(); p++) {
                                            MEIO = MEIO + "<tr>" + "<td>" + NOVOID + "</td>" + "<td>" + txtDataCarregamento.getText() + "</td>" + "<td>" + tbTabelaFreteAlber.getValueAt(p, 0).toString() + "</td>" + "<td>" + dao.NomeCliente(Integer.parseInt(tbTabelaFreteAlber.getValueAt(p, 0).toString())) + "</td>";
                                        }
                                        //ENVIAR EMAIL DGA
                                        tblAlbAvisoMail tblMail = new tblAlbAvisoMail();
                                        String remetente = "sistemas@alberflex.ind.br";
                                        String destinatario1 = "mario.melo@alberflex.com.br";
                                        String assunto = "LIBERAÇÃO DE PEDIDO - MONTAGEM DA CARGA";
                                        String mensagem = "<html><body><h2>Montagem da carga realizada</h2><br><br>" + INICIO + MEIO + FIM + "</body></html>";
                                        tblMail.incluir(remetente, destinatario1, assunto, mensagem);
                                        String destinatario2 = "centalnfe.alberflex@dga.com.br";
                                        tblMail.incluir(remetente, destinatario2, assunto, mensagem);
                                        String destinatario3 = "rafael.sousa@dga.com.br";
                                        tblMail.incluir(remetente, destinatario3, assunto, mensagem);
                                        String destinatario4 = "felipe.bueno@alberflex.com.br";
                                        tblMail.incluir(remetente, destinatario4, assunto, mensagem);
                                    } else {   //ALTERAR O REGISTRO REGISTRO
                                        dao.DeleteMontagemFrete(txtNumId.getText());
                                        dao.DeleteFretePorPedido(Integer.parseInt(txtNumId.getText()));
                                        dao.DeleteTabelaPorcentagem(Integer.parseInt(txtNumId.getText()));
                                        dao.DeletelOGMontagemFrete(txtNumId.getText());
                                        NOVOID = txtNumId.getText();
                                        logmodel.addRow(new Object[]{LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")), sysVariaveis.getUser(), "Pedido " + txtPedido.getText() + " ATUALIZADO na montagem."});
                                        //ENVIAR EMAIL
                                        tblAlbAvisoMail tblMail = new tblAlbAvisoMail();
                                        String remetente = "sistemas@alberflex.ind.br";//sistemas@alberflex.com.br
                                        String destinatario1 = "marcos.souza@alberflex.ind.br";//msouza@alberflex.com.br 
                                        String assunto = "ALBERFLEX - MONTAGEM DA CARGA";
                                        String mensagem = "<html><body>ATENÇÃO!\n\nMontagem da carga com ID " + txtNumId.getText() + " foi alterado pelo usuario [" + sysVariaveis.getUser() + "]! \n\n Data de Carregamento:" + txtDataCarregamento.getText() + "</body></html>";
                                        tblMail.incluir(remetente, destinatario1, assunto, mensagem);
                                        String destinatario2 = "logistica@alberflex.com.br";//scamargo@alberflex.com.br 
                                        tblMail.incluir(remetente, destinatario2, assunto, mensagem);
                                        String destinatario3 = "felipe.bueno@alberflex.com.br";//fueno@alberflex.com.br
                                        tblMail.incluir(remetente, destinatario3, assunto, mensagem);
                                    }
                                    //GRAVAR TABELA DE LOG NO BANCO PELO ID
                                    for (int p = 0; p < tbTabelaLog.getRowCount(); p++) {
                                        dao.InsertLogMontagem(Integer.parseInt(txtNumId.getText()), tbTabelaLog.getValueAt(p, 0).toString(), tbTabelaLog.getValueAt(p, 1).toString(), tbTabelaLog.getValueAt(p, 2).toString());
                                    }

                                    //GRAVAR TABELA DE FRETE POR PEDIDO
                                    for (int p = 0; p < tbTabelaFreteAlber.getRowCount(); p++) {
                                        dao.InsertFretePorPedido(Integer.parseInt(txtNumId.getText()),
                                                Integer.parseInt(tbTabelaFreteAlber.getValueAt(p, 0).toString()),
                                                tbTabelaFreteAlber.getValueAt(p, 1).toString(),
                                                new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 2).toString().replace(",", ".")),
                                                new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 3).toString().replace(",", ".")),
                                                new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 4).toString().replace(",", ".")),
                                                Integer.parseInt(tbTabelaFreteAlber.getValueAt(p, 5).toString()),
                                                new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 6).toString().replace(",", ".")),
                                                new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 7).toString().replace(",", ".")),
                                                new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 8).toString().replace(",", ".")),
                                                new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 9).toString().replace(",", "."))
                                        );
                                    }

                                    //GRAVAR TABELA DE DA MONTAGEM NO BANCO PELO ID
                                    for (int i = 0; i < tbTabela_pedidos.getRowCount(); i++) {
                                        dao.InsertMontagemCarga(Integer.parseInt(NOVOID),
                                                sysVariaveis.getCodEmpresa(),
                                                Integer.parseInt(tbTabela_pedidos.getValueAt(i, 0).toString()),
                                                tbTabela_pedidos.getValueAt(i, 1).toString(),
                                                tbTabela_pedidos.getValueAt(i, 2).toString(),
                                                new BigDecimal(tbTabela_pedidos.getValueAt(i, 3).toString().replace(",", ".")),
                                                new BigDecimal(tbTabela_pedidos.getValueAt(i, 4).toString().replace(",", ".")),
                                                new BigDecimal(tbTabela_pedidos.getValueAt(i, 5).toString().replace(",", ".")),
                                                new BigDecimal(tbTabela_pedidos.getValueAt(i, 6).toString().replace(",", ".")),
                                                new BigDecimal(tbTabela_pedidos.getValueAt(i, 7).toString().replace(",", ".")),
                                                new BigDecimal(tbTabela_pedidos.getValueAt(i, 8).toString().replace(",", ".")),
                                                new BigDecimal(tbTabela_pedidos.getValueAt(i, 9).toString().replace(",", ".")),
                                                new BigDecimal(tbTabela_pedidos.getValueAt(i, 10).toString().replace(",", ".")),
                                                tbTabela_pedidos.getValueAt(i, 11).toString(),
                                                tbTabela_pedidos.getValueAt(i, 12).toString(),
                                                tbTabela_pedidos.getValueAt(i, 13).toString(),
                                                cxComboTransportadora1.getSelectedItem().toString().trim(),
                                                cxComboCidade.getSelectedItem().toString().trim(),
                                                new BigDecimal(txtTotalFreteCalculado.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtTotalcubagem.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtTotalpeso.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtTotalvalor.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtFixo1.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtFixo2.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtFixo3.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtAcadakg.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtAcadavalor.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtAcimakg.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtAcimavalor.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtSuframa.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtMin.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtMax.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtMinMaxvalor.getText().replace(".", "").replace(",", ".")),
                                                sysVariaveis.getUser(),
                                                txtDataCarregamento.getText(),
                                                txtPlaca.getText(),
                                                new BigDecimal(txtAcadaM3.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtValorAcadaM3.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtAcadaKgNF.getText().replace(".", "").replace(",", ".")),
                                                new BigDecimal(txtPorcentagemNF.getText().replace(".", "").replace(",", ".")),
                                                "",
                                                tbTabela_pedidos.getValueAt(i, 14).toString(),
                                                tbTabela_pedidos.getValueAt(i, 15).toString()
                                        );
                                    }
                                    dao.InsertTabelaPorcentagem(Integer.parseInt(NOVOID));
                                    if (NovoId.equals("NOVO")) {
                                        JOptionPane.showMessageDialog(this, "Nova Montagem gravada com o ID (" + NOVOID + ").");
                                        int input = JOptionPane.showConfirmDialog(null, "Deseja Gerar Relatorio o Montagem?");
                                        if (input == 0) {
                                            imprimirRelatorio();
                                        }
                                        dispose();
                                        SFRE004ConsultaMontagem.limparTela = "ok";
                                    } else {
                                        JOptionPane.showMessageDialog(this, "Montagem com o ID " + NOVOID + " Atualizada.");
                                        int input = JOptionPane.showConfirmDialog(null, "Deseja Gerar Relatorio o Montagem?");
                                        if (input == 0) {
                                            imprimirRelatorio();
                                        }
                                        dispose();
                                        SFRE004ConsultaMontagem.atualizarTela = "ok";
                                    }

                                } catch (IOException ex) {
                                    JOptionPane.showMessageDialog(this, "erro gravar na tabela");
                                    Logger.getLogger(SFRE0002MontagemDaCarga.class.getName()).log(Level.SEVERE, null, ex);
                                } catch (ParseException ex) {
                                    Logger.getLogger(SFRE0002MontagemDaCarga.class.getName()).log(Level.SEVERE, null, ex);
                                }
                            }
                        }
                    }
                }
            }
        }
    }//GEN-LAST:event_btnGravaCarregamentoActionPerformed

    private void txtValorAcadaM3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtValorAcadaM3KeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtValorAcadaM3KeyTyped

    private void txtPorcentagemNFKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPorcentagemNFKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtPorcentagemNFKeyTyped

    private void txtAcadaKgNFKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAcadaKgNFKeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtAcadaKgNFKeyTyped

    private void txtAcadaM3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAcadaM3KeyTyped
        char c = evt.getKeyChar();
        if (Character.isLetter(c) && !evt.isAltDown()) {
            evt.consume();
        }
    }//GEN-LAST:event_txtAcadaM3KeyTyped

    private void cxComboTransportadora1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cxComboTransportadora1ActionPerformed
        //       JOptionPane.showMessageDialog(this, ComboTransportadora1.getSelectedItem());
    }//GEN-LAST:event_cxComboTransportadora1ActionPerformed

    private void cxComboTransportadora1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cxComboTransportadora1ItemStateChanged
        try {
            cxComboCidade.removeAllItems();
            CadastroCubagemPesoDAO dao = new CadastroCubagemPesoDAO();
            List<String> list = new LinkedList<String>();
            list = dao.BuscaCidadeCadastadaTransportadora(cxComboTransportadora1.getSelectedItem().toString().trim());
            for (int i = 0; i < list.size(); i++) {
                cxComboCidade.addItem(list.get(i).trim());
            }
        } catch (Exception e) {
        }
    }//GEN-LAST:event_cxComboTransportadora1ItemStateChanged

    private void cxComboCidadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cxComboCidadeActionPerformed
        //   JOptionPane.showMessageDialog(this, ComboCidade.getSelectedItem());          // TODO add your handling code here:
    }//GEN-LAST:event_cxComboCidadeActionPerformed

    private void cxComboCidadeItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cxComboCidadeItemStateChanged

    }//GEN-LAST:event_cxComboCidadeItemStateChanged

    private void btnCalculadoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalculadoraActionPerformed
        calculadora();
    }//GEN-LAST:event_btnCalculadoraActionPerformed

    private void btnRemoveItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveItem1ActionPerformed

        try {
            ConsultaMontagemDAO dao = new ConsultaMontagemDAO();
            dao.DeleteFretePorPedido(Integer.parseInt(txtNumId.getText()));
            //GRAVAR TABELA DE FRETE POR PEDIDO
            for (int p = 0; p < tbTabelaFreteAlber.getRowCount(); p++) {
                dao.InsertFretePorPedido(Integer.parseInt(txtNumId.getText()),
                        Integer.parseInt(tbTabelaFreteAlber.getValueAt(p, 0).toString()),
                        tbTabelaFreteAlber.getValueAt(p, 1).toString(),
                        new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 2).toString().replace(",", ".")),
                        new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 3).toString().replace(",", ".")),
                        new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 4).toString().replace(",", ".")),
                        Integer.parseInt(tbTabelaFreteAlber.getValueAt(p, 5).toString()),
                        new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 6).toString().replace(",", ".")),
                        new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 7).toString().replace(",", ".")),
                        new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 8).toString().replace(",", ".")),
                        new BigDecimal(tbTabelaFreteAlber.getValueAt(p, 9).toString().replace(",", "."))
                );
            }
            JOptionPane.showMessageDialog(null, "Tabela Atualizada");
        } catch (IOException ex) {
            Logger.getLogger(SFRE0002MontagemDaCarga.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ParseException ex) {
            Logger.getLogger(SFRE0002MontagemDaCarga.class.getName()).log(Level.SEVERE, null, ex);
        }


    }//GEN-LAST:event_btnRemoveItem1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionarPed;
    private javax.swing.JButton btnAtualizarCubagemPeso;
    private javax.swing.JButton btnCalculadora;
    private javax.swing.JButton btnExcluiMontagem;
    public static javax.swing.JButton btnGravaCarregamento;
    private javax.swing.JButton btnGravaObs;
    private javax.swing.JButton btnGravaObs1;
    private javax.swing.JButton btnImprimir;
    private javax.swing.JButton btnRemoveItem;
    private javax.swing.JButton btnRemoveItem1;
    private javax.swing.JButton btnRemoverPed;
    public static javax.swing.JComboBox<String> cxComboCidade;
    public static javax.swing.JComboBox<String> cxComboTransportadora1;
    private javax.swing.JLabel freteAber;
    private javax.swing.JLabel freteCalculado;
    private javax.swing.JLabel freteFracionado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lbObsPedido;
    private javax.swing.JLabel lbObsPedido1;
    private javax.swing.JTable tbTabelaFreteAlber;
    private javax.swing.JTable tbTabelaLog;
    private javax.swing.JTable tbTabela_pedidos;
    private javax.swing.JTextField txtAcadaKgNF;
    private javax.swing.JTextField txtAcadaM3;
    private javax.swing.JTextField txtAcadakg;
    private javax.swing.JTextField txtAcadavalor;
    private javax.swing.JTextField txtAcimakg;
    private javax.swing.JTextField txtAcimavalor;
    private javax.swing.JTextField txtCodPadrao;
    private javax.swing.JTextField txtCubagem;
    private javax.swing.JFormattedTextField txtDataCarregamento;
    private javax.swing.JTextField txtFixo1;
    private javax.swing.JTextField txtFixo2;
    private javax.swing.JTextField txtFixo3;
    private javax.swing.JTextField txtMax;
    private javax.swing.JTextArea txtMemoriaCalculo;
    private javax.swing.JTextField txtMin;
    private javax.swing.JTextField txtMinMaxvalor;
    public static javax.swing.JTextField txtNumId;
    private javax.swing.JTextField txtObs1;
    private javax.swing.JTextField txtObs2;
    private javax.swing.JTextField txtPedido;
    private javax.swing.JTextField txtPeso;
    private javax.swing.JTextField txtPlaca;
    private javax.swing.JTextField txtPorcentagemNF;
    private javax.swing.JTextField txtSuframa;
    private javax.swing.JTextField txtTotalFreteCalculado;
    private javax.swing.JTextField txtTotalcubagem;
    private javax.swing.JTextField txtTotalpeso;
    private javax.swing.JTextField txtTotalvalor;
    private javax.swing.JTextField txtValorAcadaM3;
    // End of variables declaration//GEN-END:variables
}
