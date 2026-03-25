package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbControleIntegracaoDAO;
import br.com.alberflex.model.dao.AlbGravaTabelaPrecoDAO;
import br.com.alberflex.model.dto.AlbCombinacaoTabelaDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

public class SFOR011scrLogCombinacao extends javax.swing.JInternalFrame {

    SFOR011scrCriarListaPreco telaAnterior = null;
    AlbGravaTabelaPrecoDAO dao = new AlbGravaTabelaPrecoDAO();

    public SFOR011scrLogCombinacao(SFOR011scrCriarListaPreco sFOR011scrCriarListaPreco) {

        initComponents();
        atualizartabela();
        telaAnterior = sFOR011scrCriarListaPreco;
    }

    public void atualizartabela() {

        DefaultTableModel model = (DefaultTableModel) tbGrades.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        dao.BuscaCombinacao();
        List<AlbCombinacaoTabelaDTO> ListaFOR = new LinkedList<AlbCombinacaoTabelaDTO>();
        ListaFOR = dao.BuscaCombinacao();
        for (int i = 0; i < ListaFOR.size(); i++) {
            model.addRow(new Object[]{
                ListaFOR.get(i).getId_comb().trim(),
                ListaFOR.get(i).getNome().trim(),
                ListaFOR.get(i).getData().trim(),
                ListaFOR.get(i).getQtd().trim()
            });
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbGrades = new javax.swing.JTable();
        btnGravarCombinação = new javax.swing.JButton();
        btnRemoverLinha1 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR011 - CriarListaPreco");
        setToolTipText("");
        getContentPane().setLayout(null);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);
        getContentPane().add(jPanel3);
        jPanel3.setBounds(1030, 50, 370, 70);

        jPanel5.setBackground(new java.awt.Color(208, 224, 246));
        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel5.setLayout(null);

        tbGrades.setAutoCreateRowSorter(true);
        tbGrades.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Nome", "Data", "Qtd Reg."
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbGrades.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tbGrades);
        if (tbGrades.getColumnModel().getColumnCount() > 0) {
            tbGrades.getColumnModel().getColumn(0).setMinWidth(50);
            tbGrades.getColumnModel().getColumn(0).setMaxWidth(50);
            tbGrades.getColumnModel().getColumn(1).setMinWidth(400);
            tbGrades.getColumnModel().getColumn(1).setMaxWidth(400);
            tbGrades.getColumnModel().getColumn(2).setMinWidth(100);
            tbGrades.getColumnModel().getColumn(2).setMaxWidth(120);
            tbGrades.getColumnModel().getColumn(3).setMinWidth(80);
            tbGrades.getColumnModel().getColumn(3).setMaxWidth(100);
        }

        jPanel5.add(jScrollPane1);
        jScrollPane1.setBounds(10, 10, 630, 220);

        btnGravarCombinação.setBackground(new java.awt.Color(255, 255, 255));
        btnGravarCombinação.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        btnGravarCombinação.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_forward.gif"))); // NOI18N
        btnGravarCombinação.setText("Carregar Combinação");
        btnGravarCombinação.setToolTipText("Consultar Datas Solicitadas");
        btnGravarCombinação.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnGravarCombinação.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGravarCombinaçãoActionPerformed(evt);
            }
        });
        jPanel5.add(btnGravarCombinação);
        btnGravarCombinação.setBounds(440, 230, 200, 23);

        btnRemoverLinha1.setBackground(new java.awt.Color(255, 255, 255));
        btnRemoverLinha1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        btnRemoverLinha1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/table_delete.gif"))); // NOI18N
        btnRemoverLinha1.setText("Excluir Combinação");
        btnRemoverLinha1.setToolTipText("Consultar Datas Solicitadas");
        btnRemoverLinha1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverLinha1ActionPerformed(evt);
            }
        });
        jPanel5.add(btnRemoverLinha1);
        btnRemoverLinha1.setBounds(10, 230, 180, 23);

        getContentPane().add(jPanel5);
        jPanel5.setBounds(0, 0, 650, 260);

        setBounds(0, 0, 666, 290);
    }// </editor-fold>//GEN-END:initComponents

    private void btnGravarCombinaçãoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGravarCombinaçãoActionPerformed

        if (tbGrades.getSelectedRow() == -1) {
        } else {
                List<AlbCombinacaoTabelaDTO> ListaFOR = new LinkedList<AlbCombinacaoTabelaDTO>();
        ListaFOR = dao.BuscaCombinacaoNome(tbGrades.getValueAt(tbGrades.getSelectedRow(), 0).toString());
        telaAnterior.limpar(ListaFOR);
        this.hide();
        JOptionPane.showMessageDialog(null, "Importado.");
        }
    }//GEN-LAST:event_btnGravarCombinaçãoActionPerformed

    private void btnRemoverLinha1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverLinha1ActionPerformed

        DefaultTableModel model = (DefaultTableModel) tbGrades.getModel();
        if (tbGrades.getSelectedRow() == -1) {
        } else {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Deletar esta linha?");
            if (input == 0) { // 0=yes, 1=no, 2=cancel
                if (dao.DeletarCombinacao(tbGrades.getValueAt(tbGrades.getSelectedRow(), 0).toString()).equals("OK")) {
                    JOptionPane.showMessageDialog(null, "Combinação Deletada com Sucesso.");
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao Deletar Combinação.");
                }
            }
        }
    }//GEN-LAST:event_btnRemoverLinha1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGravarCombinação;
    private javax.swing.JButton btnRemoverLinha1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbGrades;
    // End of variables declaration//GEN-END:variables
}
