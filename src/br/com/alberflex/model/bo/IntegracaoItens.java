/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dto.ItemEngenharia;
import API.sysVariaveis;
import br.com.alberflex.model.dao.ItemDAO;
import br.com.alberflex.model.dto.Item;
import java.math.BigDecimal;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/**
 * @author icorrea
 * @since 12/02/2020
 * @version 1.0
 */
public class IntegracaoItens {
    
    private ItemEngenharia itemEngenharia;
    private Item itemLogix;
    private JLabel labelMaterial;
    private JLabel labelSituacaoLogix;
    private boolean cadastradoLogix;

    public IntegracaoItens(String codItemFinal, String codItemPai, String codItemComponente, 
            String acabamento, String nivel, BigDecimal quantidade, String descricao, 
            String material, String tinta, BigDecimal peso) {
        
        itemEngenharia = new ItemEngenharia(codItemFinal, codItemPai, codItemComponente, acabamento, 
                nivel, quantidade, descricao, material, tinta, peso);
        itemLogix = new Item();
        this.atualizarSituacao();
    
    }

    public void atualizarSituacao() {
        labelSituacaoLogix = new JLabel();
        Item item = (new ItemDAO()).getItem(sysVariaveis.getCodEmpresa(), itemEngenharia.getCodItemComponente().trim()
                + "." + itemEngenharia.getAcabamento().trim());

        String textoSituacao = "";

        if (item.getIesSituacao() == null) {
            this.cadastradoLogix = false;
            textoSituacao += "Item " + itemEngenharia.getCodItemComponente().trim() 
                    + "." + itemEngenharia.getAcabamento().trim() + " não encontrado no LOGIX.<br />";
        } else {
            this.cadastradoLogix = true;
            if (!item.getIesSituacao().equals("A")) {
                textoSituacao += "O item não está ativo no LOGIX.<br />";
            } else {
                itemEngenharia.setDescricao(item.getDenItem());
            }
        }

        ImageIcon arquivo = null;
        if (textoSituacao.trim().equals("")) {
            arquivo = new ImageIcon(getClass().getResource("/Objects/icon_accept.gif"));
            labelSituacaoLogix.setToolTipText("");
        } else {
            arquivo = new ImageIcon(getClass().getResource("/Objects/icon_alert.gif"));
            labelSituacaoLogix.setToolTipText("<html><head><title>Ajuda</title></head><body>" + textoSituacao + "</body></html>");
        }
        labelSituacaoLogix.setIcon(arquivo);
    }
    
    public JLabel getLabelMaterial() {
        labelMaterial = new JLabel();
        ImageIcon icone = new ImageIcon(getClass().getResource("/Objects/icon_info.gif"));
        labelMaterial.setIcon(icone);
        labelMaterial.setToolTipText(itemEngenharia.getMaterial());
        return labelMaterial;
    }

    public JLabel getLabelSituacaoLogix() {
        return labelSituacaoLogix;
    }

    public boolean isCadastradoLogix() {
        return cadastradoLogix;
    }
    
    public void setCodItemComponente(String codItemComponente) {
        itemEngenharia.setCodItemComponente(codItemComponente);
        this.atualizarSituacao();
    }
    
    public void setAcabamento(String acabamento) {
        itemEngenharia.setAcabamento(acabamento);
        this.atualizarSituacao();
    }

    public ItemEngenharia getItemEngenharia() {
        return itemEngenharia;
    }

    public void setItemEngenharia(ItemEngenharia itemEngenharia) {
        this.itemEngenharia = itemEngenharia;
    }

    public Item getItemLogix() {
        return itemLogix;
    }

    public void setItemLogix(Item itemLogix) {
        this.itemLogix = itemLogix;
    }
    
}
