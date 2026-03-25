package Tabelas.Vendas;

/**
 * @author cmestre
 */

import API.sysVariaveis;
import Tabelas.tblADocum;
import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import sistema.Database;
import sistema.Tabela;
import util.Data;
import util.FormatarNumero;

public class tblAlbComisAltera extends Tabela {
    
    public tblAlbComisAltera() {
        setTabelas("logix.alb_comis_altera");
        setCampos(
            new String[] {
                "cod_empresa",
                "situacao",
                "dat_solic",
                "num_nf",
                "solicitante",
                "motivo",
                "rep1_perc_a",
                "rep2_perc_a",
                "rep3_perc_a",
                "rep1_perc_n",
                "rep2_perc_n",
                "rep3_perc_n",
                "num_pedido",
                "dat_aprov",
                "aprovador",
                "ies_tip_docum"
                }
            );
        setTipos(
            new String[] {
                STRING,
                STRING,
                TIMESTAMP,
                INTEGER,
                STRING,
                STRING,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                INTEGER,
                TIMESTAMP,
                STRING,
                STRING
            }
        );
        this.setOrder("dat_solic");
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    // Filtra os registros pelo número da nota
    public void Filtrar(int num_nf, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_nf);
        param.add(codEmpresa);
        setWhere("num_nf = ? and cod_empresa = ? ");
        setParam(param);
    }
    
    // Filtra os registros por situação
    public void Filtrar(String situacao, String codEmpresa) {
        List param = new ArrayList();
        param.add(situacao);
        param.add(codEmpresa);
        setWhere("situacao = ? and cod_empresa = ? and ies_tip_docum = 'NF'");
        setParam(param);
    }
    
    // Filtra os registros por situação
    public void FiltrarPedido(String situacao, String codEmpresa) {
        List param = new ArrayList();
        param.add(situacao);
        param.add(codEmpresa);
        setWhere("situacao = ? and cod_empresa = ?  and ies_tip_docum = 'PE'");
        setParam(param);
    }
    
