/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package util.logix.tabela;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author icorrea Criado em 08/02/2019 - icorrea - #47908 Utilizada na telas:
 * SVEN030, SVEN031. Editada em 22/02/2019 - icorrea.
 *
 */
public class RenderizarTabela_SVEN030_31 extends JLabel implements TableCellRenderer {

    private JTable table;
    private TableColumnModel colunaModelo;
    private int coluna;
    private final String tela;
    private JCheckBox checkBox = new JCheckBox();
    private JLabel label = new JLabel();

    public RenderizarTabela_SVEN030_31(String tela) {
        this.tela = tela;
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        Component component;
        this.table = table;
        this.coluna = column;

        if (Boolean.class.equals(table.getModel().getColumnClass(column))) {

            component = this.checkBox;
            this.checkBox.setSelected((Boolean) value);
            this.checkBox.setOpaque(true);

        } else {

            component = this.label;
            this.label.setOpaque(true);
            this.label.setText(value.toString());
            this.label.setFont(new java.awt.Font("Verdana", 0, 10));
            table.repaint();

        }

        this.ajustarTabela();

        // Colore a tela.
        if (this.tela.equals("SVEN030") ) {

            Color corFonte;
            Color AzulEscuro = new Color(57, 105, 138);
            Color CinzaClaro = new Color(243, 243, 243);

            if (row % 2 == 0) {
                component.setBackground(Color.WHITE);
            } else {
                component.setBackground(CinzaClaro);
            }

            corFonte = (Color) table.getValueAt(row, 6);
            component.setForeground(corFonte);

            if (!isSelected) {
                component.setForeground(corFonte);
            } else {
                component.setBackground(AzulEscuro);
            }

        }
                // Colore a tela.
        if ( this.tela.equals("SVEN031")) {

            Color corFonte;
            Color AzulEscuro = new Color(57, 105, 138);
            Color CinzaClaro = new Color(243, 243, 243);

            if (row % 2 == 0) {
                component.setBackground(Color.WHITE);
            } else {
                component.setBackground(CinzaClaro);
            }

            corFonte = (Color) table.getValueAt(row, 7);
            component.setForeground(corFonte);

            if (!isSelected) {
                component.setForeground(corFonte);
            } else {
                component.setBackground(AzulEscuro);
            }

        }

        return component;
    }

