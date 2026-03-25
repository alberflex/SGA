/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTree;
import javax.swing.ToolTipManager;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeCellRenderer;

/**
 *
 * @author tsutilo
 */
public class APIJTreeCellRender extends JLabel implements TreeCellRenderer {

    public APIJTreeCellRender() {
    }

    public Component getTreeCellRendererComponent(JTree tree, Object value,
            boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus) {

        Object o = ((DefaultMutableTreeNode) value).getUserObject();

        if (o instanceof APIItemTree) {
            APIItemTree itemTree = (APIItemTree) o;
            setText(itemTree.getTexto());
            setIcon(itemTree.getIcone());
            String hint = "<html>";

            for (int i = 0; i < itemTree.getTextoSituacao().size(); i++) {
                hint += (String) ((APIItemTree) o).getTextoSituacao().get(i) + "<br />";
            }

            hint += "</html>";
            setToolTipText(hint);

            if (itemTree.isDestaque()) {
                this.setForeground(Color.blue);
            } else {
                this.setForeground(Color.BLACK);
            }
        } else {
            setIcon(null);
            setText("" + value);
        }

        this.setFont(new Font("Verdana", 0, 11));
        this.validate();
        return this;
    }
}
