/*
 * tblComisCalc.java
 *
 * Created on 14 de Novembro de 2006, 09:51
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas.Suprimentos;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import API.sysVariaveis;
import sistema.Database;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblAlbFornecAprov extends Tabela {
    
    public tblAlbFornecAprov() {
        setTabelas("logix.alb_fornec_aprov");        
        setCampos(new String[]{"codigo", "dat_cadastro", "cod_fornecedor", "raz_social", "ies_ativo", "den_acao", "cod_usuario"});
        setTipos( new String[] {INTEGER, TIMESTAMP, STRING, STRING, STRING, STRING, STRING});
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public void Filtrar() {
        this.setOrder("codigo");
        this.setWhere("ies_executado is null");
    }

    public void Filtrar(int codigo) {
        List param = new ArrayList();
        param.add(codigo);
        this.setOrder("codigo");
        this.setWhere("ies_executado is null and codigo = ?");
        this.setParam(param);
    }            

    public void FiltrarExecutados(int codigo) {
        List param = new ArrayList();
        param.add(codigo);
        this.setOrder("codigo");
        this.setWhere("not ies_executado is null and codigo = ?");
        this.setParam(param);
    }

    public void Aprovar(int codigo) {
        
        tblAlbFornecAprov tabela = new tblAlbFornecAprov();

        tabela.setCampos(new String[]{"cod_usuario_exec", "ies_executado", "dat_executado"});
        tabela.setTipos(new String[]{STRING, STRING, TIMESTAMP});
        tabela.setWhere("codigo = ?");

        List param = new ArrayList();
        param.add(sysVariaveis.getUser());
        param.add("S");
        param.add((new Data()).getDate2Timestamp(new Date()));
        param.add(codigo);

        tabela.setParam(param);
        tabela.setAutoCommit(false);

        if (tabela.Update() == 1) {

            // Recupera cod_fornecedor e ies_ativo
            tblAlbFornecAprov tblAprovacao = new tblAlbFornecAprov();
            tblAprovacao.FiltrarExecutados(codigo);
            tblAprovacao.Buscar();
            String iesAtivo = tblAprovacao.getString("ies_ativo");
            String codFornecedor = tblAprovacao.getString("cod_fornecedor");

            // Define se vai ativar ou desativa o fornecedor            
            if (iesAtivo.equals("I")) {
                iesAtivo = "A";
            } else {
                iesAtivo = "I";
            }

            // Desativar trigger de atualização da tabela de fornecedor
            try {
                Database dbTriggers = new Database();
                if(dbTriggers.link() == null) {
                    dbTriggers.setDatabase("prd10");
                    dbTriggers.Conectar();
                }
                dbTriggers.link().prepareCall("ALTER TRIGGER ALB_TR_INATIVA_UPD DISABLE").execute();
                dbTriggers.link().prepareCall("ALTER TRIGGER ALB_TR_INATIVA_UPD DISABLE").execute();

            } catch (Exception e) {
                e.printStackTrace();
            }

            // Alterar status
            Tabela fornecedor = new Tabela();
            fornecedor.setTabelas("logix.fornecedor");
            fornecedor.setCampos(new String[]{"ies_fornec_ativo"});
            fornecedor.setTipos(new String[]{STRING});
            fornecedor.setWhere("cod_fornecedor = ?");
            fornecedor.setVarchar2CharSID(sysVariaveis.getSID());

            List p = new ArrayList();
            p.add(iesAtivo);
            p.add(codFornecedor);
            fornecedor.setParam(p);           

            if (fornecedor.Update() == 1) {
                fornecedor.commit();
            } else {
                JOptionPane.showMessageDialog(null, "Erro ao aprovar", "ERRO", JOptionPane.ERROR_MESSAGE);
                fornecedor.rollback();
                tabela.rollback();
            }

            // Ativar trigger de atualização da tabela de fornecedor
            try {
                Database dbTriggers = new Database();
                if(dbTriggers.link() == null) {
                    dbTriggers.setDatabase("prd10");
                    dbTriggers.Conectar();
                }
                dbTriggers.link().prepareCall("ALTER TRIGGER ALB_TR_INATIVA_UPD ENABLE").execute();
                dbTriggers.link().prepareCall("ALTER TRIGGER ALB_TR_INATIVA_UPD ENABLE").execute();

            } catch (Exception e) {
                e.printStackTrace();
            }

            tabela.commit();
            
        } else {
            JOptionPane.showMessageDialog(null, "Erro ao aprovar", "ERRO", JOptionPane.ERROR_MESSAGE);
            tabela.rollback();
        }

        tabela.setAutoCommit(true);
        
    }
    
}
