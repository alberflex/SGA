package Screen.Vendas.Tables;

import API.sysVariaveis;
import br.com.alberflex.model.dao.MoedaDAO;
import java.math.BigDecimal;
import javax.swing.table.DefaultTableModel;
import org.apache.batik.dom.util.HashTable;
import util.FormatarNumero;

public class TabelaPrecoModel extends DefaultTableModel {

    Class[] types = new Class[]{java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class};
    boolean[] canEdit = new boolean[]{false, false, false, false, false, false, false, sysVariaveis.getUserGrant("TABPRECO", "A"), sysVariaveis.getUserGrant("TABPRECO", "A"), false};
    HashTable moeda = (new MoedaDAO()).getListaAbrev();
    private FormatarNumero fmtNumero = new FormatarNumero();

    public TabelaPrecoModel() {
        setColumnIdentifiers(new String[]{"Item", "Grade 1", "Grade 2", "Grade 3", "Grade 4", "Grade 5", "Descrição", "Moeda", "Valor", ""});
        setRowCount(0);
    }

    public Class getColumnClass(int columnIndex) {
        return types[columnIndex];
    }

    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return canEdit[columnIndex];
    }

    public Integer getCodMoeda(int row) {
        return (Integer) super.getValueAt(row, 7);
    }

    @Override
    public Object getValueAt(int row, int column) {
        if (getColumnName(column).equals("Moeda")) {
            return (String) moeda.get((Integer) super.getValueAt(row, column));
        } else {
            if (getColumnName(column).equals("Valor")) {
                return fmtNumero.getValor((BigDecimal) super.getValueAt(row, column), "#,###,##0.00");
            } else {
                return super.getValueAt(row, column);
            }
        }
    }

    public Object getValueAtReal(int row, int column) {
        if (getColumnName(column).equals("Moeda")) {
            return (String) moeda.get((Integer) super.getValueAt(row, column));
        } else {
            return super.getValueAt(row, column);
        }
    }

    @Override
    public void setValueAt(Object aValue, int row, int column) {
        if (getColumnName(column).equals("Moeda")) {
            super.setValueAt(Integer.parseInt(((String) aValue).trim()), row, column);
        } else {
            super.setValueAt((new BigDecimal((String) aValue)), row, column);
        }
    }
}
