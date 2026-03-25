/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.thread;

import Screen.Manufatura.SMAN025s01DemandaPorItem;
import Screen.Manufatura.SMAN025srcDemandaPorItem;
import br.com.alberflex.model.dao.DemandaDAO;
import br.com.alberflex.model.dto.Demanda;
import br.com.alberflex.util.Data;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JInternalFrame;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author ddalalibera
 */
public class thrDemandaPorItem implements Runnable {

    private String codEmpresa;
    private Date datInicial;
    private Date datFinal;
    private String codItem;
    private Demanda dto = new Demanda();
    private TableColumnModel modeloColuna;
    private DefaultTableModel dtm;
    private JTable jtbDemanda;
    private DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
    private Data data = new Data();
    private String formatar = "dd/MM/yyyy";
    private Container tela;
    private SMAN025srcDemandaPorItem MAN025 = new SMAN025srcDemandaPorItem();
    private JInternalFrame jinternalFrameMan025;

    public thrDemandaPorItem(Container container, JInternalFrame jinternalFrameMan025, Date datInicial, Date datFinal, String codItem, String codEmpresa, DefaultTableModel dtm, JTable jtbDemanda, DefaultTableCellRenderer centro) {
        this.jinternalFrameMan025 = jinternalFrameMan025;
        this.tela = container;
        this.codEmpresa = codEmpresa;
        this.datFinal = datFinal;
        this.datInicial = datInicial;
        this.codItem = codItem;
        this.dtm = dtm;
        this.jtbDemanda = jtbDemanda;
        this.centro = centro;

    }

    public void run() {
        try {
            jinternalFrameMan025.setCursor(new Cursor(Cursor.WAIT_CURSOR));
            MAN025.desBotControle();
            SMAN025s01DemandaPorItem scr = new SMAN025s01DemandaPorItem();
            tela.add(scr);
            scr.setVisible(true);
            scr.toFront();
            scr.setCursor(new Cursor(Cursor.WAIT_CURSOR));
            centralizaForm(scr, tela);

            excDemanda(codEmpresa, datInicial, datFinal, codItem);
            preencherTabela(codEmpresa, datInicial, datFinal, codItem);

            scr.dispose();
            jinternalFrameMan025.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            MAN025.habBotImportar();
        } catch (IOException ex) {
            Logger.getLogger(thrDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(thrDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(thrDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void excDemanda(String codEmpresa, Date datInicial, Date datFinal, String codItem) throws ClassNotFoundException, IOException, SQLException {
        DemandaDAO dao = new DemandaDAO();
        dao.isProcedDemanda(datInicial, datFinal, codItem, codEmpresa);
    }

    private void preencherTabela(String codEmpresa, Date datInicial, Date datFinal, String codItem) throws ClassNotFoundException, IOException, SQLException {
        DemandaDAO dao = new DemandaDAO();
        String datAnt = " ";
        int sumTot = 0;

        modeloColuna = jtbDemanda.getColumnModel();
        modeloColuna.getColumn(0).setMaxWidth(120);
        modeloColuna.getColumn(1).setMaxWidth(80);
        modeloColuna.getColumn(2).setMaxWidth(60);
        modeloColuna.getColumn(3).setMaxWidth(90);

        centro.setHorizontalAlignment(SwingConstants.CENTER);
        jtbDemanda.getColumnModel().getColumn(0).setCellRenderer(centro);
        jtbDemanda.getColumnModel().getColumn(1).setCellRenderer(centro);
        jtbDemanda.getColumnModel().getColumn(2).setCellRenderer(centro);
        jtbDemanda.getColumnModel().getColumn(3).setCellRenderer(centro);

        List<Demanda> demanda = new ArrayList<Demanda>();

        demanda = dao.buscaDemanda(codItem, datInicial, datFinal, codEmpresa);

        for (int i = 0; i < demanda.size(); i++) {
            dto = demanda.get(i);
            if (i == 0) {
                datAnt = data.toString(dto.getData().getTime(), formatar).substring(3, 5);
            }
            if ((data.toString(dto.getData().getTime(), formatar)).substring(3, 5).equals(datAnt)) {
                sumTot += dto.getQtd();
            } else {
                dtm.addRow(new Object[]{"TOTAL DO MES", datAnt, sumTot, "******"});
                sumTot = 0;
                datAnt = data.toString(dto.getData().getTime(), formatar).substring(3, 5);
            }
            dtm.addRow(new Object[]{dto.getCod_item(), data.toString(dto.getData().getTime(), formatar), Integer.toString(dto.getQtd()), Integer.toString(dto.getNum_pedido())});
        }
    }

    private void centralizaForm(JInternalFrame frame, Container tela) {
        Dimension desktopSize = tela.getSize();
        Dimension jInternalFrameSize = frame.getSize();
        frame.setLocation((desktopSize.width - jInternalFrameSize.width) / 2,
                (desktopSize.height - jInternalFrameSize.height) / 2);
    }
}
