/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Gerencial;

import API.sysVariaveis;
import br.com.alberflex.model.bo.OrdemCompra;
import br.com.alberflex.model.bo.OrdemCompraProgramacao;
import Painel.Gerencial.MAN005_Parametros_de_Media;
import br.com.alberflex.model.dao.EmpresaDAO;
import br.com.alberflex.model.dao.ItemDAO;
import br.com.alberflex.model.dao.MotNovVerPedDAO;
import br.com.alberflex.model.dao.OrdemSupCotDAO;
import br.com.alberflex.model.dao.OrdemSupDAO;
import br.com.alberflex.model.dao.PedidoSUPDAO;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.OrdemSup;
import br.com.alberflex.model.dto.OrdemSupCot;
import br.com.alberflex.model.dto.PedidoSup;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.JProgressBar;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;
import util.Data;
import util.FormatarNumero;

/**
 *
 * @author azullo
 */
public class SGER005scrAnalisePedidoCompra extends javax.swing.JInternalFrame implements Observer {

    private static SGER005scrAnalisePedidoCompra instance;
    JProgressBar pgrCarregando;
    public boolean datSelecionada = false;
    public Date dataIni = new Date();
    public Date dataFim = new Date();
    public int tolMedia = 20;
    //public boolean rbPedidoRefeitorio;
    //public boolean rbPedidoManutencao;
    public boolean cbxPedidoManutencao;
/*  public int tipoDespesa = 0; */
    List<PedidoSup> listPedidos = new LinkedList<PedidoSup>();
    String[] tipoFrete = new String[]{"Retira", "FOB", "CIF"};
    List<OrdemSup> listItens = new LinkedList<OrdemSup>();
    List<PedidoSup> listaVersoes = new LinkedList<PedidoSup>();
    FormatarNumero fmtNumero = new FormatarNumero();
    DefaultTableModel dtmPedidos;
    DefaultTableModel dtmPedidosPendentes;
    DefaultTableModel dtmCompras;
    DefaultTableModel dtmItens;
    DefaultTableModel dtmEstoque;
    DefaultTableModel dtmCotacoes;
    DefaultTableModel dtmNecessidades;
    DefaultTableModel dtmVersoes;
    TableColumnModel modeloColuna;
    DefaultTableCellRenderer esquerdo = new DefaultTableCellRenderer();
    DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
    Boolean todasOCs = false;
    List<PedidoSup> listCHKUsuarios = new LinkedList<PedidoSup>();
    public boolean selDemais = false;
    public boolean selBenef = false;
    public boolean selManFro = false;
    public boolean selManInd = false; 
    public boolean selMontagem = false;
    public boolean selRefeit = false;
    private String moedaPed = "";
    private OrdemCompra ordemCompra = new OrdemCompra();
    private String codEmpresaLogada = sysVariaveis.getCodEmpresa();
    private String codEmpresaSelecionada = sysVariaveis.getCodEmpresa();
    private boolean exibiuMensagemEmpresa = false;

    /**
     * ATENÇÃO -> IMPLEMENTADO O PADRAO SINGLETON
     * TODOS OS CONSTRUTORES DEVERAO SER PRIVADOS - icorrea - 18/05/2021 - #52502
     */
    private SGER005scrAnalisePedidoCompra() {
        initComponents();

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("OptionPane.yesButtonText", "Sim");
            UIManager.put("OptionPane.cancelButtonText", "Cancelar");
            UIManager.put("OptionPane.noButtonText", "Não");
            UIManager.put("OptionPane.okButtonText", "OK");
        } catch (Exception exception) {
            exception.printStackTrace();
        }

