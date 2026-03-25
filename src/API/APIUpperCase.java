/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

/**
 *
 * @author icorrea
 * Criada em 21/12/2017
 * 
 */

public class APIUpperCase extends PlainDocument {
    
    @Override
    public void insertString( int offs, String str, AttributeSet a ) throws BadLocationException {
        super.insertString( offs, str.toUpperCase(), a );
    }
    
}
