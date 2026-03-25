/*
 * ScrConfPedidos.java
 *
 * Created on 22 de Junho de 2006, 10:54
 */
package Screen.Vendas;

import API.*;
import API.sysVariaveis;
import br.com.alberflex.model.bo.PedidoVendaAta;
import Tabelas.tblAdianteCred;
import Tabelas.tblComissaoControle;
import Tabelas.tblCondPgto;
import Tabelas.tblPedidosItens;
import br.com.alberflex.model.dao.AlbPedidoSuspMRPDAO;
import br.com.alberflex.model.dao.PedidoDAO;
import com.crystaldecisions.reports.sdk.DatabaseController;
import com.crystaldecisions.reports.sdk.ISubreportClientDocument;
import com.crystaldecisions.reports.sdk.ParameterFieldController;
import com.crystaldecisions.reports.sdk.ReportClientDocument;
import com.crystaldecisions.sdk.occa.report.data.ConnectionInfoKind;
import com.crystaldecisions.sdk.occa.report.data.IConnectionInfo;
import com.crystaldecisions.sdk.occa.report.data.ITable;
import com.crystaldecisions.sdk.occa.report.data.Tables;
import com.crystaldecisions.sdk.occa.report.lib.IStrings;
import com.crystaldecisions.sdk.occa.report.lib.PropertyBag;
import com.crystaldecisions.sdk.occa.report.lib.ReportSDKException;
import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JCheckBox;
import javax.swing.JDesktopPane;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import util.Crypt;
import util.Data;
import util.FormatarNumero;
import br.com.alberflex.util.Impressora;
import javax.swing.JFrame;

/**
 *
 * @author fveloso
 */
public class SVEN011scrConfPedidos extends javax.swing.JInternalFrame {

    //****************************************************************
    // Constantes
    private static int tamanho_nome_cliente = 25;
    private static String formato_numero_pedido = "000000";
    // Diferença de Tolerância no Financeiro (em Reais)
    private static int financeiro_tolerancia = 5;
    // Situacao do Pedido
    private boolean status;
    private int bloqueia_conferencia = 20;
    // Var armazena pedidos para impressão
    List txtImprimir = new ArrayList();
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
    // Exibe Pop-Up
    private JFrame FramePai;
    //****************************************************************

    /**
     * Creates new form ScrConfPedidos
     */
    public SVEN011scrConfPedidos() {
        initComponents();
    }

