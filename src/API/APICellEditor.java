/*
 * APICellEditor.java
 *
 * Created on 18 de Outubro de 2006, 14:16
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package API;

import Screen.Vendas.SVEN014scrPedidoLock;
import Tabelas.tblPedidoLock;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.AbstractCellEditor;
import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRootPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JViewport;
import javax.swing.table.TableCellEditor;

/**
 *
 * @author fveloso
 */
public class APICellEditor extends AbstractCellEditor
                         implements TableCellEditor,
                                    ActionListener {
    Color currentColor;
    tblPedidoLock lock = new tblPedidoLock();

    public APICellEditor() {
    }

    public void actionPerformed(ActionEvent e) {
    }

    //Implement the one CellEditor method that AbstractCellEditor doesn't.
    public Object getCellEditorValue() {
        return "1";
    }

    //Implement the one method defined by TableCellEditor.
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
  
//          table.setEnabled(true);
//          table.setFocusable(true);
//          table.setRequestFocusEnabled(true);  
//          table.getTableHeader().setReorderingAllowed(false);
        if ( column == 5 ) {
            // verifica se esta bloqueado por falta de informacao do representante
            String showtexto;
            String imgsemaforo;
            if ( lock.getStatus(Integer.parseInt( table.getValueAt(row, 0).toString() )) == 2 ) {
                showtexto = "Clique para Bloquear o Pedido";
                imgsemaforo = "/Objects/sem_vermelho.gif";
            } else {
                if ( lock.getStatus(Integer.parseInt( table.getValueAt(row, 0).toString() )) == 1 ) {
                    showtexto = "Clique para Bloquear o Pedido";
                    imgsemaforo = "/Objects/sem_amarelo.gif";
                } else {
                    showtexto = "Clique para Liberar o Pedido";
                    imgsemaforo = "/Objects/sem_verde.gif";
                }
            }

            //this.setHorizontalAlignment( JLabel.CENTER );
            JButton botao = new JButton();
            botao.setBorder(null);
            botao.setName( table.getValueAt(row, 0).toString() );
            botao.setIcon(new javax.swing.ImageIcon(getClass().getResource(imgsemaforo)));
            botao.setToolTipText(showtexto);
            botao.setContentAreaFilled(false);
            botao.setBackground(new Color(255,255,255));
            botao.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    if ( sysVariaveis.getUserGrant("LIBPED","C") ) {                       
                        SVEN014scrPedidoLock scrped = new SVEN014scrPedidoLock();
                        scrped.setPedido( Integer.parseInt( ((JButton)evt.getSource()).getName() ) );
                        scrped.setVisible(true);
                        ((JDesktopPane)((JInternalFrame)((JRootPane)((JLayeredPane)((JPanel)((JPanel)((JScrollPane)((JViewport)((JTable)((JButton)evt.getSource()).getParent()).getParent()).getParent()).getParent()).getParent()).getParent()).getParent()).getParent()).getParent()).add(scrped);
                        scrped.toFront();
                    } else {
                        JOptionPane.showMessageDialog(null, "ACESSO NÃO PERMITIDO", "ATENÇÃO!", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            });
            botao.setBounds(0, 0, 10, 10);
            return botao;
        }
        
//        if ( column == 6 ) {
//            // verifica se esta bloqueado por falta de informacao do representante
//            String showtexto;
//            String imgsemaforo;
//            if ( lock.getStatus(Integer.parseInt( table.getValueAt(row, 0).toString() )) == 2 ) {
//                showtexto = "Clique para Bloquear o Pedido";
//                imgsemaforo = "/Objects/sem_vermelho.gif";
//            } else {
//                if ( lock.getStatus(Integer.parseInt( table.getValueAt(row, 0).toString() )) == 1 ) {
//                    showtexto = "Clique para Bloquear o Pedido";
//                    imgsemaforo = "/Objects/sem_amarelo.gif";
//                } else {
//                    showtexto = "Clique para Liberar o Pedido";
//                    imgsemaforo = "/Objects/sem_verde.gif";
//                }
//            }
//
//            //this.setHorizontalAlignment( JLabel.CENTER );
//            JButton botao = new JButton();
//            botao.setBorder(null);
//            botao.setName( table.getValueAt(row, 0).toString() );
//            botao.setIcon(new javax.swing.ImageIcon(getClass().getResource(imgsemaforo)));
//            botao.setToolTipText(showtexto);
//            botao.setContentAreaFilled(false);
//            botao.setBackground(new Color(255,255,255));
//            botao.addActionListener(new java.awt.event.ActionListener() {
//                public void actionPerformed(java.awt.event.ActionEvent evt) {
//                    if ( sysVariaveis.getUserGrant("LIBPED","C") ) {
//                        SVEN014scrPedidoLock scrped = new SVEN014scrPedidoLock();// tela modal de prazo de entre
//                        scrped.setPedido( Integer.parseInt( ((JButton)evt.getSource()).getName() ) );
//                        scrped.setVisible(true);
//                        ((JDesktopPane)((JInternalFrame)((JRootPane)((JLayeredPane)((JPanel)((JPanel)((JScrollPane)((JViewport)((JTable)((JButton)evt.getSource()).getParent()).getParent()).getParent()).getParent()).getParent()).getParent()).getParent()).getParent()).getParent()).add(scrped);
//                        scrped.toFront();
//                    } else {
//                        JOptionPane.showMessageDialog(null, "ACESSO NÃO PERMITIDO", "ATENÇÃO!", JOptionPane.INFORMATION_MESSAGE);
//                    }
//                }
//            });
//            botao.setBounds(0, 0, 10, 10);
//            return botao;
//        }

        return null;
    }
}
