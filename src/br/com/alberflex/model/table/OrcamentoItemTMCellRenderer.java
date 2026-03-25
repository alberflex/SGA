package br.com.alberflex.model.table;

import br.com.alberflex.model.dto.OrcamentoItem;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JComponent;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * @author Israel Murat Corrêa
 * @since  22/10/2020
 * CellRenderer referente à classe ...model.table.OrcamentoItemTM
 */
public class OrcamentoItemTMCellRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, 
            boolean isSelected, boolean hasFocus, int row, int column) {
        
        Component compon = super.getTableCellRendererComponent(table, value,
                          isSelected, hasFocus, row, column);
        OrcamentoItemTM modelTable = (OrcamentoItemTM)table.getModel();
        int numSequencia = (int)table.getValueAt(row, modelTable.getColumnIndex(OrcamentoItemTM.Colunas.NUM_SEQUENCIA));
        OrcamentoItem itemOrc = modelTable.getItemPorSequencia(numSequencia);

        // Define cores
        compon = resetarCores(compon, table, isSelected);
        Color corFonteNaoValido = Color.RED;
        Color corFundoNaoValido = new Color(196, 140, 111);
        Color corFundoNaoValidoSelec = Color.LIGHT_GRAY;

        if (itemOrc.getItem() != null) {

            OrcamentoItemTM.Colunas colTable = OrcamentoItemTM.Colunas.values()[column];

            switch (colTable) {    
                // Define a cor de acordo com a validação do item.
                case COD_ITEM:
                    if (value != null) {
                        if (!itemOrc.getItem().isItemValido()) {
                            compon.setForeground(corFonteNaoValido);
                        }
                    } else {
                        if (isSelected) {
                            compon.setBackground(corFundoNaoValidoSelec);
                        } else {
                            compon.setBackground(corFundoNaoValido);
                        }
                    }
                    break;
                // Define a cor de acordo com a validação das grades.
                case GRADE_1:
                    compon = this.definirCoresValidacaoGrade(compon, value, isSelected, itemOrc.getItem().isValidaGrade1(), 
                            corFonteNaoValido, corFundoNaoValidoSelec, corFundoNaoValido);
                    break;
                case GRADE_2:
                    compon = this.definirCoresValidacaoGrade(compon, value, isSelected, itemOrc.getItem().isValidaGrade2(), 
                            corFonteNaoValido, corFundoNaoValidoSelec, corFundoNaoValido);
                    break;
                case GRADE_3:
                    compon = this.definirCoresValidacaoGrade(compon, value, isSelected, itemOrc.getItem().isValidaGrade3(), 
                            corFonteNaoValido, corFundoNaoValidoSelec, corFundoNaoValido);
                    break;
                case GRADE_4:
                    compon = this.definirCoresValidacaoGrade(compon, value, isSelected, itemOrc.getItem().isValidaGrade4(), 
                            corFonteNaoValido, corFundoNaoValidoSelec, corFundoNaoValido);
                    break;
                case GRADE_5:
                    compon = this.definirCoresValidacaoGrade(compon, value, isSelected, itemOrc.getItem().isValidaGrade5(), 
                            corFonteNaoValido, corFundoNaoValidoSelec, corFundoNaoValido);
                    break;
                // Define toolTipText
                case AMB:
                case AGRUP:  
                case DESC_COMP:
                    if (compon instanceof JComponent) {
                        ((JComponent)compon).setToolTipText(value == null ? null : value.toString());
                    }
                    break;    
                default:
                    break;
            }

        }

        return compon;
        
    }
    
    private Component resetarCores(Component compon, JTable table, boolean isSelected) {
        // Reseta cores
        if (isSelected) {
            compon.setBackground(table.getSelectionBackground());
            compon.setForeground(table.getSelectionForeground());
        } else {
            compon.setBackground(table.getBackground());
            compon.setForeground(table.getForeground());
        }
        return compon;
    }

    private Component definirCoresValidacaoGrade(Component compon, Object value, boolean isSelected, 
            boolean gradeValida, Color corFonteNaoValido, Color corFundoNaoValidoSelec, Color corFundoNaoValido) {

        if (!gradeValida) {
            if (value != null && !((String)value).isEmpty()) {
                compon.setForeground(corFonteNaoValido);
            } else {
                if (isSelected) {
                    compon.setBackground(corFundoNaoValidoSelec);
                } else {
                    compon.setBackground(corFundoNaoValido);
                }
            }
        }

        return compon;

    }
    
}