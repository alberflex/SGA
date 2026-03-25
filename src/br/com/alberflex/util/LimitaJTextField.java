/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package br.com.alberflex.util;

/**
 *
 * @author tsutilo
 */

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

/**
 *
 * @author Julio Cesar
 */
public class LimitaJTextField extends PlainDocument{

    private int iMaxLength;

    public LimitaJTextField(int maxlen) {
        super();
        iMaxLength = maxlen;
    }

    public void insertString(int offset, String str, AttributeSet attr) throws BadLocationException {
         if (str == null)
             return;

         if (iMaxLength <= 0)        // aceitara qualquer no. de caracteres
         {
             super.insertString(offset, str, attr);
             return;
         }

         int ilen = (getLength() + str.length());
         if (ilen <= iMaxLength)    // se o comprimento final for menor...
             super.insertString(offset, str, attr);   // ...aceita str
         else
         {
             if (getLength() == iMaxLength)
                 return; //nada a fazer
             String newStr = str.substring(0, (iMaxLength - getLength()));

             super.insertString(offset, newStr, attr);
         }
    }
}
