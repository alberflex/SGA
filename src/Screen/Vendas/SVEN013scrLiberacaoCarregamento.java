/*
 * ScrConfPedidos.java
 *
 * Created on 22 de Junho de 2006, 10:54
 */
package Screen.Vendas;

import API.sysVariaveis;
import Tabelas.tblComissaoControle;
import Tabelas.tblPedidoLock;
import Tabelas.tblPedidosItens;
import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dto.Pedido;
import com.crystaldecisions.reports.sdk.DatabaseController;
import com.crystaldecisions.sdk.occa.report.data.ConnectionInfoKind;
import com.crystaldecisions.sdk.occa.report.data.IConnectionInfo;
import com.crystaldecisions.sdk.occa.report.data.ITable;
import com.crystaldecisions.sdk.occa.report.data.Tables;
import com.crystaldecisions.sdk.occa.report.lib.PropertyBag;
import com.crystaldecisions.sdk.occa.report.lib.ReportSDKException;
import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import util.Crypt;
import util.Data;
import util.FormatarNumero;
import br.com.alberflex.util.Impressora;

/**
 * ScrScrConfPedidosExped
 */
public class SVEN013scrLiberacaoCarregamento extends javax.swing.JInternalFrame {

    private List textoImpressao = new ArrayList();
    // Constantes
    private static int tamanho_nome_cliente = 25;
    private static String formato_numero_pedido = "000000";
    // Diferença de Tolerância no Financeiro (em Reais)
    private static int financeiro_tolerancia = 5;
    // Variáveis de status do pedido
    private boolean pedidoMontado = false;
    private boolean pedidoMontadoCompleto = false;
    private boolean pedidoLiberadoFinanceiro = false;
    private boolean pedidoBloqueadoVendas = false;
    private boolean pedidoLibVendasFat = false;
    private boolean pedidoBloqVendasFat = false;
    private boolean pedidoSemSaldo = false;
    private boolean exibir = true;
    private boolean fo = false;
    private int num_pedido = 0;
    private BigDecimal valPedido = new BigDecimal(0);
    private BigDecimal valSaldo = new BigDecimal(0);
    private NumberFormat formato = NumberFormat.getCurrencyInstance();
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
    private String ctrlGroupButton = " ";

    public SVEN013scrLiberacaoCarregamento() {
        initComponents();
        //cbxAguardVendas.setVisible(false);
    }

