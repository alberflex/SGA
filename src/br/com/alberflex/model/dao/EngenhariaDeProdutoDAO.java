/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.EngenhariaProduto;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author tsutilo
 */
public class EngenhariaDeProdutoDAO extends DataBase {

    public List<EngenhariaProduto> buscaItemCompleto(String codItem, String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<EngenhariaProduto> toReturn = new LinkedList<EngenhariaProduto>();
        String sql = " SELECT    COD_EMPRESA,"
                + "           COD_ITEM, "
                + "           DECODE(NUM_GRADE_1,NULL,' ',NUM_GRADE_1) AS NUM_GRADE_1, "
                + "           DECODE(NUM_GRADE_2,NULL,' ',NUM_GRADE_2) AS NUM_GRADE_2, "
                + "           DECODE(NUM_GRADE_3,NULL,' ',NUM_GRADE_3) AS NUM_GRADE_3, "
                + "           DECODE(NUM_GRADE_4,NULL,' ',NUM_GRADE_4) AS NUM_GRADE_4, "
                + "           DECODE(NUM_GRADE_5,NULL,' ',NUM_GRADE_5) AS NUM_GRADE_5 "
                + " FROM      ITEM_CTR_GRADE "
                + " WHERE     TRIM (COD_ITEM) = ? "
                + " AND       COD_EMPRESA = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codItem.toUpperCase());
        pstmt.setString(2, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            EngenhariaProduto dto = new EngenhariaProduto();
            populateEngProduto(dto, rs);
            toReturn.add(dto);
        }
        pstmt.close();
        rs.close();
        return toReturn;

    }

    private void populateEngProduto(EngenhariaProduto dto, ResultSet rs) throws SQLException {
        dto.setCodEmpresa(rs.getString("COD_EMPRESA"));
        dto.setCodItem(rs.getString("COD_ITEM"));
        dto.setNumGrade1(rs.getString("NUM_GRADE_1"));
        dto.setNumGrade2(rs.getString("NUM_GRADE_2"));
        dto.setNumGrade3(rs.getString("NUM_GRADE_3"));
        dto.setNumGrade4(rs.getString("NUM_GRADE_4"));
        dto.setNumGrade5(rs.getString("NUM_GRADE_5"));

    }

