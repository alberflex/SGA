/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.dba.DataBase;
import java.awt.Component;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Gerenciamento Pedidos de Venda
 * @author Israel Murat Corrêa
 * @version 1.0
 * @since  26/04/2019 - Editado em 09/05/2019
 */
public class PedidoVenda {
    
    private Connection conexaoBanco = DataBase.getConexao();
    private PedidoDAO daoPedido;
    private Component compon;
    private int numeroPedido;
    
    public PedidoVenda() {
        try {
            daoPedido = new PedidoDAO();
        } catch (SQLException ex) {
            Logger.getLogger(PedidoVenda.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Connection getConexaoBanco() {
        return conexaoBanco;
    }

    public PedidoDAO getDaoPedido() {
        return daoPedido;
    }

    public void setCompon(Component compon) {
        this.compon = compon;
    }

    public Component getCompon() {
        return compon;
    }
    
    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }
    
}