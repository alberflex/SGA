/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.table;

import java.util.LinkedList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * @author Israel Murat Corrêa
 * @since  05/10/2020
 * Generic Table Model
 */
public class GenericTM extends AbstractTableModel  {

    protected final List<Object[]> dados;
    protected final String[] colunas;
    protected final Class[] tipoColunas;

    public GenericTM(String[] colunas, Class[] tipoColunas) {
        this.colunas = colunas;
        this.tipoColunas = tipoColunas;
        this.dados = new LinkedList<>();
    }
    
    @Override
    public int getRowCount() {
        return dados.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }
    
    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return tipoColunas[columnIndex];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if (columnIndex < dados.get(rowIndex).length) {
            System.out.println(columnIndex);
            return dados.get(rowIndex)[columnIndex];
        }
        return null;
    }
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if (aValue.getClass() == tipoColunas[columnIndex]) {
            dados.get(rowIndex)[columnIndex] = aValue;
            fireTableCellUpdated(rowIndex, columnIndex);
        }
    }
    
    public void addRow(Object[] aValues, int rowIndex) throws Exception {
        String erro = "";
        for (Object aValue : aValues) {
            for (int i = 0; i < getColumnCount(); i++) {
                if (aValue.getClass() != tipoColunas[i]) {
                    erro = "Dado inválido: linha " + rowIndex + ", coluna: " + i + ".\n";
                }
            }
        }
        if (erro.trim().isEmpty()) {
            dados.add(rowIndex, aValues);
            fireTableRowsInserted(rowIndex, rowIndex);
        } else {
            throw new Exception(erro);
        }
    }
    
    public void addAll(List<Object[]> dados) {
        int firstRow = this.dados.size();
        this.dados.addAll(dados);
        int lastRow = this.dados.size();
        fireTableRowsInserted(firstRow, lastRow);
    }
    
    public void removeRow(int rowIndex) {
        dados.remove(rowIndex);
        fireTableRowsDeleted(rowIndex, rowIndex);
    }
    
    public void clear() {
        dados.clear();
        fireTableDataChanged();
    }
    
    public boolean isEmpty() {
        return dados.isEmpty();
    }
    
}