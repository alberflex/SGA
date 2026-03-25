package Tabelas.Vendas;

import API.sysVariaveis;
import Tabelas.tblAlbAvisoMail;
import br.com.alberflex.model.dao.RepresentanteDAO;
import br.com.alberflex.model.dao.RmaDAO;
import br.com.alberflex.model.dto.Representante;
import br.com.alberflex.model.dto.Rma;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class tblAlbRmaObs extends Tabela {

    /** Creates a new instance of Programas */
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    public tblAlbRmaObs() {
        setTabelas("logix.alb_rma_obs");
        setCampos(new String[]{
           "cod_empresa",
           "num_rma",
           "num_sequencia",
           "den_observacao",
           "cod_usuario",
           "ies_questiona"
        });
        setTipos(new String[]{
           STRING,
           INTEGER,
           INTEGER,
           STRING,
           STRING,
           STRING
        });
        setOrder("num_rma, num_sequencia");
        setVarchar2CharSID(sysVariaveis.getSID());
    }

    public void filtrar(int numRma, String codEmpresa) {
        List param = new ArrayList();
        param.add(numRma);
        param.add(codEmpresa);

        this.setWhere("cod_empresa = ? and num_rma = ?");
        this.setParam(param);
    }    

    public int getNumRma() {
        return this.getInt("num_rma");
    }

    public int getNumSequencia() {
        return this.getInt("num_sequencia");
    }

    public String getDenObservacao() {
        return this.getString("den_observacao");
    }

    public boolean getIesQuestiona() {
        if (this.getString("ies_questiona").equals("S")) {
            return true;
        } else {
            return false;
        }
    }

    public boolean incluir(int numRma, String denObservacao, boolean iesQuestiona, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {

        boolean ok = true;
        
        // Recupera maior número de sequência
        List tmpParam = new ArrayList();
        Tabela tbl = new Tabela();

        tbl.setTabelas("logix.alb_rma_obs");
        tbl.setCampos(new String[]{ "max(num_sequencia) as maior_sequencia" });
        tbl.setTipos(new String[]{ INTEGER });
        tbl.setWhere("cod_empresa = ? and num_rma = ?");
        
        tmpParam.add(numRma);
        tmpParam.add(codEmpresa);
        tbl.setParam(tmpParam);

        tbl.Buscar();

        // Incrementa em 1
        int numSequencia = tbl.getInt("maior_sequencia") + 1;

        String resp = "";
        if (iesQuestiona) {
            resp = "S";
        } else {
            resp = "N";
        }

        tblAlbRmaObs tblRma = new tblAlbRmaObs();
        List param = new ArrayList();        

        param.add(codEmpresa);
        param.add(numRma);
        param.add(numSequencia);
        param.add(denObservacao);
        param.add(sysVariaveis.getUser());
        param.add(resp);

        tblRma.setParam(param);

        tblRma.setAutoCommit(false);

        try {
            if (tblRma.Insert() == 1) {
                tblRma.commit();
            } else {
                ok = false;
                tblRma.rollback();
            }
        } catch (Exception exc) {
            ok = false;
            tblRma.rollback();
        }
        tblRma.setAutoCommit(true);

        // Envia e-mail para avisar o representante que uma nova obs foi incluída
        tblAlbAvisoMail tblMail = new tblAlbAvisoMail();
        
        RmaDAO rdao = new RmaDAO();
        Rma r = rdao.getRma(numRma, codEmpresa);

        RepresentanteDAO represDAO = new RepresentanteDAO();
        Representante repres = represDAO.getRepres(r.getCodRepres());        

        // Manda email principal
        if (!repres.getEmail().equals(" ")) {
            String remetente = sysVariaveis.getUser() + "@alberflex.com.br";
            String destinatario = repres.getEmail();
            String assunto = "ALBERFLEX - FORÇA DE VENDAS: RMA";
            String mensagem = "<html><body>Representante, uma nova observação foi incluída para a RMA " + numRma + ", cheque-a no Força de Vendas!</body></html>";
            tblMail.incluir(remetente, destinatario, assunto, mensagem);
        }

        // Manda email secundário
        if (!repres.getEmailSecund().equals(" ")) {
            String remetente = sysVariaveis.getUser() + "@alberflex.com.br";
            String destinatario = repres.getEmailSecund();
            String assunto = "ALBERFLEX - FORÇA DE VENDAS: RMA";
            String mensagem = "<html><body>Representante, uma nova observação foi incluída para a RMA " + numRma + ", cheque-a no Força de Vendas!</body></html>";
            tblMail.incluir(remetente, destinatario, assunto, mensagem);
        }

        return ok;
    }

    public boolean alterar(int numRma, int numSequencia, String denObservacao, boolean iesQuestiona, String codEmpresa) {
        boolean ok = true;
        List param = new ArrayList();

        String resp = "";
        if (iesQuestiona) {
            resp = "S";
        } else {
            resp = "N";
        }

        param.add(denObservacao);
        param.add(sysVariaveis.getUser());
        param.add(resp);
        param.add(numRma);
        param.add(numSequencia);
        param.add(codEmpresa);

        tblAlbRmaObs tbl = new tblAlbRmaObs();
        tbl.setCampos(new String[]{"den_observacao", "cod_usuario", "ies_questiona"});
        tbl.setTipos(new String[]{STRING, STRING, STRING});
        tbl.setWhere("num_rma = ? and num_sequencia = ? and cod_empresa = ? ");
        tbl.setParam(param);

        tbl.setAutoCommit(false);
        
        try {
            if (tbl.Update() == 1) {
                tbl.commit();
            } else {
                ok = false;
                tbl.rollback();
            }
        } catch (Exception exc) {
            ok = false;
            tbl.rollback();
        }
        tbl.setAutoCommit(true);
        return ok;
    }

    public boolean excluir(int numRma, int numSequencia, String codEmpresa) {

        boolean ok = true;

        List param = new ArrayList();        
        param.add(numRma);
        param.add(numSequencia);
        param.add(codEmpresa);

        tblAlbRmaObs tbl = new tblAlbRmaObs();
        tbl.setWhere("num_rma = ? and num_sequencia = ? and cod_empresa = ?");
        tbl.setParam(param);

        tbl.setAutoCommit(false);

        try {
            if (tbl.Delete() == 1) {
                tbl.commit();
            } else {
                ok = false;
                tbl.rollback();
            }
        } catch (Exception exc) {
            ok = false;
            tbl.rollback();
        }
        tbl.setAutoCommit(true);
        return ok;
    }

}
