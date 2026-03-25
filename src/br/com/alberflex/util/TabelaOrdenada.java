/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.util;

import java.awt.Font;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

/**
 *
 * @author fveloso
 */
public class TabelaOrdenada {

    public TabelaOrdenada(JTable tabela) {

        final JTable tab = tabela;
     
        final JTableHeader jth = tab.getTableHeader();
        jth.setFont(new Font("Verdana", Font.BOLD, 10));
        jth.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                if (tab.isEnabled()){ // |--> Implementado IF - icorrea - 22/02/2019
                    final int colIndex = jth.columnAtPoint(new Point(e.getX(), e.getY()));
                    Vector data = ((DefaultTableModel)tab.getModel()).getDataVector();

                    Collections.sort(data, new Comparator() {

                        public int compare(Object o1, Object o2) {
                            Vector v1 = (Vector) o1;
                            Vector v2 = (Vector) o2;

                            Comparable i1 = (Comparable) v1.get(colIndex);
                            Comparable i2 = (Comparable) v2.get(colIndex);
                            return i1.compareTo(i2);
                        }
                    });
                    jth.repaint();
                    jth.revalidate();
                    tab.repaint();
                    tab.revalidate();
                }
            }
        });
    }
}
