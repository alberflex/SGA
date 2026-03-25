package br.com.alberflex.model.table;

import br.com.alberflex.model.bo.ItemProdutoBO;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.OrcamentoItem;
import br.com.alberflex.model.enumeracao.Grades;
import br.com.alberflex.model.table.OrcamentoItemTM.Colunas;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;

/**
 * @author Israel Murat Corrêa
 * @since  14/10/2020
 * Table Model referente à classe ...model.dto.OrcamentoItem
 */
public class OrcamentoItemTM extends AbstractTableModel {

    protected final List<OrcamentoItem> itensOrcamento;
    protected final int[] colunasEditaveis;
    
    // Enum
    public enum Colunas {
        
        AMB("Ambiente", String.class), 
        AGRUP("Agrupamento", String.class), 
        QTD("Qtd.", BigDecimal.class), 
        NUM_SEQUENCIA("Núm. Seq.", int.class),
        COD_ITEM("Cód. Item", String.class), 
        GRADE_1("Grade 1", String.class), 
        GRADE_2("Grade 2", String.class), 
        GRADE_3("Grade 3", String.class),
        GRADE_4("Grade 4", String.class), 
        GRADE_5("Grade 5", String.class), 
        DESC_COMP("Descrição completa", String.class), 
        VAL_UNIT("$ Unitário", BigDecimal.class), 
        VAL_TOT("$ Total", BigDecimal.class);
        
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

    public OrcamentoItemTM() {
        this.colunasEditaveis = new int[] {
            getColumnIndex(Colunas.VAL_UNIT)
        };
        itensOrcamento = new LinkedList<>();
    }
    
