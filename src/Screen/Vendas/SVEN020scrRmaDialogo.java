package Screen.Vendas;

import API.sysVariaveis;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

public class SVEN020scrRmaDialogo extends javax.swing.JInternalFrame {

    private int numRma = 9106;
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
        
    public SVEN020scrRmaDialogo() {
        initComponents();        
    }

    public SVEN020scrRmaDialogo(int n) {
        this.numRma = n;
        initComponents();
        dialogo(this.numRma);
        lblRma.setText(Integer.toString(this.numRma));
    }                

    public void dialogo(int numRma) {
        String dialogo = "";
        Tabela tabela = new Tabela();
        tabela.setCampos(new String[] {
            "obs.num_sequencia",
            "to_char(obs.dat_registro, 'dd/mm/yyyy') as dat_pergunta",
            "obs.den_observacao as pergunta",
            "obs.ies_questiona",
            "to_char(Nvl(res.dat_registro, SYSDATE), 'dd/mm/yyyy') as dat_resposta",
            "Decode(obs.ies_questiona, 'N', 'Resposta não necessária', 'S', Nvl(res.den_observacao, 'Aguardando Resposta')) as resposta"

        });
        tabela.setTipos(new String []{
            tabela.STRING,
            tabela.STRING,
            tabela.STRING,
            tabela.STRING,
            tabela.STRING,
            tabela.STRING
        });
        tabela.setTabelas("alb_rma_obs obs, alb_rma_obs_resp res");
        tabela.setWhere(
            "          obs.cod_empresa = res.cod_empresa(+) " +
            " AND      obs.num_rma = res.num_rma(+) " +
            " AND      obs.num_sequencia = res.num_seq_obs(+) " +
            " AND      obs.num_rma = ? " +
            " and      obs.cod_empresa = ? "
        );
        tabela.setOrder("obs.num_rma, obs.num_sequencia");
        tabela.setVarchar2CharSID(sysVariaveis.getSID());              

        List param = new ArrayList();
        param.add(numRma);
        param.add(codEmpresa);
        tabela.setParam(param);

        if (tabela.Buscar()) {
            for (int i = 1; i <= tabela.getRows(); i++) {                
                dialogo = "";
                dialogo += tabela.getString("num_sequencia") + " ----------------------------------------------------------------------------------------------------\n\n";
                dialogo += tabela.getString("dat_pergunta") + " - Observação: \n";
                dialogo += tabela.getString("pergunta") + "\n\n";
                dialogo += tabela.getString("dat_resposta") + " - Resposta: \n";
                dialogo += tabela.getString("resposta") + "\n\n";
                txaDialogo.setBackground(Color.white);
                txaDialogo.setText(txaDialogo.getText() + dialogo);
                tabela.Proximo();
            }
        }

    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblRma = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txaDialogo = new javax.swing.JTextArea();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SVEN020 - Diálogo da Rma");
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 10));
        jLabel1.setText("RMA:");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(20, 20, 40, 20);

        lblRma.setFont(new java.awt.Font("Verdana", 0, 10));
        jPanel1.add(lblRma);
        lblRma.setBounds(60, 20, 400, 20);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 470, 50);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        txaDialogo.setColumns(20);
        txaDialogo.setEditable(false);
        txaDialogo.setRows(5);
        jScrollPane1.setViewportView(txaDialogo);

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(10, 10, 450, 310);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 50, 470, 330);

        setBounds(10, 10, 481, 415);
    }// </editor-fold>//GEN-END:initComponents
            
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblRma;
    private javax.swing.JTextArea txaDialogo;
    // End of variables declaration//GEN-END:variables
    
}
