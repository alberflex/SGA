/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.thread;

import API.sysVariaveis;
import Screen.Manufatura.SMAN029scrAlteracaoEstruturaProduto;
import br.com.alberflex.model.dao.AlbEstrutGradeLogDAO;
import br.com.alberflex.model.dao.AuditItemDAO;
import br.com.alberflex.model.dao.EstrutGradeDAO;
import br.com.alberflex.dba.DataBase;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 * @author icorrea
 * @since  em 10/10/2019
 * @version 1.0
 */

public class ThrAlteracaoEstruturaProduto extends Observable implements Runnable{
    
    private int estado;
    private SMAN029scrAlteracaoEstruturaProduto tela;
    private String codItemAntigo;
    private String codItemNovo;
    private String dataSubstituicao;
    private String msgErros = "";
    private ArrayList<String> listAltera;

    public ThrAlteracaoEstruturaProduto(Observer obs, SMAN029scrAlteracaoEstruturaProduto tela, 
            ArrayList<String> listAltera, String codItemAntigo, String codItemNovo, String dataSubstituicao) {
        addObserver(obs);
        this.estado = 0;
        this.tela = tela;
        this.listAltera = listAltera;
        this.codItemAntigo = codItemAntigo;
        this.codItemNovo = codItemNovo;
        this.dataSubstituicao = dataSubstituicao;
    }
    
