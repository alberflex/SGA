/*
 * ScrConfPedidos.java 
 *
 * Created on 22 de Junho de 2006, 10:54
 */

package Screen.Vendas;


import API.sysVariaveis;
import br.com.alberflex.model.dao.ParametrosSgaDAO;
import br.com.alberflex.model.dao.RmaDAO;
import br.com.alberflex.model.dto.ParametrosSga;
import br.com.alberflex.model.dto.Rma;
import br.com.alberflex.util.PrintReportJR;
import java.awt.Color;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import util.Data; 
import br.com.alberflex.util.Impressora;

/**
 *ScrScrConfPedidosExped
 */
public class SVEN002scrAssistenciaTecnica extends javax.swing.JInternalFrame {
    
    private int num_pedido = 0; 
    private List textoImpressao = new ArrayList();
    private SVEN016scrRMADetalhes scrDet;
    private SVEN020scrRmaDialogo scrDialogo;

    // Variável utilizada para controle de data
    private int controleAtual = 0;
    private int variacao = 0;
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
    
    public SVEN002scrAssistenciaTecnica() throws ClassNotFoundException, IOException {
        initComponents();
        
        // Seta o controle atual baseado na data atual e a variação
        Data datAtual = new Data();
        datAtual.setData(new Date());
        try {
            ParametrosSga param = new ParametrosSga();
            ParametrosSgaDAO paramDAO = new ParametrosSgaDAO();
            param = paramDAO.getParametros(codEmpresa);
            this.controleAtual = (Integer.parseInt(datAtual.getAno()) * 366) + (datAtual.getMes(1) * 31) + (Integer.parseInt(datAtual.getDia()));
            this.variacao = param.getVariacaoEntrega();
            this.controleAtual = this.controleAtual - this.variacao;

            btnObservacoes.setEnabled(sysVariaveis.getUserGrant("RMA", "I"));
            btnFinalizar.setEnabled(sysVariaveis.getUserGrant("RMA", "I"));
        } catch (Exception ex) {
            Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
        }                         
        
    }
    
    private void CarregarRmas() throws SQLException, ClassNotFoundException, IOException, ParseException {
        
        Data data = new Data();
        String filtro = "";        
        pnlRmas.removeAll();
        textoImpressao.clear();
        String textoTela;        
        
        // Define filtro dos pedidos        
        if (cbxNormais.isSelected() && cbxFinalizadas.isSelected()) {
            filtro = "T";
        } else if (cbxFinalizadas.isSelected()) {
            filtro = "F";
        } else if (cbxNormais.isSelected()) {
            filtro = "N";
        }
        
        // Define a data de hoje
        Data dataHoje = new Data();
        dataHoje.setData(dataHoje.getDateSQL(dataHoje.getData(dataHoje.getLong(), "dd/MM/yyyy"), "dd/MM/yyyy"));

        // Faz a seleção de Pedidos
        if (filtro.equals("")) {        
            JOptionPane.showMessageDialog(null, "Para exibir as rmas selecione por Normais ou Finalizadas!");
        } else {


            Rma r = new Rma();
            RmaDAO rdao = new RmaDAO();
            List rmas;

            if (txbCodRepres.getText().trim().length() > 0) {
                rmas = rdao.getLista(filtro, txbCodRepres.getText(), codEmpresa);
            } else {
                rmas = rdao.getLista(filtro, codEmpresa);
            }
            
            JRadioButton[] optRma = new JRadioButton[rmas.size()];
            ButtonGroup grpRadio = new ButtonGroup();

            Date date = new Date();

            for (int i = 0; i < rmas.size(); i++) {

                r = (Rma) rmas.get(i);

                textoTela = Integer.toString(r.getNumRma()) + " - ";
                if (r.getNomCliente().trim().length() > 22) {
                    textoTela += r.getNomCliente().trim().substring(0, 22) + " - ";
                } else {
                    textoTela += r.getNomCliente().trim() + " - ";
                }
                textoTela += "Repres: " + Integer.toString(r.getCodRepres()) + " - ";
                textoTela += "Ped: " + Integer.toString(r.getNumPedido()) + " - ";
                textoTela += "Sit: " + r.getIesSituacao();

                SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

                Date dt_emissao = df.parse(r.getDatEmissao().substring(8, 10)+"/"+r.getDatEmissao().substring(5, 7)+"/"+r.getDatEmissao().substring(0, 4));

                Date dt_dez = addDias(dt_emissao, 10);
                Date dt_sete = addDias(dt_emissao, 7);
                
                optRma[i] = new JRadioButton();
                optRma[i].setFont(new java.awt.Font("Verdana", 0, 10));
                optRma[i].setBackground(Color.white);
                optRma[i].setText(textoTela);
                optRma[i].setName(Integer.toString(r.getNumRma()));

                // Dez dias da emissão do RMA
                if (date.compareTo(dt_dez) >= 0 ){
                    optRma[i].setForeground(Color.red);
                }

                // Sete dias da emissão do RMA
                if (date.compareTo(dt_sete) >= 0 && date.compareTo(dt_dez) == -1){
                    optRma[i].setForeground(Color.blue);
                }

                // Adiciona texto para impressão
                textoImpressao.add(textoTela);

                optRma[i].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                optRma[i].setMargin(new java.awt.Insets(0, 0, 0, 0));
                optRma[i].setMaximumSize(new java.awt.Dimension(450, 20));
                optRma[i].setMinimumSize(new java.awt.Dimension(30, 20));
                optRma[i].setPreferredSize(new java.awt.Dimension(30, 20));

                grpRadio.add(optRma[i]);

                pnlRmas.add(optRma[i]);
            }
        }               
    }
    
    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        gbtPedidos = new javax.swing.ButtonGroup();
        buttonGroup1 = new javax.swing.ButtonGroup();
        pmnPedidos = new javax.swing.JPopupMenu();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        pnlRmas = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        btnExibirRmas = new javax.swing.JButton();
        btnObservacoes = new javax.swing.JButton();
        cbxNormais = new javax.swing.JCheckBox();
        cbxFinalizadas = new javax.swing.JCheckBox();
        btnImprimirLista = new javax.swing.JButton();
        btnImprimirRma = new javax.swing.JButton();
        btnLocalizar = new javax.swing.JButton();
        btnFinalizar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txbCodRepres = new javax.swing.JTextField();

