/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package util.logix.tabela;

import javax.swing.table.DefaultTableModel;

/**
 * Constrói tabelas usando DefaultTableModel.
 * @author icorrea
 * @since 06/11/2017 
 * @version 3.0
 * @update 08/11/2017 - icorrea
 * @update 31/01/2020 - icorrea
 */

public abstract class ModeloJTableDTM extends DefaultTableModel {
    
    private final String[] nomesColunas;
    private final Class[] tiposColunas;
    private final boolean[] editarColunas;
    
    public ModeloJTableDTM(String[] nomesColunas, Class[] tiposColunas, boolean[] editarColunas){
        this.nomesColunas = nomesColunas;
        this.tiposColunas = tiposColunas;
        this.editarColunas = editarColunas;
        super.setColumnIdentifiers(this.nomesColunas);
        super.setRowCount(0);
    }
    
    @Override
    public abstract void setValueAt(Object obj, int linha, int coluna);
    
    public void setValorCelula(Object obj, int linha, int coluna) {
        super.setValueAt(obj, linha, coluna);
    }
    
    @Override
    public Class getColumnClass(int coluna) {
        return this.tiposColunas[coluna];
    }
    
    public void setColumnClass(Class tipoColuna, int coluna){
        this.tiposColunas[coluna] = tipoColuna;
    }

    @Override
    public boolean isCellEditable(int linha, int coluna) {
        return this.editarColunas[coluna];
    }
    
    @Override
    public Object getValueAt(int linha, int coluna) {
        return super.getValueAt(linha, coluna);
    }
    
    public void setColunaEditavel(int coluna){
        this.editarColunas[coluna] = true;
    }
    
    public void setColunaNaoEditavel(int coluna){
        this.editarColunas[coluna] = false;
    }
    
}