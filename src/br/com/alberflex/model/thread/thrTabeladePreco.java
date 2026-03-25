/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.thread;

import Screen.Vendas.SVEN028scrTabeladePreco;
import br.com.alberflex.model.dao.TabelaPrecoDAO;
import br.com.alberflex.model.dto.TabelaPreco;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ddalalibera
 */
public class thrTabeladePreco extends Observable implements Runnable {

    private DefaultTableModel mdlItem;
    private List<TabelaPreco> listTblPreco;
    private TabelaPreco tblPrecoDTO;
    private TabelaPrecoDAO dao = new TabelaPrecoDAO();
    private boolean init;
    private String codItem;
    private int perc;
    private int numListPreco;

    public thrTabeladePreco(Observer obs, DefaultTableModel mdlItem, boolean init, String codItem, int numListPreco) {
        addObserver(obs);
        this.mdlItem = mdlItem;
        this.init = init;
        this.codItem = codItem;
        this.numListPreco = numListPreco;
    }

    public void run() {
        tabela();
    }

    public void tabela() {
        mdlItem.setRowCount(0);

        if (init) {
            listTblPreco = dao.tblInit(numListPreco);
        } else {
            listTblPreco = dao.tblSelect(codItem, numListPreco);
        }

        for (int i = 0; i < listTblPreco.size(); i++) {
            tblPrecoDTO = listTblPreco.get(i);
            mdlItem.addRow(new Object[]{tblPrecoDTO.getCodItem(), tblPrecoDTO.getDescricao(), tblPrecoDTO.getVlBase().setScale(2)});
            perc = i * 100 / listTblPreco.size();
            setChanged();
            notifyObservers(perc);
        }
        perc = 100;
        setChanged();
        notifyObservers(perc);
    }
}
