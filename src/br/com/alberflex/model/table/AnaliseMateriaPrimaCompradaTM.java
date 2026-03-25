package br.com.alberflex.model.table;

import br.com.alberflex.model.dto.AnaliseMateriaPrimaComprada;
import br.com.alberflex.model.table.AnaliseMateriaPrimaCompradaTM.Colunas;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;

/**
 * Table Model referente à classe ...model.dto.AnaliseMateriaPrimaComprada
 * @author Israel Murat Corrêa
 * @since  04/11/2020
 */
public class AnaliseMateriaPrimaCompradaTM extends AbstractTableModel {

    protected final List<AnaliseMateriaPrimaComprada> itensAnalise;
    protected final int[] colunasEditaveis;
    
    // Enum
    public enum Colunas {
        
        NUMERO("Número", Integer.class),
        TIPO("Tipo", String.class),
        COD_ITEM("Cód. Item", String.class), 
        DESCRICAO("Descrição", String.class), 
        QTD_NECES("Qtd. Necessária", BigDecimal.class), 
        SALDO_ESTOQUE("Saldo Estoque", BigDecimal.class),
        SALDO_NECESSIDADE("Saldo Necessid.", BigDecimal.class),
        SALDO_TOTAL("Saldo Total", BigDecimal.class);
        
        private final String descricao;
        private final Class tipo;
        
        private Colunas(String descricao, Class tipo) {
            this.descricao = descricao;
            this.tipo = tipo;
        }
        
        public String getDescricao() {
            return descricao;
        }
        
        public Class getTipo() {
            return tipo;
        }
        
    }

    public AnaliseMateriaPrimaCompradaTM() {
        this.colunasEditaveis = new int[]{};
        this.itensAnalise = new LinkedList<>();
    }
    
    @Override
    public int getRowCount() {
        return itensAnalise.size();
    }

    @Override
    public int getColumnCount() {
        return Colunas.values().length;
    }
    
    @Override
    public String getColumnName(int column) {
        return Colunas.values()[column].descricao;
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return Colunas.values()[columnIndex].tipo;
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        AnaliseMateriaPrimaComprada analise = itensAnalise.get(rowIndex);
        if (analise != null) {
            switch (Colunas.values()[columnIndex]) {
                case NUMERO:
                    return analise.getNumero();
                case TIPO:
                    return analise.getBaseDados();
                case COD_ITEM:
                    return analise.getMateriaPrima().getCodItem().trim();
                case DESCRICAO:
                    return (analise.getMateriaPrima().getDenItem() == null ? "" 
                            : analise.getMateriaPrima().getDenItem().trim());
                case QTD_NECES:
                    return analise.getQtdNecessaria();
                case SALDO_ESTOQUE:
                    return analise.getSaldoEstoque();
                case SALDO_NECESSIDADE:
                    return analise.getSaldoNecessidade();
                case SALDO_TOTAL:
                    return analise.getSaldoTotal();
                default:
                    break;
            }
        }
        return null;
    }
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        if (aValue.getClass() == Colunas.values()[columnIndex].tipo) {
            AnaliseMateriaPrimaComprada analise = itensAnalise.get(rowIndex);
            switch (Colunas.values()[columnIndex]) {
                
            }
            fireTableCellUpdated(rowIndex, columnIndex);
        } else {
            JOptionPane.showMessageDialog(null, "Dado inválido!", "Erro!", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        for (int i : colunasEditaveis) {
            if (columnIndex == i) {
                return true;
            }
        }
        return false;
    }
    
    public void addItemAnalise(AnaliseMateriaPrimaComprada analise, int rowIndex) throws Exception {
        itensAnalise.add(rowIndex, analise);
        fireTableRowsInserted(rowIndex, rowIndex);
    }
    
    public void addAll(List<AnaliseMateriaPrimaComprada> itensAnalise) {
        int firstRow = this.itensAnalise.size();
        this.itensAnalise.addAll(itensAnalise);
        int lastRow = this.itensAnalise.size();
        fireTableRowsInserted(firstRow, lastRow);
    }
    
    public AnaliseMateriaPrimaComprada getItemAnalise(int rowIndex) {
        return itensAnalise.get(rowIndex);
    }
    
    public List<AnaliseMateriaPrimaComprada> getItensAnalise() {
        return itensAnalise;
    }
    
    public void removeOrcamentoItem(int rowIndex) {
        itensAnalise.remove(rowIndex);
        fireTableRowsDeleted(rowIndex, rowIndex);
    }
    
    public void clear() {
        itensAnalise.clear();
        fireTableDataChanged();
    }
    
    public boolean isEmpty() {
        return itensAnalise.isEmpty();
    }
    
}