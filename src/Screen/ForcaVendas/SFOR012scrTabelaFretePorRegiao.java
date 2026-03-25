package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dto.AlbCidades;
import br.com.alberflex.model.dto.AlbConsultaItemForcaVendaDTO;
import br.com.alberflex.model.dto.AlbRepFamiliaDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class SFOR012scrTabelaFretePorRegiao extends javax.swing.JInternalFrame {

    String orcamento = "";
    SFOR001scrConsultaOrcamento SFOR001orcamento;
    AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();

    public SFOR012scrTabelaFretePorRegiao() {
        initComponents();
        atulizarTabela();
        atulizarComboBoxCidadeBusca();
        atulizarComboBoxCidadeCadastrar();
    }

    public void CorNaLinha() {
        tbFrestes.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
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

    public void atulizarComboBoxCidadeBusca() {
        cbConsultaCidade.removeAllItems();
        List<AlbCidades> list = new LinkedList<AlbCidades>();
        list = dao.BuscaCodigosCidades(cbConsultaUF.getSelectedItem().toString());
        cbConsultaCidade.addItem("TODOS");
        for (int i = 0; i < list.size(); i++) {
            cbConsultaCidade.addItem(list.get(i).getCod_cidade().trim());
        }
    }

    public void atulizarComboBoxCidadeCadastrar() {
        cbCadastrarCidade.removeAllItems();
        List<AlbCidades> list = new LinkedList<AlbCidades>();
        list = dao.BuscaCodigosCidades(cbCadastrarUF.getSelectedItem().toString());
        cbCadastrarCidade.addItem("TODOS");
        for (int i = 0; i < list.size(); i++) {
            cbCadastrarCidade.addItem(list.get(i).getCod_cidade().trim());
        }
    }

    public void atulizarTabela() {
        DefaultTableModel model = (DefaultTableModel) tbFrestes.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        List<AlbCidades> list = new LinkedList<AlbCidades>();
        list = dao.BuscaCidades(cbConsultaEmpresa.getSelectedItem().toString(), cbConsultaUF.getSelectedItem().toString(), cbConsultaCidade.getSelectedItem().toString());
        for (int i = 0; i < list.size(); i++) {
            model.addRow(new Object[]{
                list.get(i).getCod_empresa(),
                list.get(i).getCod_uni_feder(),
                list.get(i).getCod_cidade(),
                list.get(i).getDen_cidade(),
                list.get(i).getVar_tabela()
            });
        }

    }
    //Altera o curso do mouse para Ampuleta

    public void cursorProcessando() {
        Cursor cursor = new Cursor(Cursor.WAIT_CURSOR);
        setCursor(cursor);
    }

    //Altera o curso do mouse para Seta
    public void cursorNormal() {
        Cursor cursor = new Cursor(Cursor.DEFAULT_CURSOR);
        setCursor(cursor);
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbFrestes = new javax.swing.JTable();
        excluir = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        cbConsultaEmpresa = new javax.swing.JComboBox<>();
        cbConsultaUF = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        cadastrar = new javax.swing.JButton();
        consulta = new javax.swing.JButton();
        cbConsultaCidade = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        cbCadastrarCidade = new javax.swing.JComboBox<>();
        cbCadastrarUF = new javax.swing.JComboBox<>();
        cbCadastrarEmpresa = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txFrete = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Consulta Orçamento Força de Vendas");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbFrestes.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbFrestes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Empresa", "UF", "Cod. Cidade", "Nome Cidade", "Frete"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbFrestes.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbFrestes.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tbFrestes);
        if (tbFrestes.getColumnModel().getColumnCount() > 0) {
            tbFrestes.getColumnModel().getColumn(0).setPreferredWidth(80);
            tbFrestes.getColumnModel().getColumn(1).setPreferredWidth(80);
            tbFrestes.getColumnModel().getColumn(2).setPreferredWidth(80);
            tbFrestes.getColumnModel().getColumn(3).setPreferredWidth(150);
            tbFrestes.getColumnModel().getColumn(4).setPreferredWidth(80);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 480, 390);

        excluir.setBackground(new java.awt.Color(255, 255, 255));
        excluir.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        excluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/editdelete.png"))); // NOI18N
        excluir.setText("Excluir Linha");
        excluir.setToolTipText("Consultar Datas Solicitadas");
        excluir.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        excluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                excluirActionPerformed(evt);
            }
        });
        jPanel2.add(excluir);
        excluir.setBounds(320, 400, 170, 20);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 120, 500, 430);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Empresa");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(20, 10, 70, 17);

        cbConsultaEmpresa.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        cbConsultaEmpresa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "04" }));
        cbConsultaEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbConsultaEmpresaActionPerformed(evt);
            }
        });
        jPanel3.add(cbConsultaEmpresa);
        cbConsultaEmpresa.setBounds(10, 30, 90, 30);

        cbConsultaUF.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        cbConsultaUF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TODOS", "SP", "AC", "AL", "AM", "AP", "BA", "BO", "CE", "CH", "DF", "EF", "ES", "EX", "GO", "MA", "MG", "MS", "MT", "PA", "PB", "PE", "PG", "PI", "PR", "RJ", "RN", "RO", "RR", "RS", "SC", "SE", "TO", "TW", "US", "VN", "AA", "01", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "14", "99" }));
        cbConsultaUF.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbConsultaUFItemStateChanged(evt);
            }
        });
        jPanel3.add(cbConsultaUF);
        cbConsultaUF.setBounds(110, 30, 90, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("UF");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(120, 10, 60, 17);

        cadastrar.setBackground(new java.awt.Color(255, 255, 255));
        cadastrar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cadastrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        cadastrar.setToolTipText("Consultar Datas Solicitadas");
        cadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cadastrarActionPerformed(evt);
            }
        });
        jPanel3.add(cadastrar);
        cadastrar.setBounds(450, 70, 40, 40);

        consulta.setBackground(new java.awt.Color(255, 255, 255));
        consulta.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        consulta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        consulta.setToolTipText("Consultar Datas Solicitadas");
        consulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                consultaActionPerformed(evt);
            }
        });
        jPanel3.add(consulta);
        consulta.setBounds(450, 20, 40, 40);

        cbConsultaCidade.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        cbConsultaCidade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TODOS" }));
        jPanel3.add(cbConsultaCidade);
        cbConsultaCidade.setBounds(210, 30, 230, 30);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Cidade");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(220, 10, 240, 17);

        cbCadastrarCidade.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jPanel3.add(cbCadastrarCidade);
        cbCadastrarCidade.setBounds(210, 80, 160, 30);

        cbCadastrarUF.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        cbCadastrarUF.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SP", "AC", "AL", "AM", "AP", "BA", "BO", "CE", "CH", "DF", "EF", "ES", "EX", "GO", "MA", "MG", "MS", "MT", "PA", "PB", "PE", "PG", "PI", "PR", "RJ", "RN", "RO", "RR", "RS", "SC", "SE", "TO", "TW", "US", "VN", "AA", "01", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "14", "99" }));
        cbCadastrarUF.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbCadastrarUFItemStateChanged(evt);
            }
        });
        jPanel3.add(cbCadastrarUF);
        cbCadastrarUF.setBounds(110, 80, 90, 30);

        cbCadastrarEmpresa.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        cbCadastrarEmpresa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "04" }));
        cbCadastrarEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbCadastrarEmpresaActionPerformed(evt);
            }
        });
        jPanel3.add(cbCadastrarEmpresa);
        cbCadastrarEmpresa.setBounds(10, 80, 90, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Frete");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(390, 60, 36, 20);

        txFrete.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txFrete.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txFreteKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txFreteKeyTyped(evt);
            }
        });
        jPanel3.add(txFrete);
        txFrete.setBounds(380, 80, 60, 30);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 500, 120);

        setBounds(0, 0, 516, 579);
    }// </editor-fold>//GEN-END:initComponents

    private void excluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_excluirActionPerformed
        if (tbFrestes.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
        } else {
            String estado = "";
            if (tbFrestes.getValueAt(tbFrestes.getSelectedRow(), 2) == null) {
                estado = "";
            } else {
                estado = tbFrestes.getValueAt(tbFrestes.getSelectedRow(), 2).toString();
            }
            dao.ExcluirCidadePorRegiao(tbFrestes.getValueAt(tbFrestes.getSelectedRow(), 0).toString(), tbFrestes.getValueAt(tbFrestes.getSelectedRow(), 1).toString(), estado);
            atulizarTabela();
            JOptionPane.showMessageDialog(this, "Excluido com sucesso.");
        }

    }//GEN-LAST:event_excluirActionPerformed

    private void cadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cadastrarActionPerformed

        if (txFrete.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "Representante nao existe.");
        } else {
            if (dao.ExisteCidadePorRegiao(cbCadastrarEmpresa.getSelectedItem().toString(), cbCadastrarUF.getSelectedItem().toString(), cbCadastrarCidade.getSelectedItem().toString())) {
                JOptionPane.showMessageDialog(this, "Cadastrado ja existe na tabela.");
            } else {
                dao.CadastrarCidadePorRegiao(cbCadastrarEmpresa.getSelectedItem().toString(), cbCadastrarUF.getSelectedItem().toString(), cbCadastrarCidade.getSelectedItem().toString(), txFrete.getText());
                atulizarTabela();
                JOptionPane.showMessageDialog(this, "Cadastrado com sucesso.");
            }
        }


    }//GEN-LAST:event_cadastrarActionPerformed

    private void cbConsultaEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbConsultaEmpresaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbConsultaEmpresaActionPerformed

    private void consultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_consultaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_consultaActionPerformed

    private void cbCadastrarEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbCadastrarEmpresaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbCadastrarEmpresaActionPerformed

    private void cbConsultaUFItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbConsultaUFItemStateChanged
        atulizarComboBoxCidadeBusca();
    }//GEN-LAST:event_cbConsultaUFItemStateChanged

    private void cbCadastrarUFItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbCadastrarUFItemStateChanged
        atulizarComboBoxCidadeCadastrar();
    }//GEN-LAST:event_cbCadastrarUFItemStateChanged

    private void txFreteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txFreteKeyPressed

    }//GEN-LAST:event_txFreteKeyPressed

    private void txFreteKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txFreteKeyTyped

    }//GEN-LAST:event_txFreteKeyTyped

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cadastrar;
    private javax.swing.JComboBox<String> cbCadastrarCidade;
    private javax.swing.JComboBox<String> cbCadastrarEmpresa;
    private javax.swing.JComboBox<String> cbCadastrarUF;
    private javax.swing.JComboBox<String> cbConsultaCidade;
    private javax.swing.JComboBox<String> cbConsultaEmpresa;
    private javax.swing.JComboBox<String> cbConsultaUF;
    private javax.swing.JButton consulta;
    private javax.swing.JButton excluir;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tbFrestes;
    private javax.swing.JTextField txFrete;
    // End of variables declaration//GEN-END:variables
}
