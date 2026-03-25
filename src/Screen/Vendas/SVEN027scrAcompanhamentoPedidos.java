/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * SVEN027scrAcompanhamentoPedidos.java
 *
 * Created on 24/04/2012, 08:14:15
 */
package Screen.Vendas;

import API.sysVariaveis;
import br.com.alberflex.model.thread.thrAcompanhamentoPedidos;
import br.com.alberflex.model.dao.AcompanhamentoPedidosDAO;
import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dto.AcompanhamentoPedidos;
import br.com.alberflex.model.dto.Pedido;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import util.Data;

/**
 *
 * @author ddalalibera
 */
public class SVEN027scrAcompanhamentoPedidos extends javax.swing.JInternalFrame implements Observer {

    private DefaultTableModel modeloPedido;
    private DefaultTableModel modeloItens;
    private String tabela = "ALB_TMP_" + sysVariaveis.getUser().toUpperCase() + "_SVEN027";
    private List listCenario;
    private int nivelItem = 0;
    private AcompanhamentoPedidosDAO dao = new AcompanhamentoPedidosDAO();
    private AcompanhamentoPedidos dto = new AcompanhamentoPedidos();
    private boolean isCenario = false;
    private DefaultTableCellRenderer direita = new DefaultTableCellRenderer();
    private DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
    private DefaultTableCellRenderer esquerda = new DefaultTableCellRenderer();
    DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    Date hoje = new Date();
    Date dataAte = new Date();
    Date dataIni = new Date();
    final long qtdDias = 1;

    /**
     * Creates new form SVEN027scrAcompanhamentoPedidos
     */
    public SVEN027scrAcompanhamentoPedidos() {
        initComponents();
        Calendar cal = Calendar.getInstance();
        
        // processo para zerar a hora do dia
        cal.setTime(hoje);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        hoje = cal.getTime();
        
        dataAte.setTime(hoje.getTime() + (qtdDias * 60 * 60 * 24 * 1000));

        // Se data final for Sábado ou Domindo, somar 2 dias
        cal.setTime(dataAte);
        if (cal.get(Calendar.DAY_OF_WEEK) == 1 || cal.get(Calendar.DAY_OF_WEEK) == 7) {
            dataAte.setTime(dataAte.getTime() + ((2) * 60 * 60 * 24 * 1000));
        }
        
        // Define a data inicial como o primeiro dia do mês
        /*cal.setTime(hoje);
        long diaMes = cal.get(Calendar.DAY_OF_MONTH) - 1;
        dataIni.setTime(hoje.getTime() - (diaMes * 60 * 60 * 24 * 1000));
        txtDataIni.setText(dateFormat.format(dataIni)); */  
        
        txtDataIni.setVisible(false);
        txtPedidosIni.setVisible(false);
        txtPedidosFim.setVisible(false);
        btnTeste.setVisible(false);
        txtDataFim.setText(dateFormat.format(dataAte));

        modeloPedido = (DefaultTableModel) tablePedidos.getModel();
        modeloItens = (DefaultTableModel) tableItens.getModel();
        tablePedidos.setBorder(null);
        tableItens.setBorder(null);
        jProgressBar1.setVisible(false);

        direita.setHorizontalAlignment(SwingConstants.RIGHT);
        centro.setHorizontalAlignment(SwingConstants.CENTER);
        esquerda.setHorizontalAlignment(SwingConstants.LEFT);

        tablePedidos.getColumnModel().getColumn(0).setCellRenderer(centro);
        tablePedidos.getColumnModel().getColumn(2).setCellRenderer(centro);
      /*tablePedidos.getColumnModel().getColumn(3).setCellRenderer(direita);
        tablePedidos.getColumnModel().getColumn(4).setCellRenderer(esquerda);
        tablePedidos.getColumnModel().getColumn(5).setCellRenderer(direita);*/
        tablePedidos.getColumnModel().getColumn(3).setCellRenderer(centro);
        tablePedidos.getColumnModel().getColumn(4).setCellRenderer(direita);
        tablePedidos.getColumnModel().getColumn(5).setCellRenderer(esquerda);
        tablePedidos.getColumnModel().getColumn(6).setCellRenderer(direita);

        tableItens.getColumnModel().getColumn(0).setCellRenderer(centro);
        tableItens.getColumnModel().getColumn(3).setCellRenderer(direita);
        tableItens.getColumnModel().getColumn(4).setCellRenderer(direita);
        tableItens.getColumnModel().getColumn(5).setCellRenderer(direita);
        tableItens.getColumnModel().getColumn(6).setCellRenderer(direita);
        txtProcesso.setVisible(false);
        carregaComboCenario();
        
        // Solicitado por rcarvalho #46026 - icorrea 01/03/2018
        txtDataIni.setEditable(false);
        txtDataFim.setEditable(true);
        for (int i = 0; i < this.modeloPedido.getColumnCount(); i++){
            // Colorir as linhas da tabela
            TableCellRenderer tcr = new DefaultTableCellRenderer() {

                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    DefaultTableCellRenderer renderer = (DefaultTableCellRenderer) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    
                    try {
                        Calendar cal2 = Calendar.getInstance();
                        Date dataEntrega = dateFormat.parse(table.getValueAt(row, 2).toString());
                        cal2.setTime(dataEntrega);
                        cal2.set(Calendar.HOUR_OF_DAY, 0);
                        cal2.set(Calendar.MINUTE, 0);
                        cal2.set(Calendar.SECOND, 0);
                        cal2.set(Calendar.MILLISECOND, 0);
                        dataEntrega = cal2.getTime();
                        
                        if (dataEntrega.getTime() < hoje.getTime()){
                            renderer.setForeground(Color.RED);
                        } else {
                            if (dataEntrega.getTime() == hoje.getTime()){
                                renderer.setForeground(Color.GREEN);
                            } else {
                                renderer.setForeground(Color.BLUE);
                            }
                        }
                        
                    } catch (ParseException ex) {
                        Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    return renderer;
                    
                }
            };
            TableColumn column =  tablePedidos.getColumnModel().getColumn(i);
            column.setCellRenderer(tcr);
        }
        try {
            lblQtdPedCarteira.setText(String.valueOf(new PedidoDAO().getQtdPedCarteira(sysVariaveis.getCodEmpresa())));
            lblValTotCarteira.setText("R$ " + String.valueOf(new PedidoDAO().getTotPedCarteira(sysVariaveis.getCodEmpresa())).replace(".", ","));
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
            lblQtdPedCarteira.setText("ERRO!");
            lblValTotCarteira.setText("ERRO!");
        } catch (FileNotFoundException ex) {
            Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
            lblQtdPedCarteira.setText("ERRO!");
            lblValTotCarteira.setText("ERRO!");
        } catch (IOException ex) {
            Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
            lblQtdPedCarteira.setText("ERRO!");
            lblValTotCarteira.setText("ERRO!");
        } catch (SQLException ex) {
            Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
            lblQtdPedCarteira.setText("ERRO!");
            lblValTotCarteira.setText("ERRO!");
        }
        
        rdbDataCli.setSelected(true);
        this.limparLabels();
    }

