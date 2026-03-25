/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model;

import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.DefaultComboBoxModel;

/**
 * @author icorrea
 * @since 10/02/2020
 * @version 1.0
 */
public class ComboBoxModel extends DefaultComboBoxModel {
    
    private final ArrayList<String> itens = new ArrayList<>();;
    private Object itemSelected;

    public ComboBoxModel() {
    }

    public ComboBoxModel(String[] itens) {
        this.itens.addAll(Arrays.asList(itens));
    }

    @Override
    public int getSize() {
        return itens.size();
    }

    @Override
    public Object getElementAt(int index) {
        return itens.get(index);
    }

    @Override
    public void setSelectedItem(Object anItem) {
        this.itemSelected = anItem;

    }

    @Override
    public Object getSelectedItem() {
        return this.itemSelected;
    }
    
}