    @Override
    public void run() {
    
        boolean processado = false;
        EstrutGradeDAO dao = new EstrutGradeDAO();
        AlbEstrutGradeLogDAO estgralogdao = new AlbEstrutGradeLogDAO();
        AuditItemDAO auditItemDAO = new AuditItemDAO();
        String codEmpresa = sysVariaveis.getCodEmpresa();
        this.estado = 1;
        notifyObservers(this.estado);
        setChanged();
        int totItens = listAltera.size();
        
        try {
            
            Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
            con.setAutoCommit(false);
            
            for (int i = 0; i < totItens; i++) {

                //validar se existe na estrutura
                String[] campoTela = listAltera.get(i).split("\\*");;
                try {
                    if (!dao.validarExisteItemNovoEstrutura(codEmpresa, formataCampo(campoTela[0].toString(), 15),
                            formataCampo(campoTela[1].toString(), 15), formataCampo(campoTela[2].toString(), 15),
                            formataCampo(campoTela[3].toString(), 15), formataCampo(campoTela[4].toString(), 15),
                            formataCampo(campoTela[5].toString(), 15), this.codItemNovo)) {
                        /*recebe = (new String(((JCheckBox) pnlItemCompleto.getComponent(i)).getName())).toString();
                        String[] campoTela = recebe.split("\\*");*/

                        java.sql.Date datFinal = null;
                        java.sql.Date datInicial = null;
                        String codCompCusto = "";
                        if (!(campoTela[7].toString() == null ? "null" == null : campoTela[7].toString().equals("null"))) {
                            datFinal = java.sql.Date.valueOf(campoTela[7]);
                        }
                        if (!(campoTela[6].toString() == null ? "null" == null : campoTela[6].toString().equals("null"))) {
                            datInicial = java.sql.Date.valueOf(campoTela[6]);
                        }
                        if (campoTela[19].toString().trim().equals("null")) {
                            codCompCusto = "";
                        } else {
                            codCompCusto = campoTela[19].toString().trim();
                        }

                        estgralogdao.insereLogEstrutGrade(this.codItemAntigo,
                                this.codItemNovo, campoTela[0].toString(),
                                campoTela[1].toString(), campoTela[2].toString(),
                                campoTela[3].toString(), campoTela[4].toString(),
                                campoTela[5].toString(),
                                datInicial,
                                (new util.Data()).getDateSQL(this.dataSubstituicao, "dd/MM/yyyy"),
                                datFinal, null, sysVariaveis.getUser(), codEmpresa, con);

                        String texto = "MODIFICADO O ITEM " + this.codItemAntigo + " PARA " + this.codItemNovo.trim() + " DO COD_ITEM_PAI IGUAL À " + campoTela[0].toString() + ".";
                        String numPrograma = "SMAN029";
                        java.sql.Date datCadastro = auditItemDAO.getDatCadastro(this.codItemAntigo, codEmpresa);
                        java.sql.Date datAtualizCad = auditItemDAO.getDatAtualizCad(this.codItemAntigo, codEmpresa);
                        int revisao = auditItemDAO.getNumRevisao(this.codItemAntigo, codEmpresa);
                        String horaProces = new java.text.SimpleDateFormat("hh:mm:ss").format(new java.util.Date());

                        auditItemDAO.insereLog(codEmpresa, this.codItemAntigo, texto, numPrograma,
                                datCadastro, datAtualizCad, revisao, horaProces, sysVariaveis.getUser(), con);


                        if (dao.bloquearItemAntigo(codEmpresa, formataCampo(campoTela[0].toString(), 15),
                                formataCampo(campoTela[1].toString(), 15), formataCampo(campoTela[2].toString(), 15),
                                formataCampo(campoTela[3].toString(), 15), formataCampo(campoTela[4].toString(), 15),
                                formataCampo(campoTela[5].toString(), 15),
                                this.codItemAntigo,(new util.Data()).getDateSQL(this.dataSubstituicao, "dd/MM/yyyy"), con)) {

                            boolean ok = dao.atualizaItem(campoTela[8].toString(),
                                    formataCampo(campoTela[0].toString(), 15),
                                    formataCampo(campoTela[1].toString(), 15),
                                    formataCampo(campoTela[2].toString(), 15),
                                    formataCampo(campoTela[3].toString(), 15),
                                    formataCampo(campoTela[4].toString(), 15),
                                    formataCampo(campoTela[5].toString(), 15),
                                    formataCampo(this.codItemNovo.trim(), 15),
                                    formataCampo(campoTela[10].toString(), 15),
                                    formataCampo(campoTela[11].toString(), 15),
                                    formataCampo(campoTela[12].toString(), 15),
                                    formataCampo(campoTela[13].toString(), 15),
                                    formataCampo(campoTela[14].toString(), 15),
                                    Double.parseDouble(campoTela[15].toString()),
                                    Double.parseDouble(campoTela[16].toString()),
                                    (new util.Data()).getDateSQL(this.dataSubstituicao, "dd/MM/yyyy"),
                                    null,
                                    Integer.parseInt(campoTela[17].toString()),
                                    Integer.parseInt(campoTela[18].toString()),
                                    codCompCusto.trim(),
                                    Integer.parseInt(campoTela[20].toString()),
                                    campoTela[21].toString().trim(),
                                    //Integer.parseInt(campoTela[22].toString()), #48607 - icorrea - 04/06/2019 - Retirado parâmetro
                                    campoTela[23].trim(), con);

                            if (ok) {
                                if (!processado) {
                                    processado = true;
                                }
                            } else {    
                                this.msgErros += " - Erro ao inserir novo item - " + campoTela[0].toString() + "\n";
                            }

                        } else {
                            this.msgErros += " - Erro ao bloquear item antigo - " + campoTela[0].toString() + "\n";
                        }
                    }
                } catch (ClassNotFoundException | IOException | SQLException ex) {
                    this.msgErros += " - Erro ao processar item - " + campoTela[0].toString() + ":\n" + ex.getMessage();
                    Logger.getLogger(ThrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
                }

                this.estado = (((i + 1) * 99) / totItens);
                notifyObservers(this.estado);
                setChanged();

            }
            
            if (!this.msgErros.trim().isEmpty()) {
                processado = false;
            }
            
            if (processado) {
                con.commit();
            } else {
                con.rollback();
            }
            con.setAutoCommit(true);
            
        } catch (SQLException | ClassNotFoundException | IOException ex) {
            this.msgErros += " - Erro de banco de dados:\n" + ex.getMessage();
            Logger.getLogger(ThrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        this.estado = 100;
        notifyObservers(this.estado);
        setChanged();
        tela.limpaPanel();
        tela.limpaCampos();
        tela.updatePainel();
        
        if (processado) {
            JOptionPane.showMessageDialog(tela, "O Item foi atualizado com exito!");
        } else {
            JOptionPane.showMessageDialog(tela, "O item não foi atualizado!\n" + this.msgErros);
        }
        
    }
    
    private String formataCampo(String c, int t) {

        String r;
        r = c;

        for (int i = c.length(); i < t; i++) {
            r += " ";
        }
        return r;

    }
    
}