        pmnPedidos.setFont(new java.awt.Font("Verdana", 0, 10));

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SVEN002 - Assistência Técnica");
        setFont(new java.awt.Font("Verdana", 0, 10));
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setFont(new java.awt.Font("Verdana", 0, 10));
        jPanel2.setLayout(null);

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setAutoscrolls(true);
        jScrollPane2.setComponentPopupMenu(pmnPedidos);

        pnlRmas.setBackground(new java.awt.Color(255, 255, 255));
        pnlRmas.setFont(new java.awt.Font("Verdana", 0, 10));
        pnlRmas.setLayout(new javax.swing.BoxLayout(pnlRmas, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane2.setViewportView(pnlRmas);

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(5, 5, 500, 320);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(2, 2, 510, 330);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 511, 331);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setFont(new java.awt.Font("Verdana", 0, 10));
        jPanel4.setLayout(null);

        btnExibirRmas.setBackground(new java.awt.Color(255, 255, 255));
        btnExibirRmas.setFont(new java.awt.Font("Verdana", 0, 10));
        btnExibirRmas.setText("Exibir RMAs");
        btnExibirRmas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExibirRmasActionPerformed(evt);
            }
        });
        jPanel4.add(btnExibirRmas);
        btnExibirRmas.setBounds(10, 30, 120, 23);

        btnObservacoes.setBackground(new java.awt.Color(255, 255, 255));
        btnObservacoes.setFont(new java.awt.Font("Verdana", 0, 10));
        btnObservacoes.setText("Observações");
        btnObservacoes.setToolTipText("Aprovar Pedidos");
        btnObservacoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnObservacoesActionPerformed(evt);
            }
        });
        jPanel4.add(btnObservacoes);
        btnObservacoes.setBounds(10, 150, 120, 23);

        cbxNormais.setBackground(new java.awt.Color(208, 224, 246));
        cbxNormais.setFont(new java.awt.Font("Arial", 0, 9));
        cbxNormais.setSelected(true);
        cbxNormais.setText("normais");
        jPanel4.add(cbxNormais);
        cbxNormais.setBounds(10, 60, 120, 21);

        cbxFinalizadas.setBackground(new java.awt.Color(208, 224, 246));
        cbxFinalizadas.setFont(new java.awt.Font("Arial", 0, 9));
        cbxFinalizadas.setSelected(true);
        cbxFinalizadas.setText("finalizadas");
        jPanel4.add(cbxFinalizadas);
        cbxFinalizadas.setBounds(10, 80, 120, 21);

        btnImprimirLista.setBackground(new java.awt.Color(255, 255, 255));
        btnImprimirLista.setFont(new java.awt.Font("Verdana", 0, 10));
        btnImprimirLista.setText("Imprimir Lista");
        btnImprimirLista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirListaActionPerformed(evt);
            }
        });
        jPanel4.add(btnImprimirLista);
        btnImprimirLista.setBounds(10, 210, 120, 23);

        btnImprimirRma.setBackground(new java.awt.Color(255, 255, 255));
        btnImprimirRma.setFont(new java.awt.Font("Verdana", 0, 10));
        btnImprimirRma.setText("Imprimir RMA");
        btnImprimirRma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirRmaActionPerformed(evt);
            }
        });
        jPanel4.add(btnImprimirRma);
        btnImprimirRma.setBounds(10, 240, 120, 23);

        btnLocalizar.setBackground(new java.awt.Color(255, 255, 255));
        btnLocalizar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnLocalizar.setText("Localizar");
        btnLocalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLocalizarActionPerformed(evt);
            }
        });
        jPanel4.add(btnLocalizar);
        btnLocalizar.setBounds(10, 180, 120, 23);

        btnFinalizar.setBackground(new java.awt.Color(255, 255, 255));
        btnFinalizar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnFinalizar.setText("Finalizar");
        btnFinalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarActionPerformed(evt);
            }
        });
        jPanel4.add(btnFinalizar);
        btnFinalizar.setBounds(10, 290, 120, 23);

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setFont(new java.awt.Font("Verdana", 0, 10));
        jButton1.setText("Diálogo");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel4.add(jButton1);
        jButton1.setBounds(10, 120, 120, 23);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel1.setText("Repres:");
        jPanel4.add(jLabel1);
        jLabel1.setBounds(10, 10, 50, 14);

        txbCodRepres.setFont(new java.awt.Font("Verdana", 0, 10));
        jPanel4.add(txbCodRepres);
        txbCodRepres.setBounds(60, 7, 65, 20);

        getContentPane().add(jPanel4);
        jPanel4.setBounds(510, -2, 140, 330);

        setBounds(0, 0, 655, 368);
    }// </editor-fold>//GEN-END:initComponents

    private void btnObservacoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnObservacoesActionPerformed

        String numRma = "";

        for (int i = 0; i < pnlRmas.getComponentCount(); i++) {
            if (pnlRmas.getComponent(i) instanceof JRadioButton) {
                if (((JRadioButton)pnlRmas.getComponent(i)).isSelected()) {
                    numRma = ((JRadioButton) pnlRmas.getComponent(i)).getName();
                }
            }
        }


        if (scrDet == null || scrDet.isClosed() ) {
            if (scrDet != null) {
                if (scrDet.isClosed()) {
                    scrDet = null;
                }
            }
            //scrDet = new scrRMADetalhes(txtNumSequencia);
            scrDet = new SVEN016scrRMADetalhes();
            scrDet.filtrarExterno(numRma);
            scrDet.setVisible(true);           
            this.getParent().add(scrDet);
            scrDet.toFront();
        }

}//GEN-LAST:event_btnObservacoesActionPerformed
    
    private void btnExibirRmasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExibirRmasActionPerformed

        try {            
            CarregarRmas();
        } catch (SQLException ex) {
            Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ParseException ex) {
            Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        pnlRmas.repaint();
        pnlRmas.revalidate();
        
}//GEN-LAST:event_btnExibirRmasActionPerformed

    private void btnImprimirListaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirListaActionPerformed
    Impressora imp = new Impressora();
    imp.imprimir(textoImpressao, "SGA - VENDAS - ASSISTENCIA TECNICA", 9, 56);
}//GEN-LAST:event_btnImprimirListaActionPerformed

    private void btnImprimirRmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirRmaActionPerformed
        
        List vRmas = new ArrayList();

        // Recupera JRabioButton selecionado
        for (int i = 0; i < pnlRmas.getComponentCount(); i++) {
            if (pnlRmas.getComponent(i) instanceof JRadioButton) {
                if (((JRadioButton)pnlRmas.getComponent(i)).isSelected()) {
                    vRmas.add(new Integer(((JRadioButton)pnlRmas.getComponent(i)).getName()));
                }
            }
        }

        // Imprime os Rmas selecionados
        if (vRmas.size() > 0) {
            String numRma = "";
            for (int z = 0; z < vRmas.size(); z++) {
                numRma = Integer.toString((Integer) vRmas.get(z));
                PrintReportJR prj = new PrintReportJR();
                prj.print("L:\\Relatorio\\Jasper\\VDP0021_servico_atdo_cliente.jrxml", "scrAssistenciaTecnica", numRma);
            }            
        }
        
}//GEN-LAST:event_btnImprimirRmaActionPerformed

    private void btnLocalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLocalizarActionPerformed
        try {
            localizarRma();
        } catch (SQLException ex) {
            Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
        }
}//GEN-LAST:event_btnLocalizarActionPerformed

    private void btnFinalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarActionPerformed

        int numRma = 0;

        // Recupera JRabioButton selecionado
        for (int i = 0; i < pnlRmas.getComponentCount(); i++) {
            if (pnlRmas.getComponent(i) instanceof JRadioButton) {
                if (((JRadioButton)pnlRmas.getComponent(i)).isSelected()) {
                    numRma = new Integer(((JRadioButton)pnlRmas.getComponent(i)).getName());
                    try {
                        Rma r = new Rma();
                        RmaDAO rdao = new RmaDAO();
                        r.setCodEmpresa(sysVariaveis.getCodEmpresa());
                        r.setNumRma(numRma);
                        rdao.finalizar(r);
                        try {
                            CarregarRmas();
                        } catch (SQLException ex) {
                            Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
                        }  catch (ParseException ex) {
                                Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
                        }

                        pnlRmas.repaint();
                        pnlRmas.revalidate();
                    } catch (ClassNotFoundException ex) {
                        Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (IOException ex) {
                        Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (SQLException ex) {
                        Logger.getLogger(SVEN002scrAssistenciaTecnica.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }
        }
    }//GEN-LAST:event_btnFinalizarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        String numRma = "";

        for (int i = 0; i < pnlRmas.getComponentCount(); i++) {
            if (pnlRmas.getComponent(i) instanceof JRadioButton) {
                if (((JRadioButton)pnlRmas.getComponent(i)).isSelected()) {
                    numRma = ((JRadioButton) pnlRmas.getComponent(i)).getName();
                }
            }
        }


        if (scrDialogo == null || scrDialogo.isClosed() ) {
            if (scrDialogo != null) {
                if (scrDialogo.isClosed()) {
                    scrDialogo = null;
                }
            }
            //scrDet = new scrRMADetalhes(txtNumSequencia);
            scrDialogo = new SVEN020scrRmaDialogo(Integer.parseInt(numRma));
            scrDialogo.setVisible(true);
            this.getParent().add(scrDialogo);
            scrDialogo.toFront();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void localizarRma() throws SQLException {

        boolean vOK = false;

        String numRma = JOptionPane.showInputDialog(this, "RMA N.:").toString();
        
        if (numRma != null) {
            for (int i = 0; i < pnlRmas.getComponentCount(); i++) {
                if (pnlRmas.getComponent(i) instanceof JRadioButton) {

                    if (((JRadioButton)pnlRmas.getComponent(i)).getName().trim().equals(numRma.trim())) {
                        vOK = true;
                        if (((JRadioButton)pnlRmas.getComponent(i)).isEnabled()) {
                            ((JRadioButton)pnlRmas.getComponent(i)).setSelected(true);
                        } else {
                            JOptionPane.showMessageDialog(this, "Não foi possível selecionar este RMA.", "Não permitido", JOptionPane.ERROR_MESSAGE);
                        }
                    } 

                }
            }

            if (!vOK) {
                JOptionPane.showMessageDialog(this, "Não foi possível localizar o RMA!", "Não Localizado", JOptionPane.ERROR_MESSAGE);
            }

        }
    }

    public static Date addDias(Date date, int dias) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DATE, dias);

        return calendar.getTime();

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExibirRmas;
    private javax.swing.JButton btnFinalizar;
    private javax.swing.JButton btnImprimirLista;
    private javax.swing.JButton btnImprimirRma;
    private javax.swing.JButton btnLocalizar;
    private javax.swing.JButton btnObservacoes;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JCheckBox cbxFinalizadas;
    private javax.swing.JCheckBox cbxNormais;
    private javax.swing.ButtonGroup gbtPedidos;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPopupMenu pmnPedidos;
    private javax.swing.JPanel pnlRmas;
    private javax.swing.JTextField txbCodRepres;
    // End of variables declaration//GEN-END:variables
    
}
