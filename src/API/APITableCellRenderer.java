/*
 * APITableCellRenderer.java
 *
 * Created on 14 de Setembro de 2006, 16:05
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package API;


import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import util.*;

/**
 *
 * @author fveloso
 */
public class APITableCellRenderer extends DefaultTableCellRenderer {
    JTable table;
    DefaultTableModel model;
    List colunas = new ArrayList();
    Hashtable alinhamento = new Hashtable();
    Hashtable tamanho = new Hashtable();

    /** Creates a new instance of APITableCellRenderer */
    public APITableCellRenderer() {
        this.setColunaTamanho(1, 80);
        this.setColunaTamanho(2, 340);
        this.setColunaTamanho(3, 120);
        this.setColunaTamanho(4, 120);
        this.setColunaTamanho(5, 120);
        this.setColunaTamanho(6, 30);
    }

    public void setTable( JTable table ) {
        this.table = table;
    }

    public void setModel( DefaultTableModel model ) {
        this.model = model;
    }

    public void setColunaAlinhamento( int coluna, int alinhamento ) {
        this.alinhamento.put(coluna-1, alinhamento);
    }

    public void setColunaTamanho( int coluna, int tamanho ) {
        this.tamanho.put(coluna-1, tamanho);
    }

    public void Atualizar() {
        TableColumn[] vcolunas = new TableColumn[this.model.getColumnCount()];
        for ( int z=0; z < vcolunas.length; z++ ) {
            vcolunas[z] = this.table.getColumnModel().getColumn(z);

            // Tamanho
            if ( tamanho.containsKey(z) ) {
                vcolunas[z].setPreferredWidth(((Integer)tamanho.get(z)).intValue());
            }
        }

        Data dta_entrega = new Data();
    }
}