    private void CarregarPedidos(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {

        // Controla existência de Pedidos em atraso de conferência, para exibir, no máximo, 10.
        boolean atraso = false;
        int contexibe = 0;
        Data data = new Data();

        // Limpa Pedidos
        pnlPedidos.removeAll();
        lblPedDDF.setText("DDF/Antecipado: 0");
        lblPedDDP.setText("Outros Pedidos: 0");

        // Para controlar os pedidos já listados
        List ctrlpedido = new ArrayList();
        int pedDDPs = 0;
        int pedDDFs = 0;
        int atrasados = 0;
        int hoje = 0;

        // Define a data de hoje
        Data dataHoje = new Data();
        dataHoje.setData(dataHoje.getDateSQL(dataHoje.getData(dataHoje.getLong(), "dd/MM/yyyy"), "dd/MM/yyyy"));

        // Para controlar os pedidos já calculados
        tblComissaoControle ctrlcomissao = new tblComissaoControle();

        // Para listar pedidos
        tblPedidosItens pedidositens = new tblPedidosItens();
        pedidositens.setFiltraDDPAntecSinal(codEmpresa);
        pedidositens.setOrder(cbxorderpedidos.getSelectedItem().toString());

        // Controle de registros
        String txtPedido = new String();

        br.com.alberflex.model.dto.Pedido p = new br.com.alberflex.model.dto.Pedido();
        br.com.alberflex.model.dao.PedidoDAO pdao = new br.com.alberflex.model.dao.PedidoDAO();

        // Faz a seleção de Pedidos
        if (pedidositens.Buscar()) {

            // Cabeçalho de DDP
            JLabel lblDDP = new JLabel();
            lblDDP.setText("Pedidos DDP, Antecipados e Sinal");
            lblDDP.setFont(new java.awt.Font("Verdana", 0, 10));
            lblDDP.setBackground(Color.white);
            lblDDP.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
            lblDDP.setMaximumSize(new java.awt.Dimension(350, 20));
            lblDDP.setMinimumSize(new java.awt.Dimension(30, 20));
            pnlPedidos.add(lblDDP);

            JCheckBox[] rbtPedido = new JCheckBox[pedidositens.getRows()];

            for (int contreg = 0; contreg < pedidositens.getRows(); contreg++) {

                p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                p.setCodEmpresa(codEmpresa);

                data.setData(pedidositens.getTimestamp("pi.prz_entrega"));

                // Se item já foi listado pula para o próximo item
                if (!ctrlpedido.contains(pedidositens.getInt("num_pedido"))) {

                    // Adiciona no controle de lista para constar como já listado
                    ctrlpedido.add(pedidositens.getInt("num_pedido"));

                    // Verifica se pedido ainda não foi calculado
                    if (!ctrlcomissao.getCalculado(pedidositens.getInt("num_pedido"), codEmpresa)) {

                        pedDDPs++;
                        txtPedido = new FormatarNumero().getValor(new Integer(pedidositens.getInt("num_pedido")), formato_numero_pedido);
                        txtPedido += " - ";
                        if (pedidositens.getString("nom_cliente").trim().length() > tamanho_nome_cliente) {
                            txtPedido += pedidositens.getString("nom_cliente").trim().substring(0, tamanho_nome_cliente);
                        } else {
                            txtPedido += pedidositens.getString("nom_cliente").trim();
                        }

                        txtPedido += " - ";
                        // 432.000.000 = 5 dias no formato long

                        // Soma desativada para exibir data do prazo de entrega do item
                        // data.setData(data.getSomaDias(data.getDate(), 2));
                        txtPedido += (new Data()).getData(data.getLong(), "dd/MM/yyyy");
                        rbtPedido[ctrlpedido.size() - 1] = new JCheckBox();
                        rbtPedido[ctrlpedido.size() - 1].setFont(new java.awt.Font("Verdana", 0, 10));
                        rbtPedido[ctrlpedido.size() - 1].setBackground(Color.white);
                        rbtPedido[ctrlpedido.size() - 1].setText(txtPedido);
                        rbtPedido[ctrlpedido.size() - 1].setName((new Integer(pedidositens.getInt("num_pedido"))).toString());

                        // Exibe em vermelho se a data estiver vencendo.
                        if (data.getLong() <= (new Date()).getTime()) {

                            // Coloca o pedido em array para impressao
                            this.txtImprimir.add(txtPedido);

                            // Contagem de Pedidos
                            if (data.getLong() < dataHoje.getLong()) {

                                // Não conta bloqueados pelo comercial como atrasados
                                br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
                                PedidoDAO pedDAO = new PedidoDAO();
                                ped.setCodEmpresa(codEmpresa);
                                ped.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                                if (!pedDAO.isBloqueado(ped)) {
                                    atrasados++;
                                }
                            } else {
                                hoje++;
                            }

                            rbtPedido[ctrlpedido.size() - 1].setForeground(new java.awt.Color(204, 0, 0));
                            contexibe++;

                            // Registra existência de pedidos em atraso
                            if (!atraso && !sysVariaveis.getUserGrant("CONFPEDIDOS", "I") && contexibe > bloqueia_conferencia) {
                                atraso = true;
                                JOptionPane.showMessageDialog(this, "PEDIDOS ATRASADOS. Somente os pedidos em vermelho poderão ser calculados.", "ATENÇÃO!", JOptionPane.INFORMATION_MESSAGE);
                            }

                            if (atraso && !sysVariaveis.getUserGrant("CONFPEDIDOS", "I")) {
                                rbtPedido[ctrlpedido.size() - 1].setEnabled(false);
                            }

                        } else {
                            if (atraso) {
                                rbtPedido[ctrlpedido.size() - 1].setEnabled(false);
                            }
                        }

                        // Desabilita pedidos bloqueados
                        if (pedidositens.getString("ies_sit_pedido").equals("B")) {
                            rbtPedido[ctrlpedido.size() - 1].setEnabled(false);
                        }

                        // Se pedido for prioridade, exibe em negrito e com cor diferente
                        p.setCodEmpresa(codEmpresa);
                        p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                        if (pdao.isPrioritario(p)) {
                            Font font = new Font("Verdana", Font.BOLD, 12);
                            rbtPedido[ctrlpedido.size() - 1].setBackground(new java.awt.Color(190, 190, 190));
                            rbtPedido[ctrlpedido.size() - 1].setFont(font);
                        }

                        rbtPedido[ctrlpedido.size() - 1].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                        rbtPedido[ctrlpedido.size() - 1].setMargin(new java.awt.Insets(0, 0, 0, 0));
                        rbtPedido[ctrlpedido.size() - 1].setMaximumSize(new java.awt.Dimension(350, 20));
                        rbtPedido[ctrlpedido.size() - 1].setMinimumSize(new java.awt.Dimension(30, 20));
                        rbtPedido[ctrlpedido.size() - 1].setPreferredSize(new java.awt.Dimension(30, 20));
                        pnlPedidos.add(rbtPedido[ctrlpedido.size() - 1]);
                    }
                }
                pedidositens.Proximo();
            }

            lblPedDDP.setText("DDP/Antec./Sinal: " + pedDDPs);
        }

        // Processar DDFs
        // Para listar pedidos
        pedidositens.Clear();
        pedidositens.setFiltraNoDDPAntecSinal(codEmpresa);
        pedidositens.setOrder("pi.prz_entrega, num_pedido");

        // Faz a seleção de Pedidos
        if (pedidositens.Buscar()) {

            // Cabeçalho de DDF
            JLabel lblDDF = new JLabel();
            lblDDF.setText("Outros Pedidos");
            lblDDF.setFont(new java.awt.Font("Verdana", 0, 10));
            lblDDF.setBackground(Color.white);
            lblDDF.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
            lblDDF.setMaximumSize(new java.awt.Dimension(350, 20));
            lblDDF.setMinimumSize(new java.awt.Dimension(30, 20));
            pnlPedidos.add(lblDDF);

            JCheckBox[] rbtPedidoDDF = new JCheckBox[pedidositens.getRows()];

            for (int contreg = 0; contreg < pedidositens.getRows(); contreg++) {

                p.setCodEmpresa(codEmpresa);
                p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));

                data.setData(pedidositens.getTimestamp("pi.prz_entrega"));

                // Verifica se pedido já foi listado
                // Se foi, cancela o processamento deste item
                if (!ctrlpedido.contains(pedidositens.getInt("num_pedido"))) {

                    // Adiciona no controle de lista
                    ctrlpedido.add(pedidositens.getInt("num_pedido"));

                    // Verifica se pedido já foi calculado
                    // Se foi, não processa o item.
                    if (!ctrlcomissao.getCalculado(pedidositens.getInt("num_pedido"), codEmpresa)) {

                        pedDDFs++;

                        txtPedido = new FormatarNumero().getValor(new Integer(pedidositens.getInt("num_pedido")), formato_numero_pedido);
                        txtPedido += " - ";
                        if (pedidositens.getString("nom_cliente").trim().length() > tamanho_nome_cliente) {
                            txtPedido += pedidositens.getString("nom_cliente").trim().substring(0, tamanho_nome_cliente);
                        } else {
                            txtPedido += pedidositens.getString("nom_cliente").trim();
                        }
                        txtPedido += " - ";

                        // 432.000.000 = 5 dias no formato long
                        // Soma desativada para exibir data do prazo de entrega do item
                        // data.setData( data.getSomaDias(data.getDate(), 7) );
                        txtPedido += (new Data()).getData(data.getLong(), "dd/MM/yyyy");

                        rbtPedidoDDF[ctrlpedido.size() - 1] = new JCheckBox();
                        rbtPedidoDDF[ctrlpedido.size() - 1].setFont(new java.awt.Font("Verdana", 0, 10));
                        rbtPedidoDDF[ctrlpedido.size() - 1].setBackground(Color.white);
                        rbtPedidoDDF[ctrlpedido.size() - 1].setText(txtPedido);
                        rbtPedidoDDF[ctrlpedido.size() - 1].setName((new Integer(pedidositens.getInt("num_pedido"))).toString());

                        // Exibe em vermelho se a data estiver vencendo.
                        if (data.getLong() <= (new Date()).getTime()) {

                            // Coloca o pedido em array para impressao
                            this.txtImprimir.add(txtPedido);

                            // Aqui !!
                            // Contagem de Pedidos
                            if (data.getLong() < dataHoje.getLong()) {

                                // Não conta bloqueados pelo comercial como atrasados
                                br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
                                PedidoDAO pedDAO = new PedidoDAO();
                                ped.setCodEmpresa(codEmpresa);
                                ped.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                                if (!pedDAO.isBloqueado(ped)) {
                                    atrasados++;
                                }

                            } else {
                                hoje++;
                            }

                            rbtPedidoDDF[ctrlpedido.size() - 1].setForeground(new java.awt.Color(204, 0, 0));
                            contexibe++;

                            // Registra existência de pedidos em atraso
                            if (!atraso && !sysVariaveis.getUserGrant("CONFPEDIDOS", "I") && contexibe > bloqueia_conferencia) {
                                atraso = true;
                                JOptionPane.showMessageDialog(this, "PEDIDOS ATRASADOS. Somente os pedidos em vermelho poderão ser calculados.", "ATENÇÃO!", JOptionPane.INFORMATION_MESSAGE);
                            }

                            if (atraso && !sysVariaveis.getUserGrant("CONFPEDIDOS", "I")) {
                                rbtPedidoDDF[ctrlpedido.size() - 1].setEnabled(false);
                            }

                        } else {
                            if (atraso) {
                                rbtPedidoDDF[ctrlpedido.size() - 1].setEnabled(false);
                            }
                        }

                        // Desabilita pedidos bloqueados
                        if (pedidositens.getString("ies_sit_pedido").equals("B")) {
                            rbtPedidoDDF[ctrlpedido.size() - 1].setEnabled(false);
                        }

                        // Se pedido for prioridade, exibe em negrito e com cor diferente
                        p.setCodEmpresa(codEmpresa);
                        p.setNumPedido(Integer.toString(pedidositens.getInt("num_pedido")));
                        if (pdao.isPrioritario(p)) {
                            Font font = new Font("Verdana", Font.BOLD, 12);
                            rbtPedidoDDF[ctrlpedido.size() - 1].setBackground(new java.awt.Color(190, 190, 190));
                            rbtPedidoDDF[ctrlpedido.size() - 1].setFont(font);
                        }

                        rbtPedidoDDF[ctrlpedido.size() - 1].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                        rbtPedidoDDF[ctrlpedido.size() - 1].setMargin(new java.awt.Insets(0, 0, 0, 0));
                        rbtPedidoDDF[ctrlpedido.size() - 1].setMaximumSize(new java.awt.Dimension(350, 20));
                        rbtPedidoDDF[ctrlpedido.size() - 1].setMinimumSize(new java.awt.Dimension(30, 20));
                        rbtPedidoDDF[ctrlpedido.size() - 1].setPreferredSize(new java.awt.Dimension(30, 20));

                        pnlPedidos.add(rbtPedidoDDF[ctrlpedido.size() - 1]);
                    }
                }
                pedidositens.Proximo();
            }

            lblPedDDF.setText("Outros Pedidos: " + pedDDFs);

        }
        lblAtrasados.setText("Atrasados: " + atrasados);
        lblHoje.setText("Venc. Hoje: " + hoje);