    public void ctrlNivel(int nivel) {
        nivelItem = nivel;
        if (tablePedidos.getSelectedRow() == -1) {
            /* #46502
            tabelaItens(0, null, nivelItem, null); */
            tabelaItens(0, null, null, nivelItem, null);
        } else {
            if (isCenario) {
                /* #46502
                tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 2), nivelItem, (String) comboBoxCenario.getItemAt(comboBoxCenario.getSelectedIndex())); */
                tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 2), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 3), nivelItem, (String) comboBoxCenario.getItemAt(comboBoxCenario.getSelectedIndex()));
            } else {
                /* #46502
                tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 2), nivelItem, null); */
                tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 2),(String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 3), nivelItem, null);
            }
        }
    }

    public void limparTabela() {
        modeloItens.setRowCount(0);
        modeloPedido.setRowCount(0);
        tableItens.repaint();
        tablePedidos.repaint();
    }

    public void carregaComboCenario() {
        listCenario = dao.comboCenario();
        comboBoxCenario.removeAllItems();
        for (int i = 0; i < listCenario.size(); i++) {
            comboBoxCenario.addItem(listCenario.get(i));
        }
    }

    public void carregar(String codCenario) {
        limparTabela();
        tabelaPedidos(codCenario);
        
        /* #46502
        tabelaItens(0, null, nivelItem, codCenario); */
        tabelaItens(0, null, null, nivelItem, codCenario);
        
        btnOK.setEnabled(true);
    }

    public void tabelaPedidos(String codCenario) {
        List<AcompanhamentoPedidos> listPedidos = new LinkedList<AcompanhamentoPedidos>();
        int pedApon = 0;
        int pedAtraso = 0;
        int pedAbertos = 0;
        BigDecimal Eficiencia = new BigDecimal("0");

        if (isCenario) {
            listPedidos = dao.listPedidos("ALB_PED_CENARIO", isCenario, codCenario);
            if (listPedidos.size() > 0 && listPedidos.get(0).getFiltroProducao().equals("S")){
                rdbDataProd.setSelected(true);
            } else {
                rdbDataCli.setSelected(true);
            }
        } else {
            listPedidos = dao.listPedidos(tabela, isCenario, null);
        }

        modeloPedido.setRowCount(0);
        
        for (int i = 0; i < listPedidos.size(); i++) {
            dto = listPedidos.get(i);
            
            String pendenciaMAN009 = "";
            try {
                
                // Solicitado por rcarvalho #46026 - icorrea 09/03/2018
                PedidoDAO ped = new PedidoDAO();
                pendenciaMAN009 = ped.getDescPendencia(sysVariaveis.getCodEmpresa(), dto.getPedido());
                if (ped.getQtdAponMon(sysVariaveis.getCodEmpresa(), dto.getPedido()) > 0){
                    pedApon++;
                } else {
                    pedAbertos++;
                }
                Date przEntrega = null;
                Pedido dtoSet = new Pedido();
                dtoSet.setCodEmpresa(sysVariaveis.getCodEmpresa());
                dtoSet.setNumPedido(String.valueOf(dto.getPedido()));
                try {
                    przEntrega = dateFormat.parse(ped.getPrzEntrega(dtoSet));
                    
                    if (przEntrega.getTime() < hoje.getTime() && 
                            new BigDecimal(dto.getPerc()).setScale(2, BigDecimal.ROUND_CEILING).compareTo(new BigDecimal("100")) < 0){
                        pedAtraso++;
                    }
                } catch (ParseException ex) {
                    Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
                }
                
                /* #46502
                modeloPedido.addRow(new Object[]{dto.getPedido(), dto.getCliente(), (new Data()).getData(dto.getData().getTime(),
                    "dd/MM/yyyy"), new BigDecimal(dto.getPerc()).setScale(2, BigDecimal.ROUND_CEILING) + " %", pendenciaMAN009,
                    ped.getValPedidoCarteira(sysVariaveis.getCodEmpresa(), dto.getPedido()).toString().trim().replace(".", ",")
                });*/
                modeloPedido.addRow(new Object[]{dto.getPedido(), dto.getCliente(), (new Data()).getData(dto.getDataProd().getTime(),
                    "dd/MM/yyyy"), (new Data()).getData(dto.getDataCli().getTime(), "dd/MM/yyyy"), 
                    new BigDecimal(dto.getPerc()).setScale(2, BigDecimal.ROUND_CEILING) + " %", pendenciaMAN009,
                    ped.getValPedidoCarteira(sysVariaveis.getCodEmpresa(), dto.getPedido()).toString().trim().replace(".", ",")
                });
                
            } catch (SQLException ex) {
                Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
            } catch (FileNotFoundException ex) {
                Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
        
        if (modeloPedido.getRowCount() > 0){
            Eficiencia = (new BigDecimal("100").multiply(new BigDecimal(String.valueOf(pedApon))))
                        .divide(new BigDecimal(String.valueOf(modeloPedido.getRowCount())), 2, BigDecimal.ROUND_CEILING);
        }
        
        lblApon.setText(String.valueOf(pedApon));
        lblAtrasados.setText(String.valueOf(pedAtraso));
        lblPedAbertos.setText(String.valueOf(pedAbertos));
        lblEficiencia.setText(String.valueOf(Eficiencia).replace(".", ",") + " %");
        
        
    }

    /* #46502
    public void tabelaItens(int pedido, String data, int nivel, String codCenario) { */
    public void tabelaItens(int pedido, String dataProd, String dataCli, int nivel, String codCenario) {
        List<AcompanhamentoPedidos> listItens = new LinkedList<AcompanhamentoPedidos>();
        if (isCenario) {
            /* #46502
            listItens = dao.listItens(pedido, "ALB_PED_CENARIO", data, nivel, codCenario, isCenario); */
            listItens = dao.listItens(pedido, "ALB_PED_CENARIO", dataProd, dataCli, nivel, codCenario, isCenario, rdbDataProd.isEnabled());
        } else {
            /* #46502
            listItens = dao.listItens(pedido, tabela, data, nivel, codCenario, isCenario); */
            listItens = dao.listItens(pedido, tabela, dataProd, dataCli, nivel, codCenario, isCenario, rdbDataProd.isEnabled());
        }
        modeloItens.setRowCount(0);

        for (int i = 0; i < listItens.size(); i++) {
            dto = listItens.get(i);
            if (dto.getQtdNecess() > 0) {
                modeloItens.addRow(new Object[]{dto.getNivel(), dto.getItem().trim() + dto.getGrades().trim(), dto.getDescricao().trim(), dto.getQtdNecess(), dto.getQtdEstoq(), dto.getQtdReservado(), new BigDecimal(dto.getPerc()).setScale(2, BigDecimal.ROUND_CEILING) + " %"});
            }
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

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel13 = new javax.swing.JLabel();
        btgDatas = new javax.swing.ButtonGroup();
        pmnPopMenu = new javax.swing.JPopupMenu();
        mniLocalizaPedido = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtDataFim = new javax.swing.JFormattedTextField();
        txtPedidosIni = new javax.swing.JTextField();
        txtPedidosFim = new javax.swing.JTextField();
        btnTeste = new javax.swing.JButton();
        txtDataIni = new javax.swing.JFormattedTextField();
        txtNivel = new javax.swing.JSpinner();
        jLabel2 = new javax.swing.JLabel();
        btnOK = new javax.swing.JButton();
        rdbDataCli = new javax.swing.JRadioButton();
        rdbDataProd = new javax.swing.JRadioButton();
        pnlForaPeriodo = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblQtdPedCarteira = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        lblValTotCarteira = new javax.swing.JLabel();
        pnlDentroPeriodo = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        lblApon = new javax.swing.JLabel();
        lblAtrasados = new javax.swing.JLabel();
        lblPedAbertos = new javax.swing.JLabel();
        lblEficiencia = new javax.swing.JLabel();
        pnlCenario = new javax.swing.JPanel();
        comboBoxCenario = new javax.swing.JComboBox();
        btnGravar = new javax.swing.JButton();
        txtCenario = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        btnExcluir = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jProgressBar1 = new javax.swing.JProgressBar();
        txtProcesso = new javax.swing.JLabel();
        txtItemPedidos = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePedidos = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableItens = new javax.swing.JTable();
        jToggleButton1 = new javax.swing.JToggleButton();
        jToggleButton2 = new javax.swing.JToggleButton();
        jToggleButton3 = new javax.swing.JToggleButton();
        jToggleButton4 = new javax.swing.JToggleButton();
        jToggleButton5 = new javax.swing.JToggleButton();
        jToggleButton6 = new javax.swing.JToggleButton();
        jToggleButton7 = new javax.swing.JToggleButton();
        jToggleButton8 = new javax.swing.JToggleButton();
        jToggleButton9 = new javax.swing.JToggleButton();
        jToggleButton10 = new javax.swing.JToggleButton();
        jToggleButton11 = new javax.swing.JToggleButton();
        jToggleButton12 = new javax.swing.JToggleButton();
        jToggleButton13 = new javax.swing.JToggleButton();
        jToggleButton14 = new javax.swing.JToggleButton();
        jToggleButton15 = new javax.swing.JToggleButton();
        jToggleButton16 = new javax.swing.JToggleButton();
        jToggleButton17 = new javax.swing.JToggleButton();

        jLabel13.setText("jLabel13");

        mniLocalizaPedido.setText("Localizar pedido");
        mniLocalizaPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mniLocalizaPedidoActionPerformed(evt);
            }
        });
        pmnPopMenu.add(mniLocalizaPedido);

        setClosable(true);
        setTitle("SVEN027 - Acompanhamento de Pedidos");
        setPreferredSize(new java.awt.Dimension(976, 600));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel1.setText("Analisar período:");
        jLabel1.setAlignmentX(1.0F);
        jLabel1.setAlignmentY(1.0F);
        jPanel3.add(jLabel1);
        jLabel1.setBounds(10, 10, 95, 14);

        txtDataFim.setEditable(false);
        txtDataFim.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter()));
        txtDataFim.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel3.add(txtDataFim);
        txtDataFim.setBounds(10, 25, 84, 20);

        txtPedidosIni.setEditable(false);
        txtPedidosIni.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtPedidosIni.setText("0");
        jPanel3.add(txtPedidosIni);
        txtPedidosIni.setBounds(110, 105, 13, 20);

        txtPedidosFim.setEditable(false);
        txtPedidosFim.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtPedidosFim.setText("999999");
        jPanel3.add(txtPedidosFim);
        txtPedidosFim.setBounds(50, 105, 20, 20);

        btnTeste.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnTeste.setText("o/");
        btnTeste.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTesteActionPerformed(evt);
            }
        });
        jPanel3.add(btnTeste);
        btnTeste.setBounds(80, 105, 30, 23);

        txtDataIni.setEditable(false);
        txtDataIni.setText("01/01/1900");
        txtDataIni.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel3.add(txtDataIni);
        txtDataIni.setBounds(10, 105, 31, 20);

        txtNivel.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtNivel.setModel(new javax.swing.SpinnerNumberModel(0, 0, 17, 1));
        jPanel3.add(txtNivel);
        txtNivel.setBounds(140, 25, 82, 20);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setText("Níveis:");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(140, 10, 57, 14);

        btnOK.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnOK.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        btnOK.setToolTipText("Atualizar");
        btnOK.setBorder(null);
        btnOK.setBorderPainted(false);
        btnOK.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOKActionPerformed(evt);
            }
        });
        jPanel3.add(btnOK);
        btnOK.setBounds(230, 10, 40, 40);

        rdbDataCli.setBackground(new java.awt.Color(208, 224, 246));
        btgDatas.add(rdbDataCli);
        rdbDataCli.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rdbDataCli.setText("Data cliente");
        rdbDataCli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbDataCliActionPerformed(evt);
            }
        });
        jPanel3.add(rdbDataCli);
        rdbDataCli.setBounds(6, 50, 91, 23);

        rdbDataProd.setBackground(new java.awt.Color(208, 224, 246));
        btgDatas.add(rdbDataProd);
        rdbDataProd.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        rdbDataProd.setText("Data produção");
        rdbDataProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbDataProdActionPerformed(evt);
            }
        });
        jPanel3.add(rdbDataProd);
        rdbDataProd.setBounds(6, 70, 110, 23);

        pnlForaPeriodo.setBackground(new java.awt.Color(208, 224, 246));
        pnlForaPeriodo.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel3.setText("Pedidos em carteira: ");

        lblQtdPedCarteira.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblQtdPedCarteira.setText("0");

        jLabel8.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel8.setText("Valor total carteira:");

        lblValTotCarteira.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblValTotCarteira.setText("0");

        javax.swing.GroupLayout pnlForaPeriodoLayout = new javax.swing.GroupLayout(pnlForaPeriodo);
        pnlForaPeriodo.setLayout(pnlForaPeriodoLayout);
        pnlForaPeriodoLayout.setHorizontalGroup(
            pnlForaPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlForaPeriodoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlForaPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlForaPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblValTotCarteira, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE)
                    .addComponent(lblQtdPedCarteira, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlForaPeriodoLayout.setVerticalGroup(
            pnlForaPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlForaPeriodoLayout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(pnlForaPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(lblQtdPedCarteira))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlForaPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(lblValTotCarteira))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlDentroPeriodo.setBackground(new java.awt.Color(208, 224, 246));
        pnlDentroPeriodo.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel4.setText("Pedidos apontados:");

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel7.setText("Pedidos atrasados:");

        jLabel11.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel11.setText("Pedidos em aberto:");

        jLabel12.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel12.setText("Eficiência (%):");

        lblApon.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblApon.setText("0");

        lblAtrasados.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblAtrasados.setText("0");

        lblPedAbertos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblPedAbertos.setText("0");

        lblEficiencia.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblEficiencia.setText("0");

        javax.swing.GroupLayout pnlDentroPeriodoLayout = new javax.swing.GroupLayout(pnlDentroPeriodo);
        pnlDentroPeriodo.setLayout(pnlDentroPeriodoLayout);
        pnlDentroPeriodoLayout.setHorizontalGroup(
            pnlDentroPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDentroPeriodoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDentroPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDentroPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAtrasados, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE)
                    .addComponent(lblApon, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblEficiencia, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPedAbertos, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlDentroPeriodoLayout.setVerticalGroup(
            pnlDentroPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDentroPeriodoLayout.createSequentialGroup()
                .addGroup(pnlDentroPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(lblApon))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDentroPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAtrasados))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlDentroPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(lblPedAbertos))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDentroPeriodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(lblEficiencia)))
        );

        pnlCenario.setBackground(new java.awt.Color(208, 224, 246));
        pnlCenario.setMaximumSize(new java.awt.Dimension(100, 100));
        pnlCenario.setLayout(null);

        comboBoxCenario.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        comboBoxCenario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboBoxCenarioActionPerformed(evt);
            }
        });
        pnlCenario.add(comboBoxCenario);
        comboBoxCenario.setBounds(126, 40, 244, 20);

        btnGravar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnGravar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4044_16x16.png"))); // NOI18N
        btnGravar.setToolTipText("Gravar");
        btnGravar.setBorderPainted(false);
        btnGravar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravarActionPerformed(evt);
            }
        });
        pnlCenario.add(btnGravar);
        btnGravar.setBounds(370, 10, 20, 20);

        txtCenario.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlCenario.add(txtCenario);
        txtCenario.setBounds(126, 10, 244, 20);

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel5.setText("Salvar Cenário:");
        pnlCenario.add(jLabel5);
        jLabel5.setBounds(30, 10, 88, 14);

        btnExcluir.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/editdelete.png"))); // NOI18N
        btnExcluir.setToolTipText("Excluir");
        btnExcluir.setBorderPainted(false);
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        pnlCenario.add(btnExcluir);
        btnExcluir.setBounds(370, 40, 20, 20);

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel6.setText("Exibir Cenário:");
        pnlCenario.add(jLabel6);
        jLabel6.setBounds(30, 40, 90, 14);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(pnlCenario, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlForaPeriodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlDentroPeriodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(pnlCenario, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(pnlForaPeriodo, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(pnlDentroPeriodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jProgressBar1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jProgressBar1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jProgressBar1.setBorderPainted(false);
        jProgressBar1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jProgressBar1.setRequestFocusEnabled(false);
        jProgressBar1.setStringPainted(true);
        jPanel4.add(jProgressBar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(588, 5, 351, -1));

        txtProcesso.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtProcesso.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtProcesso.setText("0/0");
        jPanel4.add(txtProcesso, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 7, 100, -1));

        txtItemPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtItemPedidos.setText("Pedidos:");
        jPanel4.add(txtItemPedidos, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 7, 460, -1));

        jPanel7.setBackground(new java.awt.Color(208, 224, 246));
        jPanel7.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        tablePedidos.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        tablePedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Pedido", "Cliente", "Data produção", "Data cliente", "%", "Pendências no MAN009", "Valor (R$)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablePedidos.setComponentPopupMenu(pmnPopMenu);
        tablePedidos.setMaximumSize(new java.awt.Dimension(300, 0));
        tablePedidos.setMinimumSize(new java.awt.Dimension(300, 0));
        tablePedidos.getTableHeader().setReorderingAllowed(false);
        tablePedidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePedidosMouseClicked(evt);
            }
        });
        tablePedidos.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tablePedidosKeyPressed(evt);
            }
        });
        jScrollPane1.setViewportView(tablePedidos);
        if (tablePedidos.getColumnModel().getColumnCount() > 0) {
            tablePedidos.getColumnModel().getColumn(0).setMinWidth(50);
            tablePedidos.getColumnModel().getColumn(0).setPreferredWidth(80);
            tablePedidos.getColumnModel().getColumn(0).setMaxWidth(100);
            tablePedidos.getColumnModel().getColumn(1).setMinWidth(240);
            tablePedidos.getColumnModel().getColumn(1).setPreferredWidth(250);
            tablePedidos.getColumnModel().getColumn(1).setMaxWidth(260);
            tablePedidos.getColumnModel().getColumn(2).setMinWidth(80);
            tablePedidos.getColumnModel().getColumn(2).setPreferredWidth(100);
            tablePedidos.getColumnModel().getColumn(2).setMaxWidth(120);
            tablePedidos.getColumnModel().getColumn(3).setMinWidth(80);
            tablePedidos.getColumnModel().getColumn(3).setPreferredWidth(100);
            tablePedidos.getColumnModel().getColumn(3).setMaxWidth(120);
            tablePedidos.getColumnModel().getColumn(4).setMinWidth(50);
            tablePedidos.getColumnModel().getColumn(4).setPreferredWidth(60);
            tablePedidos.getColumnModel().getColumn(4).setMaxWidth(70);
            tablePedidos.getColumnModel().getColumn(5).setMinWidth(140);
            tablePedidos.getColumnModel().getColumn(5).setPreferredWidth(150);
            tablePedidos.getColumnModel().getColumn(6).setMinWidth(80);
            tablePedidos.getColumnModel().getColumn(6).setPreferredWidth(100);
            tablePedidos.getColumnModel().getColumn(6).setMaxWidth(130);
        }

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 930, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel8.setBackground(new java.awt.Color(208, 224, 246));
        jPanel8.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        tableItens.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        tableItens.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nivel", "Cod.Item", "Descrição", "Qtd", "Estoque", "Reservado", "%"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tableItens.setMaximumSize(new java.awt.Dimension(300, 0));
        tableItens.setMinimumSize(new java.awt.Dimension(300, 0));
        tableItens.getTableHeader().setReorderingAllowed(false);
        tableItens.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableItensMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tableItens);
        if (tableItens.getColumnModel().getColumnCount() > 0) {
            tableItens.getColumnModel().getColumn(0).setMinWidth(40);
            tableItens.getColumnModel().getColumn(0).setPreferredWidth(40);
            tableItens.getColumnModel().getColumn(0).setMaxWidth(40);
            tableItens.getColumnModel().getColumn(1).setMinWidth(205);
            tableItens.getColumnModel().getColumn(1).setPreferredWidth(205);
            tableItens.getColumnModel().getColumn(1).setMaxWidth(205);
            tableItens.getColumnModel().getColumn(3).setMinWidth(80);
            tableItens.getColumnModel().getColumn(3).setPreferredWidth(80);
            tableItens.getColumnModel().getColumn(3).setMaxWidth(80);
            tableItens.getColumnModel().getColumn(4).setMinWidth(80);
            tableItens.getColumnModel().getColumn(4).setPreferredWidth(80);
            tableItens.getColumnModel().getColumn(4).setMaxWidth(80);
            tableItens.getColumnModel().getColumn(5).setMinWidth(100);
            tableItens.getColumnModel().getColumn(5).setPreferredWidth(100);
            tableItens.getColumnModel().getColumn(5).setMaxWidth(100);
            tableItens.getColumnModel().getColumn(6).setMinWidth(70);
            tableItens.getColumnModel().getColumn(6).setPreferredWidth(70);
            tableItens.getColumnModel().getColumn(6).setMaxWidth(70);
        }

        buttonGroup1.add(jToggleButton1);
        jToggleButton1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton1.setText("1");
        jToggleButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton1ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton2);
        jToggleButton2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton2.setText("2");
        jToggleButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton2ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton3);
        jToggleButton3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton3.setText("3");
        jToggleButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton3ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton4);
        jToggleButton4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton4.setText("4");
        jToggleButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton4ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton5);
        jToggleButton5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton5.setText("5");
        jToggleButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton5ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton6);
        jToggleButton6.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton6.setText("6");
        jToggleButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton6ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton7);
        jToggleButton7.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton7.setText("7");
        jToggleButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton7ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton8);
        jToggleButton8.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton8.setText("8");
        jToggleButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton8ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton9);
        jToggleButton9.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton9.setText("9");
        jToggleButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton9ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton10);
        jToggleButton10.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton10.setText("10");
        jToggleButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton10ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton11);
        jToggleButton11.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton11.setText("11");
        jToggleButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton11ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton12);
        jToggleButton12.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton12.setText("12");
        jToggleButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton12ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton13);
        jToggleButton13.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton13.setText("13");
        jToggleButton13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton13ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton14);
        jToggleButton14.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton14.setText("14");
        jToggleButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton14ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton15);
        jToggleButton15.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton15.setText("15");
        jToggleButton15.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton15ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton16);
        jToggleButton16.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton16.setText("16");
        jToggleButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton16ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jToggleButton17);
        jToggleButton17.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jToggleButton17.setText("17");
        jToggleButton17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton17ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jToggleButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton15, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton16, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jToggleButton17, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 877, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(jToggleButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton12, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton15, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton16, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jToggleButton17, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 10, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 570));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tablePedidosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePedidosMouseClicked
        if (tablePedidos.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(null, "Selecionar um pedido");
        } else {
            if (isCenario) {
                /* #46502
                tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 2), nivelItem, (String) comboBoxCenario.getItemAt(comboBoxCenario.getSelectedIndex())); */
                tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 2), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 3), nivelItem, (String) comboBoxCenario.getItemAt(comboBoxCenario.getSelectedIndex()));
            } else {
                /* #46502
                tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 2), nivelItem, null); */
                tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 2), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow(), 3), nivelItem, null);
            }
        }
    }//GEN-LAST:event_tablePedidosMouseClicked

    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
        ctrlNivel(1);
    }//GEN-LAST:event_jToggleButton1ActionPerformed

    private void jToggleButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton2ActionPerformed
        ctrlNivel(2);
    }//GEN-LAST:event_jToggleButton2ActionPerformed

    private void jToggleButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton3ActionPerformed
        ctrlNivel(3);
    }//GEN-LAST:event_jToggleButton3ActionPerformed

    private void jToggleButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton4ActionPerformed
        ctrlNivel(4);
    }//GEN-LAST:event_jToggleButton4ActionPerformed

    private void jToggleButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton5ActionPerformed
        ctrlNivel(5);
    }//GEN-LAST:event_jToggleButton5ActionPerformed

    private void jToggleButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton6ActionPerformed
        ctrlNivel(6);
    }//GEN-LAST:event_jToggleButton6ActionPerformed

    private void jToggleButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton7ActionPerformed
        ctrlNivel(7);
    }//GEN-LAST:event_jToggleButton7ActionPerformed

    private void jToggleButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton8ActionPerformed
        ctrlNivel(8);
    }//GEN-LAST:event_jToggleButton8ActionPerformed

    private void jToggleButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton9ActionPerformed
        ctrlNivel(9);
    }//GEN-LAST:event_jToggleButton9ActionPerformed

    private void tablePedidosKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tablePedidosKeyPressed
        // TODO add your handling code here:
        if (evt.getKeyCode() == KeyEvent.VK_UP) {
            if (isCenario) {
                if (tablePedidos.getSelectedRow() - 1 >= 0) {
                    /* #46502
                    tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 2), nivelItem, (String) comboBoxCenario.getItemAt(comboBoxCenario.getSelectedIndex())); */
                    tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 2), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 3), nivelItem, (String) comboBoxCenario.getItemAt(comboBoxCenario.getSelectedIndex()));
                }
            } else {
                if (tablePedidos.getSelectedRow() - 1 >= 0) {
                    /* #46502
                    tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 2), nivelItem, null); */
                    tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 2), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() - 1, 3), nivelItem, null);
                }
            }
        }
        if (evt.getKeyCode() == KeyEvent.VK_DOWN) {
            if (isCenario) {
                if (tablePedidos.getSelectedRow() + 1 < tablePedidos.getRowCount()) {
                    /* #46502
                    tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 2), nivelItem, (String) comboBoxCenario.getItemAt(comboBoxCenario.getSelectedIndex())); */
                    tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 2), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 3), nivelItem, (String) comboBoxCenario.getItemAt(comboBoxCenario.getSelectedIndex()));
                }
            } else {
                if (tablePedidos.getSelectedRow() + 1 < tablePedidos.getRowCount()) {
                    /* #46502
                    tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 2), nivelItem, null); */
                    tabelaItens((Integer) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 0), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 2), (String) tablePedidos.getValueAt(tablePedidos.getSelectedRow() + 1, 3), nivelItem, null);
                }
            }
        }
    }//GEN-LAST:event_tablePedidosKeyPressed

    private void tableItensMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableItensMouseClicked
        if (tableItens.getSelectedRowCount() == 1) {
            String tmpItem = (String) modeloItens.getValueAt(tableItens.getSelectedRow(), 1);
            String tmpCodItem = tmpItem;
            String tmpGradeItem = " ";
            if (tmpItem.indexOf('_') != -1) {
                tmpCodItem = tmpItem.substring(0, tmpItem.indexOf('_', 0));
                tmpGradeItem = tmpItem.substring(tmpItem.indexOf('_', 0), tmpItem.length());
            }
            
            /* #46502
            List tmpPedidos = (new AcompanhamentoPedidosDAO()).getNumPedidosConsumidores(sysVariaveis.getCodEmpresa(), tmpCodItem, tmpGradeItem, tabela); */
            List tmpPedidos = (new AcompanhamentoPedidosDAO()).getNumPedidosConsumidores(sysVariaveis.getCodEmpresa(), tmpCodItem, tmpGradeItem, tabela, rdbDataProd.isSelected());
            
            txtItemPedidos.setText("Pedidos: ");
            for (int i = 0; i < tmpPedidos.size(); i++) {
                txtItemPedidos.setText(txtItemPedidos.getText() + tmpPedidos.get(i) + (i + 1 < tmpPedidos.size() ? ", " : ""));
            }
        }
    }//GEN-LAST:event_tableItensMouseClicked

    private void btnTesteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTesteActionPerformed
        isCenario = false;
        limparTabela();
        carregar(null);
    }//GEN-LAST:event_btnTesteActionPerformed

    private void btnOKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOKActionPerformed
        
        this.statusComponentes(false);
        txtProcesso.setVisible(true);

        isCenario = false;
        limparTabela();
        this.limparLabels();
        Thread thr = new Thread(new thrAcompanhamentoPedidos(this, sysVariaveis.getCodEmpresa(), txtPedidosIni.getText(), txtPedidosFim.getText(),
                txtDataIni.getText(), txtDataFim.getText(), (Integer) txtNivel.getValue(), rdbDataProd.isSelected()));
        thr.start();
        jProgressBar1.setValue(0);
        txtProcesso.setText("0/0");
        jProgressBar1.setVisible(true);
        this.setCursor(new java.awt.Cursor(java.awt.Cursor.WAIT_CURSOR));
    }//GEN-LAST:event_btnOKActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
        if (comboBoxCenario.getSelectedIndex() > 0) {
            if (JOptionPane.showConfirmDialog(null, "Confirmar a exclusão do cenário: " + comboBoxCenario.getSelectedItem()) == JOptionPane.YES_OPTION) {
                dao.excluirCenario((String) comboBoxCenario.getSelectedItem());
                limparTabela();
                carregaComboCenario();
            }
        }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnGravarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravarActionPerformed
        if (txtCenario.getText() != null && !txtCenario.getText().equals("") && txtCenario.getText().trim().length() <= 20) {
            if (listCenario.size() <= 3) {
                if (!listCenario.contains(txtCenario.getText().trim())) {
                    try {
                        dao.gravarCenario(tabela, txtCenario.getText().trim());
                        carregaComboCenario();
                        JOptionPane.showMessageDialog(this, "Salvo com sucesso!", "Sucesso!", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        Logger.getLogger(SVEN027scrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
                        JOptionPane.showMessageDialog(this, "Erro ao buscar dados: " + ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Cenário já cadastrado.", "Erro!", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Você já possui 3 cenários cadastrados.", "Erro!", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Código do cenário inválido.", "Erro!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnGravarActionPerformed

    private void comboBoxCenarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboBoxCenarioActionPerformed
        if (comboBoxCenario.getSelectedIndex() > 0) {
            isCenario = true;
            limparTabela();
            carregar((String) comboBoxCenario.getItemAt(comboBoxCenario.getSelectedIndex()));
        } else {
            isCenario = false;
        }
    }//GEN-LAST:event_comboBoxCenarioActionPerformed

    private void rdbDataCliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbDataCliActionPerformed
        this.limparTabela();
        this.limparLabels();
    }//GEN-LAST:event_rdbDataCliActionPerformed

    private void rdbDataProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbDataProdActionPerformed
        this.limparTabela();
        this.limparLabels();
    }//GEN-LAST:event_rdbDataProdActionPerformed

    private void mniLocalizaPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mniLocalizaPedidoActionPerformed
        int numPedido = 0;
        boolean encontrado = false;
        
        try {
            numPedido = Integer.parseInt(JOptionPane.showInputDialog(this, "Pedido Nº:").toString());
            for (int i = 0; i < this.modeloPedido.getRowCount() && !encontrado ; i++) {
                if (String.valueOf(numPedido).equals(tablePedidos.getValueAt(i, 0).toString().trim())){
                    encontrado = true;
                    tablePedidos.setRowSelectionInterval(i, i);
                }
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Pedido inválido!", "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        
    }//GEN-LAST:event_mniLocalizaPedidoActionPerformed

    private void jToggleButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton10ActionPerformed
        ctrlNivel(10);
    }//GEN-LAST:event_jToggleButton10ActionPerformed

    private void jToggleButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton11ActionPerformed
        ctrlNivel(11);
    }//GEN-LAST:event_jToggleButton11ActionPerformed

    private void jToggleButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton12ActionPerformed
        ctrlNivel(12);
    }//GEN-LAST:event_jToggleButton12ActionPerformed

    private void jToggleButton13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton13ActionPerformed
        ctrlNivel(13);
    }//GEN-LAST:event_jToggleButton13ActionPerformed

    private void jToggleButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton14ActionPerformed
        ctrlNivel(14);
    }//GEN-LAST:event_jToggleButton14ActionPerformed

    private void jToggleButton15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton15ActionPerformed
        ctrlNivel(15);
    }//GEN-LAST:event_jToggleButton15ActionPerformed

    private void jToggleButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton16ActionPerformed
        ctrlNivel(16);
    }//GEN-LAST:event_jToggleButton16ActionPerformed

    private void jToggleButton17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton17ActionPerformed
        ctrlNivel(17);
    }//GEN-LAST:event_jToggleButton17ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btgDatas;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnGravar;
    private javax.swing.JButton btnOK;
    private javax.swing.JButton btnTeste;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox comboBoxCenario;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JToggleButton jToggleButton10;
    private javax.swing.JToggleButton jToggleButton11;
    private javax.swing.JToggleButton jToggleButton12;
    private javax.swing.JToggleButton jToggleButton13;
    private javax.swing.JToggleButton jToggleButton14;
    private javax.swing.JToggleButton jToggleButton15;
    private javax.swing.JToggleButton jToggleButton16;
    private javax.swing.JToggleButton jToggleButton17;
    private javax.swing.JToggleButton jToggleButton2;
    private javax.swing.JToggleButton jToggleButton3;
    private javax.swing.JToggleButton jToggleButton4;
    private javax.swing.JToggleButton jToggleButton5;
    private javax.swing.JToggleButton jToggleButton6;
    private javax.swing.JToggleButton jToggleButton7;
    private javax.swing.JToggleButton jToggleButton8;
    private javax.swing.JToggleButton jToggleButton9;
    private javax.swing.JLabel lblApon;
    private javax.swing.JLabel lblAtrasados;
    private javax.swing.JLabel lblEficiencia;
    private javax.swing.JLabel lblPedAbertos;
    private javax.swing.JLabel lblQtdPedCarteira;
    private javax.swing.JLabel lblValTotCarteira;
    private javax.swing.JMenuItem mniLocalizaPedido;
    private javax.swing.JPopupMenu pmnPopMenu;
    private javax.swing.JPanel pnlCenario;
    private javax.swing.JPanel pnlDentroPeriodo;
    private javax.swing.JPanel pnlForaPeriodo;
    private javax.swing.JRadioButton rdbDataCli;
    private javax.swing.JRadioButton rdbDataProd;
    private javax.swing.JTable tableItens;
    private javax.swing.JTable tablePedidos;
    private javax.swing.JTextField txtCenario;
    private javax.swing.JFormattedTextField txtDataFim;
    private javax.swing.JFormattedTextField txtDataIni;
    private javax.swing.JLabel txtItemPedidos;
    private javax.swing.JSpinner txtNivel;
    private javax.swing.JTextField txtPedidosFim;
    private javax.swing.JTextField txtPedidosIni;
    private javax.swing.JLabel txtProcesso;
    // End of variables declaration//GEN-END:variables

    public void update(Observable o, Object arg) {
        if (arg instanceof Integer) {
            jProgressBar1.setValue((Integer) arg);
            jProgressBar1.repaint();
            if ((Integer) arg == 100) {
                jProgressBar1.setVisible(false);

                txtProcesso.setText("");
                txtProcesso.setVisible(false);
                this.statusComponentes(true);
                carregar(null);
                jPanel4.repaint();
                this.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            }
        }
        if (arg instanceof String) {
            txtProcesso.setText((String) arg);
        }
    }
    
    private void limparLabels(){
        lblApon.setText("0");
        lblAtrasados.setText("0");
        lblPedAbertos.setText("0");
        lblEficiencia.setText("0");
        txtItemPedidos.setText("Pedidos: ");
        txtProcesso.setText("0/0");
    }
    
    private void statusComponentes(boolean status){
        btnOK.setEnabled(status);
        btnExcluir.setEnabled(status);
        btnGravar.setEnabled(status);
        txtCenario.setEnabled(status);
        comboBoxCenario.setEnabled(status);
        txtDataFim.setEnabled(status);
        txtNivel.setEnabled(status);
        rdbDataCli.setEnabled(status);
        rdbDataProd.setEnabled(status);
    }
    
}