    private void CarregarPedidos(Data datInicial, Data datFinal, String codEmpresa) throws SQLException, IOException, ClassNotFoundException {

        Data data = new Data();
        pnlPedidos.removeAll();
        tblPedidoLock tblPedLock = new tblPedidoLock();
        textoImpressao.clear();

        // Para controlar os pedidos já calculados
        tblComissaoControle comiscontrole = new tblComissaoControle();

        // Define a data de hoje
        Data dataHoje = new Data();
        dataHoje.setData(dataHoje.getDateSQL(dataHoje.getData(dataHoje.getLong(), "dd/MM/yyyy"), "dd/MM/yyyy"));

        // Para listar pedidos
        tblPedidosItens pedidositens = new tblPedidosItens();
        if (cbxApenasFastOffice.isSelected()) {
            fo = true;
        }
        pedidositens.setFiltrarAbertosExpedicao(datInicial, datFinal, codEmpresa, fo);
        if (cbxQuebraRepres.isSelected()) {
            pedidositens.setOrder("r.cod_repres, pi.prz_entrega, num_pedido");
        }
        
        // Controle de registros
        String txtPedido = new String();

        pedidositens.setDEBUG(true);
        // Faz a seleção de Pedidos
        if (pedidositens.Buscar()) {

            JCheckBox[] rbtPedido = new JCheckBox[pedidositens.getRows()];
            JLabel[] lblPedido = new JLabel[pedidositens.getRows()];
            JLabel[] lblDesc = new JLabel[pedidositens.getRows()];
            Pedido ped = new Pedido();
            PedidoDAO pedDAO = new PedidoDAO();

            br.com.alberflex.model.dto.Pedido p = new br.com.alberflex.model.dto.Pedido();
            br.com.alberflex.model.dao.PedidoDAO pdao = new br.com.alberflex.model.dao.PedidoDAO();

            int numPedidoAnterior = 0;
            String codRepres = "";

            for (int contreg = 0; contreg < pedidositens.getRows(); contreg++) {

                p.setCodEmpresa(pedidositens.getString("cod_empresa"));
                p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                ped.setCodEmpresa(pedidositens.getString("cod_empresa"));
                ped.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));

                String tipoItem = pedidositens.getString("tipo_item");

                pedidoMontadoCompleto = pedDAO.isEmbaladoMontagem(ped);
                pedidoMontado = pedDAO.isEmbaladoMontagem(ped, tipoItem);
                pedidoLiberadoFinanceiro = comiscontrole.getAprovadoFinanc(pedidositens.getInt("num_pedido"), codEmpresa);
                pedidoBloqueadoVendas = tblPedLock.isLock(pedidositens.getInt("num_pedido"), "P", codEmpresa);

                
                // Adicionado opção de filtro de apenas suspenso - ppereira 15/12/2021 - #53452
                if (cbxApenasSuspenso.isSelected() && exibir) {
                   if (pedidositens.getString("ies_sit_pedido").equals("S")) {
                        exibir = true;
                    } else {
                        exibir = false;
                    }
                }
                
                // Se opção "apenas liberados" estiver marcada, exibe apenas liberados
                if (cbxLiberados.isSelected() && exibir) {
                    if (pedidoLiberadoFinanceiro && !pedidoBloqueadoVendas) {
                        exibir = true;
                    } else {
                        exibir = false;
                    }
                }
                
                // Adicionado opção de filtro de pedidos bloqueados - Vinicius Bignardi 25/03/2021 - #52275
                if (cbxBloqueados.isSelected() && exibir) {
                    if (pedidoBloqueadoVendas) {
                        exibir = true;
                    } else {
                        exibir = false;
                    }
                }
                
                // Se a opção "apenas montados" estiver marcada, exibe apenas montados
                if (cbxMontados.isSelected() && exibir) {
                    if (pedidoMontadoCompleto) {
                        exibir = true;
                    } else {
                        exibir = false;
                    }
                }

                // Se a opção "apenas não montados" estiver marcada, exibe apenas não montados
                if (cbxNaoMontados.isSelected() && exibir) {
                    if (pedidoMontado) {
                        exibir = false;
                    } else {
                        exibir = true;
                    }
                }
                
                // Se "apenas móveis" estiver marcado, exibe móveis
                if (cbxMoveis.isSelected() && exibir) {
                    if (tipoItem.equals("M")) {
                        exibir = true;
                    } else {
                        exibir = false;
                    }
                }

                // Se "apenas estofados" estiver marcado, exibe estofados 
                if (cbxEstofados.isSelected() && exibir) {
                    if (tipoItem.equals("E")) {
                        exibir = true;
                    } else {
                        exibir = false;
                    }
                }

                if (cbxAguardVendas.isSelected() && exibir) {
                    if (!pedidoBloqueadoVendas && !pedidoLiberadoFinanceiro && !comiscontrole.getAprovadoComer(pedidositens.getInt("num_pedido"), codEmpresa)) {
                        exibir = true;
                    } else {
                        exibir = false;
                    }
                }


                if (exibir) {

                    // Acumula valor do pedido somente para a primeira aparição do mesmo (no caso de aparições de móveis e estofados)
                    if (pedidositens.getInt("num_pedido") != numPedidoAnterior) {
                        valPedido = valPedido.add(pedDAO.getValor(ped));
                        valSaldo = valSaldo.add(pedDAO.getValorSaldo(ped));

                    }
                    numPedidoAnterior = Integer.parseInt(p.getNumPedido());

                    data.setData(pedidositens.getTimestamp("pi.prz_entrega"));

                    txtPedido = new FormatarNumero().getValor(new Integer(pedidositens.getInt("num_pedido")), formato_numero_pedido);

                    if (cbxQuebraRepres.isSelected()) {
                        if (!codRepres.equals(pedidositens.getString("cod_repres"))) {
                            lblPedido[contreg] = new JLabel();
                            lblPedido[contreg].setFont(new java.awt.Font("Verdana", Font.BOLD, 12));
                            lblPedido[contreg].setBackground(Color.white);
                            lblPedido[contreg].setText(pedidositens.getString("cod_repres") + " - " + pedidositens.getString("raz_social"));
                            lblPedido[contreg].setName(pedidositens.getString("cod_repres"));
                            lblPedido[contreg].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                            lblPedido[contreg].setMaximumSize(new java.awt.Dimension(450, 20));
                            lblPedido[contreg].setMinimumSize(new java.awt.Dimension(30, 20));
                            lblPedido[contreg].setPreferredSize(new java.awt.Dimension(30, 20));
                            pnlPedidos.add(lblPedido[contreg]);
                            textoImpressao.add(pedidositens.getString("cod_repres") + " - " + pedidositens.getString("raz_social"));
                            codRepres = pedidositens.getString("cod_repres");
                        }
                    }

                    // Atribui asterisco caso pedido esteja na tabela de montagem
                    // if (pedidoMontado && pedidoMontadoCompleto) txtPedido += " *";
                    if (pedidoMontado) {
                        txtPedido += " *";
                    }

                    // Atribui F se pedido for de natureza de operação 2010
                    if (pedidositens.getInt("cod_nat_oper") == 2010) {
                        txtPedido += " F ";
                    }

                    // Atribui O se pedido possuir ordem de montagem
                    if (pedDAO.getQtdRomaneio(sysVariaveis.getCodEmpresa(), pedidositens.getInt("num_pedido")) > 0) {
                        txtPedido += " O ";
                    }

                    /*
                     // Atribui F se pedido for de natureza de operação 2009 e 2019
                     if (pedidositens.getInt("cod_nat_oper") == 2009 || pedidositens.getInt("cod_nat_oper") == 2109) {
                     txtPedido += " F ";
                     }
                     */
                    txtPedido += " - " + pedidositens.getString("tipo_item") + " - ";
                    if (pedidositens.getString("nom_cliente").trim().length() > tamanho_nome_cliente) {
                        txtPedido += pedidositens.getString("nom_cliente").trim().substring(0, tamanho_nome_cliente);
                    } else {
                        txtPedido += pedidositens.getString("nom_cliente").trim();
                    }

                    txtPedido += " - ";

                    txtPedido += (new Data()).getData(data.getLong(), "dd/MM/yyyy");

                    // Adiciona texto para impressão
                    textoImpressao.add(txtPedido);

                    String[] desc = new String[2];
                    String tipoRepre = "";

                    if (pedidositens.getString("num_pedido_repres").length() < 4) {
                        tipoRepre = pedidositens.getString("num_pedido_repres");
                    } else {
                        tipoRepre = pedidositens.getString("num_pedido_repres").substring(0, 4);
                    }

                    desc = (new PedidoDAO()).getDetalhePedidos(String.valueOf(pedidositens.getInt("num_pedido")), tipoRepre, pedidositens.getString("tipo_item"), codEmpresa);

                    rbtPedido[contreg] = new JCheckBox();
                    rbtPedido[contreg].setFont(new java.awt.Font("Verdana", 0, 10));
                    rbtPedido[contreg].setBackground(Color.white);
                    rbtPedido[contreg].setText(txtPedido);
                    lblDesc[contreg] = new JLabel();
                    lblDesc[contreg].setFont(new java.awt.Font("Verdana", 0, 10));
                    lblDesc[contreg].setBackground(Color.white);
                    lblDesc[contreg].setText("      " + desc[0]);
                    lblDesc[contreg].setName(desc[1]);
                    rbtPedido[contreg].setName((new Integer(pedidositens.getInt("num_pedido"))).toString());



                    if (!(lblDesc[contreg].getName().equals(""))) {

                        pedidoLibVendasFat = comiscontrole.getAprovadoFinanc(Integer.parseInt(desc[1]), codEmpresa);
                        pedidoBloqVendasFat = tblPedLock.isLock(Integer.parseInt(desc[1]), "P", codEmpresa);
                        pedidoSemSaldo = (new PedidoDAO()).verificaSaldo(desc[1], codEmpresa);
                        
                        if (pedidositens.getString("ies_sit_pedido").equals("S")) {             //#53364 daniel 23-11-2021
                            //SUSPENSO                                                          //#53364 daniel 23-11-2021        
                            rbtPedido[contreg].setForeground(new java.awt.Color(255, 0, 255));  //#53364 daniel 23-11-2021
                        }else{                                                                  //#53364 daniel 23-11-2021
                            if (pedidoBloqVendasFat) {
                                //BLOQUEADO
                                lblDesc[contreg].setForeground(new java.awt.Color(255, 0, 0));
                            } else {
                                if (pedidoLibVendasFat) { //ctrl.setWhere("c.num_pedido = ? and c.cod_empresa = ? and versao_atual = 'S' and c.aprovado = 'S' and c.aprova_financ = 'S'");
                                    //LIBERADO
                                    lblDesc[contreg].setForeground(new java.awt.Color(0, 204, 0));
                                } else {
                                    if (comiscontrole.getAprovadoComer(Integer.parseInt(desc[1]), codEmpresa)) { //ctrl.setWhere("c.cod_empresa = ? and c.num_pedido = ? and versao_atual = 'S' and c.aprovado = 'S' and c.rev_fin_user is null");
                                        //AGUARDANDO FINANCEIRO
                                        lblDesc[contreg].setForeground(new java.awt.Color(0, 0, 255));
                                    } else {
                                        //AGUARDANDO VENDAS
                                        lblDesc[contreg].setForeground(new java.awt.Color(153, 0, 0)); 
                                    }
                                }
                            }
                        }  //#53364 daniel 23-11-2021
                    }
                    

                if (pedidositens.getString("ies_sit_pedido").equals("S")) {                 //#53364 daniel 23-11-2021
                    //SUSPENSO                                                              //#53364 daniel 23-11-2021    
                    rbtPedido[contreg].setForeground(new java.awt.Color(255, 0, 255));      //#53364 daniel 23-11-2021
                }else{                                                                      //#53364 daniel 23-11-2021
                    if (pedidoBloqueadoVendas) {
                        //BLOQUEADO
                        rbtPedido[contreg].setForeground(new java.awt.Color(255, 0, 0));
                    } else {
                        if (pedidoLiberadoFinanceiro) {
                            //LIBERADO
                            rbtPedido[contreg].setForeground(new java.awt.Color(0, 204, 0));
                        } else {
                            if (comiscontrole.getAprovadoComer(pedidositens.getInt("num_pedido"), codEmpresa)) {
                                //AGUARDANDO FINANCEIRO
                                rbtPedido[contreg].setForeground(new java.awt.Color(0, 0, 255));
                            } else {   
                                //AGUARDANDO VENDAS
                                rbtPedido[contreg].setForeground(new java.awt.Color(153, 0, 0));
                            }
                        }
                    }
                }  //#53364 daniel 23-11-2021
                

                    // Desabilita pedidos bloqueados
                    if (pedidositens.getString("ies_sit_pedido").equals("B")) {
                        rbtPedido[contreg].setEnabled(false);
                    }

                    // Se pedido for prioridade, exibe em negrito e com cor diferente
                    p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                    if (pdao.isPrioritario(p)) {
                        Font font = new Font("Verdana", Font.BOLD, 12);
                        rbtPedido[contreg].setBackground(new java.awt.Color(190, 190, 190));
                        rbtPedido[contreg].setFont(font);
                    }

                    rbtPedido[contreg].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                    rbtPedido[contreg].setMargin(new java.awt.Insets(0, 0, 0, 0));
                    rbtPedido[contreg].setMaximumSize(new java.awt.Dimension(450, 20));
                    rbtPedido[contreg].setMinimumSize(new java.awt.Dimension(30, 20));
                    rbtPedido[contreg].setPreferredSize(new java.awt.Dimension(30, 20));
                    pnlPedidos.add(rbtPedido[contreg]);

                    if (!(lblDesc[contreg].getName().equals(""))) {
                        if (!(String.valueOf(pedidositens.getInt("num_pedido")).equals(desc[1]))) {
                            if (!pedidoSemSaldo) {
                                pnlPedidos.add(lblDesc[contreg]);
                                textoImpressao.add(desc);
                            }
                        }
                    }
                }

                exibir = true;
                pedidositens.Proximo();
            }

