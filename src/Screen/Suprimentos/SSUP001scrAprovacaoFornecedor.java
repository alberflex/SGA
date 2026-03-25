/*
 * srcComisAlteraAprov.java
 *
 * Created on 5 de Março de 2007, 10:37
 */

package Screen.Suprimentos;

import API.sysVariaveis;
import Tabelas.Suprimentos.tblAlbFornecAprov;
import Tabelas.tblComisCalc;
import java.awt.Color;
import javax.swing.JCheckBox;
import javax.swing.JLabel;

/**
 *
 * @author  cmestre
 */
public class SSUP001scrAprovacaoFornecedor extends javax.swing.JInternalFrame {
    
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    public SSUP001scrAprovacaoFornecedor() {
        initComponents();
        atualizarListagem(codEmpresa);
    }        
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGrpExibicao = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txpInformacoes = new javax.swing.JTextPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SSUP001 - Aprovação de Fornecedores");
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        jButton1.setBackground(new java.awt.Color(255, 255, 255));
        jButton1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/6129_32x32.png"))); // NOI18N
        jButton1.setToolTipText("Liberar");
        jButton1.setContentAreaFilled(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(510, 10, 40, 40);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 550, 50);

        jButton2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/cad_aberto.gif"))); // NOI18N
        jButton2.setToolTipText("Liberar");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(510, 10, 40, 40);

        txpInformacoes.setEditable(false);
        txpInformacoes.setBackground(new java.awt.Color(208, 224, 246));
        txpInformacoes.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jScrollPane1.setViewportView(txpInformacoes);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(0, 230, 550, 180);

        jScrollPane2.setBackground(new java.awt.Color(208, 224, 246));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setAutoscrolls(true);
        jPanel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.setLayout(new javax.swing.BoxLayout(jPanel2, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane2.setViewportView(jPanel2);

        getContentPane().add(jScrollPane2);
        jScrollPane2.setBounds(0, 50, 550, 170);

        setBounds(10, 10, 566, 435);
    }// </editor-fold>//GEN-END:initComponents

private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
    
    int ped = 0;
    String oper = "";
    tblComisCalc calc = new tblComisCalc();
    
    for ( int i=0; i < jPanel2.getComponentCount(); i++ ) {
        if ( jPanel2.getComponent(i) instanceof  JCheckBox ) {
            if ( ((JCheckBox)jPanel2.getComponent(i)).isSelected() ) {
                ped = Integer.parseInt( ((JCheckBox)jPanel2.getComponent(i)).getName().split("_")[0].trim() );
                oper = ((JCheckBox)jPanel2.getComponent(i)).getName().split("_")[1].trim();
                calc.Aprovar(codEmpresa, ped, oper);
            }
        }
    }
    
    atualizarListagem(codEmpresa);
}//GEN-LAST:event_jButton2ActionPerformed

private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

    int codigo = 0;
    tblAlbFornecAprov tabela = new tblAlbFornecAprov();
    
    for (int i = 0; i < jPanel2.getComponentCount(); i++) {
        if (jPanel2.getComponent(i) instanceof  JCheckBox) {
            if (((JCheckBox)jPanel2.getComponent(i)).isSelected()) {                
                codigo = Integer.parseInt(((JCheckBox)jPanel2.getComponent(i)).getName().trim());
                tabela.Aprovar(codigo);
            }
        }
    }
    
    atualizarListagem(codEmpresa);
}//GEN-LAST:event_jButton1ActionPerformed
    
    // Lista os dados na tela
    private void atualizarListagem(String codEmpresa) {
        
        // Inicializa tela para amostragem das informações
        jPanel2.removeAll();
        txpInformacoes.setText(" ");        
        
        // Inicio: 1. Exibe Alteração de Cálculo
        tblAlbFornecAprov tabela = new tblAlbFornecAprov();
        tabela.Filtrar();
        tabela.Buscar();       

        JCheckBox[] chkFornecedor = new JCheckBox[tabela.getRows()];

        if (tabela.getRows() > 0) {
            for ( int i=0; i < tabela.getRows(); i++ ) {

                chkFornecedor[i] = new JCheckBox();
                chkFornecedor[i].setFont(new java.awt.Font("Verdana", 0, 10));
                chkFornecedor[i].setBackground(Color.white);
                chkFornecedor[i].setText(tabela.getInt("codigo") + " - " + tabela.getString("den_acao") + " " + tabela.getString("raz_social"));
                chkFornecedor[i].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                chkFornecedor[i].setMargin(new java.awt.Insets(0, 0, 0, 0));
                chkFornecedor[i].setName(Integer.toString(tabela.getInt("codigo")));
                chkFornecedor[i].addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        Exibir_Detalhes(evt);
                    }
                });

                jPanel2.add(chkFornecedor[i]);
                tabela.Proximo();
            }
        }
        JLabel lblBranco1 = new JLabel();
        lblBranco1.setText(" ");
        jPanel2.add(lblBranco1);
        // Fim: 1. Exibe Exibe Alteração de Cálculo
        
        // Atualiza Panel para exibir novos componentes
        jPanel2.updateUI();
        jPanel2.revalidate();
    }           
    
    private void Exibir_Detalhes(java.awt.event.ActionEvent evt) {
        
        String texto = "";
        String status = "";
        String datCadastro;
        int codigo = Integer.parseInt((evt.getActionCommand().split("-")[0]).trim());

        tblAlbFornecAprov tabela = new tblAlbFornecAprov();
        tabela.Filtrar(codigo);

        if (tabela.Buscar()) {

            if (tabela.getString("ies_ativo").equals("I")) {
                status = "Inativo";
            } else {
                status = "Ativo";
            }

            datCadastro = Integer.toString(tabela.getTimestamp("dat_cadastro").getDate()) + "/";
            datCadastro += Integer.toString(tabela.getTimestamp("dat_cadastro").getMonth() + 1) + "/";
            datCadastro += Integer.toString(tabela.getTimestamp("dat_cadastro").getYear() + 1900);

            texto += "INFORMAÇÕES SOBRE A SOLICITACAO\n\n";
            texto += "Código:           " + tabela.getString("cod_fornecedor") + "\n";
            texto += "Razão:            " + tabela.getString("raz_social") + "\n";
            texto += "Status Atual:  " + status + "\n";
            texto += "Ação:              " + tabela.getString("den_acao") + "\n";
            texto += "Data:               " + datCadastro + "\n";
            texto += "Usuário:          " + tabela.getString("cod_usuario") + "\n";

        } else {
            texto += "Dados sobre a solicitação não encontrados. \n\n";
        }
        txpInformacoes.setFont(new java.awt.Font("Verdana", 0, 10));
        txpInformacoes.setText(texto);
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup btnGrpExibicao;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextPane txpInformacoes;
    // End of variables declaration//GEN-END:variables
    
}
