/*
 * APICellRender.java
 *
 * Created on 9 de Outubro de 2006, 10:48
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package API;

import Tabelas.tblPedidoLock;
import Tabelas.tblPedidosItens;
import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dto.Pedido;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import util.Data;

/**
 *
 * @author fveloso
 */
public class APICellRender extends DefaultTableCellRenderer {

    tblPedidoLock lock = new tblPedidoLock();
    APICellEditor editor = new APICellEditor();
    Pedido pedido = new Pedido();
    PedidoDAO pdao;
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    /** Creates a new instance of APICellRender */
    public APICellRender() {
        try {
            pdao = new PedidoDAO();
        } catch (SQLException ex) {
            Logger.getLogger(APICellRender.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        tblPedidosItens pedidos = new tblPedidosItens();
        
        this.setBackground( table.getBackground() );
        this.setForeground( table.getForeground() );
        if ( isSelected ) {
          //setBackground(table.getSelectionBackground() );
           //this.setForeground(Color.red ); //red 255,0,0  //new Color(255,153,153)vermelhor claro
           this.setBackground( new Color(255,255,153));//255,255204
        } else {
            setBackground( table.getBackground()); //table.getBackground()
        }
        this.setText(value.toString());
        this.setFont( new Font("Verdana",0,10) );

        // Data Prevista
        Data data = new Data();
        data.setData( data.getDateSQL( table.getValueAt(row, 2).toString(), "dd/MM/yyyy" ) );
        //data.setData( data.getDateSQL( table.getValueAt(row, 3).toString(), "dd/MM/yyyy" ) );
        //data.setData( data.getDateSQL( table.getValueAt(row, 4).toString(), "dd/MM/yyyy" ) );

        // data Limite
        Data data_limite = new Data();
        data_limite.setData(pedidos.getDataLimite(Integer.parseInt( table.getValueAt(row, 0).toString()), codEmpresa));

        // Data Atual
        Data data_atual = new Data();

        if ( (data.getTrunc() > data_limite.getTrunc()) || data.getTrunc() < data_atual.getTrunc() ) {
            this.setForeground( new Color(255,0,0) );
            //this.setForeground(Color.RED ); //red 255,0,0  //new Color(255,153,153)vermelhor claro
            //this.setBackground(Color.WHITE);
        }

        // Se o pedido estiver como prioritário, exibir em destaque
        try {
            pedido.setNumPedido(table.getValueAt(row, 0).toString());
                if (pdao.isPrioritario(pedido)) {
                    //this.setBackground(new Color(190, 190, 190));
                    //this.setBackground(new Color(255, 255, 204)); //amarelo
                    //this.setBackground(new Color(219, 244, 247)); //azul
                    this.setForeground(new Color(251,73,73));
                    this.setFont(new Font("Verdana", 1, 12));
                }

        } catch (SQLException ex) {
            Logger.getLogger(APICellRender.class.getName()).log(Level.SEVERE, null, ex);
        }  catch (ClassNotFoundException ex) {
            Logger.getLogger(APICellRender.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(APICellRender.class.getName()).log(Level.SEVERE, null, ex);
        }

        if ( column == 0 ) {
            this.setHorizontalAlignment(JLabel.CENTER);
        }

        if ( column == 1 ) {
            this.setHorizontalAlignment(JLabel.LEFT);
        }

        if ( column == 2 ) {
            this.setHorizontalAlignment(JLabel.CENTER);
        }
        if ( column == 3 ) {
            this.setHorizontalAlignment(JLabel.CENTER);
        }
        if ( column == 4 ) {
            this.setHorizontalAlignment(JLabel.CENTER);
        }
        if ( column == 5 ) {
            String showtexto;
            /*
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

            this.setHorizontalAlignment( JLabel.CENTER );
            JButton botao = new JButton();
            botao.setBorder(null);
            botao.setName( table.getValueAt(row, 0).toString() );
            botao.setIcon(new javax.swing.ImageIcon(getClass().getResource(imgsemaforo)));
            botao.setToolTipText(showtexto);
            botao.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {
                    btnbotaoAction(evt);
                }
            });
            botao.setBounds(0, 0, 10, 10);
            return botao;
            */
            return editor.getTableCellEditorComponent( table, value, isSelected, row, column );
        } else {
           return this;
        }
    }

    public void btnbotaoAction(java.awt.event.ActionEvent evt) {
    }
}