            // Atribui valor total dos pedidos ao label
            this.lblValorTotal.setText(String.valueOf(formato.format(Double.parseDouble(this.valPedido.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            this.lblValorSaldo.setText(String.valueOf(formato.format(Double.parseDouble(this.valSaldo.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));

        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        gbtPedidos = new javax.swing.ButtonGroup();
        buttonGroup1 = new javax.swing.ButtonGroup();
        gbtMontados = new javax.swing.ButtonGroup();
        gbtTipo = new javax.swing.ButtonGroup();
        gbtLiberados = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnlPedidos = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        lblValorTotal = new javax.swing.JLabel();
        lblValorSaldo = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        btnAtualizar = new javax.swing.JButton();
        btnAprovar = new javax.swing.JButton();
        cbxMontados = new javax.swing.JCheckBox();
        txtDataInicial = new javax.swing.JTextField();
        txtDataFinal = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        btnImprimir = new javax.swing.JButton();
        cbxNaoMontados = new javax.swing.JCheckBox();
        cbxMoveis = new javax.swing.JCheckBox();
        cbxEstofados = new javax.swing.JCheckBox();
        btnLocalizar = new javax.swing.JButton();
        cbxLiberados = new javax.swing.JCheckBox();
        cbxApenasFastOffice = new javax.swing.JCheckBox();
        cbxQuebraRepres = new javax.swing.JCheckBox();
        cbxAguardVendas = new javax.swing.JCheckBox();
        cbxBloqueados = new javax.swing.JCheckBox();
        cbxApenasSuspenso = new javax.swing.JCheckBox();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SVEN013 - Liberação de Pedidos para Carregamento");
        setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.setLayout(null);

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setAutoscrolls(true);

        pnlPedidos.setBackground(new java.awt.Color(255, 255, 255));
        pnlPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlPedidos.setLayout(new javax.swing.BoxLayout(pnlPedidos, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane2.setViewportView(pnlPedidos);

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(5, 5, 590, 530);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(2, 2, 600, 540);

        jLabel10.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel10.setText("Valor Total:");
        jPanel1.add(jLabel10);
        jLabel10.setBounds(10, 550, 100, 20);
        jLabel10.getAccessibleContext().setAccessibleName("null");

        lblValorTotal.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        jPanel1.add(lblValorTotal);
        lblValorTotal.setBounds(110, 550, 160, 20);

        lblValorSaldo.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        jPanel1.add(lblValorSaldo);
        lblValorSaldo.setBounds(410, 550, 180, 20);

        jLabel11.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel11.setText("Valor Saldo:");
        jPanel1.add(jLabel11);
        jLabel11.setBounds(310, 550, 100, 20);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 610, 590);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel4.setLayout(null);

        jPanel5.setBackground(new java.awt.Color(208, 224, 246));
        jPanel5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel5.setLayout(null);

        jPanel6.setBackground(new java.awt.Color(255, 0, 0));
        jPanel6.setForeground(new java.awt.Color(0, 0, 204));
        jPanel5.add(jPanel6);
        jPanel6.setBounds(10, 120, 10, 10);

        jPanel7.setBackground(new java.awt.Color(0, 0, 255));
        jPanel5.add(jPanel7);
        jPanel7.setBounds(10, 80, 10, 10);

        jPanel8.setBackground(new java.awt.Color(0, 204, 0));
        jPanel5.add(jPanel8);
        jPanel8.setBounds(10, 60, 10, 10);

        jLabel1.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel1.setText("Liberado");
        jPanel5.add(jLabel1);
        jLabel1.setBounds(30, 60, 90, 10);

        jLabel2.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel2.setText("Aguardando Financeiro");
        jPanel5.add(jLabel2);
        jLabel2.setBounds(30, 80, 95, 10);

        jLabel3.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel3.setText("Bloqueado - Vendas");
        jPanel5.add(jLabel3);
        jLabel3.setBounds(30, 120, 90, 10);

        jPanel9.setBackground(new java.awt.Color(153, 0, 0));
        jPanel9.setForeground(new java.awt.Color(204, 0, 0));
        jPanel5.add(jPanel9);
        jPanel9.setBounds(10, 100, 10, 10);

        jLabel4.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel4.setText("Aguardando Vendas");
        jPanel5.add(jLabel4);
        jLabel4.setBounds(30, 100, 90, 10);

        jLabel5.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel5.setText("Montagem OK");
        jPanel5.add(jLabel5);
        jLabel5.setBounds(30, 10, 90, 12);

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel6.setText("*");
        jPanel5.add(jLabel6);
        jLabel6.setBounds(10, 10, 10, 17);

        jLabel12.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel12.setText("F");
        jPanel5.add(jLabel12);
        jLabel12.setBounds(10, 40, 20, 12);

        jLabel13.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel13.setText("Fast Office");
        jPanel5.add(jLabel13);
        jLabel13.setBounds(30, 40, 70, 12);

        jLabel14.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel14.setText("Ordem de montagem");
        jPanel5.add(jLabel14);
        jLabel14.setBounds(30, 25, 90, 12);

        jLabel15.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel15.setText("O");
        jPanel5.add(jLabel15);
        jLabel15.setBounds(10, 25, 20, 12);

        jLabel16.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        jLabel16.setText("Suspenso");
        jPanel5.add(jLabel16);
        jLabel16.setBounds(30, 140, 90, 10);

        jPanel10.setBackground(new java.awt.Color(255, 0, 255));
        jPanel10.setForeground(new java.awt.Color(0, 0, 204));
        jPanel10.setToolTipText("");
        jPanel5.add(jPanel10);
        jPanel10.setBounds(10, 140, 10, 10);

        jPanel4.add(jPanel5);
        jPanel5.setBounds(10, 420, 130, 160);

        btnAtualizar.setBackground(new java.awt.Color(255, 255, 255));
        btnAtualizar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAtualizar.setText("Atualizar");
        btnAtualizar.setVerifyInputWhenFocusTarget(false);
        btnAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarActionPerformed(evt);
            }
        });
        jPanel4.add(btnAtualizar);
        btnAtualizar.setBounds(10, 70, 130, 23);

        btnAprovar.setBackground(new java.awt.Color(255, 255, 255));
        btnAprovar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAprovar.setText("Liberar");
        btnAprovar.setToolTipText("Liberar Pedido");
        btnAprovar.setEnabled(false);
        btnAprovar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAprovarActionPerformed(evt);
            }
        });
        jPanel4.add(btnAprovar);
        btnAprovar.setBounds(10, 360, 130, 23);

        cbxMontados.setBackground(new java.awt.Color(208, 224, 246));
        gbtMontados.add(cbxMontados);
        cbxMontados.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxMontados.setSelected(true);
        cbxMontados.setText("apenas montados");
        cbxMontados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxMontadosActionPerformed(evt);
            }
        });
        jPanel4.add(cbxMontados);
        cbxMontados.setBounds(10, 165, 130, 20);

        txtDataInicial.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtDataInicial.setText("01/01/1900");
        jPanel4.add(txtDataInicial);
        txtDataInicial.setBounds(40, 20, 90, 20);

        txtDataFinal.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtDataFinal.setText("31/12/2100");
        jPanel4.add(txtDataFinal);
        txtDataFinal.setBounds(40, 45, 90, 20);

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel7.setText("De:");
        jPanel4.add(jLabel7);
        jLabel7.setBounds(10, 25, 30, 14);

        jLabel8.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel8.setText("Até:");
        jPanel4.add(jLabel8);
        jLabel8.setBounds(10, 50, 30, 14);

        jLabel9.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel9.setText("Período da Consulta:");
        jPanel4.add(jLabel9);
        jLabel9.setBounds(5, 5, 130, 14);
        jPanel4.add(jSeparator1);
        jSeparator1.setBounds(10, 315, 130, 10);

        btnImprimir.setBackground(new java.awt.Color(255, 255, 255));
        btnImprimir.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnImprimir.setText("Imprimir");
        btnImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirActionPerformed(evt);
            }
        });
        jPanel4.add(btnImprimir);
        btnImprimir.setBounds(10, 330, 130, 23);

        cbxNaoMontados.setBackground(new java.awt.Color(208, 224, 246));
        gbtMontados.add(cbxNaoMontados);
        cbxNaoMontados.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxNaoMontados.setText("apenas não montados");
        cbxNaoMontados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxNaoMontadosActionPerformed(evt);
            }
        });
        jPanel4.add(cbxNaoMontados);
        cbxNaoMontados.setBounds(10, 185, 130, 20);

        cbxMoveis.setBackground(new java.awt.Color(208, 224, 246));
        gbtTipo.add(cbxMoveis);
        cbxMoveis.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxMoveis.setText("apenas móveis");
        cbxMoveis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxMoveisActionPerformed(evt);
            }
        });
        jPanel4.add(cbxMoveis);
        cbxMoveis.setBounds(10, 205, 130, 20);

        cbxEstofados.setBackground(new java.awt.Color(208, 224, 246));
        gbtTipo.add(cbxEstofados);
        cbxEstofados.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxEstofados.setText("apenas estofados");
        cbxEstofados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxEstofadosActionPerformed(evt);
            }
        });
        jPanel4.add(cbxEstofados);
        cbxEstofados.setBounds(10, 225, 130, 20);

        btnLocalizar.setBackground(new java.awt.Color(255, 255, 255));
        btnLocalizar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnLocalizar.setText("Localizar");
        btnLocalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLocalizarActionPerformed(evt);
            }
        });
        jPanel4.add(btnLocalizar);
        btnLocalizar.setBounds(10, 390, 130, 23);

        cbxLiberados.setBackground(new java.awt.Color(208, 224, 246));
        gbtLiberados.add(cbxLiberados);
        cbxLiberados.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxLiberados.setText("apenas liberados");
        cbxLiberados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxLiberadosActionPerformed(evt);
            }
        });
        jPanel4.add(cbxLiberados);
        cbxLiberados.setBounds(10, 145, 130, 21);

        cbxApenasFastOffice.setBackground(new java.awt.Color(208, 224, 246));
        cbxApenasFastOffice.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxApenasFastOffice.setText("apenas fast office");
        cbxApenasFastOffice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxApenasFastOfficeActionPerformed(evt);
            }
        });
        jPanel4.add(cbxApenasFastOffice);
        cbxApenasFastOffice.setBounds(10, 265, 130, 20);

        cbxQuebraRepres.setBackground(new java.awt.Color(208, 224, 246));
        cbxQuebraRepres.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxQuebraRepres.setText("quebra por representante");
        jPanel4.add(cbxQuebraRepres);
        cbxQuebraRepres.setBounds(10, 245, 130, 20);

        cbxAguardVendas.setBackground(new java.awt.Color(208, 224, 246));
        gbtLiberados.add(cbxAguardVendas);
        cbxAguardVendas.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxAguardVendas.setText("aguardando vendas");
        cbxAguardVendas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxAguardVendasActionPerformed(evt);
            }
        });
        jPanel4.add(cbxAguardVendas);
        cbxAguardVendas.setBounds(10, 105, 130, 21);

        cbxBloqueados.setBackground(new java.awt.Color(208, 224, 246));
        gbtLiberados.add(cbxBloqueados);
        cbxBloqueados.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxBloqueados.setText("apenas bloqueados");
        jPanel4.add(cbxBloqueados);
        cbxBloqueados.setBounds(10, 125, 130, 21);

        cbxApenasSuspenso.setBackground(new java.awt.Color(208, 224, 246));
        cbxApenasSuspenso.setFont(new java.awt.Font("Arial", 0, 9)); // NOI18N
        cbxApenasSuspenso.setText("apenas Supenso");
        jPanel4.add(cbxApenasSuspenso);
        cbxApenasSuspenso.setBounds(10, 285, 130, 23);

        getContentPane().add(jPanel4);
        jPanel4.setBounds(610, 0, 150, 590);

        setBounds(0, 0, 776, 620);
    }// </editor-fold>//GEN-END:initComponents

    private static void switch_tables(DatabaseController databaseController, String codDB) throws ReportSDKException {

        String TABLE_NAME_QUALIFIER = "";
        String DBUSERNAME = null;
        String DBPASSWORD = null;
        String SERVERNAME = null;
        String CONEXAO = null;
        String JDBC = null;
        String Trusted = null;
        String DSN = null;
        String CLASS_NAME = null;

        String CONNECTION_STRING = "";
        String DATABASE_NAME = "";
        String URI = "";
        String DATABASE_DLL = "crdb_jdbc.dll";

        // Carrega properties
        Crypt crypt = new Crypt();
        File file = new File("database.properties");
        Properties props = new Properties();
        try {
            FileInputStream fis = new FileInputStream(file);
            props.load(fis);
            fis.close();
        } catch (Exception ex) {
            //
        }

        if (codDB.equals("prd4")) {
            TABLE_NAME_QUALIFIER = "";
            DBUSERNAME = props.getProperty("userL4");
            DBPASSWORD = crypt.decrypt(props.getProperty("passwordL4"));
            SERVERNAME = props.getProperty("serverL4");
            CONEXAO = "JDBC (JNDI)";
            CONNECTION_STRING = "Use JDBC=b(true);Connection URL=s(jdbc:oracle:thin:@192.168.7.219:1521:prd);Database Class Name=s(oracle.jdbc.driver.OracleDriver);Server=s(192.168.7.219);User ID=s(logix);Password=;Trusted_Connection=b(false);JDBC Connection String=s(!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.219:1521:prd)";
            DATABASE_NAME = "prd";
            URI = "!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.219:1521:prd";
            JDBC = "true";
            Trusted = "false";
            CLASS_NAME = "oracle.jdbc.driver.OracleDriver";
        } else if (codDB.equals("prd5")) {
            TABLE_NAME_QUALIFIER = "";
            DBUSERNAME = props.getProperty("userL5");
            DBPASSWORD = crypt.decrypt(props.getProperty("passwordL5"));
            SERVERNAME = props.getProperty("serverL5");
            CONEXAO = "JDBC (JNDI)";
            CONNECTION_STRING = "Use JDBC=b(true);Connection URL=s(jdbc:oracle:thin:@192.168.7.230:1521:prd);Database Class Name=s(oracle.jdbc.driver.OracleDriver);Server=s(192.168.7.230);User ID=s(logix);Password=;Trusted_Connection=b(false);JDBC Connection String=s(!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.230:1521:prd)";
            DATABASE_NAME = "prd";
            URI = "!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.230:1521:prd";
            JDBC = "true";
            Trusted = "false";
            CLASS_NAME = "oracle.jdbc.driver.OracleDriver";
        } else if (codDB.equals("odbc-prd")) {
            TABLE_NAME_QUALIFIER = "";
            DBUSERNAME = props.getProperty("userL4");
            DBPASSWORD = crypt.decrypt(props.getProperty("passwordL4"));
            SERVERNAME = "LOGIX-PRD";
            CONEXAO = "ODBC (RDO)";
            CONNECTION_STRING = "DSN=s(LOGIX-PRD);User ID=s(logix);Password=;UseDSNProperties=b(true)";
            DSN = "false";
        }

        Tables tables = databaseController.getDatabase().getTables();

        for (int i = 0; i < tables.size(); i++) {

            ITable table = tables.getTable(i);

            table.setName(table.getName());
            table.setAlias(table.getAlias());

            table.setQualifiedName(TABLE_NAME_QUALIFIER + table.getName());

            //Seleciona o Banco de Dados
            PropertyBag propertyBag = new PropertyBag();
            if (Trusted != null) {
                propertyBag.put("Trusted_Connection", Trusted);
            }
            if (SERVERNAME != null) {
                propertyBag.put("Server Name", SERVERNAME);
            }
            if (CONNECTION_STRING != null) {
                propertyBag.put("Connection String", CONNECTION_STRING);
            }
            if (DATABASE_NAME != null) {
                propertyBag.put("Database Name", DATABASE_NAME);
            }
            if (CLASS_NAME != null) {
                propertyBag.put("Database Class Name", CLASS_NAME);
            }
            if (CONEXAO != null) {
                propertyBag.put("Server Type", CONEXAO);
            }
            if (URI != null) {
                propertyBag.put("URI", URI);
            }
            if (JDBC != null) {
                propertyBag.put("Use JDBC", JDBC);
            }
            if (DATABASE_DLL != null) {
                propertyBag.put("Database DLL", DATABASE_DLL);
            }
            if (DSN != null) {
                propertyBag.put("UseDSNProperties", DSN);
            }

            IConnectionInfo connectionInfo = table.getConnectionInfo();
            connectionInfo.setAttributes(propertyBag);

            connectionInfo.setUserName(DBUSERNAME);
            connectionInfo.setPassword(DBPASSWORD);
            connectionInfo.setKind(ConnectionInfoKind.SQL);

            table.setConnectionInfo(connectionInfo);

            databaseController.setTableLocation(table, tables.getTable(i));

        }

    }

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed

        this.valPedido = new BigDecimal(0);
        this.valSaldo = new BigDecimal(0);

        try {

            // Recupera datas dos campos de texto e converte
            SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

            Data datInicial = new Data();
            datInicial.setData(df.parse(txtDataInicial.getText()));

            Data datFinal = new Data();
            datFinal.setData(df.parse(txtDataFinal.getText()));

            if (sysVariaveis.getUserGrant("LIBCARREGAMENTO", "A")) {
                btnAprovar.setEnabled(true);
            } else {
                btnAprovar.setEnabled(false);
            }
            
            try {
                CarregarPedidos(datInicial, datFinal, codEmpresa);

            } catch (SQLException ex) {
                Logger.getLogger(SVEN013scrLiberacaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(SVEN013scrLiberacaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(SVEN013scrLiberacaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
            }
            pnlPedidos.repaint();
            pnlPedidos.revalidate();

        } catch (ParseException ex) {
            Logger.getLogger(SVEN013scrLiberacaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Parsing incorreto!!");
        }

        /*
         if ( sysVariaveis.getUserGrant("CONFPEDEXPED","A") ) {
         btnAprovar.setEnabled(true);
         } else {
         btnAprovar.setEnabled(false);
         }
        
         CarregarPedidos();
        
         pnlPedidos.repaint();
         pnlPedidos.revalidate();
         */
}//GEN-LAST:event_btnAtualizarActionPerformed

private void cbxMontadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxMontadosActionPerformed
    if (ctrlGroupButton.equals("cbxMontados")) {
        gbtMontados.clearSelection();
        ctrlGroupButton = " ";
    } else {
        ctrlGroupButton = "cbxMontados";
    }
}//GEN-LAST:event_cbxMontadosActionPerformed

private void btnImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirActionPerformed
    Impressora imp = new Impressora();
    imp.imprimir(textoImpressao, "SGA - EXPEDIÇÃO - CONFERÊNCIA DE PEDIDOS", 9, 56);
}//GEN-LAST:event_btnImprimirActionPerformed

private void cbxNaoMontadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxNaoMontadosActionPerformed
    if (ctrlGroupButton.equals("cbxNaoMontados")) {
        gbtMontados.clearSelection();
        ctrlGroupButton = " ";
    } else {
        ctrlGroupButton = "cbxNaoMontados";
    }
}//GEN-LAST:event_cbxNaoMontadosActionPerformed