    private void ajustarTabela() {

        // tamanho das colunas
        this.colunaModelo = this.table.getColumnModel();

        if (this.tela.equals("SVEN030")) {

            switch (this.coluna) {
                case 0:
                    this.colunaModelo.getColumn(0).setPreferredWidth(22);
                    break;
                case 1:
                    this.colunaModelo.getColumn(1).setPreferredWidth(90);
                    break;
                case 2:
                    this.colunaModelo.getColumn(2).setPreferredWidth(275);
                    break;
                case 3:
                    this.colunaModelo.getColumn(3).setPreferredWidth(120);
                    break;
                case 4:
                    this.colunaModelo.getColumn(4).setPreferredWidth(120);
                    break;
                case 5:
                    this.colunaModelo.getColumn(5).setPreferredWidth(0);
                    this.colunaModelo.getColumn(5).setMinWidth(0);
                    this.colunaModelo.getColumn(5).setMaxWidth(0);
                    break;
                case 6:
                    this.colunaModelo.getColumn(6).setPreferredWidth(0);
                    this.colunaModelo.getColumn(6).setMinWidth(0);
                    this.colunaModelo.getColumn(6).setMaxWidth(0);
                    break;
                case 7:
                    this.colunaModelo.getColumn(7).setPreferredWidth(120);
                    break;
                case 8:
                    this.colunaModelo.getColumn(8).setPreferredWidth(60);
                    break;
                default:
                    break;
            }

            // Alinhamento das colunas
            switch (this.coluna) {
                case 2:
                    this.label.setHorizontalAlignment(LEFT);
                    break;
                default:
                    this.label.setHorizontalAlignment(CENTER);
                    break;
            }

        }

        if (this.tela.equals("SVEN031")) {

            switch (this.coluna) {
                case 0:
                    this.colunaModelo.getColumn(0).setPreferredWidth(22);
                    break;
                case 1:
                    this.colunaModelo.getColumn(1).setPreferredWidth(220);
                    break;
                case 2:
                    this.colunaModelo.getColumn(2).setPreferredWidth(352);
                    break;
                case 3:
                    this.colunaModelo.getColumn(3).setPreferredWidth(90);
                    break;
                case 4:
                    this.colunaModelo.getColumn(4).setPreferredWidth(110);
                    break;
                case 5:
                    this.colunaModelo.getColumn(5).setPreferredWidth(110);
                    break;
                case 6:
                    this.colunaModelo.getColumn(6).setPreferredWidth(110);
                    break;
                case 7:
                    this.colunaModelo.getColumn(7).setPreferredWidth(0);
                    this.colunaModelo.getColumn(7).setMinWidth(0);
                    this.colunaModelo.getColumn(7).setMaxWidth(0);
                    break;
                case 8:
                    this.colunaModelo.getColumn(8).setPreferredWidth(0);
                    this.colunaModelo.getColumn(8).setMinWidth(0);
                    this.colunaModelo.getColumn(8).setMaxWidth(0);
                    break;
                case 9:
                    // #48158 - Adicionado 08/04/2019 - icorrea
                    this.colunaModelo.getColumn(9).setPreferredWidth(60);
                    break;
                default:
                    break;
            }

            // Alinhamento das colunas
            switch (this.coluna) {
                case 2:
                    this.label.setHorizontalAlignment(LEFT);
                    break;
                case 3:
                    this.label.setHorizontalAlignment(RIGHT);
                    break;
                case 4:
                    this.label.setHorizontalAlignment(RIGHT);
                    break;
                case 5:
                    this.label.setHorizontalAlignment(RIGHT);
                    break;
                default:
                    this.label.setHorizontalAlignment(CENTER);
                    break;
            }

        }

        if (this.tela.equals("SMAN042")) {

            switch (this.coluna) {
                case 0:
                    this.colunaModelo.getColumn(0).setPreferredWidth(0);
                    this.colunaModelo.getColumn(0).setMinWidth(0);
                    this.colunaModelo.getColumn(0).setMaxWidth(0);
                    break;
                case 1:
                    this.colunaModelo.getColumn(1).setPreferredWidth(23);
                    break;
                case 2:
                    this.colunaModelo.getColumn(2).setPreferredWidth(100);
                    break;
                case 3:
                    this.colunaModelo.getColumn(3).setPreferredWidth(100);
                    break;
                case 4:
                    this.colunaModelo.getColumn(4).setPreferredWidth(50);
                    break;
                case 5:
                    this.colunaModelo.getColumn(5).setPreferredWidth(300);
                    break;
                case 6:
                    this.colunaModelo.getColumn(6).setPreferredWidth(300);
                    break;
                case 7:
                    this.colunaModelo.getColumn(7).setPreferredWidth(120);
                    break;
                default:
                    break;
            }

            // Alinhamento das colunas
            switch (this.coluna) {
                case 2:
                    this.label.setHorizontalAlignment(RIGHT);
                    break;
                case 3:
                    this.label.setHorizontalAlignment(CENTER);
                    break;
                case 4:
                    this.label.setHorizontalAlignment(CENTER);
                    break;
                case 5:
                    this.label.setHorizontalAlignment(RIGHT);
                    break;
                case 6:
                    this.label.setHorizontalAlignment(RIGHT);
                    break;
                case 7:
                    this.label.setHorizontalAlignment(CENTER);
                    break;
                default:
                    this.label.setHorizontalAlignment(CENTER);
                    break;
            }

        }

        // Cabeçalho - alinhamento e fonte.
        ((DefaultTableCellRenderer) this.table.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(SwingConstants.CENTER);
        this.table.getTableHeader()
                .setFont(new Font("Verdana", Font.BOLD, 10));

        // Seleciona linha inteira na tabela
        this.table.setCellSelectionEnabled(true);
        this.table.setColumnSelectionAllowed(false);

    }
}
