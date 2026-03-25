/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util.logix.tabela;

import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;

/**
 * @author icorrea
 * @since 06/02/2020
 * @version 1.0
 */
public class JComboBoxEditor extends DefaultCellEditor {
    
    public JComboBoxEditor(String[] itens) {
        //super(jComboBox);
        super(new JComboBox(itens));
    }
    
    /*@Override
    public Component getComponent() {
        return super.getComponent();
    }*/
    
}
