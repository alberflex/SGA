/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package util.logix.tabela;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

/**
 * @author icorrea
 * @since 06/02/2020
 * @version 1.0
 */

public class RenderJTable_Text extends JLabel implements TableCellRenderer {
    
    private boolean listraLinhas = true;
    private Color corFonte = Color.BLACK;
    private Color corFundo1 = Color.WHITE;
    private Color corFundo2 = new Color(243, 243, 243); // Cinza claro
    private Color corFundoSelecao = new Color(57, 105, 138); // Azul escuro
    
    @Override
    public Component getTableCellRendererComponent (JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        this.setOpaque(true);
        this.setFont(table.getFont());
        if (value != null) {
            this.setText(value.toString());
        } else {
            this.setText("");
        }
        this.definirCorCelula(this, isSelected, row);
        return this;
    }
    
    protected void definirCorCelula(Component component, boolean isSelected, int row) {
        if (listraLinhas) {
            if (row % 2 == 0){
                component.setBackground(corFundo1);
            } else {
                component.setBackground(corFundo2);
            }
        } else {
            component.setBackground(corFundo1);
        }
        component.setForeground(corFonte);
        if (isSelected) {
            component.setBackground(corFundoSelecao);
        }
    }

    public void setPropriedadesCores(boolean listraLinhas, Color corFonte, Color corFundo1, Color corFundo2, Color corFundoSelecao) {
        this.listraLinhas = listraLinhas;
        this.corFonte = corFonte;
        this.corFundo1 = corFundo1;
        this.corFundo2 = corFundo2; 
        this.corFundoSelecao = corFundoSelecao;
    }

    protected void setComponente(Component compon) {
        super.add(compon);
    }
    
    public boolean isListraLinhas() {
        return listraLinhas;
    }

    public void setListraLinhas(boolean listraLinhas) {
        this.listraLinhas = listraLinhas;
    }

    public Color getCorFonte() {
        return corFonte;
    }

    public void setCorFonte(Color corFonte) {
        this.corFonte = corFonte;
    }

    public Color getCorFundo1() {
        return corFundo1;
    }

    public void setCorFundo1(Color corFundo1) {
        this.corFundo1 = corFundo1;
    }

    public Color getCorFundo2() {
        return corFundo2;
    }

    public void setCorFundo2(Color corFundo2) {
        this.corFundo2 = corFundo2;
    }

    public Color getCorFundoSelecao() {
        return corFundoSelecao;
    }

    public void setCorFundoSelecao(Color corFundoSelecao) {
        this.corFundoSelecao = corFundoSelecao;
    }
    
}