        if (atrasados > 0 && hoje > 0) {
            JOptionPane.showMessageDialog(null, "Existem " + atrasados + " pedidos atrasados e\n" + hoje + " com prazo vencendo hoje.\nLimite total = " + bloqueia_conferencia + ". Sujeito a bloqueio.", "ATENÇÃO", JOptionPane.WARNING_MESSAGE);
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
        pmnPedidos = new javax.swing.JPopupMenu();
        pmiLocalizaPedido = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnlPedidos = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtHistorico = new javax.swing.JTextArea();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        lblPedDDP = new javax.swing.JLabel();
        lblPedDDF = new javax.swing.JLabel();
        lblHoje = new javax.swing.JLabel();
        lblAtrasados = new javax.swing.JLabel();
        btnAtualizar = new javax.swing.JButton();
        btnCalcular = new javax.swing.JButton();
        btnDemonstrativo = new javax.swing.JButton();
        btnAprovar = new javax.swing.JButton();
        btnImprAtrasados = new javax.swing.JButton();
        cbxorderpedidos = new javax.swing.JComboBox();

        pmnPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        pmiLocalizaPedido.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pmiLocalizaPedido.setText("Localizar Pedido");
        pmiLocalizaPedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pmiLocalizaPedidoActionPerformed(evt);
            }
        });
        pmnPedidos.add(pmiLocalizaPedido);

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SVEN011 - Conferência de Pedidos - Vendas");
        setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        getContentPane().setLayout(null);

        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.setLayout(null);

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setAutoscrolls(true);
        jScrollPane2.setComponentPopupMenu(pmnPedidos);

        pnlPedidos.setBackground(new java.awt.Color(255, 255, 255));
        pnlPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlPedidos.setLayout(new javax.swing.BoxLayout(pnlPedidos, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane2.setViewportView(pnlPedidos);

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(5, 5, 388, 208);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(2, 2, 398, 218);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel3.setLayout(null);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        txtHistorico.setBackground(new java.awt.Color(208, 224, 246));
        txtHistorico.setColumns(20);
        txtHistorico.setRows(5);
        jScrollPane1.setViewportView(txtHistorico);

        jPanel3.add(jScrollPane1);
        jScrollPane1.setBounds(5, 5, 388, 100);

        jPanel1.add(jPanel3);
        jPanel3.setBounds(2, 220, 398, 110);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel4.setLayout(null);

        jPanel5.setBackground(new java.awt.Color(208, 224, 246));
        jPanel5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel5.setLayout(null);

        lblPedDDP.setFont(new java.awt.Font("Verdana", 0, 9)); // NOI18N
        lblPedDDP.setText("DDP/Antecipado:");
        jPanel5.add(lblPedDDP);
        lblPedDDP.setBounds(5, 10, 120, 11);

        lblPedDDF.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblPedDDF.setText("Outros:");
        jPanel5.add(lblPedDDF);
        lblPedDDF.setBounds(5, 25, 120, 14);

        lblHoje.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblHoje.setForeground(new java.awt.Color(0, 51, 255));
        lblHoje.setText("Venc. Hoje:");
        jPanel5.add(lblHoje);
        lblHoje.setBounds(5, 60, 120, 14);

        lblAtrasados.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblAtrasados.setForeground(new java.awt.Color(204, 0, 0));
        lblAtrasados.setText("Atrasados:");
        jPanel5.add(lblAtrasados);
        lblAtrasados.setBounds(5, 45, 120, 14);

        jPanel4.add(jPanel5);
        jPanel5.setBounds(5, 240, 130, 80);

        btnAtualizar.setBackground(new java.awt.Color(255, 255, 255));
        btnAtualizar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAtualizar.setText("Atualizar");
        btnAtualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizarActionPerformed(evt);
            }
        });
        jPanel4.add(btnAtualizar);
        btnAtualizar.setBounds(5, 30, 130, 23);

        btnCalcular.setBackground(new java.awt.Color(255, 255, 255));
        btnCalcular.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnCalcular.setText("Calcular");
        btnCalcular.setEnabled(false);
        btnCalcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalcularActionPerformed(evt);
            }
        });
        jPanel4.add(btnCalcular);
        btnCalcular.setBounds(5, 60, 130, 23);

        btnDemonstrativo.setBackground(new java.awt.Color(255, 255, 255));
        btnDemonstrativo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnDemonstrativo.setText("Demonstrativo");
        btnDemonstrativo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDemonstrativoActionPerformed(evt);
            }
        });
        jPanel4.add(btnDemonstrativo);
        btnDemonstrativo.setBounds(5, 100, 130, 23);

        btnAprovar.setBackground(new java.awt.Color(255, 255, 255));
        btnAprovar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAprovar.setText("Aprovar");
        btnAprovar.setToolTipText("Aprovar Pedidos");
        btnAprovar.setEnabled(false);
        btnAprovar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAprovarActionPerformed(evt);
            }
        });
        jPanel4.add(btnAprovar);
        btnAprovar.setBounds(5, 130, 130, 23);

        btnImprAtrasados.setBackground(new java.awt.Color(255, 255, 255));
        btnImprAtrasados.setFont(new java.awt.Font("Tahoma", 0, 9)); // NOI18N
        btnImprAtrasados.setText("Imprimir Atrasados");
        btnImprAtrasados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprAtrasadosActionPerformed(evt);
            }
        });
        jPanel4.add(btnImprAtrasados);
        btnImprAtrasados.setBounds(5, 170, 130, 19);

        cbxorderpedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxorderpedidos.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "num_pedido", "prz_entrega", "cod_cnd_pgto" }));
        jPanel4.add(cbxorderpedidos);
        cbxorderpedidos.setBounds(5, 7, 130, 19);

        jPanel1.add(jPanel4);
        jPanel4.setBounds(400, 2, 140, 328);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 540, 330);

        setBounds(0, 0, 551, 364);
    }// </editor-fold>//GEN-END:initComponents

