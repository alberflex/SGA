/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.util;

import java.math.BigDecimal;
import javax.swing.text.JTextComponent;

/**
 *
 * @author icorrea
 * Criada em 27/09/2017
 * Editada em 22/02/2019: Alterado métodos para STATIC - icorrea.
 * 
 */

public class ValidarCampos {
    
    public static void formatarCampoTexto(java.awt.event.KeyEvent evt, JTextComponent txt, int tamMaximo) {
        // Função para formatar campo texto.

        // Define o tamanho máximo do campo.
        if (txt.getText().trim().length() > tamMaximo - 1) {
            evt.consume();
        }
    }
    
    public static void formatarCampoNumerico(java.awt.event.KeyEvent evt, JTextComponent txt, String vCaracteres, int tamMaximo) {
        // Função para formatar campo numérico.
        boolean vContinua = true;

        // Verifica se o caracter digitado é aceito.
        if (!vCaracteres.contains(evt.getKeyChar() + "")) {
            evt.consume();
            vContinua = false;
        }

        if (vContinua) {
            // Define o tamanho máximo do campo.
            if (txt.getText().trim().length() > tamMaximo - 1) {
                evt.consume();
            }
        }
    }
    
    public static void formatarCampoDecimal(java.awt.event.KeyEvent evt, JTextComponent txt, String vCaracteres, BigDecimal tamMaximoCampo) {
        // Função para formatar campo decimal.
        boolean vContinua = true;
        String[] strDivTamCampo;
        int vTamInteiro = 0;
        int vTamDecimal = 0;
        int vParteInteira = 0;
        int vParteDecimal = 0;
        String caracterDig = evt.getKeyChar() + "";

        // Verifica se o caracter digitado é aceito.
        if (!vCaracteres.contains(caracterDig)) {
            evt.consume();
            vContinua = false;
        }
        
        // Verifica se foi digitado sinal negativo
        if (!txt.getText().trim().isEmpty() && caracterDig.equals("-")) {
            evt.consume();
            vContinua = false;
        } else {
            if (txt.getText().contains("-") && caracterDig.equals("-")) {
                evt.consume();
                vContinua = false;
            }
        }

        if (vContinua) {

            // Divide a string para definir os tamanhos máximos da parte inteira e decimal do campo.
            strDivTamCampo = tamMaximoCampo.toString().trim().split("\\.");
            vTamInteiro = Integer.parseInt(strDivTamCampo[0]) - Integer.parseInt(strDivTamCampo[1]);
            vTamDecimal = Integer.parseInt(strDivTamCampo[1]);

            // Usa o "." para limitar a string entre a parte inteira e decimal, do campo digitado.
            strDivTamCampo = txt.getText().trim().split("\\.");
            String valInt = strDivTamCampo[0].trim();
            if (valInt.contains("-")) {
                valInt = valInt.substring(1, valInt.length());
            }
            
            vParteInteira = valInt.trim().length();
            if (strDivTamCampo.length > 1) {
                vParteDecimal = strDivTamCampo[1].trim().length();
            }

            if (!txt.getText().trim().substring(0, txt.getText().trim().length()).contains(".")) {
                // O primeiro caracter a ser digitado deve ser numérico.
                if (vParteInteira == 0 && evt.getKeyChar() == '.') {
                    evt.consume();
                }

                // Limita a parte inteira para o tamanho definido no campo.
                if (vParteInteira > vTamInteiro - 1) {
                    if (evt.getKeyChar() != '.') {
                        evt.consume();
                    }
                }
            } else {
                if (evt.getKeyChar() == '.') {
                    // Aceita a digitação de apenas um ponto.
                    evt.consume();
                } else {
                    // Limita a parte decimal para o tamanho definido no campo.
                    if (vParteDecimal > vTamDecimal - 1) {
                        evt.consume();
                    }
                }
            }
        }
    }
}