/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.AlbComisControleDAO;
import br.com.alberflex.model.dto.AlbComisControle;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Israel Murat Corrêa
 * @since 15/01/2020
 * @version 1.0
 */
public class ComisControleBO {
    
    private AlbComisControle comisControle;
    private String erros;

    public ComisControleBO(AlbComisControle comisControle) {
        this.comisControle = comisControle;
    }
    
    public boolean isPedidoComisAprovada() {
        
        boolean aprovado = false;
        erros = "";
        
        try {
            AlbComisControle c = new AlbComisControleDAO().getAlbComisControle(comisControle);
            aprovado = (c instanceof AlbComisControle && c.getAprovado().equals("S"));
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            erros += " - Erro(s) ao buscar dados: " + ex.getMessage() + "\n";
            Logger.getLogger(ComisControleBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return aprovado;
        
    }

    public String getErros() {
        return erros;
    }
    
}