private void btnImprAtrasadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprAtrasadosActionPerformed
    // Imprime os pedidos armazenados no array
    if (txtImprimir.size() > 0) {
        Impressora imp = new Impressora();
        imp.imprimir(txtImprimir);
    }
}//GEN-LAST:event_btnImprAtrasadosActionPerformed

    private void pmiLocalizaPedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pmiLocalizaPedidoActionPerformed
        boolean vOK = false;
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
    }//GEN-LAST:event_pmiLocalizaPedidoActionPerformed

    private void btnAprovarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAprovarActionPerformed

        for (int i = 0; i < pnlPedidos.getComponentCount(); i++) {
            if (pnlPedidos.getComponent(i) instanceof JCheckBox) {
                if (((JCheckBox) pnlPedidos.getComponent(i)).isSelected()) {
                    try {
                        //aprovação automatica chamado #41136 Usuario automatico (LOGIX)
                        (new tblComissaoControle()).setAprovadoFinanc((new Integer(((JCheckBox) pnlPedidos.getComponent(i)).getName())).intValue(), "LOGIX", codEmpresa);
                        (new tblComissaoControle()).setAprovado((new Integer(((JCheckBox) pnlPedidos.getComponent(i)).getName())).intValue(), sysVariaveis.getUser(), codEmpresa);
                    } catch (SQLException ex) {
                        Logger.getLogger(SVEN011scrConfPedidos.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (ClassNotFoundException ex) {
                        Logger.getLogger(SVEN011scrConfPedidos.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (IOException ex) {
                        Logger.getLogger(SVEN011scrConfPedidos.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }
        btnCalcular.setEnabled(false);
        btnAprovar.setEnabled(false);
        txtHistorico.setText("");
        JOptionPane.showMessageDialog(null, "Processo Finalizado", "Aviso!", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnAprovarActionPerformed

    private void btnDemonstrativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDemonstrativoActionPerformed

        txtHistorico.setText("");
        txtHistorico.repaint();
        List vpedidos = new ArrayList();

        for (int i = 0; i < pnlPedidos.getComponentCount(); i++) {
            if (pnlPedidos.getComponent(i) instanceof JCheckBox) {
                if (((JCheckBox) pnlPedidos.getComponent(i)).isSelected()) {
                    vpedidos.add(new Integer(((JCheckBox) pnlPedidos.getComponent(i)).getName()));
                }
            }
        }
        if (vpedidos.size() > 0) {
            Integer[] numped = new Integer[vpedidos.size()];
            for (int z = 0; z < vpedidos.size(); z++) {
                numped[z] = (Integer) vpedidos.get(z);
            }
            try {
                ReportClientDocument rcd = new ReportClientDocument();

                rcd.open("L:\\Relatorio\\Crystal\\VDP0008_Demonstrativo_de_Comissoes.rpt", 0);

                switch_tables(rcd.getDatabaseController(), sysVariaveis.getSID());

                IStrings subreportNames = rcd.getSubreportController().getSubreportNames();
                for (int i = 0; i < subreportNames.size(); i++) {
                    ISubreportClientDocument subreportClientDoc = rcd.getSubreportController().getSubreport(subreportNames.getString(i));
                    switch_tables(subreportClientDoc.getDatabaseController(), sysVariaveis.getSID());
                }

                // Parâmetros
                ParameterFieldController pfc = rcd.getDataDefController().getParameterFieldController();
                pfc.setCurrentValues("", "Pedido", numped);
                pfc.setCurrentValue("", "Versao", new Integer(0));
                pfc.setCurrentValue("", "Empresa", codEmpresa);

                new API.ReportViewerFrame(rcd);

            } catch (Exception exp) {
                exp.printStackTrace();
            }
        }
    }//GEN-LAST:event_btnDemonstrativoActionPerformed

    public static void switch_tables(DatabaseController databaseController, String codDB) throws ReportSDKException {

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
            ex.printStackTrace();
        }

        if (codDB.equals("tst")) {
            TABLE_NAME_QUALIFIER = "";
            DBUSERNAME = props.getProperty("userL4");
            DBPASSWORD = crypt.decrypt(props.getProperty("passwordL4"));
            SERVERNAME = props.getProperty("serverL4");
            CONEXAO = "JDBC (JNDI)";
            CONNECTION_STRING = "Use JDBC=b(true);Connection URL=s(jdbc:oracle:thin:@192.168.7.230:1521:tst);Database Class Name=s(oracle.jdbc.driver.OracleDriver);Server=s(192.168.7.230);User ID=s(logix);Password=;Trusted_Connection=b(false);JDBC Connection String=s(!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.230:1521:tst)";
            DATABASE_NAME = "tst";
            URI = "!oracle.jdbc.driver.OracleDriver!jdbc:oracle:thin:{userid}/{password}@192.168.7.230:1521:tst";
            JDBC = "true";
            Trusted = "false";
            CLASS_NAME = "oracle.jdbc.driver.OracleDriver";
        } else {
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

    private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalcularActionPerformed

        tblPedidosItens lgxPedido = new tblPedidosItens();
        btnAprovar.setEnabled(true);

        String texto = "";
        String mensCRE = "";
        for (int i = 0; i < pnlPedidos.getComponentCount(); i++) {
            status = true;
            if (pnlPedidos.getComponent(i) instanceof JCheckBox) {
                if (((JCheckBox) pnlPedidos.getComponent(i)).isSelected()) {
                    int nPed = (new Integer(((JCheckBox) pnlPedidos.getComponent(i)).getName())).intValue();

                    //GRAVA NA TABELA "alb_tipo_desp_repr" SE FOR O REPRESENTANTE 122 SPACE WORKS COMERCIO DE MOVEIS LTDA.
                    AlbPedidoSuspMRPDAO dao = new AlbPedidoSuspMRPDAO();
                    String codRepre = dao.consultaCodRepreDoPedido(nPed);
                    if (codRepre.equals("122")) { //122 = SPACE WORKS COMERCIO DE MOVEIS LTDA.                   
                        boolean simOUnao = true;
                        String[] options = {"Serviço", "Comissao"};
                        int selection = JOptionPane.showOptionDialog(null, "Qual é o Tipo de Despesa:", "Tipo de Despesa!", 0, 3, null, options, options[0]);
                        //serviço
                        if (selection == 0) {
                            dao.insertAlb_tipo_desp_repr(nPed, "S");
                            simOUnao = false;
                        }
                        //comissao
                        if (selection == 1) {
                            dao.insertAlb_tipo_desp_repr(nPed, "C");
                            simOUnao = false;
                        }
                        //cancelou
                        if (simOUnao) {
                            dao.insertAlb_tipo_desp_repr(nPed, "C");
                        }
                    }

                    texto += "Processando pedido " + nPed + ".\n";
                    lgxPedido.AtualizaTotal(nPed, codEmpresa);

                    // Validar Financeiro()
                    // Alterado por Vinicius - 1/09/2007
                    // Linha excluída pois será utilizada apenas na aprovação do módulo Financeiro
                    // texto += ChkFinanceiro(nPed) + "\n";
                    // Valida Finalidade do Pedido
                    texto += ChkEmissaoPedido(nPed) + "\n";

                    // Calcular comissão, se não existirem pendências
                    if (status) {
                        Comissao comissao = new Comissao();
                        boolean processada = comissao.Processa(nPed, sysVariaveis.getUser(), codEmpresa);
                        if (processada) {
                            //System.out.println("COMISSAO PROCESSA = " + processada);
                            tblComissaoControle ctrl = new tblComissaoControle();
                            texto += sysVariaveis.getErro(ctrl.getSituacao(nPed, codEmpresa)) + "\n";
                            //System.out.println("SITUACAO = " + ctrl.getSituacao(nPed, codEmpresa));
                            lgxPedido.Filtrar(nPed, codEmpresa);
                            if (lgxPedido.Buscar()) {
                                //System.out.println("PEDIDO BUSCA = " + lgxPedido.Buscar());
                                if (lgxPedido.getInt("cod_repres_adic") > 0) {
                                    //System.out.println("PEDIDO GETINT = " + lgxPedido.getInt("cod_repres_adic"));
                                    SVEN010scrComissaoDividida scrDiv = new SVEN010scrComissaoDividida();
                                    scrDiv.setTitle("Pedido " + (new Integer(nPed)).toString());
                                    scrDiv.setPedido(nPed, 1);
                                    scrDiv.setVisible(true);
                                    ((JDesktopPane) this.getParent()).add(scrDiv);
                                    scrDiv.toFront();
                                }

                                //// #48482 - icorrea - 10/05/2019
                                // Verifica a ata do pedido.
                                String numPedCli = "";
                                if (lgxPedido.getString("num_pedido_cli") != null) {
                                    //System.out.println("PEDIDO GETSTRING = " + lgxPedido.getString("num_pedido_cli"));
                                    numPedCli = lgxPedido.getString("num_pedido_cli").trim();
                                }
                                PedidoVendaAta pedAta = new PedidoVendaAta();
                                pedAta.setNumeroAta(numPedCli);
                                pedAta.consultar();
                                System.out.println("ata "+numPedCli);
                                if (pedAta.isProcessado()) {
                                    //System.out.println("PED ATA ISPROCESSADO = " + pedAta.isProcessado());
                                    SVENscrPopUpAtaPedido popUpAta = new SVENscrPopUpAtaPedido(this.FramePai, true);
                                    popUpAta.setTxtNroAta(pedAta.getNumeroAta());
                                    popUpAta.setTxaInformacao(pedAta.getTexto());
                                    popUpAta.setVisible(true);
                                }

                            }

                        } else {
                            texto += "Erro no banco de dados";
                        }
                    } else {
                        texto += "Não foi possível calcular a comissão\n";
                    }

                    // Resgata informações de bloqueio do pedido
                    try {
                        br.com.alberflex.model.dao.PedidoDAO pedDAO = new br.com.alberflex.model.dao.PedidoDAO();
                        br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
                        ped.setCodEmpresa(codEmpresa);
                        ped.setNumPedido(Integer.toString(nPed));
                        if (pedDAO.isBloqueado(ped)) {
                            texto += "Pedido Bloqueado por " + pedDAO.getMotivoBloqueio(ped) + ": " + pedDAO.getMotivoBloqueio(ped) + "\n";
                        }
                    } catch (ClassNotFoundException ex) {
                        Logger.getLogger(SVEN011scrConfPedidos.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (IOException ex) {
                        Logger.getLogger(SVEN011scrConfPedidos.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (SQLException ex) {
                        Logger.getLogger(SVEN011scrConfPedidos.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    txtHistorico.setFont(new java.awt.Font("Verdana", 1, 10));
                    txtHistorico.setText(texto);
                    txtHistorico.repaint();
                    texto += "===================================\n";
                }
            }
        }
    }//GEN-LAST:event_btnCalcularActionPerformed

    private String ChkFinanceiro(int pedido) {
        String situacao = "Condições de Pagamento - OK";
        FormatarNumero fmt = new FormatarNumero();

        // Localizando Pedido
        tblPedidosItens ped = new tblPedidosItens();
        ped.Filtrar(pedido, codEmpresa);

        if (ped.Buscar()) {
            // Localiza a Condição de Pagto.
            tblCondPgto cndpgto = new tblCondPgto();
            cndpgto.Filtrar(ped.getInt("cod_cnd_pgto"));

            if (cndpgto.Buscar()) {
                if (ped.getInt("cod_cnd_pgto") != 999) {
                    tblAdianteCred adt = new tblAdianteCred();

                    // Verifica se tem sinal
                    for (int versinal = 0; versinal < cndpgto.getRows(); versinal++) {
                        if (cndpgto.getInt("qtd_dias_sd") == 0) {
                            if (ped.getBigDecimal("vr_total").multiply(cndpgto.getBigDecimal("pct_valor_liquido").divide(new BigDecimal(100))).subtract(adt.getValor(ped.getString("cod_cliente"), ped.getInt("num_pedido"), codEmpresa)).abs().doubleValue() > (new BigDecimal(financeiro_tolerancia)).doubleValue()) {
                                situacao = "Valor de Antecipado Divergente - Valor Procurado = " + fmt.getMoeda(ped.getBigDecimal("vr_total").multiply(cndpgto.getBigDecimal("pct_valor_liquido").divide(new BigDecimal(100))));
                                status = false;
                            }
                        }
                    }
                }
            } else {
                situacao = "Não foi possível localizar a condição de pagamento do pedido.";
                status = false;
            }
        } else {
            situacao = "Não foi possível localizar o controle financeiro do pedido.";
            status = false;
        }
        return situacao;
    }

    private String ChkEmissaoPedido(int pedido) {
        String texto = "Cliente - Pessoa Jurídica com I.E. - OK";
        tblPedidosItens ped = new tblPedidosItens();
        ped.Filtrar(pedido, codEmpresa);

        if (ped.Buscar()) {

            // 000000000000009 = Tecnomadera
            if (ped.getString("num_cgc_cpf").trim().substring(12, 16).equals("0000")
                    && !ped.getString("cod_cliente").trim().equals("000000000000009")) {
                texto = "Cliente - Pessoa Física";
                //System.out.println(ped.getString("cod_cliente").trim());
                if (ped.getInt("ies_finalidade") == 2) {
                    texto += " - Finalidade OK";
                } else {
                    texto += " - Finalidade Incorreta";
                    this.status = false;
                }

            } else {

                if (ped.getString("ins_estadual") == null) {
                    texto = "Cliente - Pessoa Jurídica - I.E. não encontrada.";
                    this.status = false;
                } else {

                    if (ped.getString("ins_estadual").trim().toUpperCase().equals("ISENTO")
                            || ped.getString("ins_estadual").trim().length() == 0) {
                        texto = "Cliente - Pessoa Jurídica - ISENTO";

                        if (ped.getInt("ies_finalidade") == 2
                                || ped.getString("cod_cliente").trim().equals("000000000000009")) {
                            texto += " - Finalidade OK";
                        } else {
                            texto += " - Finalidade Incorreta";
                            this.status = false;
                        }

                    }

                }

            }
        } else {
            this.status = false;
            texto = "Pedido não encontrado para análise de emissão.";
        }
        return texto;
    }

    private void btnAtualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizarActionPerformed

        // Apaga variável de impressão
        txtImprimir.clear();

        btnAprovar.setEnabled(false);
        if (sysVariaveis.getUserGrant("CONFPEDIDOS", "A")) {
            btnCalcular.setEnabled(true);
        } else {
            btnCalcular.setEnabled(false);
        }

        txtHistorico.setText("");
        try {
            CarregarPedidos(codEmpresa);
        } catch (SQLException ex) {
            Logger.getLogger(SVEN011scrConfPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SVEN011scrConfPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SVEN011scrConfPedidos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnAtualizarActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAprovar;
    private javax.swing.JButton btnAtualizar;
    private javax.swing.JButton btnCalcular;
    private javax.swing.JButton btnDemonstrativo;
    private javax.swing.JButton btnImprAtrasados;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox cbxorderpedidos;
    private javax.swing.ButtonGroup gbtPedidos;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblAtrasados;
    private javax.swing.JLabel lblHoje;
    private javax.swing.JLabel lblPedDDF;
    private javax.swing.JLabel lblPedDDP;
    private javax.swing.JMenuItem pmiLocalizaPedido;
    private javax.swing.JPopupMenu pmnPedidos;
    private javax.swing.JPanel pnlPedidos;
    private javax.swing.JTextArea txtHistorico;
    // End of variables declaration//GEN-END:variables

    public void setFramePai(JFrame FramePai) {
        this.FramePai = FramePai;
    }

}
