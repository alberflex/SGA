/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import java.util.LinkedList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author fveloso
 */
public class APISMAN036ModeloTabelaComponente extends DefaultTableModel {

    //private List codItemCompon = new LinkedList();
    List<APIComponentes> codItemCompon = new LinkedList<APIComponentes>();

    @Override
    public boolean isCellEditable(int row, int column) {
        boolean[] allowEdit = new boolean[]{false, 
                                            false,
                                            true,
                                            false,
                                            false,
                                            true,
                                            true,
                                            true,
                                            true,
                                            true
        };
        return allowEdit[column];
    }
    
    
    public Object getCodItemCompon(int row) {
        return codItemCompon.get(row).getCodItemCompon();
    }
    
    public Object getCodItemComponComAcabamento(int row) {
        return codItemCompon.get(row).getCodItemCompon()+"."+codItemCompon.get(row).getAcabamento();
    }
    
    public List<APIComponentes> getCodItemCompon() {
        return codItemCompon;
    }
   
    public void addCodItemCompon(APIComponentes codItemCompon) {
        this.codItemCompon.add(codItemCompon);
    }
    
    public void removeCodItemCompon(int row) {
        this.codItemCompon.remove(row);
    }
    
    public void addRow(Object[] rowData, APIComponentes codItemCompon) {
        super.addRow(rowData);
        this.codItemCompon.add(codItemCompon);
    }
    
    public void addRow(APIComponentes codItemCompon) {
        super.addRow(new Object[]{
                    codItemCompon.getSituacao(),
                    codItemCompon.getCodItemCompon(),
                    codItemCompon.getAcabamento(),
                    codItemCompon.getQtdNecessaria(),
                    codItemCompon.getDescricao(),
                    codItemCompon.getCod_grade_1(),
                    codItemCompon.getCod_grade_2(),
                    codItemCompon.getCod_grade_3(),
                    codItemCompon.getCod_grade_4(),
                    codItemCompon.getCod_grade_5()});
        this.codItemCompon.add(codItemCompon);
    }
    
    @Override
    public Object getValueAt(int row, int column) {
        return super.getValueAt(row, column);
    }
    
    @Override
    public void removeRow(int row) {
        super.removeRow(row);
        this.codItemCompon.remove(row);
    }
    
    @Override
    public void setValueAt(Object aValue, int row, int column) {

        //Acabamento atualiza situação
        if (column == 2) {
            super.setValueAt(aValue, row, column);
            this.codItemCompon.get(row).setAcabamento((String)aValue);
            this.codItemCompon.get(row).atualizarSituacao();
            this.setValueAt(this.codItemCompon.get(row).getSituacao(), row, 0);
        }
        super.setValueAt(aValue, row, column);
    }
}
