/*
 * APITableModel.java
 *
 * Created on 14 de Setembro de 2006, 14:36
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package API;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

/**
 *
 * @author fveloso
 */
public class APITableModel extends DefaultTableModel {

    List vcampos = new ArrayList();
    List vcolunas = new ArrayList();

    public APITableModel() {
    }

    public void setColunas(String[] colunas) {
        vcolunas.clear();
        for ( int i=0; i<colunas.length; i++ ) {
            vcolunas.add( colunas[i] );
        }
    }

    public void setValores( List campos ) {
        vcampos = campos;
    }

    public String getColumnName(int columnIndex) {
        return (String)vcolunas.get(columnIndex);
    }

    public int getColumnCount() {
        return vcolunas.size();
    }

    public int getRowCount() {
        if ( vcolunas != null ) {
            if ( vcolunas.size() > 0 ) {
                return (vcampos.size()/vcolunas.size());
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public Object getValueAt(int rowIndex, int columnIndex) {
        return (String)vcampos.get( (((rowIndex)*vcolunas.size())+(columnIndex)));
    }

    public Class getColumnClass(int columnIndex) {
        return getValueAt(0, columnIndex).getClass();
    }

    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
    }

    public boolean isCellEditable(int rowIndex, int columnIndex) {
        if ( columnIndex == 5) {
            return true;
        }
        return false;
    }

}
