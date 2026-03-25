/*
 * tblTabelaPreco.java
 *
 * Created on 20 de Julho de 2006, 15:00
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package Tabelas;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AlbTabelaPrecoAprovDAO;
import br.com.alberflex.model.dao.AlbTabelaPrecoDAO;
import br.com.alberflex.model.dto.AlbTabelaPrecoAprov;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblTabelaPreco extends Tabela {

    /** Creates a new instance of tblTabelaPreco */
    public tblTabelaPreco() {
        setTabelas("logix.alb_tabela_preco");
        setCampos(new String[]{"cod_item", "grade", "valor", "tabela", "data", "cod_usuario", "cod_moeda"});
        setTipos(new String[]{STRING, STRING, BIGDECIMAL, INTEGER, TIMESTAMP, STRING, INTEGER});
        setOrder("cod_item, grade");
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public void Atualiza(String cod_item, String num_tabela) {
        tblTabelaConfere tblConfere = new tblTabelaConfere();
        tblTabelaPreco tblPreco = new tblTabelaPreco();
        tblPreco.setAutoCommit(false);

        try {

            List paramConf = new ArrayList();
            paramConf.add(cod_item);
            paramConf.add(Integer.parseInt(num_tabela));

            List paramPreco = new ArrayList();

            tblConfere.setWhere("item = ? and tabela = ?");
            tblConfere.setParam(paramConf);

            tblConfere.Buscar();

            for (int i = 0; i < tblConfere.getRows(); i++) {

                tblPreco.Clear();
                tblPreco.setCampos(new String[]{"cod_item", "grade", "valor", "tabela", "data", "cod_usuario", "cod_moeda"});
                tblPreco.setTipos(new String[]{STRING, STRING, BIGDECIMAL, INTEGER, TIMESTAMP, STRING, INTEGER});
                tblPreco.setWhere("cod_item = ? and grade = ? and tabela = ?");

                paramPreco.clear();
                paramPreco.add(tblConfere.getString("item"));
                paramPreco.add(tblConfere.getString("grade"));
                paramPreco.add(tblConfere.getInt("tabela"));

                tblPreco.setParam(paramPreco);

                if (tblPreco.Buscar()) {

                    if (!tblConfere.getBigDecimal("valor").equals(tblPreco.getBigDecimal("valor"))) {
                        tblPreco.Clear();
                        tblPreco.setCampos(new String[]{"valor", "data", "cod_usuario"});
                        tblPreco.setTipos(new String[]{INTEGER, TIMESTAMP, STRING});

                        paramPreco.clear();
                        paramPreco.add(tblConfere.getBigDecimal("valor"));
                        paramPreco.add((new Data()).getDate2Timestamp(new Date()));
                        paramPreco.add("Sistema Legado - " + sysVariaveis.getUser());
                        paramPreco.add(tblConfere.getString("item"));
                        paramPreco.add(tblConfere.getString("grade"));
                        paramPreco.add(tblConfere.getInt("tabela"));

                        tblPreco.setWhere("cod_item = ? and grade = ? and tabela = ?");
                        tblPreco.setParam(paramPreco);

                        if (tblPreco.Update() == 1) {
                            tblPreco.commit();
                        } else {
                            JOptionPane.showMessageDialog(null, "Erro ao tentar atualizar o item " + tblConfere.getString("item") + " " + tblConfere.getString("grade"), "Erro!", JOptionPane.ERROR_MESSAGE);
                            tblPreco.rollback();
                        }
                    }

                } else {

                    tblPreco.Clear();
                    tblPreco.setCampos(new String[]{"cod_item", "grade", "descricao", "valor", "tabela", "data", "cod_usuario"});
                    tblPreco.setTipos(new String[]{STRING, STRING, STRING, BIGDECIMAL, INTEGER, TIMESTAMP, STRING});

                    paramPreco.clear();
                    paramPreco.add(tblConfere.getString("item"));
                    paramPreco.add(tblConfere.getString("grade"));
                    paramPreco.add(tblConfere.getInt("descricao"));
                    paramPreco.add(tblConfere.getBigDecimal("valor"));
                    paramPreco.add(tblConfere.getInt("tabela"));
                    paramPreco.add((new Data()).getDate2Timestamp(new Date()));
                    paramPreco.add("Sistema Legado - " + sysVariaveis.getUser());

                    tblPreco.setParam(paramPreco);

                    if (tblPreco.Insert() == 1) {
                        tblPreco.commit();
                    } else {
                        JOptionPane.showMessageDialog(null, "Erro ao tentar incluir o item " + tblConfere.getString("item") + " " + tblConfere.getString("grade"), "Erro!", JOptionPane.ERROR_MESSAGE);
                        tblPreco.rollback();
                    }

                }

                tblConfere.Proximo();
            }
            tblPreco.setAutoCommit(true);
        } catch (Exception exc) {
            exc.printStackTrace();
        }
    }

    public void AtualizaAprov(String cod_item, int num_tabela) {
        AlbTabelaPrecoAprov dto = new AlbTabelaPrecoAprov();
        List<AlbTabelaPrecoAprov> listTabelaPreco = new LinkedList<AlbTabelaPrecoAprov>();
        AlbTabelaPrecoAprovDAO aprovDAO = new AlbTabelaPrecoAprovDAO();

        listTabelaPreco = aprovDAO.tblVerificaConfere(cod_item, num_tabela);

        for (int i = 0; i < listTabelaPreco.size(); i++) {
            dto = listTabelaPreco.get(i);
            if (!dto.getValAnt().equals(dto.getValNovo()) && !dto.getValNovo().equals(new BigDecimal("999999.99"))) {
                AlbTabelaPrecoDAO tabelaDAO = new AlbTabelaPrecoDAO();
                if (aprovDAO.tblVerificaAprov(dto.getItem(), dto.getGrade1(), dto.getGrade2(), dto.getGrade3(), dto.getGrade4(), dto.getGrade5(), dto.getTabela())) {
                    aprovDAO.updateValorTabelaAprov(dto.getItem(), 
                                                    dto.getGrade1(), 
                                                    dto.getGrade2(), 
                                                    dto.getGrade3(), 
                                                    dto.getGrade4(), 
                                                    dto.getGrade5(), 
                                                    dto.getTabela(), 
                                                    dto.getValNovo(), tabelaDAO.getCodMoeda(dto.getItem(), 
                                                                                            dto.getGrade1(), 
                                                                                            dto.getGrade2(), 
                                                                                            dto.getGrade3(), 
                                                                                            dto.getGrade4(), 
                                                                                            dto.getGrade5(), 
                                                                                            dto.getTabela()));
} else {
                    aprovDAO.insertValorTabelaAprov(dto.getItem(), 
                                                    dto.getGrade1(), 
                                                    dto.getGrade2(), 
                                                    dto.getGrade3(), 
                                                    dto.getGrade4(), 
                                                    dto.getGrade5(), 
                                                    dto.getValAnt(), 
                                                    dto.getValNovo(), 
                                                    dto.getTabela(), 
                                                    tabelaDAO.getCodMoeda(dto.getItem(), 
                                                                                           dto.getGrade1(), 
                                                                                           dto.getGrade2(), 
                                                                                           dto.getGrade3(), 
                                                                                           dto.getGrade4(), 
                                                                                           dto.getGrade5(), 
                                                                                           dto.getTabela()),
                                                    tabelaDAO.getCodMoeda(dto.getItem(), 
                                                                                           dto.getGrade1(), 
                                                                                           dto.getGrade2(), 
                                                                                           dto.getGrade3(), 
                                                                                           dto.getGrade4(), 
                                                                                           dto.getGrade5(), 
                                                                                           dto.getTabela())
                                                    );
                }
            }
        }
    }
}
