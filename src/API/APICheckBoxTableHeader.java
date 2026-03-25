/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import java.awt.Component;
import java.awt.event.ItemListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author fveloso
 */
public class APICheckBoxTableHeader extends JCheckBox implements TableCellRenderer, MouseListener {

    protected APICheckBoxTableHeader rendererComponent;
    protected int column;
    protected boolean mousePressed;

    public APICheckBoxTableHeader(ItemListener itemListener) {
        setText("");
        setOpaque(true);
        rendererComponent = this;
        rendererComponent.addItemListener(itemListener);
        this.setSelected(false);
    }

    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        if (table != null) {
            JTableHeader header = table.getTableHeader();
            if (header != null) {
                header.addMouseListener(rendererComponent);
            }
        }
        setColumn(column);
        return rendererComponent;
    }

    protected void setColumn(int column) {
        this.column = column;
    }

    public int getColumn() {
        return column;
    }

    protected void handleClickEvent(MouseEvent e) {
    }

    public void mouseClicked(MouseEvent e) {
        if (mousePressed) {
            mousePressed = false;
            JTableHeader header = (JTableHeader) (e.getSource());
            JTable tableView = header.getTable();
            TableColumnModel columnModel = tableView.getColumnModel();
            int viewColumn = columnModel.getColumnIndexAtX(e.getX());
            int coluna = tableView.convertColumnIndexToModel(viewColumn);

            if (viewColumn == getColumn() && e.getClickCount() == 1 && coluna != -1) {
                doClick();
            }
        }
        ((JTableHeader) e.getSource()).repaint();
    }

    public void mousePressed(MouseEvent e) {
        mousePressed = true;
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }
}
