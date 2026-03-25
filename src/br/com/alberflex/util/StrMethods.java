/*
 * StrMetods.java
 *
 * Created on 30 de Janeiro de 2007, 14:17
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package br.com.alberflex.util;

/**
 *
 * @author cmestre
 */
public class StrMethods {
    
    public static String lpad(String texto, String caracter, int tamanho) {
        while (texto.length() < tamanho) {
            texto = caracter + texto;
        }
        return texto;
    }
    
    public static String rpad(String texto, String caracter, int tamanho) {
        if ( texto.length() > tamanho ) {
            texto = texto.substring(0,tamanho);
        }
        while (texto.length() < tamanho) {
            texto = texto + caracter;
        }
        return texto;
    }
    
    public static String centerpad(String texto, String caracter, int tamanho){
        boolean esq = false;
        boolean dir = false;
        while (texto.length() < tamanho) {
            if (!esq && !dir){
                texto = texto + caracter;
                dir = true;
            } else {
                if (dir){
                    texto = caracter + texto;
                    dir = false;
                    esq = true;
                } else {
                    texto = texto + caracter;
                    dir = true;
                    esq = false;
                }
            }
        }
        return texto;
    }
    
}
