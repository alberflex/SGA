/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.thread;

import API.AnaliseCustoGerencialTree;
import API.sysVariaveis;
import Screen.Gerencial.SGER004s03AnaliseCustoGerencial;
import Screen.Gerencial.SGER004scrAnaliseCustoGerencial;
import br.com.alberflex.model.dao.AnaliseCustoGerencialDAO;
import br.com.alberflex.model.dao.AnaliseCustoGerencialTblCustoDAO;
import br.com.alberflex.model.dto.AnaliseCustoGerencial;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import java.util.Observable;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JInternalFrame;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.DefaultTreeModel;

/**
 *
 * @author ddalalibera
 */
public class thrAnaliseCustoGerencial extends Observable implements Runnable {

    //AnaliseCustoGerencialDAO dao = new AnaliseCustoGerencialDAO();
    AnaliseCustoGerencial dto = new AnaliseCustoGerencial();
    List<AnaliseCustoGerencial> listDTO = new LinkedList<AnaliseCustoGerencial>();
    private DefaultMutableTreeNode dmtGrupos;
    private DefaultTreeModel dtm;
    private String codItemPai;
    private String grade1 = " ";
    private String grade2 = " ";
    private String grade3 = " ";
    private String grade4 = " ";
    private String grade5 = " ";
    private javax.swing.JTree treeComponItem;
    private Container conteiner;
    private SGER004scrAnaliseCustoGerencial ger004;
    private boolean updateMarkup;
    private String codItemTree;
    private int tipoDeValor;
    private String codVersaoCusto;
    private boolean utilizaEstruturaEng;

    public thrAnaliseCustoGerencial(Container conteiner, SGER004scrAnaliseCustoGerencial ger004, DefaultMutableTreeNode dmtGrupos, DefaultTreeModel dtm,
            javax.swing.JTree treeComponItem, String codItemPai, String grade1, String grade2, String grade3, String grade4, String grade5,
            String codItemMarkup, boolean updateMarkup) {
        this.ger004 = ger004;
        this.conteiner = conteiner;
        this.dmtGrupos = dmtGrupos;
        this.treeComponItem = treeComponItem;
        this.dtm = dtm;
        this.updateMarkup = updateMarkup;
        this.codItemPai = codItemPai;
        this.codItemTree = codItemPai;
        if (!grade1.trim().equals("")) {
            codItemTree += "_" + grade1;
        }
        if (!grade2.trim().equals("")) {
            codItemTree += "_" + grade2;
        }
        if (!grade3.trim().equals("")) {
            codItemTree += "_" + grade3;
        }
        if (!grade4.trim().equals("")) {
            codItemTree += "_" + grade4;
        }
        if (!grade5.trim().equals("")) {
            codItemTree += "_" + grade5;
        }
    }

    public thrAnaliseCustoGerencial(Container conteiner, SGER004scrAnaliseCustoGerencial ger004, DefaultMutableTreeNode dmtGrupos, DefaultTreeModel dtm, javax.swing.JTree treeComponItem,
            String codItemPai, String grade1, String grade2, String grade3, String grade4, String grade5, boolean updateMarkup, int tipoDeValor, String codVersaoCusto, boolean utilizaEstruturaEng) {
        this.ger004 = ger004;
        addObserver(ger004);
        this.conteiner = conteiner;
        this.dmtGrupos = dmtGrupos;
        this.treeComponItem = treeComponItem;
        this.dtm = dtm;
        this.tipoDeValor = tipoDeValor;
        this.updateMarkup = updateMarkup;
        this.codItemPai = codItemPai;
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.grade3 = grade3;
        this.grade4 = grade4;
        this.grade5 = grade5;
        this.codItemTree = codItemPai;
        this.codVersaoCusto = codVersaoCusto;
        this.utilizaEstruturaEng = utilizaEstruturaEng;

        if (!this.grade1.trim().equals("")) {
            codItemTree += "_" + this.grade1;
        }
        if (!this.grade2.trim().equals("")) {
            codItemTree += "_" + this.grade2;
        }
        if (!this.grade3.trim().equals("")) {
            codItemTree += "_" + this.grade3;
        }
        if (!this.grade4.trim().equals("")) {
            codItemTree += "_" + this.grade4;
        }
        if (!this.grade5.trim().equals("")) {
            codItemTree += "_" + this.grade5;
        }
    }

