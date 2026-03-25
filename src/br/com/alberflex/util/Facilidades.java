/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.util;

import javax.swing.JComboBox;

/**
 * @author Israel Murat Corrêa
 * @version 2.0
 * @since  21/11/2019
 * @update 12/02/2020 - icorrea
 */
public class Facilidades {
    
    public static String getIndiceComboBox(JComboBox jCbx, String separador) {
        String toReturn;
        String selecao = jCbx.getSelectedItem().toString();
        if (selecao.contains(separador)) {
            toReturn = selecao.substring(0, selecao.indexOf(separador)).trim();
        } else {
            toReturn = selecao;
        }
        return toReturn;
    }
    
    public static String arrayToString(String[] dados, String separador) {
        String toReturn = "";
        for (int i = 0; i < dados.length; i++) {
            toReturn += dados[i];
            if (i + 1 < dados.length) {
                toReturn += separador;
            }
        }
        return toReturn;
    }
    
    public static String arrayToStringSql(String[] dados, String separador) {
        String toReturn = "";
        for (int i = 0; i < dados.length; i++) {
            toReturn += "'" + dados[i] + "'";
            if (i + 1 < dados.length) {
                toReturn += separador;
            }
        }
        return toReturn;
    }
    
}