    // Filtra os registros normais pelo número da nota
    public void FiltrarNormais(int num_nf, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_nf);
        param.add(codEmpresa);
        setWhere("situacao = 'N' and ies_tip_docum = 'NF' and num_nf = ? and cod_empresa = ?");
        setParam(param);
    }
    
    // Filtra os registros normais pelo número do pedido
    public void FiltrarPedidosNormais(int num_pedido, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_pedido);
        param.add(codEmpresa);
        setWhere("situacao IN ('N') and ies_tip_docum = 'PE' and num_pedido = ? and cod_empresa = ?");
        setParam(param);
    }
    public void FiltrarPedidosReverter(int num_pedido, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_pedido);
        param.add(codEmpresa);
        param.add(num_pedido);
        param.add(codEmpresa);
        setWhere("situacao IN ('A') and ies_tip_docum = 'PE' and num_pedido = ? and cod_empresa = ? "
                + "AND dat_aprov = (SELECT Max(dat_aprov) FROM alb_comis_altera WHERE situacao IN ('A') and ies_tip_docum = 'PE' and num_pedido = ? and cod_empresa = ?) ");
        setParam(param);
    }
    public void FiltrarPedidosPendentes(int num_pedido, String codEmpresa) {
        List param = new ArrayList();
        param.add(num_pedido);
        param.add(codEmpresa);
        param.add(num_pedido);
        param.add(codEmpresa);
        setWhere("situacao IN ('P') and ies_tip_docum = 'PE' and num_pedido = ? and cod_empresa = ? "
                + "AND dat_aprov = (SELECT Max(dat_aprov) FROM alb_comis_altera WHERE situacao IN ('P') and ies_tip_docum = 'PE' and num_pedido = ? and cod_empresa = ?) ");
        setParam(param);
    }

    
    public boolean Incluir(
                            String codEmpresa,
                            String num_nf,
                            String solicitante,
                            String motivo,
                            BigDecimal rep1_perc_a,
                            BigDecimal rep2_perc_a,
                            BigDecimal rep3_perc_a,
                            BigDecimal rep1_perc_n,
                            BigDecimal rep2_perc_n,
                            BigDecimal rep3_perc_n
                           ) {
        boolean ok = true;
        FormatarNumero fmt = new FormatarNumero();
        Date data = new Date();
        
        tblAlbComisAltera comis = new tblAlbComisAltera();
        comis.setAutoCommit(false);
        
        List param = new ArrayList();
        param.add( codEmpresa ); // cod_empresa
        param.add("N"); // situação (N, A, R)
        param.add( (new Data()).getDate2Timestamp(data) ); // dat_solic
        param.add(num_nf); 
        param.add(solicitante); 
        param.add(motivo); 
        param.add(rep1_perc_a); 
        param.add(rep2_perc_a); 
        param.add(rep3_perc_a); 
        param.add(rep1_perc_n); 
        param.add(rep2_perc_n); 
        param.add(rep3_perc_n); 
        
        param.add(0); // num_pedido
        param.add(null); // dat_aprov
        param.add(null); // aprovador
        param.add("NF");
        
        comis.setParam(param);         
        
        comis.setVarchar2Char(false);
        if ( comis.Insert() != 1 ) {
            comis.rollback();
            ok = false;
        }
        comis.setVarchar2CharSID(sysVariaveis.getSID());
        
        return ok;
    }
    
    // Inclui um pedido
    public boolean IncluirPedido(
                            String codEmpresa,
                            String num_pedido,
                            String solicitante,
                            String motivo,
                            BigDecimal rep1_perc_a,
                            BigDecimal rep2_perc_a,
                            BigDecimal rep3_perc_a,
                            BigDecimal rep1_perc_n,
                            BigDecimal rep2_perc_n,
                            BigDecimal rep3_perc_n
                           ) {
        boolean ok = true;
        FormatarNumero fmt = new FormatarNumero();
        Date data = new Date();
        
        tblAlbComisAltera comis = new tblAlbComisAltera();
        comis.setAutoCommit(false);
        
        List param = new ArrayList();
        param.add( codEmpresa ); // cod_empresa
        param.add("N"); // situação (N, A, R)
        param.add( (new Data()).getDate2Timestamp(data) ); // dat_solic
        param.add("0"); 
        param.add(solicitante); 
        param.add(motivo); 
        param.add(rep1_perc_a); 
        param.add(rep2_perc_a); 
        param.add(rep3_perc_a); 
        param.add(rep1_perc_n); 
        param.add(rep2_perc_n); 
        param.add(rep3_perc_n); 
        
        param.add(num_pedido); // num_pedido
        param.add(null); // dat_aprov
        param.add(null); // aprovador
        param.add("PE");
        
        comis.setParam(param);         
        
        comis.setVarchar2Char(false);
        if ( comis.Insert() != 1 ) {
            comis.rollback();
            ok = false;
        }
        comis.setVarchar2CharSID(sysVariaveis.getSID());
        
        return ok;
    }
    
    
    public void INSERTlog (String num_pedido, String tipo,String motivo,BigDecimal r1a,BigDecimal r2a,BigDecimal r3a,BigDecimal r1n,BigDecimal r2n,BigDecimal r3n ) throws IOException, FileNotFoundException, SQLException{
        String sql = " INSERT INTO alb_comis_altera_log VALUES( ? , ? , SYSDATE , ? , ? , ? , ? , ? , ? , ? , ? , ? ) ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, num_pedido);
            stmt.setString(3, sysVariaveis.getUser());
            stmt.setString(4,  tipo);
            stmt.setString(5,  motivo);
            stmt.setBigDecimal(6,  r1a);
            stmt.setBigDecimal(7,  r2a);
            stmt.setBigDecimal(8,  r3a);
            stmt.setBigDecimal(9,  r1n);
            stmt.setBigDecimal(10,  r2n);
            stmt.setBigDecimal(11,  r3n);

            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
        
    // Atualiza
    public boolean Atualizar(String codEmpresa,
                            String num_nf,
                            String solicitante,
                            String motivo,
                            BigDecimal rep1_perc_n,
                            BigDecimal rep2_perc_n,
                            BigDecimal rep3_perc_n) {   
        
        boolean ok = true;
        
        tblAlbComisAltera comis = new tblAlbComisAltera();
        
        comis.setCampos(new String[]{"motivo", "rep1_perc_n", "rep2_perc_n", "rep3_perc_n"});
        comis.setTipos(new String[]{STRING, BIGDECIMAL, BIGDECIMAL, BIGDECIMAL});
        comis.setWhere("cod_empresa = ? and ies_tip_docum = 'NF' and situacao = 'N' and num_nf = ?");

        List param = new ArrayList();
        param.add(motivo);
        param.add(rep1_perc_n);
        param.add(rep2_perc_n);
        param.add(rep3_perc_n);
        param.add(codEmpresa);
        param.add(num_nf);

        comis.setParam(param);
        comis.setAutoCommit(false);

        if ( comis.Update() == 1 ) {
            comis.commit();
        } else {
            JOptionPane.showMessageDialog(null, "Erro ao alterar!", "ERRO", JOptionPane.ERROR_MESSAGE);
            comis.rollback();
            ok = false;
        }

        comis.setAutoCommit(true);
        
        return ok;
    }
    
    // Atualiza
    public boolean AtualizarPedido( String codEmpresa,
                            String num_pedido,
                            String solicitante,
                            String motivo,
                            BigDecimal rep1_perc_n,
                            BigDecimal rep2_perc_n,
                            BigDecimal rep3_perc_n) {   
        
        boolean ok = true;
        
        tblAlbComisAltera comis = new tblAlbComisAltera();
        
        comis.setCampos(new String[]{"motivo", "rep1_perc_n", "rep2_perc_n", "rep3_perc_n"});
        comis.setTipos(new String[]{STRING, BIGDECIMAL, BIGDECIMAL, BIGDECIMAL});
        comis.setWhere("cod_empresa = ? and situacao IN ('N','P') and num_pedido = ?");

        List param = new ArrayList();
        param.add(motivo);
        param.add(rep1_perc_n);
        param.add(rep2_perc_n);
        param.add(rep3_perc_n);
        param.add(codEmpresa);
        param.add(num_pedido);

        comis.setParam(param);
        comis.setAutoCommit(false);

        if ( comis.Update() == 1 ) {
            comis.commit();
        } else {
            JOptionPane.showMessageDialog(null, "Erro ao alterar!", "ERRO", JOptionPane.ERROR_MESSAGE);
            comis.rollback();
            ok = false;
        }

        comis.setAutoCommit(true);
        
        return ok;
    }
    
        public boolean AtualizarPedidoReverter( String codEmpresa,
                            String num_pedido,
                            String situacao) {   
        
        boolean ok = true;
        
        tblAlbComisAltera comis = new tblAlbComisAltera();
        
        comis.setCampos(new String[]{"situacao"});
        comis.setTipos(new String[]{STRING});
        comis.setWhere("cod_empresa = ? and situacao = 'A' and num_pedido = ? "
                + " AND dat_aprov = (SELECT Max(dat_aprov) FROM alb_comis_altera WHERE cod_empresa = ? and situacao = 'A' and num_pedido = ? ) ");

        List param = new ArrayList();
        param.add(situacao);
        param.add(codEmpresa);
        param.add(num_pedido);
        param.add(codEmpresa);
        param.add(num_pedido);

        comis.setParam(param);
        comis.setAutoCommit(false);

        if ( comis.Update() == 1 ) {
            comis.commit();
        } else {
            JOptionPane.showMessageDialog(null, "Erro ao alterar! \n parametros", "ERRO", JOptionPane.ERROR_MESSAGE);
            comis.rollback();
            ok = false;
        }

        comis.setAutoCommit(true);
        
        return ok;
    }
    
    // Aprova uma comissão
    public void Aprovar(String num_nf, String codEmpresa) {
        
        boolean aprovar = true;
        List param;
        tblAlbComisAltera comis = new tblAlbComisAltera();
        tblDocum docum = new tblDocum();
        tblADocum adocum = new tblADocum();
        
        // recupera novos dados
        comis.FiltrarNormais(Integer.parseInt(num_nf), codEmpresa);
        comis.Buscar();
        BigDecimal perc1 = comis.getBigDecimal("rep1_perc_n");
        BigDecimal perc2 = comis.getBigDecimal("rep2_perc_n");
        BigDecimal perc3 = comis.getBigDecimal("rep3_perc_n");
        
        // verifica se alguma nota já foi paga (se foi, não pode alterar)
        /*
        docum.Clear();
        docum.FiltrarNota(num_nf);
        docum.Buscar();
        if (docum.getBigDecimal("val_saldo").equals(new BigDecimal(0))) {
            JOptionPane.showMessageDialog(null, "Esse pedido não pode ser aprovado pois a comissão já foi paga!", "ERRO!", JOptionPane.ERROR_MESSAGE);
            aprovar = false;
        }
        */
        
        // Desativa triggers que impedem que a comissão seja alterada
        try {
            Database dbTriggers = new Database();
            if(dbTriggers.link() == null) {
                dbTriggers.setDatabase("prd5");
                dbTriggers.Conectar();
            }
            dbTriggers.link().prepareCall("ALTER TRIGGER ALB_TG_ZERA_COMISS01 DISABLE").execute();
            dbTriggers.link().prepareCall("ALTER TRIGGER ALB_TG_ZERA_COMISS02 DISABLE").execute();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
       
        // atualiza docum com os novos dados.
        if (aprovar) { 
            docum.Clear();
            docum.setCampos(new String[]{"pct_comis_1", "pct_comis_2", "pct_comis_3"});
            docum.setTipos(new String[]{BIGDECIMAL, BIGDECIMAL, BIGDECIMAL});
            docum.setWhere("cod_empresa = ? and ies_tip_docum_orig = 'NF' and TRIM(num_docum_origem) = ?");

            param = new ArrayList();
            param.add(perc1);
            param.add(perc2);
            param.add(perc3);
            param.add(codEmpresa);
            param.add(num_nf);

            docum.setParam(param);
            docum.setAutoCommit(false);
            
            if ( docum.Update() <= 10 ) {
                docum.commit();
            } else {
                JOptionPane.showMessageDialog(null, "Erro ao aprovar pedido (atualizando mais de 10 parcelas)", "ERRO", JOptionPane.ERROR_MESSAGE);
                docum.rollback();
            }

            docum.setAutoCommit(true);

            // atualiza adocum com os novos dados.
            adocum.setCampos(new String[]{"pct_comis_1", "pct_comis_2", "pct_comis_3"});
            adocum.setTipos(new String[]{BIGDECIMAL, BIGDECIMAL, BIGDECIMAL});
            adocum.setWhere("cod_empresa = ? and ies_tip_docum_orig = 'NF' and TRIM(num_docum_origem) = ?");

            param = new ArrayList();
            param.add(perc1);
            param.add(perc2);
            param.add(perc3);
            param.add(codEmpresa);
            param.add(num_nf);

            adocum.setParam(param);
            adocum.setAutoCommit(false);

            if ( adocum.Update() <= 10 ) {
                adocum.commit();
            } else {
                JOptionPane.showMessageDialog(null, "Erro ao aprovar pedido (atualizando mais de 10 parcelas)", "ERRO", JOptionPane.ERROR_MESSAGE);
                adocum.rollback();
            }

            adocum.setAutoCommit(true);

            // atualiza AlbComisAltera com dados.
            comis.setCampos(new String[]{"situacao", "dat_aprov", "aprovador"});
            comis.setTipos(new String[]{STRING, TIMESTAMP, STRING});
            comis.setWhere("cod_empresa = ? and situacao = 'N' and num_nf = ?");

            param = new ArrayList();
            param.add("A");
            param.add((new Data()).getDate2Timestamp(new Date()));
            param.add(sysVariaveis.getUser());
            param.add(codEmpresa);
            param.add(num_nf);

            comis.setParam(param);
            comis.setAutoCommit(false);

            if ( comis.Update() == 1 ) {
                comis.commit();
            } else {
                JOptionPane.showMessageDialog(null, "Erro ao aprovar pedido (tabela alb_comis_altera)", "ERRO", JOptionPane.ERROR_MESSAGE);
                comis.rollback();
            }

            comis.setAutoCommit(true);
        }
        
        // Ativa triggers que impedem que a comissão seja alterada
        try {
            Database dbTriggers = new Database();
            if(dbTriggers.link() == null) {
                dbTriggers.setDatabase("prd5");
                dbTriggers.Conectar();
            }
            dbTriggers.link().prepareCall("ALTER TRIGGER ALB_TG_ZERA_COMISS01 ENABLE").execute();
            dbTriggers.link().prepareCall("ALTER TRIGGER ALB_TG_ZERA_COMISS02 ENABLE").execute();
            
        } catch ( Exception e ) {
            e.printStackTrace();
        }
        
    }
    
    // Aprova uma comissão fixada
    public void AprovarComissaoFixada(String num_pedido, String codEmpresa) {
        
        List param;
        tblAlbComisAltera comis = new tblAlbComisAltera();
        
        // recupera novos dados
        comis.FiltrarPedidosNormais(Integer.parseInt(num_pedido), codEmpresa);
        comis.Buscar();
           
        // atualiza AlbComisAltera com dados.
        comis.setCampos(new String[]{"situacao", "dat_aprov", "aprovador"});
        comis.setTipos(new String[]{STRING, TIMESTAMP, STRING});
        comis.setWhere("cod_empresa = ? and situacao = 'N' and num_pedido = ?");

        param = new ArrayList();
        param.add("A");
        param.add((new Data()).getDate2Timestamp(new Date()));
        param.add(sysVariaveis.getUser());
        param.add(codEmpresa);
        param.add(num_pedido);

        comis.setParam(param);
        comis.setAutoCommit(false);

        if ( comis.Update() == 1 ) {
            comis.commit();
        } else {
            JOptionPane.showMessageDialog(null, "2 Erro ao aprovar pedido (tabela alb_comis_altera)", "ERRO", JOptionPane.ERROR_MESSAGE);
            comis.rollback();
        }

        comis.setAutoCommit(true);
        
    }
    
        public void AprovarReverterComissaoFixada(String num_pedido, String codEmpresa, String situacao) {
        
        List param;
        tblAlbComisAltera comis = new tblAlbComisAltera();
        
        // recupera novos dados
        comis.FiltrarPedidosNormais(Integer.parseInt(num_pedido), codEmpresa);
        comis.Buscar();
           
        // atualiza AlbComisAltera com dados.
        comis.setCampos(new String[]{"situacao", "dat_aprov", "aprovador"});
        comis.setTipos(new String[]{STRING, TIMESTAMP, STRING});
        comis.setWhere("cod_empresa = ? and situacao = 'P' and num_pedido = ?");

        param = new ArrayList();
        param.add(situacao);
        param.add((new Data()).getDate2Timestamp(new Date()));
        param.add(sysVariaveis.getUser());
        param.add(codEmpresa);
        param.add(num_pedido);

        comis.setParam(param);
        comis.setAutoCommit(false);

        if ( comis.Update() == 1 ) {
            comis.commit();
        } else {
            JOptionPane.showMessageDialog(null, "Erro ao aprovar pedido (tabela alb_comis_altera)"+param, "ERRO", JOptionPane.ERROR_MESSAGE);
            comis.rollback();
        }

        comis.setAutoCommit(true);
        
    }
        
    public void UPDATEsituacao (String num_pedido) throws IOException{
        String sql = " UPDATE alb_comis_altera SET situacao = 'A' WHERE num_pedido = ? AND situacao = 'P' AND cod_empresa = ? "; 
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, num_pedido);
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {System.out.println(ex);
        } catch (ClassNotFoundException ex){System.out.println(ex);}
    }
    
}