    public List<EngenhariaProduto> buscarGrades(String item, String grade) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<EngenhariaProduto> toReturn = new LinkedList<EngenhariaProduto>();
        if (grade.trim().length() > 0) {
            String sql = " select ag.tip_grade as TIP_GRADE "
                    + "from item_grade ig, grupo_grade gg, alb_grade_" + grade.trim() + " ag "
                    + "where ig.cod_empresa= ? "
                    + "and ig.cod_item = RPad(?,15) AND ig.num_grade = ? "
                    + "AND ag.tip_grade = RPad(Decode(ig.cod_grade, RPad('0',15), gg.cod_grade, ig.cod_grade),5) "
                    + "and ag.cod_empresa = ig.cod_empresa "
                    + "AND ig.cod_empresa = gg.cod_empresa(+) "
                    + "AND ig.num_grade = gg.num_grade(+) "
                    + "AND ig.cod_grupo_grade = gg.cod_grupo_grade(+) ";

            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, item.trim());
            stmt.setInt(3, Integer.parseInt(grade));
            ResultSet r = stmt.executeQuery();
            while (r.next()) {
                EngenhariaProduto dto = new EngenhariaProduto();
                dto.setTipGrade(r.getString("TIP_GRADE"));
                toReturn.add(dto);
            }
            stmt.close();
            r.close();
        }
        return toReturn;
    }
    
    /* #46890
    public boolean insertEstruturaProdutos(EngenhariaProduto eng) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        boolean toReturn = false;

        String sql = " INSERT INTO estrut_grade (COD_EMPRESA,COD_ITEM_PAI,COD_GRADE_1,COD_GRADE_2,COD_GRADE_3,COD_GRADE_4,COD_GRADE_5,COD_ITEM_COMPON,COD_GRADE_COMP_1,"
                + " COD_GRADE_COMP_2,COD_GRADE_COMP_3,COD_GRADE_COMP_4,COD_GRADE_COMP_5,QTD_NECESSARIA,PCT_REFUG,DAT_VALIDADE_INI,DAT_VALIDADE_FIM,TMP_RESSUP_SOBR,COD_CENT_CUST,COD_POSICAO) "
                + " VALUES (?,?,' ',' ',' ',' ',' ',?,' ',' ',' ',' ',' ',?,0,?,?,0,?,0) ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, eng.getCodEmpresa());
        pstmt.setString(2, eng.getCodItem());
        pstmt.setString(3, eng.getCodItemCompon());
        pstmt.setString(4, eng.getQtdNecessaria());
        pstmt.setDate(5, eng.getDatValidadeIni());
        pstmt.setDate(6, eng.getDatValidadeFim());
        pstmt.setInt(7, eng.getCodCentCusto());
        toReturn = pstmt.execute();
        pstmt.close();
        return toReturn;

    } */
    public boolean insertEstruturaProdutos(EngenhariaProduto eng) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        boolean toReturn = false;
        Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
        con.setAutoCommit(false);
        PreparedStatement pstmt;
        
        String sql = " SELECT val_parametro "
                   + "  FROM  log_val_parametro "
                   + "  WHERE empresa = ? "
                   + "  AND   parametro = RPad('man_seq_estrutura',30) "
                   + "  FOR UPDATE ";
        
        pstmt = con.prepareStatement(sql);
        pstmt.setString(1, sysVariaveis.getCodEmpresa());
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()){
            
            try {
                int numSequencia = Integer.parseInt(rs.getString("val_parametro").trim()) + 1;
                
                if (numSequencia > 0){
                
                    sql = " INSERT INTO estrut_grade (COD_EMPRESA,COD_ITEM_PAI,COD_GRADE_1,COD_GRADE_2,COD_GRADE_3,COD_GRADE_4,COD_GRADE_5,COD_ITEM_COMPON,COD_GRADE_COMP_1,"
                    + " COD_GRADE_COMP_2,COD_GRADE_COMP_3,COD_GRADE_COMP_4,COD_GRADE_COMP_5,QTD_NECESSARIA,PCT_REFUG,DAT_VALIDADE_INI,DAT_VALIDADE_FIM,TMP_RESSUP_SOBR,COD_CENT_CUST,NUM_SEQUENCIA,COD_POSICAO) "
                    + " VALUES (?,?,' ',' ',' ',' ',' ',?,' ',' ',' ',' ',' ',?,0,?,?,0,?,?,?) ";

                    pstmt = con.prepareStatement(sql);
                    pstmt.setString(1, eng.getCodEmpresa());
                    pstmt.setString(2, eng.getCodItem());
                    pstmt.setString(3, eng.getCodItemCompon());
                    pstmt.setString(4, eng.getQtdNecessaria());
                    pstmt.setDate(5, eng.getDatValidadeIni());
                    pstmt.setDate(6, eng.getDatValidadeFim());
                    pstmt.setInt(7, eng.getCodCentCusto());
                    pstmt.setInt(8, numSequencia);
                    pstmt.setInt(9, eng.getCodPosicao());

                    if (pstmt.executeUpdate() == 1){
                        
                        sql = " UPDATE log_val_parametro "
                            + "  SET   val_parametro = To_Char(?) "
                            + "  WHERE empresa = ? "
                            + "  AND   parametro = RPad('man_seq_estrutura',30) ";
                        
                        pstmt = con.prepareStatement(sql);
                        pstmt.setString(1, String.valueOf(numSequencia));
                        pstmt.setString(2, eng.getCodEmpresa());
                        
                        if (pstmt.executeUpdate() == 1){
                            con.commit();
                            toReturn = true;
                        } else {
                            con.rollback();
                        }
                        
                    } else {
                        con.rollback();
                    }
                } else {
                    con.rollback();
                }
                
                
            } catch(Exception e){
                con.rollback();
                e.printStackTrace();
            }
        
        } else {
            con.rollback();
        }
        
        rs.close();
        pstmt.close();
        
        return toReturn;

    }
    
    public boolean validaItem(String codItem, String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        boolean toReturn = false;

        String sql = " SELECT cod_item FROM ITEM WHERE COD_ITEM = rpad(?,15) AND COD_EMPRESA = ? ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codItem);
        pstmt.setString(2, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        
        toReturn=rs.next();
        
        pstmt.close();
        return toReturn;

    }

    public List<EngenhariaProduto> estruturaProdutos(String codItem, String grade1,
            String grade2, String grade3,
            String grade4, String grade5,
            String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<EngenhariaProduto> toReturn = new LinkedList<EngenhariaProduto>();
        String sql = " SELECT  COD_EMPRESA   "
                + "            COD_ITEM_PAI, "
                + "            COD_GRADE_1, "
                + "            COD_GRADE_2, "
                + "            COD_GRADE_3, "
                + "            COD_GRADE_4, "
                + "            COD_GRADE_5, "
                + "            COD_ITEM_COMPON, "
                + "            QTD_NECESSARIA,"
                + "            DAT_VALIDADE_INI,"
                + "            DAT_VALIDADE_FIM,"
                + "            COD_CENT_CUST "
                + " FROM       ESTRUT_GRADE ES1 "
                + " where      ES1.COD_EMPRESA = ? "
                + " AND       ( "
                + "            (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM IS NULL) "
                + "             OR (ES1.DAT_VALIDADE_INI IS NULL AND ES1.DAT_VALIDADE_FIM >= SYSDATE) "
                + "             OR (ES1.DAT_VALIDADE_FIM IS NULL AND ES1.DAT_VALIDADE_INI <= SYSDATE) "
                + "             OR (SYSDATE BETWEEN ES1.DAT_VALIDADE_INI AND ES1.DAT_VALIDADE_FIM)) "
                + " AND        ES1.COD_ITEM_PAI = RPAD(?, 15) "
                + " AND       (ES1.COD_GRADE_1 = RPAD(?, 15) OR ES1.COD_GRADE_1 = ' ') "
                + " AND       (ES1.COD_GRADE_2 = RPAD(?, 15) OR ES1.COD_GRADE_2 = ' ') "
                + " AND       (ES1.COD_GRADE_3 = RPAD(?, 15) OR ES1.COD_GRADE_3 = ' ') "
                + " AND       (ES1.COD_GRADE_4 = RPAD(?, 15) OR ES1.COD_GRADE_4 = ' ') "
                + " AND       (ES1.COD_GRADE_5 = RPAD(?, 15) OR ES1.COD_GRADE_5 = ' ') ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, codItem);
        pstmt.setString(3, grade1);
        pstmt.setString(4, grade2);
        pstmt.setString(5, grade3);
        pstmt.setString(6, grade4);
        pstmt.setString(7, grade5);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            EngenhariaProduto dto = new EngenhariaProduto();
            populateEstrutProduto(dto, rs);
            toReturn.add(dto);
        }
        pstmt.close();
        rs.close();
        return toReturn;

    }

    private void populateEstrutProduto(EngenhariaProduto dto, ResultSet rs) throws SQLException {
        dto.setCodItem(rs.getString("COD_ITEM_PAI"));
        dto.setNumGrade1(rs.getString("COD_GRADE_1"));
        dto.setNumGrade2(rs.getString("COD_GRADE_2"));
        dto.setNumGrade3(rs.getString("COD_GRADE_3"));
        dto.setNumGrade4(rs.getString("COD_GRADE_4"));
        dto.setNumGrade5(rs.getString("COD_GRADE_5"));
        dto.setCodItemCompon(rs.getString("COD_ITEM_COMPON"));
        dto.setQtdNecessaria(rs.getString("QTD_NECESSARIA"));
        dto.setDatValidadeIni(rs.getDate("DAT_VALIDADE_INI"));
        dto.setDatValidadeFim(rs.getDate("DAT_VALIDADE_FIM"));
        dto.setCodCentCusto(rs.getInt("COD_CENT_CUST"));
    }

    public String[] buscaItemDesc(String codItem, String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        String[] desc = new String[2];
        String sql = " SELECT    DEN_ITEM,"
                + "           IES_TIP_ITEM "
                + " FROM      ITEM "
                + " WHERE     COD_ITEM = ? "
                + " AND       COD_EMPRESA = ?";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codItem);
        pstmt.setString(2, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            desc[0] = rs.getString("DEN_ITEM");
            desc[1] = rs.getString("IES_TIP_ITEM");
        } else {
            desc[0] = "Não Encontrado";
            desc[1] = "Não Encontrado";
        }
        pstmt.close();
        rs.close();
        return desc;

    }

    public EngenhariaProduto conteudoItem(String codItem, String codEmpresa) throws SQLException, IOException, FileNotFoundException, ClassNotFoundException {
        EngenhariaProduto conteudoItem = new EngenhariaProduto();

        String sql = " SELECT    I.DEN_ITEM, "
                + "           I.DEN_ITEM_REDUZ, "
                + "           IM.IES_PLANEJAMENTO "
                + " FROM      ITEM_MAN IM,  "
                + "           ITEM I "
                + " WHERE     IM.COD_EMPRESA = I.COD_EMPRESA "
                + " AND       IM.COD_ITEM = I.COD_ITEM "
                + " AND       I.COD_EMPRESA = ? "
                + " AND       trim (I.COD_ITEM) = trim (?)";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, codItem);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            conteudoItem.setDenItem(rs.getString("DEN_ITEM"));
            conteudoItem.setDenItemReduz(rs.getString("DEN_ITEM_REDUZ"));
            conteudoItem.setIesPlanejamento(rs.getString("IES_PLANEJAMENTO"));
        }
        pstmt.close();
        rs.close();
        return conteudoItem;
    }

    public List<EngenhariaProduto> conteudoItemEsp(String codItem, String codEmpresa) throws SQLException, IOException, FileNotFoundException, ClassNotFoundException {
        List<EngenhariaProduto> lista = new LinkedList<EngenhariaProduto>();

        String sql = " SELECT    DES_ESP_ITEM "
                + " FROM      ITEM_ESP  "
                + " WHERE     COD_ITEM = ? "
                + " AND       COD_EMPRESA = ? ";
        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codItem);
        pstmt.setString(2, codEmpresa);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            EngenhariaProduto dto = new EngenhariaProduto();
            dto.setEspicificacaoItem(rs.getString("DES_ESP_ITEM"));
            lista.add(dto);
        }
        pstmt.close();
        rs.close();
        return lista;
    }

    public List<EngenhariaProduto> processoEstrutura(String codItem, String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<EngenhariaProduto> processos = new LinkedList<EngenhariaProduto>();

        String sql = " SELECT DISTINCT  MPI.EMPRESA, "
                   + "          MPI.ITEM, "
                   + "          I.DEN_ITEM_REDUZ, "
                   + "          IM.COD_ROTEIRO, "
                   + "          R.DEN_ROTEIRO, "
                   + "          IM.NUM_ALTERN_ROTEIRO, " 
                   + "          MPI.SEQ_OPERACAO, "
                   + "          MPI.OPERACAO, "
                   + "          O.DEN_OPERAC, "
                   + "          MPI.CENTRO_TRABALHO, "
                   + "          MPI.ARRANJO, "
                   + "          MPI.CENTRO_CUSTO, "
                   + "          MPI.QTD_PECAS_CICLO, "
                   + "          MPI.QTD_TEMPO, "
                   + "          MPI.QTD_TEMPO_SETUP, "
                   + "          MPI.APONTAR_OPERACAO, "
                   + "          MPI.IMPRIMIR_OPERACAO, "
                   + "          MPI.OPERACAO_FINAL, "
                   + "          MPI.VALIDADE_INICIAL, "
                   + "          MPI.VALIDADE_FINAL, "
                   + "          MPI.PCT_RETRABALHO "
                   + " FROM     MAN_PROCESSO_ITEM MPI, " 
                   + "          ITEM I, "
                   + "          ITEM_MAN IM, "
                   + "          ROTEIRO R, "
                   + "          OPERACAO O "
                   + " WHERE    MPI.EMPRESA = I.COD_EMPRESA "
                   + " AND      MPI.ITEM = I.COD_ITEM "
                   + " AND      I.COD_EMPRESA = IM.COD_EMPRESA " 
                   + " AND      I.COD_ITEM = IM.COD_ITEM "
                   + " AND      IM.COD_ROTEIRO = R.COD_ROTEIRO "
                   + " AND      MPI.ROTEIRO = R.COD_ROTEIRO "
                   + " AND      MPI.EMPRESA = O.COD_EMPRESA "
                   + " AND      MPI.OPERACAO = O.COD_OPERAC "
                   + " AND      MPI.EMPRESA = ? "
                   + " AND      MPI.ITEM = ? "
                   + " ORDER BY MPI.SEQ_OPERACAO ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, codItem);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            EngenhariaProduto dto = new EngenhariaProduto();
            populateProcessoItem(dto, rs);
            processos.add(dto);
        }
        pstmt.close();
        rs.close();
        return processos;

    }

    private void populateProcessoItem(EngenhariaProduto dto, ResultSet rs) throws SQLException {
        dto.setCodEmpresa(rs.getString("EMPRESA"));
        dto.setCodItem(rs.getString("ITEM"));
        dto.setDenItemReduz(rs.getString("DEN_ITEM_REDUZ"));
        dto.setCodRoteiro(rs.getString("COD_ROTEIRO"));
        dto.setDenRoteiro(rs.getString("DEN_ROTEIRO"));
        dto.setNumAlternRoterio(rs.getString("NUM_ALTERN_ROTEIRO"));
        dto.setNumSeqOperac(rs.getInt("SEQ_OPERACAO"));
        dto.setCodOperac(rs.getString("OPERACAO"));
        dto.setDemOperac(rs.getString("DEN_OPERAC"));
        dto.setCodCentTrab(rs.getString("CENTRO_TRABALHO"));
        dto.setCodArranjo(rs.getString("ARRANJO"));
        dto.setCodCentCusto(rs.getInt("CENTRO_CUSTO"));
        dto.setQtdPecasCiclo(rs.getDouble("QTD_PECAS_CICLO"));
        dto.setQtdHoras(rs.getDouble("QTD_TEMPO"));
        dto.setQtdHorasSetup(rs.getDouble("QTD_TEMPO_SETUP"));
        dto.setIesApontamento(rs.getString("APONTAR_OPERACAO"));
        dto.setIesImpressao(rs.getString("IMPRIMIR_OPERACAO"));
        dto.setIesOperFinal(rs.getString("OPERACAO_FINAL"));
        dto.setDatValidadeIni(rs.getDate("VALIDADE_INICIAL"));
        dto.setDatValidadeFim(rs.getDate("VALIDADE_FINAL"));
        dto.setPctRefug(rs.getDouble("PCT_RETRABALHO"));
    }

    public List<EngenhariaProduto> processoEstruturaTexto(String codItem,
            int seq,
            String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<EngenhariaProduto> processos = new LinkedList<EngenhariaProduto>();

        String sql = " SELECT  DISTINCT "
                   + "         I.COD_EMPRESA, "
                   + "         I.COD_ITEM, "
                   + "         I.DEN_ITEM_REDUZ, "
                   + "         MPI.ROTEIRO, "
                   + "         R.DEN_ROTEIRO, " 
                   + "         MPI.ROTEIRO_ALTERNATIVO, "                                             
                   + "         MPI.SEQ_OPERACAO, "
                   + "         MPI.OPERACAO, "
                   + "         O.DEN_OPERAC, "
                   + "         MTP.TIP_TEXTO, "                                     
                   + "         MTP.TEXTO_PROCESSO "
                /* + "         MAE.DAT_ALTERACAO, " 
                   + "         MAE.HOR_ALTERACAO, "
                   + "         MAE.USU_ALTER " */
                   + " FROM    ITEM I, "
                   + "         MAN_PROCESSO_ITEM MPI, "
                   + "         MAN_TEXTO_PROCESSO MTP, "
                   + "         USUARIO U, "
                   + "         ROTEIRO R, "
                   + "         OPERACAO O "
                // + "         MAN_AUDIT_ENG MAE "
                   + " WHERE   I.COD_EMPRESA = MPI.EMPRESA "
                   + " AND     I.COD_ITEM = MPI.ITEM "                                            
                   + " AND     U.COD_EMPRESA = MPI.EMPRESA "
                   + " AND     MPI.EMPRESA = O.COD_EMPRESA "
                   + " AND     MPI.OPERACAO = O.COD_OPERAC "
                   + " AND     MPI.EMPRESA = R.COD_EMPRESA "
                   + " AND     MPI.ROTEIRO = R.COD_ROTEIRO "
                   + " AND     MPI.EMPRESA = MTP.EMPRESA "
                   + " AND     MPI.SEQ_PROCESSO = MTP.SEQ_PROCESSO "
                /* + " AND     MPI.EMPRESA = MAE.EMPRESA " 
                   + " AND     (MPI.**descobrir campo**) = Trim (MAE.PARAMETRO_1) " */
                   + " AND     MPI.EMPRESA = ? "
                   + " AND     I.COD_ITEM = ? "
                   + " AND     MPI.SEQ_OPERACAO = ? ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, codItem);
        pstmt.setInt(3, seq);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            EngenhariaProduto dto = new EngenhariaProduto();
            populateProcessoItemTexto(dto, rs);
            processos.add(dto);
        }
        pstmt.close();
        rs.close();
        return processos;

    }

    private void populateProcessoItemTexto(EngenhariaProduto dto, ResultSet rs) throws SQLException {
        dto.setCodEmpresa(rs.getString("COD_EMPRESA"));
        dto.setCodItem(rs.getString("COD_ITEM"));
        dto.setDenItemReduz(rs.getString("DEN_ITEM_REDUZ"));
        dto.setCodRoteiro(rs.getString("ROTEIRO"));
        dto.setDenRoteiro(rs.getString("DEN_ROTEIRO"));
        dto.setNumAlternRoterio(rs.getString("ROTEIRO_ALTERNATIVO"));
        dto.setNumSeqOperac(rs.getInt("SEQ_OPERACAO"));
        dto.setCodOperac(rs.getString("OPERACAO"));
        dto.setDemOperac(rs.getString("DEN_OPERAC"));
        dto.setIesTipo(rs.getString("TIP_TEXTO"));
        dto.setTexProcesso(rs.getString("TEXTO_PROCESSO"));
        /*dto.setDatAlteracao(rs.getDate("DAT_ALTERACAO")); Campos que usavam a tabela MAN_AUDIT_ENG
        dto.setHorAlteracao(rs.getString("HOR_ALTERACAO"));
        dto.setUsuAlteracao(rs.getString("USU_ALTER"));*/
    }

    public List<EngenhariaProduto> listaMestre(String item,
            String iesTipItem,
            String codEmpresa) throws ClassNotFoundException, FileNotFoundException, IOException, SQLException {
        List<EngenhariaProduto> lista = new LinkedList<EngenhariaProduto>();

        String sql = " SELECT DISTINCT I.COD_ITEM, "
                + "           I.DEN_ITEM, "
                + "           I.IES_TIP_ITEM, "
                + "           CD.TEX_OBSERV "
                + " FROM      CAD_DES CD, "
                + "           ITEM I "
                + " WHERE     CD.COD_EMPRESA = I.COD_EMPRESA "
                + " AND       CD.COD_ITEM = I.COD_ITEM "
                + " AND       CD.SEQ_VERSAO = 1 "
                + " and       i.cod_empresa = ? ";


        if (!(item.isEmpty())) {
            if (!(item.length() == 1 && item.contains("*"))) {
                sql += " AND       I.COD_ITEM like ? ";
            }
        }

        if (!(iesTipItem.isEmpty())) {
            sql += " AND       I.IES_TIP_ITEM = ? ";
        }


        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        if (!(item.isEmpty()) && !(iesTipItem.isEmpty())) {
            pstmt.setString(1, codEmpresa);
            pstmt.setString(2, item);
            pstmt.setString(3, iesTipItem);
        } else if (!(item.isEmpty())) {
            pstmt.setString(1, codEmpresa);
            pstmt.setString(2, item);
        } else if (!(iesTipItem.isEmpty())) {
            pstmt.setString(1, codEmpresa);
            pstmt.setString(2, iesTipItem);
        }
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            EngenhariaProduto dto = new EngenhariaProduto();
            populateProcessoListaMestre(dto, rs);
            lista.add(dto);
        }
        rs.close();
        pstmt.close();
        return lista;
    }

    private void populateProcessoListaMestre(EngenhariaProduto dto, ResultSet rs) throws SQLException {
        dto.setCodItem(rs.getString("COD_ITEM"));
        dto.setDenItem(rs.getString("DEN_ITEM"));
        dto.setIesTipItem(rs.getString("IES_TIP_ITEM"));
        dto.setCaminho(rs.getString("TEX_OBSERV"));
    }

    public boolean getTipoArq(String cod_item, int tipo, String codEmpresa) throws SQLException, IOException, FileNotFoundException, ClassNotFoundException {
        boolean retorno = false;

        String sql = "  SELECT  NUM_VERSAO "
                + "  FROM    CAD_DES "
                + "  WHERE   cod_empresa = ? "
                + "  and     COD_ITEM = ? "
                + "  AND     Trim(NUM_VERSAO) = ? ";

        PreparedStatement pstmt = getOraclePreparedStatement(sql);
        pstmt.setString(1, codEmpresa);
        pstmt.setString(2, cod_item);
        if (tipo == 1) {
            pstmt.setString(3, "PDF");
        } else if (tipo == 2) {
            pstmt.setString(3, "DXF");
        } else if (tipo == 3) {
            pstmt.setString(3, "X_T");
        }

        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            retorno = true;
        }

        return retorno;
    }
}