    @Override
    public int getRowCount() {
        return itensOrcamento.size();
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
    
    public final int getColumnIndex(Colunas coluna) {
        switch (coluna) {
            case AMB:
                return Colunas.AMB.ordinal();
            case AGRUP:
                return Colunas.AGRUP.ordinal();
            case QTD:
                return Colunas.QTD.ordinal();
            case NUM_SEQUENCIA:
                return Colunas.NUM_SEQUENCIA.ordinal();
            case COD_ITEM:
                return Colunas.COD_ITEM.ordinal();
            case GRADE_1:
                return Colunas.GRADE_1.ordinal();
            case GRADE_2:
                return Colunas.GRADE_2.ordinal();
            case GRADE_3:
                return Colunas.GRADE_3.ordinal();
            case GRADE_4:
                return Colunas.GRADE_4.ordinal();
            case GRADE_5:
                return Colunas.GRADE_5.ordinal();
            case DESC_COMP:
                return Colunas.DESC_COMP.ordinal();
            case VAL_UNIT:
                return Colunas.VAL_UNIT.ordinal();
            case VAL_TOT:
                return Colunas.VAL_TOT.ordinal();
            default:
                break;
        }
        return -1;
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        OrcamentoItem itemOrc = itensOrcamento.get(rowIndex);
        if (itemOrc != null) {
            switch (Colunas.values()[columnIndex]) {
                case AMB:
                    if (itemOrc.getAmbiente() != null) {
                        return itemOrc.getAmbiente().getNomeAmbiente();
                    }
                    break;
                case AGRUP:
                    if (itemOrc.getAgrupamento() != null) {
                        return itemOrc.getAgrupamento().getDescricaoAgrup();
                    }
                    break;
                case QTD:
                    return itemOrc.getQtdItem();
                case NUM_SEQUENCIA:
                    return itemOrc.getNumSequencia();
                case COD_ITEM:
                    return itemOrc.getItem().getCodItem();
                case GRADE_1:
                    if (itemOrc.getItem() != null && itemOrc.getItem().getGrade1() != null) {
                        return itemOrc.getItem().getGrade1().getCodGrade();
                    }
                    break;
                case GRADE_2:
                    if (itemOrc.getItem() != null && itemOrc.getItem().getGrade2() != null) {
                        return itemOrc.getItem().getGrade2().getCodGrade();
                    }
                    break;
                case GRADE_3:
                    if (itemOrc.getItem() != null && itemOrc.getItem().getGrade3() != null) {
                        return itemOrc.getItem().getGrade3().getCodGrade();
                    }
                    break;
                case GRADE_4:
                    if (itemOrc.getItem() != null && itemOrc.getItem().getGrade4() != null) {
                        return itemOrc.getItem().getGrade4().getCodGrade();
                    }
                    break;
                case GRADE_5:
                    if (itemOrc.getItem() != null && itemOrc.getItem().getGrade5() != null) {
                        return itemOrc.getItem().getGrade5().getCodGrade();
                    }
                    break;
                case DESC_COMP:
                    if (itemOrc.getItem() != null) {
                        return itemOrc.getItem().getDescricaoCompleta();
                    }
                    break;
                case VAL_UNIT:
                    return itemOrc.getPrecoUnit();
                case VAL_TOT:
                    if (itemOrc.getQtdItem() != null && itemOrc.getPrecoUnit() != null) {
                        return itemOrc.getPrecoUnit().multiply(itemOrc.getQtdItem());
                    }
                    break;
                default:
                    break;
            }
        }
        return null;
    }
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        
        if (aValue.getClass() == Colunas.values()[columnIndex].tipo) {
            OrcamentoItem item = itensOrcamento.get(rowIndex);
            ItemProdutoBO boItemProd = new ItemProdutoBO();
            
            // Grades: atribui dado na entidade e verifica se a grade é válida
            if (columnIndex == Colunas.GRADE_1.ordinal()) {
                if (item.getItem().getGrade1() == null) item.getItem().setGrade1(new AlbGrade(item.getEmpresa()));
                item.getItem().getGrade1().setCodGrade(aValue.toString().trim());
                boItemProd.validarGrade(item.getItem(), Grades.GRADE_1);
            } else if (columnIndex == Colunas.GRADE_2.ordinal()) {
                if (item.getItem().getGrade2() == null) item.getItem().setGrade2(new AlbGrade(item.getEmpresa()));
                item.getItem().getGrade2().setCodGrade(aValue.toString().trim());
                boItemProd.validarGrade(item.getItem(), Grades.GRADE_2);
            } else if (columnIndex == Colunas.GRADE_3.ordinal()) {
                if (item.getItem().getGrade3() == null) item.getItem().setGrade3(new AlbGrade(item.getEmpresa()));
                item.getItem().getGrade3().setCodGrade(aValue.toString().trim());
                boItemProd.validarGrade(item.getItem(), Grades.GRADE_3);
            } else if (columnIndex == Colunas.GRADE_4.ordinal()) {
                if (item.getItem().getGrade4() == null) item.getItem().setGrade4(new AlbGrade(item.getEmpresa()));
                item.getItem().getGrade4().setCodGrade(aValue.toString().trim());
                boItemProd.validarGrade(item.getItem(), Grades.GRADE_4);
            } else if (columnIndex == Colunas.GRADE_5.ordinal()) {
                if (item.getItem().getGrade5() == null) item.getItem().setGrade5(new AlbGrade(item.getEmpresa()));
                item.getItem().getGrade5().setCodGrade(aValue.toString().trim());
                boItemProd.validarGrade(item.getItem(), Grades.GRADE_5);
            } else if (columnIndex == Colunas.VAL_UNIT.ordinal()) {
                item.setPrecoUnit(new BigDecimal(aValue.toString()));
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
    
    public void addItem(OrcamentoItem itemOrc) {
        int rowIndex = itensOrcamento.size();
        itensOrcamento.add(itemOrc);
        fireTableRowsInserted(rowIndex, rowIndex);
    }
    
    /* Não funciona com o TableFilter. 
    public void addAll(List<OrcamentoItem> itensOrc) {
        int firstRow = itensOrcamento.size();
        itensOrcamento.addAll(itensOrc);
        int lastRow = itensOrcamento.size();
        fireTableRowsInserted(firstRow, lastRow);
    }
    */
    
    public OrcamentoItem getSelectedRow(int rowIndex) {
        return itensOrcamento.get(rowIndex);
    }
    
    public OrcamentoItem getOrcamentoItem(int rowIndex) {
        return itensOrcamento.get(rowIndex);
    }
    
    public OrcamentoItem getItemPorSequencia(int numSequencia) {
        for (OrcamentoItem item : itensOrcamento) {
            if (item.getNumSequencia() == numSequencia) 
                return item;
        }
        return null;
    }
    
    public List<OrcamentoItem> getItensOrcamento() {
        return itensOrcamento;
    }
    
    public void removeOrcamentoItem(int rowIndex) {
        itensOrcamento.remove(rowIndex);
        fireTableRowsDeleted(rowIndex, rowIndex);
    }
    
    public void removeItemPorSequencia(int numSequencia) {
        int rowIndex = 0;
        for (OrcamentoItem item : itensOrcamento) {
            if (item.getNumSequencia() == numSequencia) {
                itensOrcamento.remove(rowIndex);
                fireTableRowsDeleted(rowIndex, rowIndex);
                break;
            }
            rowIndex++;
        }
    }
    
    public void clear() {
        itensOrcamento.clear();
        fireTableDataChanged();
    }
    
    public boolean isEmpty() {
        return itensOrcamento.isEmpty();
    }
    
    public int getUltimaSequenciaItem() {
        if (itensOrcamento.isEmpty()) {
            return 0;
        }
        return itensOrcamento.get(itensOrcamento.size() - 1).getNumSequencia();
    }
    
}