private void cbxMoveisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxMoveisActionPerformed
    if (ctrlGroupButton.equals("cbxMoveis")) {
        gbtTipo.clearSelection();
        ctrlGroupButton = " ";
    } else {
        ctrlGroupButton = "cbxMoveis";
    }
}//GEN-LAST:event_cbxMoveisActionPerformed

private void cbxEstofadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxEstofadosActionPerformed
    if (ctrlGroupButton.equals("cbxEstofados")) {
        gbtTipo.clearSelection();
        ctrlGroupButton = " ";
    } else {
        ctrlGroupButton = "cbxEstofados";
    }
}//GEN-LAST:event_cbxEstofadosActionPerformed

    private void cbxQuebraRepresActionPerformed(java.awt.event.ActionEvent evt) {
// TODO add your handling code here:
    }

private void btnAprovarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAprovarActionPerformed
    for (int i = 0; i < pnlPedidos.getComponentCount(); i++) {
        if (pnlPedidos.getComponent(i) instanceof JCheckBox) {
            if (((JCheckBox) pnlPedidos.getComponent(i)).isSelected() && ((JCheckBox) pnlPedidos.getComponent(i)).isEnabled()) {

                // Recupera número do pedido selecionado em variável
                num_pedido = (new Integer(((JCheckBox) pnlPedidos.getComponent(i)).getName())).intValue();
                try {
                    //aprovação automatica chamado #41136 Usuario automatico (LOGIX)
                    (new tblComissaoControle()).setAprovadoFinanc(num_pedido, "LOGIX", codEmpresa);
                    (new tblComissaoControle()).setAprovadoExped(num_pedido, sysVariaveis.getUser(), (JCheckBox) pnlPedidos.getComponent(i), codEmpresa);
                } catch (SQLException ex) {
                    Logger.getLogger(SVEN013scrLiberacaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(SVEN013scrLiberacaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(SVEN013scrLiberacaoCarregamento.class.getName()).log(Level.SEVERE, null, ex);
                }

            }
        }
    }
    JOptionPane.showMessageDialog(null, "Processo Encerrado!", "Aviso!", JOptionPane.INFORMATION_MESSAGE);
}//GEN-LAST:event_btnAprovarActionPerformed

private void btnLocalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLocalizarActionPerformed
     boolean vOK = false;//GEN-LAST:event_btnLocalizarActionPerformed
        String nPedido = JOptionPane.showInputDialog(this, "Pedido N.:").toString();
        if (nPedido != null) {
            for (int i = 0; i < pnlPedidos.getComponentCount(); i++) {
                if (pnlPedidos.getComponent(i) instanceof JCheckBox) {
                    if (((JCheckBox) pnlPedidos.getComponent(i)).getName().trim().equals(nPedido.trim())) {
                        vOK = true;
                        if (((JCheckBox) pnlPedidos.getComponent(i)).isEnabled()) {
                            ((JCheckBox) pnlPedidos.getComponent(i)).setSelected(true);
                        } else {
                            JOptionPane.showMessageDialog(this, "Não foi possível selecionar este pedido, pois existem pedidos em atraso.", "Não permitido", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            }
            if (!vOK) {
                JOptionPane.showMessageDialog(this, "Não foi possível localizar o pedido", "Não Localizado", JOptionPane.ERROR_MESSAGE);
            }
        }

    }
     private void cbxLiberadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxLiberadosActionPerformed
         if (ctrlGroupButton.equals("cbxLiberados")) {
             gbtTipo.clearSelection();
             ctrlGroupButton = " ";
         } else {
             ctrlGroupButton = "cbxLiberados";
         }
     }//GEN-LAST:event_cbxLiberadosActionPerformed

     private void cbxAguardVendasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxAguardVendasActionPerformed
         if (ctrlGroupButton.equals("cbxAguardandoVendas")) {
             gbtTipo.clearSelection();
             ctrlGroupButton = " ";
         } else {
             ctrlGroupButton = "cbxAguardandoVendas";
         }
     }//GEN-LAST:event_cbxAguardVendasActionPerformed

    private void cbxApenasFastOfficeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxApenasFastOfficeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbxApenasFastOfficeActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAprovar;
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnImprimir;
    private javax.swing.JButton btnLocalizar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JCheckBox cbxAguardVendas;
    private javax.swing.JCheckBox cbxApenasFastOffice;
    private javax.swing.JCheckBox cbxApenasSuspenso;
    private javax.swing.JCheckBox cbxBloqueados;
    private javax.swing.JCheckBox cbxEstofados;
    private javax.swing.JCheckBox cbxLiberados;
    private javax.swing.JCheckBox cbxMontados;
    private javax.swing.JCheckBox cbxMoveis;
    private javax.swing.JCheckBox cbxNaoMontados;
    private javax.swing.JCheckBox cbxQuebraRepres;
    private javax.swing.ButtonGroup gbtLiberados;
    private javax.swing.ButtonGroup gbtMontados;
    private javax.swing.ButtonGroup gbtPedidos;
    private javax.swing.ButtonGroup gbtTipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblValorSaldo;
    private javax.swing.JLabel lblValorTotal;
    private javax.swing.JPanel pnlPedidos;
    private javax.swing.JTextField txtDataFinal;
    private javax.swing.JTextField txtDataInicial;
    // End of variables declaration//GEN-END:variables
}