        pgrCarregando = new javax.swing.JProgressBar();
        pgrCarregando.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pgrCarregando.setFocusable(false);
        pgrCarregando.setRequestFocusEnabled(false);
        pgrCarregando.setStringPainted(true);
        pgrCarregando.setForeground(new Color(0, 122, 244));
        pgrCarregando.setVisible(false);
        pnlBotoes.add(pgrCarregando, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 10, 70, 35));

        try {
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.nimbus.NimbusLookAndFeel");
            UIManager.put("OptionPane.yesButtonText", "Sim");
            UIManager.put("OptionPane.cancelButtonText", "Cancelar");
            UIManager.put("OptionPane.noButtonText", "Não");
            UIManager.put("OptionPane.okButtonText", "OK");
        } catch (Exception exception) {
            exception.printStackTrace();
        }
        
        inicializar();
        
    }
    
    public static SGER005scrAnalisePedidoCompra getInstance() throws Exception {
        if (instance == null)
            instance = new SGER005scrAnalisePedidoCompra();
        else
            throw new Exception("Tela pode ser aberta apenas uma única vez!");
        return instance;
    }
    
    private static void destroyInstance() {
        instance = null;
    }
    
    /* CARA COM ERRO*/
    public void ListaPedidosCompra() {
        limparTela();
        Thread th = new Thread(new PedidoSUPDAO(this, dataIni, dataFim, new BigDecimal(tolMedia),selManInd, selManFro, selRefeit, selMontagem, selDemais, selBenef));
        th.start();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidos =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    if (listPedidos.size() > 0) {
                        if (vColIndex == 0) {
                            c = (JLabel)getValueAt(rowIndex, vColIndex);
                        } else {
                            if (isCellSelected(rowIndex, vColIndex)) {
                                c.setBackground(new Color(35, 85, 135));
                                c.setForeground(Color.WHITE);
                            } else {
                                c.setForeground(null);
                                c.setBackground(null);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }
        }
        ;
        jLabel4 = new javax.swing.JLabel();
        lblQtdPedidos = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblVersoes =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                    if ( rowIndex > 0 ) {
                        c.setForeground(new Color(170,170,170));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }
        }
        ;
        jLabel10 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        tblCotacoes =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }
        };
        pnlBotoes = new javax.swing.JPanel();
        btnAtualiza = new javax.swing.JButton();
        btnMarcarTodos = new javax.swing.JButton();
        btnMarcarOKs = new javax.swing.JButton();
        btnDesmarcarTodos = new javax.swing.JButton();
        btnAprovar = new javax.swing.JButton();
        btnSetup = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jComboBoxEmpresa = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblOrdensCompra =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    if (listItens.size() > 0) {
                        if (vColIndex == 0) {
                            c = (JLabel) getValueAt(rowIndex, vColIndex);
                        } else {
                            if (listItens.get(rowIndex).isVersaoAtual()) {
                                if (isCellSelected(rowIndex, vColIndex)) {
                                    c.setBackground(new Color(35, 85, 135));
                                    c.setForeground(Color.WHITE);
                                } else {
                                    c.setForeground(null);
                                    c.setBackground(null);
                                }
                                if (listItens.get(rowIndex).getNumVersao() > 1) {
                                    c.setFont(new Font("Verdana", Font.BOLD, 10));
                                }
                            } else {
                                c.setForeground(new Color(170, 170, 170));
                                c.setBackground(null);
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }
        }
        ;
        jScrollPane3 = new javax.swing.JScrollPane();
        tblEstoque =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                    // Negrito no TOTAL
                    if (getValueAt(rowIndex, 0).equals("TOTAL")) {
                        c.setFont(new java.awt.Font("Verdana", java.awt.Font.BOLD, 10));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }
        }
        ;
        jScrollPane4 = new javax.swing.JScrollPane();
        tblNecessidades =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                    // Negrito no TOTAL
                    if (getValueAt(rowIndex, 0).equals(" ")) {
                        c.setFont(new java.awt.Font("Verdana", java.awt.Font.BOLD, 10));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }
        }
        ;
        jLabel6 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jScrollPane9 = new javax.swing.JScrollPane();
        tblPedidosPendentes =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                    if (getValueAt(rowIndex, 0).equals(" ")) {
                        c.setFont(new java.awt.Font("Verdana", java.awt.Font.BOLD, 10));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }
        }
        ;
        jLabel15 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        tblCompras =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }
        }
        ;
        jLabel5 = new javax.swing.JLabel();
        jScrollPane10 = new javax.swing.JScrollPane();
        txtObservacoes = new javax.swing.JTextArea();
        chkFornecSelect = new javax.swing.JCheckBox();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane12 = new javax.swing.JScrollPane();
        pnlProgEntrega = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        pnlErros = new javax.swing.JPanel();
        jScrollPane13 = new javax.swing.JScrollPane();
        pnlFatConversao = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();

        setClosable(true);
        setTitle("SGER005 - Análise de Pedidos de Compra");
        setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        setPreferredSize(new java.awt.Dimension(1160, 678));
        addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                formFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                formFocusLost(evt);
            }
        });
        addInternalFrameListener(new javax.swing.event.InternalFrameListener() {
            public void internalFrameActivated(javax.swing.event.InternalFrameEvent evt) {
                formInternalFrameActivated(evt);
            }
            public void internalFrameClosed(javax.swing.event.InternalFrameEvent evt) {
                formInternalFrameClosed(evt);
            }
            public void internalFrameClosing(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameDeactivated(javax.swing.event.InternalFrameEvent evt) {
                formInternalFrameDeactivated(evt);
            }
            public void internalFrameDeiconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameIconified(javax.swing.event.InternalFrameEvent evt) {
            }
            public void internalFrameOpened(javax.swing.event.InternalFrameEvent evt) {
            }
        });
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        tblPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblPedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "", "Pedido", "Vs.", "Fornecedor", "Valor", "Cond. Pagto.", "Comprador", "Emissão", "Cód. Fornecedor"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Boolean.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPedidos.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblPedidos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblPedidos.getTableHeader().setReorderingAllowed(false);
        tblPedidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPedidosMouseClicked(evt);
            }
        });
        tblPedidos.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tblPedidosKeyReleased(evt);
            }
        });
        jScrollPane1.setViewportView(tblPedidos);
        if (tblPedidos.getColumnModel().getColumnCount() > 0) {
            tblPedidos.getColumnModel().getColumn(0).setMinWidth(20);
            tblPedidos.getColumnModel().getColumn(0).setPreferredWidth(20);
            tblPedidos.getColumnModel().getColumn(1).setMinWidth(25);
            tblPedidos.getColumnModel().getColumn(1).setPreferredWidth(25);
            tblPedidos.getColumnModel().getColumn(2).setMinWidth(70);
            tblPedidos.getColumnModel().getColumn(2).setPreferredWidth(70);
            tblPedidos.getColumnModel().getColumn(3).setMinWidth(30);
            tblPedidos.getColumnModel().getColumn(3).setPreferredWidth(30);
            tblPedidos.getColumnModel().getColumn(4).setMinWidth(200);
            tblPedidos.getColumnModel().getColumn(4).setPreferredWidth(200);
            tblPedidos.getColumnModel().getColumn(5).setMinWidth(100);
            tblPedidos.getColumnModel().getColumn(5).setPreferredWidth(100);
            tblPedidos.getColumnModel().getColumn(6).setMinWidth(100);
            tblPedidos.getColumnModel().getColumn(6).setPreferredWidth(100);
            tblPedidos.getColumnModel().getColumn(7).setMinWidth(110);
            tblPedidos.getColumnModel().getColumn(7).setPreferredWidth(110);
            tblPedidos.getColumnModel().getColumn(8).setMinWidth(90);
            tblPedidos.getColumnModel().getColumn(8).setPreferredWidth(90);
            tblPedidos.getColumnModel().getColumn(9).setMinWidth(130);
            tblPedidos.getColumnModel().getColumn(9).setPreferredWidth(130);
        }

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(10, 20, 615, 220);

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));
        jLabel4.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel4.setText("Pedidos:");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(12, 2, 100, 21);

        lblQtdPedidos.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        lblQtdPedidos.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblQtdPedidos.setText("0");
        jPanel1.add(lblQtdPedidos);
        lblQtdPedidos.setBounds(539, 5, 80, 14);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 57, 636, 252);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblVersoes.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblVersoes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Vs", "Valor", "Cond. Pagto", "Frete", "Cód. Fornecedor", "Aprovador", "Data Aprov.", "Motivo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblVersoes.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblVersoes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblVersoes.getTableHeader().setReorderingAllowed(false);
        jScrollPane5.setViewportView(tblVersoes);
        if (tblVersoes.getColumnModel().getColumnCount() > 0) {
            tblVersoes.getColumnModel().getColumn(0).setMinWidth(30);
            tblVersoes.getColumnModel().getColumn(0).setPreferredWidth(30);
            tblVersoes.getColumnModel().getColumn(0).setMaxWidth(30);
            tblVersoes.getColumnModel().getColumn(1).setMinWidth(100);
            tblVersoes.getColumnModel().getColumn(1).setPreferredWidth(100);
            tblVersoes.getColumnModel().getColumn(1).setMaxWidth(100);
            tblVersoes.getColumnModel().getColumn(2).setMinWidth(100);
            tblVersoes.getColumnModel().getColumn(2).setPreferredWidth(100);
            tblVersoes.getColumnModel().getColumn(2).setMaxWidth(100);
            tblVersoes.getColumnModel().getColumn(3).setMinWidth(55);
            tblVersoes.getColumnModel().getColumn(3).setPreferredWidth(55);
            tblVersoes.getColumnModel().getColumn(3).setMaxWidth(55);
            tblVersoes.getColumnModel().getColumn(4).setMinWidth(130);
            tblVersoes.getColumnModel().getColumn(4).setPreferredWidth(130);
            tblVersoes.getColumnModel().getColumn(4).setMaxWidth(130);
            tblVersoes.getColumnModel().getColumn(5).setMinWidth(100);
            tblVersoes.getColumnModel().getColumn(5).setPreferredWidth(100);
            tblVersoes.getColumnModel().getColumn(5).setMaxWidth(100);
            tblVersoes.getColumnModel().getColumn(6).setMinWidth(80);
            tblVersoes.getColumnModel().getColumn(6).setPreferredWidth(80);
            tblVersoes.getColumnModel().getColumn(6).setMaxWidth(80);
            tblVersoes.getColumnModel().getColumn(7).setMinWidth(400);
            tblVersoes.getColumnModel().getColumn(7).setPreferredWidth(800);
            tblVersoes.getColumnModel().getColumn(7).setMaxWidth(1024);
        }

        jPanel2.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 495, 110));

        jLabel10.setBackground(new java.awt.Color(0, 0, 0));
        jLabel10.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel10.setText("Cotações:");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 110, 21));

        jLabel13.setBackground(new java.awt.Color(0, 0, 0));
        jLabel13.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel13.setText("Versões:");
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 110, 21));

        tblCotacoes.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblCotacoes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fornecedor", "Vr. Base", "% IPI", "Vr. ICMS", "Vr. Líquido", "Frete", "Cond. Pagto.", "Validade", "Data Cotação", "Responsável"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCotacoes.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblCotacoes.getTableHeader().setReorderingAllowed(false);
        jScrollPane7.setViewportView(tblCotacoes);
        if (tblCotacoes.getColumnModel().getColumnCount() > 0) {
            tblCotacoes.getColumnModel().getColumn(0).setMinWidth(120);
            tblCotacoes.getColumnModel().getColumn(0).setPreferredWidth(120);
            tblCotacoes.getColumnModel().getColumn(0).setMaxWidth(300);
            tblCotacoes.getColumnModel().getColumn(1).setMinWidth(70);
            tblCotacoes.getColumnModel().getColumn(1).setPreferredWidth(70);
            tblCotacoes.getColumnModel().getColumn(1).setMaxWidth(180);
            tblCotacoes.getColumnModel().getColumn(2).setMinWidth(60);
            tblCotacoes.getColumnModel().getColumn(2).setPreferredWidth(60);
            tblCotacoes.getColumnModel().getColumn(2).setMaxWidth(150);
            tblCotacoes.getColumnModel().getColumn(3).setMinWidth(70);
            tblCotacoes.getColumnModel().getColumn(3).setPreferredWidth(70);
            tblCotacoes.getColumnModel().getColumn(3).setMaxWidth(180);
            tblCotacoes.getColumnModel().getColumn(4).setMinWidth(70);
            tblCotacoes.getColumnModel().getColumn(4).setPreferredWidth(70);
            tblCotacoes.getColumnModel().getColumn(4).setMaxWidth(180);
            tblCotacoes.getColumnModel().getColumn(5).setMinWidth(55);
            tblCotacoes.getColumnModel().getColumn(5).setPreferredWidth(55);
            tblCotacoes.getColumnModel().getColumn(5).setMaxWidth(200);
            tblCotacoes.getColumnModel().getColumn(6).setMinWidth(80);
            tblCotacoes.getColumnModel().getColumn(6).setPreferredWidth(80);
            tblCotacoes.getColumnModel().getColumn(6).setMaxWidth(200);
            tblCotacoes.getColumnModel().getColumn(7).setMinWidth(100);
            tblCotacoes.getColumnModel().getColumn(7).setPreferredWidth(100);
            tblCotacoes.getColumnModel().getColumn(7).setMaxWidth(200);
            tblCotacoes.getColumnModel().getColumn(8).setMinWidth(100);
            tblCotacoes.getColumnModel().getColumn(8).setPreferredWidth(100);
            tblCotacoes.getColumnModel().getColumn(8).setMaxWidth(200);
            tblCotacoes.getColumnModel().getColumn(9).setMinWidth(100);
            tblCotacoes.getColumnModel().getColumn(9).setPreferredWidth(100);
            tblCotacoes.getColumnModel().getColumn(9).setMaxWidth(200);
        }

        jPanel2.add(jScrollPane7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 495, 90));

        getContentPane().add(jPanel2);
        jPanel2.setBounds(635, 57, 514, 252);

        pnlBotoes.setBackground(new java.awt.Color(208, 224, 246));
        pnlBotoes.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnlBotoes.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnAtualiza.setBackground(new java.awt.Color(255, 255, 255));
        btnAtualiza.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAtualiza.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        btnAtualiza.setToolTipText("Atualizar");
        btnAtualiza.setAlignmentY(0.0F);
        btnAtualiza.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnAtualiza.setContentAreaFilled(false);
        btnAtualiza.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnAtualiza.setMaximumSize(new java.awt.Dimension(32, 32));
        btnAtualiza.setMinimumSize(new java.awt.Dimension(32, 32));
        btnAtualiza.setPreferredSize(new java.awt.Dimension(32, 32));
        btnAtualiza.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizaActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnAtualiza, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 10, 35, 35));

        btnMarcarTodos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnMarcarTodos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/check_todos_32x32.png"))); // NOI18N
        btnMarcarTodos.setToolTipText("Marcar Todos");
        btnMarcarTodos.setAlignmentY(0.0F);
        btnMarcarTodos.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnMarcarTodos.setContentAreaFilled(false);
        btnMarcarTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMarcarTodosActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnMarcarTodos, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 10, 35, 35));

        btnMarcarOKs.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnMarcarOKs.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/check_ok_32x32.png"))); // NOI18N
        btnMarcarOKs.setToolTipText("Marcar Pedidos Sem Advertência");
        btnMarcarOKs.setAlignmentY(0.0F);
        btnMarcarOKs.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnMarcarOKs.setContentAreaFilled(false);
        btnMarcarOKs.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnMarcarOKs.setPreferredSize(new java.awt.Dimension(32, 32));
        btnMarcarOKs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMarcarOKsActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnMarcarOKs, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 35, 35));

        btnDesmarcarTodos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnDesmarcarTodos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/check_nenhum_32x32.png"))); // NOI18N
        btnDesmarcarTodos.setToolTipText("Desmarcar Todos");
        btnDesmarcarTodos.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnDesmarcarTodos.setContentAreaFilled(false);
        btnDesmarcarTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDesmarcarTodosActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnDesmarcarTodos, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 10, 35, 35));

        btnAprovar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnAprovar.setToolTipText("Aprovar");
        btnAprovar.setAlignmentY(0.0F);
        btnAprovar.setBorderPainted(false);
        btnAprovar.setContentAreaFilled(false);
        btnAprovar.setEnabled(false);
        btnAprovar.setFocusPainted(false);
        btnAprovar.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnAprovar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAprovarActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnAprovar, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 10, 35, 35));

        btnSetup.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnSetup.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/setup.png"))); // NOI18N
        btnSetup.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        btnSetup.setContentAreaFilled(false);
        btnSetup.setMargin(new java.awt.Insets(0, 0, 0, 0));
        btnSetup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetupActionPerformed(evt);
            }
        });
        pnlBotoes.add(btnSetup, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 10, 35, 35));

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel3.setText("Empresa: ");
        pnlBotoes.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 10, -1, -1));

        jComboBoxEmpresa.setFont(new java.awt.Font("Verdana", 0, 9)); // NOI18N
        jComboBoxEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxEmpresaActionPerformed(evt);
            }
        });
        pnlBotoes.add(jComboBoxEmpresa, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 25, 370, -1));

        getContentPane().add(pnlBotoes);
        pnlBotoes.setBounds(0, 0, 1149, 58);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblOrdensCompra.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblOrdensCompra.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Ordem", "Vs.", "Cod. Item", "Descrição", "Qtd", "UN", "R$ Unit.", "Total Item"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblOrdensCompra.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblOrdensCompra.getTableHeader().setReorderingAllowed(false);
        tblOrdensCompra.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblOrdensCompraMouseClicked(evt);
            }
        });
        tblOrdensCompra.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tblOrdensCompraKeyReleased(evt);
            }
        });
        jScrollPane2.setViewportView(tblOrdensCompra);
        if (tblOrdensCompra.getColumnModel().getColumnCount() > 0) {
            tblOrdensCompra.getColumnModel().getColumn(0).setMinWidth(20);
            tblOrdensCompra.getColumnModel().getColumn(0).setPreferredWidth(20);
            tblOrdensCompra.getColumnModel().getColumn(1).setMinWidth(75);
            tblOrdensCompra.getColumnModel().getColumn(1).setPreferredWidth(75);
            tblOrdensCompra.getColumnModel().getColumn(1).setMaxWidth(75);
            tblOrdensCompra.getColumnModel().getColumn(2).setMinWidth(30);
            tblOrdensCompra.getColumnModel().getColumn(2).setPreferredWidth(30);
            tblOrdensCompra.getColumnModel().getColumn(2).setMaxWidth(30);
            tblOrdensCompra.getColumnModel().getColumn(3).setMinWidth(110);
            tblOrdensCompra.getColumnModel().getColumn(3).setPreferredWidth(110);
            tblOrdensCompra.getColumnModel().getColumn(3).setMaxWidth(110);
            tblOrdensCompra.getColumnModel().getColumn(4).setMinWidth(180);
            tblOrdensCompra.getColumnModel().getColumn(4).setPreferredWidth(180);
            tblOrdensCompra.getColumnModel().getColumn(4).setMaxWidth(800);
            tblOrdensCompra.getColumnModel().getColumn(5).setMinWidth(80);
            tblOrdensCompra.getColumnModel().getColumn(5).setPreferredWidth(80);
            tblOrdensCompra.getColumnModel().getColumn(5).setMaxWidth(800);
            tblOrdensCompra.getColumnModel().getColumn(6).setMinWidth(30);
            tblOrdensCompra.getColumnModel().getColumn(6).setPreferredWidth(30);
            tblOrdensCompra.getColumnModel().getColumn(6).setMaxWidth(30);
            tblOrdensCompra.getColumnModel().getColumn(7).setMinWidth(115);
            tblOrdensCompra.getColumnModel().getColumn(7).setPreferredWidth(115);
            tblOrdensCompra.getColumnModel().getColumn(7).setMaxWidth(300);
        }

        jPanel4.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 620, 120));

        tblEstoque.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblEstoque.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Local", "Saldo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblEstoque.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblEstoque.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblEstoque.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(tblEstoque);
        if (tblEstoque.getColumnModel().getColumnCount() > 0) {
            tblEstoque.getColumnModel().getColumn(0).setMinWidth(120);
            tblEstoque.getColumnModel().getColumn(0).setPreferredWidth(120);
            tblEstoque.getColumnModel().getColumn(0).setMaxWidth(200);
            tblEstoque.getColumnModel().getColumn(1).setMinWidth(120);
            tblEstoque.getColumnModel().getColumn(1).setPreferredWidth(120);
            tblEstoque.getColumnModel().getColumn(1).setMaxWidth(200);
        }

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 160, 250, 90));

        tblNecessidades.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblNecessidades.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mês", "Ano", "Qtd"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblNecessidades.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblNecessidades.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane4.setViewportView(tblNecessidades);
        if (tblNecessidades.getColumnModel().getColumnCount() > 0) {
            tblNecessidades.getColumnModel().getColumn(0).setMinWidth(50);
            tblNecessidades.getColumnModel().getColumn(0).setPreferredWidth(50);
            tblNecessidades.getColumnModel().getColumn(0).setMaxWidth(50);
            tblNecessidades.getColumnModel().getColumn(1).setMinWidth(65);
            tblNecessidades.getColumnModel().getColumn(1).setPreferredWidth(65);
            tblNecessidades.getColumnModel().getColumn(1).setMaxWidth(65);
            tblNecessidades.getColumnModel().getColumn(2).setMinWidth(115);
            tblNecessidades.getColumnModel().getColumn(2).setPreferredWidth(115);
            tblNecessidades.getColumnModel().getColumn(2).setMaxWidth(115);
        }

        jPanel4.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 160, 240, 90));

        jLabel6.setBackground(new java.awt.Color(0, 0, 0));
        jLabel6.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel6.setText("Ordens de Compra:");
        jPanel4.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 170, 21));

        jLabel11.setBackground(new java.awt.Color(0, 0, 0));
        jLabel11.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel11.setText("Necessidades:");
        jPanel4.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 140, 110, 21));

        jLabel12.setBackground(new java.awt.Color(0, 0, 0));
        jLabel12.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel12.setText("Estoque:");
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 140, 80, 21));

        jLabel9.setBackground(new java.awt.Color(0, 0, 0));
        jLabel9.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel9.setText("Pedidos:");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 140, 110, 21));

        jLabel14.setBackground(new java.awt.Color(0, 0, 0));
        jLabel14.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel14.setText("Últimas Compras:");
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 120, 21));

        tblPedidosPendentes.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblPedidosPendentes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pedido", "Entrega", "Qtd."
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPedidosPendentes.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblPedidosPendentes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblPedidosPendentes.getTableHeader().setReorderingAllowed(false);
        jScrollPane9.setViewportView(tblPedidosPendentes);
        if (tblPedidosPendentes.getColumnModel().getColumnCount() > 0) {
            tblPedidosPendentes.getColumnModel().getColumn(0).setMinWidth(55);
            tblPedidosPendentes.getColumnModel().getColumn(0).setPreferredWidth(55);
            tblPedidosPendentes.getColumnModel().getColumn(0).setMaxWidth(55);
            tblPedidosPendentes.getColumnModel().getColumn(1).setMinWidth(80);
            tblPedidosPendentes.getColumnModel().getColumn(1).setPreferredWidth(80);
            tblPedidosPendentes.getColumnModel().getColumn(1).setMaxWidth(80);
            tblPedidosPendentes.getColumnModel().getColumn(2).setMinWidth(105);
            tblPedidosPendentes.getColumnModel().getColumn(2).setPreferredWidth(105);
            tblPedidosPendentes.getColumnModel().getColumn(2).setMaxWidth(105);
        }

        jPanel4.add(jScrollPane9, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 160, 250, 90));

        jLabel15.setBackground(new java.awt.Color(0, 0, 0));
        jLabel15.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel15.setText("Avisos e Advertências:");
        jPanel4.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 0, 240, 21));

        tblCompras.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblCompras.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Qtd", "Menor Vr.", "Maior Vr.", "Data"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCompras.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tblCompras.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane8.setViewportView(tblCompras);
        if (tblCompras.getColumnModel().getColumnCount() > 0) {
            tblCompras.getColumnModel().getColumn(0).setMinWidth(90);
            tblCompras.getColumnModel().getColumn(0).setPreferredWidth(90);
            tblCompras.getColumnModel().getColumn(0).setMaxWidth(200);
            tblCompras.getColumnModel().getColumn(1).setMinWidth(0);
            tblCompras.getColumnModel().getColumn(1).setPreferredWidth(90);
            tblCompras.getColumnModel().getColumn(1).setMaxWidth(200);
            tblCompras.getColumnModel().getColumn(2).setMinWidth(0);
            tblCompras.getColumnModel().getColumn(2).setPreferredWidth(90);
            tblCompras.getColumnModel().getColumn(2).setMaxWidth(200);
            tblCompras.getColumnModel().getColumn(3).setMinWidth(110);
            tblCompras.getColumnModel().getColumn(3).setPreferredWidth(110);
            tblCompras.getColumnModel().getColumn(3).setMaxWidth(200);
        }

        jPanel4.add(jScrollPane8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 360, 90));

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));
        jLabel5.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel5.setText("Observações:");
        jPanel4.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 0, 130, 21));

        txtObservacoes.setColumns(20);
        txtObservacoes.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtObservacoes.setLineWrap(true);
        txtObservacoes.setRows(50);
        jScrollPane10.setViewportView(txtObservacoes);

        jPanel4.add(jScrollPane10, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 20, 240, 120));

        chkFornecSelect.setBackground(new java.awt.Color(208, 224, 246));
        chkFornecSelect.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        chkFornecSelect.setText("Somente do fornecedor selecionado");
        chkFornecSelect.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                chkFornecSelectMouseClicked(evt);
            }
        });
        chkFornecSelect.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkFornecSelectActionPerformed(evt);
            }
        });
        jPanel4.add(chkFornecSelect, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 140, -1, -1));

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel1.setText("Programação de entrega:");
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 210, 21));

        pnlProgEntrega.setBackground(new java.awt.Color(255, 255, 255));
        pnlProgEntrega.setAutoscrolls(true);
        pnlProgEntrega.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlProgEntrega.setLayout(new javax.swing.BoxLayout(pnlProgEntrega, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane12.setViewportView(pnlProgEntrega);

        jPanel4.add(jScrollPane12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 270, 620, 63));

        pnlErros.setBackground(new java.awt.Color(255, 255, 255));
        pnlErros.setAutoscrolls(true);
        pnlErros.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlErros.setLayout(new javax.swing.BoxLayout(pnlErros, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane6.setViewportView(pnlErros);

        jPanel4.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 20, 248, 120));

        pnlFatConversao.setBackground(new java.awt.Color(255, 255, 255));
        pnlFatConversao.setAutoscrolls(true);
        pnlFatConversao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlFatConversao.setLayout(new javax.swing.BoxLayout(pnlFatConversao, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane13.setViewportView(pnlFatConversao);

        jPanel4.add(jScrollPane13, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 270, 500, 63));

        jLabel2.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel2.setText("Sem Fator Conversão:");
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 250, 210, 21));

        getContentPane().add(jPanel4);
        jPanel4.setBounds(0, 308, 1149, 340);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAtualizaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizaActionPerformed
        /*ListaPedidosCompra(cbxPedidoManutencao);*/
        ListaPedidosCompra();
    }//GEN-LAST:event_btnAtualizaActionPerformed

    private void CarregaCheckBox() {
     
        try {

            PedidoSUPDAO pdao = new PedidoSUPDAO();
            PedidoSup ped = new PedidoSup();
            listCHKUsuarios = pdao.getCHKUsuario();
            
            // se usuario estiver na tabela, carrega os checks de acordo com o definido na tabela
            if (!listCHKUsuarios.isEmpty()){

                ped = listCHKUsuarios.get(0);

                if (ped.getManutFrota() == 1){
                    selManFro = true;
                }
                if (ped.getManutInd() == 1){
                    selManInd = true;
                }
                if (ped.getMontagem() == 1){
                    selMontagem = true;
                }
                if (ped.getRefeitorio() == 1){
                    selRefeit = true;
                }
                if (ped.getDemaisPed() == 1){
                    selDemais = true;
                }
                if (ped.getBeneficiados() == 1){
                    selBenef = true;
                }
            } else {
              // se não carrega de acordo com o que está liberado na alb_ped_users  
                if (sysVariaveis.getUserGrant("APROVPEDFROTA", "C")) {
                    selManFro = true;
                }
                if (sysVariaveis.getUserGrant("APROVPEDIND", "C")) {
                    selManInd = true;
                }
                if (sysVariaveis.getUserGrant("APROVPEDMONT", "C")) {
                    selMontagem = true;
                }
                if (sysVariaveis.getUserGrant("APROVPEDREFE", "C")) {
                    selRefeit = true;
                }
                if (sysVariaveis.getUserGrant("APROVDEMAISPED", "C")) {
                    selDemais = true;
                }
                if (sysVariaveis.getUserGrant("APROVPEDBENEF", "C")) {
                    selBenef = true;
                }
                
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    public void carregarTabelaNecessidades() {
        String codItem = listItens.get(tblOrdensCompra.getSelectedRow()).getCodItem();

        for (int i = dtmNecessidades.getRowCount() - 1; i >= 0; i--) {
            dtmNecessidades.removeRow(i);
        }

        PedidoSUPDAO necesDAO = new PedidoSUPDAO();
        List<PedidoSup> listNeces = new LinkedList<PedidoSup>();

        listNeces = (List<PedidoSup>) necesDAO.getNecessidades(codItem);

        BigDecimal necTotal = BigDecimal.ZERO;
        for (int i = 0; i < listNeces.size(); i++) {
            dtmNecessidades.addRow(new Object[]{fmtNumero.getValor(new BigDecimal(listNeces.get(i).getMesNecessidade()), "00"),
                        fmtNumero.getValor(new BigDecimal(listNeces.get(i).getAnoNecessidade()), "0000"),
                        fmtNumero.getValor(listNeces.get(i).getQtdNecessaria(), "##,###,##0.0000")});
            necTotal = necTotal.add(listNeces.get(i).getQtdNecessaria());
        }
        dtmNecessidades.addRow(new Object[]{" ",
                    " ",
                    fmtNumero.getValor(necTotal, "##,###,##0.0000")});
    }

    private void limparInformacoesOrdens() {
        dtmEstoque.setRowCount(0);
        dtmNecessidades.setRowCount(0);
        dtmCompras.setRowCount(0);
        dtmPedidosPendentes.setRowCount(0);
        dtmCotacoes.setRowCount(0);
        repaint();
    }

    private void carregarInformacoesPedido() {
        LimpaLabels();
        carregarOrdensCompra();
        carregarVersoesPedido();
        limparInformacoesOrdens();
        carregarProgEntrega(0);
    }

    private void carregarVersoesPedido() {
        for (int i = dtmVersoes.getRowCount() - 1; i >= 0; i--) {
            dtmVersoes.removeRow(i);
        }

        if (listPedidos.get(tblPedidos.getSelectedRow()).getNumVersaoPedido() > 1) {

            listaVersoes = (new PedidoSUPDAO()).getVersoesPedido(listPedidos.get(tblPedidos.getSelectedRow()).getNumPedido(), dataIni, dataFim, new BigDecimal(tolMedia));

            for (int i = 0; i < listaVersoes.size(); i++) {
                 
                if (!( ( i > 0 ) &&
                       ( listaVersoes.get(i).getCodEmpresa().equals(listaVersoes.get(i-1).getCodEmpresa()) ) &&
                       ( listaVersoes.get(i).getNumPedido() == listaVersoes.get(i-1).getNumPedido() ) &&
                       ( !listaVersoes.get(i).getCodNivelAutorid().equals(listaVersoes.get(i-1).getCodNivelAutorid()) ) &&
                       ( listaVersoes.get(i).getNumVersaoPedido() == listaVersoes.get(i-1).getNumVersaoPedido() ) ) ) {   
                       
                     
                        String aprovador = listaVersoes.get(i).getNomAprovador() == null ? " " : listaVersoes.get(i).getNomAprovador();
                        String datAprov = listaVersoes.get(i).getDatAprovacao() == null ? " " : (new Data()).getData(listaVersoes.get(i).getDatAprovacao().getTime(), "dd/MM/yyyy");
                        String motivo = (new MotNovVerPedDAO()).getMotivo(sysVariaveis.getCodEmpresa(), listaVersoes.get(i).getNumPedido(), listaVersoes.get(i).getNumVersaoPedido()).getDenMotivo();
                        dtmVersoes.addRow(new Object[]{
                                    listaVersoes.get(i).getNumVersaoPedido(),
                                    fmtNumero.getValor(listaVersoes.get(i).getTotalPedido(), "#,###,##0.00"),
                                    listaVersoes.get(i).getDescPgtoPedido(),
                                    tipoFrete[listaVersoes.get(i).getCodModEmbarque() - 1],
                                    listaVersoes.get(i).getCodFornecedorPedido(),
                                    aprovador,
                                    datAprov,
                                    motivo == null ? "" : motivo
                                });
                }
            }
        }
    }

    private void carregarCompras() {

        for (int i = dtmCompras.getRowCount() - 1; i >= 0; i--) {
            dtmCompras.removeRow(i);
        }

        Calendar dat = Calendar.getInstance();
        dat.setTime(new Date());
        dat.add(Calendar.YEAR, -2);
        try {
           List<String[]> listaOrdemSup; 
           
           if(chkFornecSelect.isSelected()){
                listaOrdemSup = (new OrdemSupDAO()).getUltimasComprasAcum(listItens.get(tblOrdensCompra.getSelectedRow()).getCodItem(),
                (new Data()).getData(dat.getTime().getTime(), "dd/MM/yyyy"),    
                (new Data()).getData((new Date()).getTime(), "dd/MM/yyyy"),listPedidos.get(tblPedidos.getSelectedRow()).getCodFornecedorPedido());
            }else{
                listaOrdemSup = (new OrdemSupDAO()).getUltimasComprasAcum(listItens.get(tblOrdensCompra.getSelectedRow()).getCodItem(),
                (new Data()).getData(dat.getTime().getTime(), "dd/MM/yyyy"),
                (new Data()).getData((new Date()).getTime(), "dd/MM/yyyy")," "); 
            }

            for (int i = 0; i < listaOrdemSup.size(); i++) {
                dtmCompras.addRow(new Object[]{
                            listaOrdemSup.get(i)[0],
                            listaOrdemSup.get(i)[1],
                            listaOrdemSup.get(i)[2],
                            listaOrdemSup.get(i)[3],
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void carregarCotacoes() {

        for (int i = dtmCotacoes.getRowCount() - 1; i >= 0; i--) {
            dtmCotacoes.removeRow(i);
        }

        List<OrdemSupCot> listaOrdemSupCot = (new OrdemSupCotDAO()).getCotacoes(sysVariaveis.getCodEmpresa(),
                listItens.get(tblOrdensCompra.getSelectedRow()).getCodItem(),
                listItens.get(tblOrdensCompra.getSelectedRow()).getNumOrdem(),
                listItens.get(tblOrdensCompra.getSelectedRow()).getNumVersao());

        for (int i = 0; i < listaOrdemSupCot.size(); i++) {
            dtmCotacoes.addRow(new Object[]{
                        listaOrdemSupCot.get(i).getNomFornecedor() == null ? listaOrdemSupCot.get(i).getCodFornecedor() : listaOrdemSupCot.get(i).getNomFornecedor(),
                        fmtNumero.getValor(listaOrdemSupCot.get(i).getPreUnitBase(), "#,###,##0.0000"),
                        fmtNumero.getValor(listaOrdemSupCot.get(i).getPctIPI(), "##0.0000"),
                        fmtNumero.getValor(listaOrdemSupCot.get(i).getValICMS(), "###,##0.0000"),
                        fmtNumero.getValor(listaOrdemSupCot.get(i).getPreUnitLiquido(), "#,###,##0.0000"),
                        tipoFrete[listaOrdemSupCot.get(i).getCodModEmbar() - 1],
                        listaOrdemSupCot.get(i).getDesCndPgto(),
                        (new Data()).getData(listaOrdemSupCot.get(i).getDatValidadeFim().getTime(), "dd/MM/yyyy"),
                        (new Data()).getData(listaOrdemSupCot.get(i).getDatCotacao().getTime(), "dd/MM/yyyy"),
                        listaOrdemSupCot.get(i).getCodUsuario()
                    });
        }
    }

    private void carregarPedidosPendentes() {

        for (int i = dtmPedidosPendentes.getRowCount() - 1; i >= 0; i--) {
            dtmPedidosPendentes.removeRow(i);
        }

        try {

            List<OrdemSup> listaOrdens = (new OrdemSupDAO()).getOrdensPendentes(sysVariaveis.getCodEmpresa(), listItens.get(tblOrdensCompra.getSelectedRow()).getCodItem());

            BigDecimal total = BigDecimal.ZERO;

            for (int i = 0; i < listaOrdens.size(); i++) {
                dtmPedidosPendentes.addRow(new Object[]{
                            listaOrdens.get(i).getNumPedido(),
                            (new Data()).getData(listaOrdens.get(i).getDataEntrega().getTime(), "dd/MM/yyyy"),
                            fmtNumero.getValor(listaOrdens.get(i).getQtdSaldo(), "#,###,##0.0000"),});
                total = total.add(listaOrdens.get(i).getQtdSaldo());
            }

            dtmPedidosPendentes.addRow(new Object[]{
                        " ",
                        "TOTAL",
                        fmtNumero.getValor(total, "#,###,##0.0000"),});
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void carregarOrdensCompra() {
        listItens = listPedidos.get(tblPedidos.getSelectedRow()).getItens();
        this.moedaPed = listPedidos.get(tblPedidos.getSelectedRow()).getMoeda().getDenMoedaAbrev();
        
        for (int i = dtmItens.getRowCount() - 1; i >= 0; i--) {
            dtmItens.removeRow(i);
        }

        OrdemSup itemDto;
        for (int i = 0; i < listItens.size(); i++) {
            itemDto = listItens.get(i);
            JLabel label = new JLabel("");
            if (itemDto.isProblema()) {
                label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_alert.gif")));
            }
            
            String unidMed = itemDto.getCodUnidMedida();
            BigDecimal qtdSolic = itemDto.getQtdSolic();
            BigDecimal preUnit = itemDto.getPreUnitOc();
            ordemCompra.setOrdemSup(itemDto);
            OrdemSup ordSupConvert = ordemCompra.aplicarFatorConversao(0);
            if (ordSupConvert instanceof OrdemSup) {
                unidMed = ordemCompra.getOrdemSup().getItemFornec().getCodUnidMedForn();
                qtdSolic = ordSupConvert.getQtdSolic();
                preUnit = ordSupConvert.getPreUnitOc();
            }
            BigDecimal preTotal = qtdSolic.multiply(preUnit);

            dtmItens.addRow(new Object[]{label,
                        itemDto.getNumOrdem(),
                        itemDto.getNumVersao(),
                        itemDto.getCodItem(),
                        (new ItemDAO()).getItem(sysVariaveis.getCodEmpresa(), itemDto.getCodItem()).getDenItem(),
                        fmtNumero.getValor(qtdSolic, "###,##0.0000"),
                        unidMed,
                        fmtNumero.getValor(preUnit, "###,##0.0000"),
                        fmtNumero.getValor(preTotal, "###,##0.0000")});
            
            this.preenchePnlSemFatConversao();
            
        }
    }

    private void tblPedidosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPedidosMouseClicked
        carregarInformacoesPedido();
    }//GEN-LAST:event_tblPedidosMouseClicked

    private void gerarInformacoesOrdens() {
        carregarCompras();
        carregarTabelaEstoque();
        carregarTabelaNecessidades();
        carregarPedidosPendentes();
        exibeErros();
        exibeObservacoes();
        carregarCotacoes();
        carregarProgEntrega(1);
        ordemCompra.setOrdemSup(listItens.get(tblOrdensCompra.getSelectedRow()));
        this.preenchePnlSemFatConversao();
    }

    private void tblOrdensCompraMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblOrdensCompraMouseClicked
        LimpaLabels();
        limparInformacoesOrdens();
        if (listItens.get(tblOrdensCompra.getSelectedRow()).isVersaoAtual()) {
            gerarInformacoesOrdens();
        }
    }//GEN-LAST:event_tblOrdensCompraMouseClicked

    private void btnMarcarTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMarcarTodosActionPerformed
        for (int i = 0; i < dtmPedidos.getRowCount(); i++) {
            dtmPedidos.setValueAt(true, i, 1);
        }
    }//GEN-LAST:event_btnMarcarTodosActionPerformed

    private void btnDesmarcarTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDesmarcarTodosActionPerformed
        for (int i = 0; i < dtmPedidos.getRowCount(); i++) {
            dtmPedidos.setValueAt(false, i, 1);
        }
    }//GEN-LAST:event_btnDesmarcarTodosActionPerformed

    private void btnMarcarOKsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMarcarOKsActionPerformed
        for (int i = 0; i < dtmPedidos.getRowCount(); i++) {
            dtmPedidos.setValueAt(false, i, 1);
        }

        for (int i = 0; i < dtmPedidos.getRowCount(); i++) {
            if (!listPedidos.get(i).isProblema()) {
                dtmPedidos.setValueAt(true, i, 1);
            }
        }

    }//GEN-LAST:event_btnMarcarOKsActionPerformed

    private void btnAprovarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAprovarActionPerformed
        for (int i = 0; i < dtmPedidos.getRowCount(); i++) {
            if (((Boolean) tblPedidos.getValueAt(i, 1))) {
                try {
                    (new PedidoSUPDAO()).aprovaPedido(listPedidos.get(i).getNumPedido(), 
                                                      listPedidos.get(i).getNumVersaoPedido(),
                                                      this.selManFro,
                                                      this.selManInd,
                                                      this.selMontagem,
                                                      this.selRefeit,
                                                      this.selDemais,
                                                      this.selBenef);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        /*ListaPedidosCompra(cbxPedidoManutencao);*/
        ListaPedidosCompra();
    }//GEN-LAST:event_btnAprovarActionPerformed

    private void btnSetupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetupActionPerformed
        JPopupMenu pop = new JPopupMenu() {
            public void setVisible(boolean b) {
                Boolean isCanceled = (Boolean) getClientProperty("JPopupMenu.firePopupMenuCanceled");
                if (b
                        || (!b && datSelecionada)
                        || ((isCanceled != null) && !b && isCanceled.booleanValue())) {
                    super.setVisible(b);
                }
            }
        };

        datSelecionada = false;
        
        /*MAN005_Parametros_de_Media manPar = new MAN005_Parametros_de_Media(this, dataIni, dataFim, tolMedia, cbxPedidoManutencao); */
        MAN005_Parametros_de_Media manPar = new MAN005_Parametros_de_Media(this, dataIni, dataFim, tolMedia/*, tipoDespesa*/);
        pop.add(manPar);
        pop.setMaximumSize(manPar.getSize());
        pop.setMinimumSize(manPar.getSize());
        pop.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        int x = btnSetup.getX();
        int y = btnSetup.getY() + btnSetup.getHeight();

        pop.setLightWeightPopupEnabled(true);
        pop.show(pnlBotoes, x, y);
    }//GEN-LAST:event_btnSetupActionPerformed

    private void chkFornecSelectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkFornecSelectActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chkFornecSelectActionPerformed

    private void chkFornecSelectMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_chkFornecSelectMouseClicked
        carregarCompras();
    }//GEN-LAST:event_chkFornecSelectMouseClicked

    private void tblPedidosKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tblPedidosKeyReleased
        if (evt.getKeyCode() == KeyEvent.VK_UP || evt.getKeyCode() == KeyEvent.VK_DOWN) {
            if (tblPedidos.getSelectedRowCount() == 1) {
                carregarInformacoesPedido();
            }
        }
    }//GEN-LAST:event_tblPedidosKeyReleased

    private void tblOrdensCompraKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tblOrdensCompraKeyReleased
        if (evt.getKeyCode() == KeyEvent.VK_UP) {
            if (tblOrdensCompra.getSelectedRow() >= 0) {
                LimpaLabels();
                gerarInformacoesOrdens();
            }
        }
        if (evt.getKeyCode() == KeyEvent.VK_DOWN) {
            if (tblOrdensCompra.getSelectedRow() < tblOrdensCompra.getRowCount()) {
                LimpaLabels();
                gerarInformacoesOrdens();
            }
        }
    }//GEN-LAST:event_tblOrdensCompraKeyReleased

    private void jComboBoxEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxEmpresaActionPerformed
        codEmpresaSelecionada = jComboBoxEmpresa.getSelectedItem().toString()
                .substring(0, jComboBoxEmpresa.getSelectedItem().toString().indexOf(" - "));
        if (!sysVariaveis.getCodEmpresa().equals(codEmpresaSelecionada)) {
            sysVariaveis.setCodEmpresa(codEmpresaSelecionada);
            limparTela();
            if (!exibiuMensagemEmpresa) {
                exibiuMensagemEmpresa = true;
                JOptionPane.showMessageDialog(this, "Atenção! A empresa selecionada é atribuída apenas à esta tela, "
                        + "outras telas do sistema continuarão utilizando a empresa selecionada no logon!", "Alerta!", 
                        JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_jComboBoxEmpresaActionPerformed

    private void formFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_formFocusLost
        sysVariaveis.setCodEmpresa(codEmpresaLogada);
    }//GEN-LAST:event_formFocusLost

    private void formFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_formFocusGained
        sysVariaveis.setCodEmpresa(codEmpresaSelecionada);
    }//GEN-LAST:event_formFocusGained

    private void formInternalFrameActivated(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameActivated
        sysVariaveis.setCodEmpresa(codEmpresaSelecionada);
    }//GEN-LAST:event_formInternalFrameActivated

    private void formInternalFrameDeactivated(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameDeactivated
        sysVariaveis.setCodEmpresa(codEmpresaLogada);
    }//GEN-LAST:event_formInternalFrameDeactivated

    private void formInternalFrameClosed(javax.swing.event.InternalFrameEvent evt) {//GEN-FIRST:event_formInternalFrameClosed
        destroyInstance();
    }//GEN-LAST:event_formInternalFrameClosed

    private void exibeErros() {
        List<String[]> erros = listItens.get(tblOrdensCompra.getSelectedRow()).getProblemas();
        JLabel[] lblErro = new JLabel[erros.size()];
        for (int i = 0; i < erros.size(); i++) {
            lblErro[i] = new JLabel();
            lblErro[i].setFont(new java.awt.Font("Verdana", 0, 10));
            if (erros.get(i)[0].equals("E")) {
                lblErro[i].setForeground(Color.red);
            } else {
                lblErro[i].setForeground(Color.black);
            }
            lblErro[i].setText(erros.get(i)[1]);
            pnlErros.add(lblErro[i]);
        }
        pnlErros.revalidate();
        pnlErros.repaint();
    }

    private void exibeObservacoes() {
        String obs = "";
        
        List<String> obsOrd = listItens.get(tblOrdensCompra.getSelectedRow()).getObservacoes();

        List<String> obsPed = (new PedidoSUPDAO()).getObservacoes(sysVariaveis.getCodEmpresa(), listPedidos.get(tblPedidos.getSelectedRow()).getNumPedido());
     
        for (int i = 0; i < obsPed.size(); i++) {
            if (obsPed.get(i) != null) {
                obs += obsPed.get(i).trim() + " ";
            }
        }

        for (int i = 0; i < obsOrd.size(); i++) {
            if (obsOrd.get(i) != null) {
                obs += obsOrd.get(i).trim() + " ";
            }
        }
        

        txtObservacoes.setText(obs);
        txtObservacoes.repaint();
    }

    private void carregarTabelaEstoque() {
        String codItem = listItens.get(tblOrdensCompra.getSelectedRow()).getCodItem();

        PedidoSUPDAO saldoDAO = new PedidoSUPDAO();
        List<PedidoSup> listSaldo = new LinkedList<PedidoSup>();

        listSaldo = (List<PedidoSup>) saldoDAO.getListaEstoques(codItem);

        for (int i = dtmEstoque.getRowCount() - 1; i >= 0; i--) {
            dtmEstoque.removeRow(i);
        }

        for (int i = 0; i < listSaldo.size(); i++) {
            dtmEstoque.addRow(new Object[]{listSaldo.get(i).getCodLocalEstoque(),
                        fmtNumero.getValor(listSaldo.get(i).getSaldoEstoque(), "###,##0.0000")});
        }
    }

    private void LimpaLabels() {
        pnlErros.removeAll();
        txtObservacoes.setText("");
        pnlProgEntrega.removeAll();
        pnlFatConversao.removeAll();
        this.moedaPed = "";
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAprovar;
    private javax.swing.JButton btnAtualiza;
    private javax.swing.JButton btnDesmarcarTodos;
    private javax.swing.JButton btnMarcarOKs;
    private javax.swing.JButton btnMarcarTodos;
    private javax.swing.JButton btnSetup;
    private javax.swing.JCheckBox chkFornecSelect;
    private javax.swing.JComboBox<String> jComboBoxEmpresa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JLabel lblQtdPedidos;
    private javax.swing.JPanel pnlBotoes;
    private javax.swing.JPanel pnlErros;
    private javax.swing.JPanel pnlFatConversao;
    private javax.swing.JPanel pnlProgEntrega;
    private javax.swing.JTable tblCompras;
    private javax.swing.JTable tblCotacoes;
    private javax.swing.JTable tblEstoque;
    private javax.swing.JTable tblNecessidades;
    private javax.swing.JTable tblOrdensCompra;
    private javax.swing.JTable tblPedidos;
    private javax.swing.JTable tblPedidosPendentes;
    private javax.swing.JTable tblVersoes;
    private javax.swing.JTextArea txtObservacoes;
    // End of variables declaration//GEN-END:variables

    @Override
    public void update(Observable o, Object arg) {

        if (arg instanceof Integer) {
            pgrCarregando.setValue((Integer) arg);
            if ((Integer) arg < 100) {
                btnAprovar.setEnabled(false);
                btnAtualiza.setEnabled(false);
                btnDesmarcarTodos.setEnabled(false);
                btnMarcarOKs.setEnabled(false);
                btnSetup.setEnabled(false);
                btnMarcarTodos.setEnabled(false);
                pgrCarregando.setVisible(true);
                limparTela();
            } else {
                //Se usuário puder Alterar
                if (sysVariaveis.getUserGrant("APROVDEMAISPED", "I") ||
                    sysVariaveis.getUserGrant("APROVPEDBENEF", "I") ||
                    sysVariaveis.getUserGrant("APROVPEDFROTA", "I") ||    
                    sysVariaveis.getUserGrant("APROVPEDIND","I") ||
                    sysVariaveis.getUserGrant("APROVPEDMONT", "I") ||   
                    sysVariaveis.getUserGrant("APROVPEDREFE", "I")
                   ) {
                    btnAprovar.setEnabled(true);
                } else {
                    btnAprovar.setEnabled(false);
                }
                btnAtualiza.setEnabled(true);
                btnSetup.setEnabled(true);
                btnDesmarcarTodos.setEnabled(true);
                btnMarcarOKs.setEnabled(true);
                btnMarcarTodos.setEnabled(true);
                pgrCarregando.setVisible(false);
            }
        }

        if (arg instanceof List) {
            PedidoSup pedDto = new PedidoSup();
            PedidoSUPDAO pedDAO = new PedidoSUPDAO();

            for (int i = dtmPedidos.getRowCount() - 1; i >= 0; i--) {
                dtmPedidos.removeRow(i);
            }

            listPedidos = (List) arg;

            for (int i = 0; i < listPedidos.size(); i++) {
                pedDto = listPedidos.get(i);
                JLabel label = new JLabel("");
                if (listPedidos.get(i).isProblema()) {
                    label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_alert.gif")));
                }
                dtmPedidos.addRow(new Object[]{
                            label,
                            false,
                            pedDto.getNumPedido(),
                            pedDto.getNumVersaoPedido(),
                            pedDto.getRazaoSocialFornec(),
                            fmtNumero.getValor(pedDto.getTotalPedido(), "#,###,##0.00"),
                            pedDto.getDescPgtoPedido(),
                            pedDto.getDescCompPedido(),
                            new SimpleDateFormat("dd/MM/yyyy").format(pedDto.getDataEmisPedido()),
                            pedDto.getCodFornecedorPedido()});
            }
            lblQtdPedidos.setText(String.valueOf(tblPedidos.getRowCount()));
            repaint();
        }
    }
    
    /**
     * @param tipo 0 = carrega por pedido | 1 = carrega por OC selecionada 
     */
    private void carregarProgEntrega(int tipo){
    // Implementado em 18/03/2019 - icorrea #48036.     
        
        OrdemCompraProgramacao progCompra = new OrdemCompraProgramacao();
        
        if (tipo == 0) {
        
            JLabel[] lblProg = new JLabel[listItens.size()]; 

            for (int i = 0; i < listItens.size(); i++) {
                OrdemSup ordem = listItens.get(i);
                if (ordem.getIesVersaoAtualOC().equals("S")) {
                    progCompra.setNumOrdemCompra(ordem.getNumOrdem());
                    String progEntrega = progCompra.getProgramacaoEntrega();
                    lblProg[i] = new JLabel();
                    lblProg[i].setFont(new java.awt.Font("Verdana", 0, 10));
                    lblProg[i].setText(ordem.getNumOrdem() + ": " + progEntrega);
                    pnlProgEntrega.add(lblProg[i]);
                }
            }
        
        } else {
            
            OrdemSup ordem = listItens.get(tblOrdensCompra.getSelectedRow());
            if (ordem.getIesVersaoAtualOC().equals("S")) {
                progCompra.setNumOrdemCompra(ordem.getNumOrdem());
                String progEntrega = progCompra.getProgramacaoEntrega();
                JLabel lblProg = new JLabel();
                lblProg.setFont(new java.awt.Font("Verdana", 0, 10));
                lblProg.setText(ordem.getNumOrdem() + ": " + progEntrega);
                pnlProgEntrega.add(lblProg);
            }
            
        }
        
        pnlProgEntrega.revalidate();
        pnlProgEntrega.repaint();
        
    }
    
    private void preenchePnlSemFatConversao() {
        // Implementado em 07/10/2019 - icorrea - #49524
        
        int i = pnlFatConversao.getComponentCount();
        
        if (i > 0 && pnlFatConversao.getComponent(i - 1) instanceof JLabel) {
            // Se a informação adicionada anteriormente for de outro pedido, limpa a informação
            if (!pnlFatConversao.getComponent(i - 1).getName().equals(String.valueOf(ordemCompra.getOrdemSup().getNumPedido()))) {
                pnlFatConversao.removeAll();
            }
        } else {
            pnlFatConversao.removeAll();
        }
        
        if (ordemCompra.getOrdemSup().getFatConverUnid().compareTo(BigDecimal.ONE) != 0 && 
                ordemCompra.getOrdemSup().getItemFornec().getCodUnidMedForn() != null) {
            
            if (!ordemCompra.getOrdemSup().getItemFornec().getCodUnidMedForn().equals(ordemCompra.getOrdemSup().getItem().getCodUnidMed()) && 
                    ordemCompra.getOrdemSup().getIesVersaoAtualOC().equals("S")) {
                
                JLabel jlbFatConv = new JLabel();
                jlbFatConv.setName(String.valueOf(ordemCompra.getOrdemSup().getNumPedido()));
                jlbFatConv.setFont(new java.awt.Font("Verdana", 0, 10));
                jlbFatConv.setText("OC.: " + ordemCompra.getOrdemSup().getNumOrdem()
                        + "  -  UN: " + ordemCompra.getOrdemSup().getItem().getCodUnidMed()
                        + "  -  Qtd. Solicitada: " + ordemCompra.getOrdemSup().getQtdSolic().toString().replace(".", ",") 
                        + "  -  Valor Unitário: " + this.moedaPed + " " + ordemCompra.getOrdemSup().getPreUnitOc().toString().replace(".", ","));

                pnlFatConversao.add(jlbFatConv);
            
            }
            
        }
            
        pnlFatConversao.revalidate();
        pnlFatConversao.repaint();
        
    }
    
    private void inicializar() {
        
        try {
            
            preencherJComboBoxEmpresa();
            Calendar dat = Calendar.getInstance();
            dat.setTime(new Date());
            dat.add(Calendar.YEAR, -1);
            dataIni = dat.getTime();

            //Alinhamentos
            DefaultTableCellRenderer alinhaDireita = new DefaultTableCellRenderer();
            alinhaDireita.setHorizontalAlignment(JLabel.RIGHT);

            // Tabela Pedidos
            dtmPedidos = (DefaultTableModel) tblPedidos.getModel();
            tblPedidos.getColumnModel().getColumn(5).setCellRenderer(alinhaDireita);
            tblPedidos.getTableHeader().setFont(new Font("Verdana", Font.PLAIN, 10));

            dtmPedidosPendentes = (DefaultTableModel) tblPedidosPendentes.getModel();
            tblPedidosPendentes.getColumnModel().getColumn(2).setCellRenderer(alinhaDireita);
            tblPedidosPendentes.getTableHeader().setFont(new Font("Verdana", Font.PLAIN, 10));

            dtmCompras = (DefaultTableModel) tblCompras.getModel();
            tblCompras.getColumnModel().getColumn(0).setCellRenderer(alinhaDireita);
            tblCompras.getColumnModel().getColumn(1).setCellRenderer(alinhaDireita);
            tblCompras.getColumnModel().getColumn(2).setCellRenderer(alinhaDireita);
            tblCompras.getTableHeader().setFont(new Font("Verdana", Font.PLAIN, 10));

            dtmItens = (DefaultTableModel) tblOrdensCompra.getModel();
            tblOrdensCompra.getColumnModel().getColumn(5).setCellRenderer(alinhaDireita);
            // Alterado em 25/08/2017 - icorrea #45508
            /*tblOrdensCompra.getColumnModel().getColumn(6).setCellRenderer(alinhaDireita);
            tblOrdensCompra.getColumnModel().getColumn(7).setCellRenderer(alinhaDireita);*/
            tblOrdensCompra.getColumnModel().getColumn(6).setCellRenderer(centro);
            tblOrdensCompra.getColumnModel().getColumn(7).setCellRenderer(alinhaDireita);
            tblOrdensCompra.getColumnModel().getColumn(8).setCellRenderer(alinhaDireita);
            tblOrdensCompra.getTableHeader().setFont(new Font("Verdana", Font.PLAIN, 10));

            dtmEstoque = (DefaultTableModel) tblEstoque.getModel();
            tblEstoque.getColumnModel().getColumn(1).setCellRenderer(alinhaDireita);
            tblEstoque.getTableHeader().setFont(new Font("Verdana", Font.PLAIN, 10));

            dtmNecessidades = (DefaultTableModel) tblNecessidades.getModel();
            tblNecessidades.getColumnModel().getColumn(2).setCellRenderer(alinhaDireita);
            tblNecessidades.getTableHeader().setFont(new Font("Verdana", Font.PLAIN, 10));

            dtmVersoes = (DefaultTableModel) tblVersoes.getModel();
            tblVersoes.getColumnModel().getColumn(1).setCellRenderer(alinhaDireita);
            tblVersoes.getTableHeader().setFont(new Font("Verdana", Font.PLAIN, 10));

            dtmCotacoes = (DefaultTableModel) tblCotacoes.getModel();
            tblCotacoes.getColumnModel().getColumn(1).setCellRenderer(alinhaDireita);
            tblCotacoes.getColumnModel().getColumn(2).setCellRenderer(alinhaDireita);
            tblCotacoes.getColumnModel().getColumn(3).setCellRenderer(alinhaDireita);
            tblCotacoes.getColumnModel().getColumn(4).setCellRenderer(alinhaDireita);
            tblCotacoes.getTableHeader().setFont(new Font("Verdana", Font.PLAIN, 10));

            /*cbxPedidoManutencao = !sysVariaveis.getUserGrant("APROVPEDIND","I");*/

            CarregaCheckBox();
            
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(SGER005scrAnalisePedidoCompra.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Erro ao inicializar: " + ex.getMessage());
        }
        
    }
    
    private void preencherJComboBoxEmpresa() throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        jComboBoxEmpresa.removeAllItems();
        List<Empresa> empresas = new EmpresaDAO().listar();
        empresas.forEach(empresa -> {
            String itemCombo = empresa.getCodEmpresa() + " - " + empresa.getDenEmpresa().trim() + " " + empresa.getDenMunic().trim();
            jComboBoxEmpresa.addItem(itemCombo);
            if (itemCombo.substring(0, itemCombo.indexOf(" - ")).equals(sysVariaveis.getCodEmpresa()))
                jComboBoxEmpresa.setSelectedItem(itemCombo);
        });
        
    }
    
    private void limparTela() {
        LimpaLabels();
        limparInformacoesOrdens();
        dtmPedidos.setRowCount(0);
        dtmVersoes.setRowCount(0);
        dtmItens.setRowCount(0);
    }
    
}