    public void run() {
        SGER004s03AnaliseCustoGerencial scr = new SGER004s03AnaliseCustoGerencial();
        conteiner.add(scr);
        conteiner.setCursor(new java.awt.Cursor(java.awt.Cursor.WAIT_CURSOR));
        ger004.setCursor(new java.awt.Cursor(java.awt.Cursor.WAIT_CURSOR));
        scr.setVisible(true);
        scr.toFront();
        centralizaForm(scr);
        this.dmtGrupos.removeAllChildren();
        try {
            notifyObservers(0);
            setChanged();
            scr.updateBar(10);
            if (updateMarkup) {
                if (utilizaEstruturaEng) {
                    (new AnaliseCustoGerencialDAO()).updateValor_path("_" + codItemPai);
                } else {
                    (new AnaliseCustoGerencialTblCustoDAO()).updateValor_path("_" + codItemPai);
                }
            } else {
                if (utilizaEstruturaEng) {
                    (new AnaliseCustoGerencialDAO()).listComponItens(codItemPai, grade1, grade2, grade3, grade4, grade5, 1, 1, tipoDeValor, codVersaoCusto);
                } else {
                    (new AnaliseCustoGerencialTblCustoDAO()).listComponItens(codItemPai, grade1, grade2, grade3, grade4, grade5, 1, 1, tipoDeValor, codVersaoCusto);
                }
            }
            BigDecimal valorItemTree;
            if (utilizaEstruturaEng) {
                valorItemTree = (new AnaliseCustoGerencialDAO()).sumItemPai_path("_" + codItemPai.trim()).setScale(2, BigDecimal.ROUND_UP);
            } else {
                valorItemTree = (new AnaliseCustoGerencialTblCustoDAO()).sumItemPai_path("_" + codItemPai.trim()).setScale(2, BigDecimal.ROUND_UP);
            }
            ger004.setValorItem(codItemTree, valorItemTree);
            AnaliseCustoGerencial itemCusto = new AnaliseCustoGerencial();
            itemCusto.setCodItem(codItemPai);
            itemCusto.setLinkPai("");
            itemCusto.setQtdNecessaria(BigDecimal.ONE);
            itemCusto.setVr_total(valorItemTree);
            itemCusto.setCodItemCompon(codItemTree);
            //this.dmtGrupos = new DefaultMutableTreeNode(codItemTree + "   R$" + valorItemTree.toString());
            //this.dmtGrupos = new DefaultMutableTreeNode(itemCusto);
            this.dmtGrupos = new AnaliseCustoGerencialTree(itemCusto, 2);
            this.dtm = new DefaultTreeModel(this.dmtGrupos);
            treeComponItem.setModel(dtm);
            scr.updateBar(25);

            if (utilizaEstruturaEng) {
                listDTO = (new AnaliseCustoGerencialDAO()).selectEstrutura_path("_" + codItemPai.trim());
            } else {
                listDTO = (new AnaliseCustoGerencialTblCustoDAO()).selectEstrutura_path("_" + codItemPai.trim());
            }
            scr.updateBar(50);
            for (int i = 0; i < listDTO.size(); i++) {
                dto = listDTO.get(i);
                this.dmtGrupos.add(new AnaliseCustoGerencialTree(dto.getQtdNecessaria(), dto.getCodItemCompon(), sysVariaveis.getCodEmpresa(), dto.getVr_final(), dto.getLinkPai()));
            }

            scr.updateBar(100);
            conteiner.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            ger004.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            this.dtm.reload();
            final DefaultTreeCellRenderer renderer = (DefaultTreeCellRenderer) (this.treeComponItem.getCellRenderer());
            renderer.setTextSelectionColor(Color.WHITE);
            this.treeComponItem.repaint();
            this.treeComponItem.revalidate();
            notifyObservers(100);
            setChanged();
        } catch (Exception ex) {
            Logger.getLogger(thrAnaliseCustoGerencial.class.getName()).log(Level.SEVERE, null, ex);
            scr.updateBar(100);
            conteiner.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            ger004.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
            this.dtm.reload();
            final DefaultTreeCellRenderer renderer = (DefaultTreeCellRenderer) (this.treeComponItem.getCellRenderer());
            renderer.setTextSelectionColor(Color.WHITE);
            this.treeComponItem.repaint();
            this.treeComponItem.revalidate();
            notifyObservers(100);
            setChanged();

        }
    }

    private void centralizaForm(JInternalFrame frame) {
        Dimension desktopSize = conteiner.getSize();
        Dimension jInternalFrameSize = frame.getSize();
        frame.setLocation((desktopSize.width - jInternalFrameSize.width) / 2,
                (desktopSize.height - jInternalFrameSize.height) / 2);
    }
}
