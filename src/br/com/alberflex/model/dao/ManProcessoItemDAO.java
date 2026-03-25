/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.ManProcessoItem;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 * @author icorrea
 * @since 24/01/2020
 * @version 1.0
 */
public class ManProcessoItemDAO {
    
    public boolean inserir(Connection con, ManProcessoItem manProcessoItem) throws SQLException, Throwable {
        String insert = " INSERT INTO MAN_PROCESSO_ITEM "
                + "              (EMPRESA, ITEM, CONTEUDO_GRADE_1, CONTEUDO_GRADE_2, CONTEUDO_GRADE_3, CONTEUDO_GRADE_4, "
                + "               CONTEUDO_GRADE_5, ROTEIRO, ROTEIRO_ALTERNATIVO, SEQ_OPERACAO, PRIORIDADE, OPERACAO, "
                + "               CENTRO_TRABALHO, ARRANJO, CENTRO_CUSTO, QTD_TEMPO, QTD_PECAS_CICLO, QTD_TEMPO_SETUP, "
                + "               APONTAR_OPERACAO, IMPRIMIR_OPERACAO, OPERACAO_FINAL, PCT_RETRABALHO, VALIDADE_INICIAL, "
                + "               VALIDADE_FINAL, SEQ_OPERACAO_GRADE, SEQ_PROCESSO, SEQ_PROCESSO_PROTOTIPO, TEXTO_OPERACAO, "
                + "               TIP_TEMPO, CONSIDERA_LOCAL_DOCUM, PLANEJA_OPERACAO) "
                + "       VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        PreparedStatement pstmt = con.prepareStatement(insert);
        int contParam = 1;
        pstmt.setString(contParam++, manProcessoItem.getEmpresa());
        pstmt.setString(contParam++, manProcessoItem.getItem());
        pstmt.setString(contParam++, manProcessoItem.getConteudoGrade1());
        pstmt.setString(contParam++, manProcessoItem.getConteudoGrade2());
        pstmt.setString(contParam++, manProcessoItem.getConteudoGrade3());
        pstmt.setString(contParam++, manProcessoItem.getConteudoGrade4());
        pstmt.setString(contParam++, manProcessoItem.getConteudoGrade5());
        pstmt.setString(contParam++, manProcessoItem.getRoteiro());
        pstmt.setInt(contParam++, manProcessoItem.getRoteiroAlternativo());
        pstmt.setLong(contParam++, manProcessoItem.getSeqOperacao());
        pstmt.setLong(contParam++, manProcessoItem.getPrioridade());
        pstmt.setString(contParam++, manProcessoItem.getOperacao());
        pstmt.setString(contParam++, manProcessoItem.getCentroTrabalho());
        pstmt.setString(contParam++, manProcessoItem.getArranjo());
        pstmt.setInt(contParam++, manProcessoItem.getCentroCusto());
        pstmt.setBigDecimal(contParam++, manProcessoItem.getQtdTempo());
        pstmt.setBigDecimal(contParam++, manProcessoItem.getQtdPecasCiclo());
        pstmt.setBigDecimal(contParam++, manProcessoItem.getQtdTempoSetup());
        pstmt.setString(contParam++, manProcessoItem.getApontarOperacao());
        pstmt.setString(contParam++, manProcessoItem.getImprimirOperacao());
        pstmt.setString(contParam++, manProcessoItem.getOperacaoFinal());
        pstmt.setBigDecimal(contParam++, manProcessoItem.getPctRetrabalho());
        pstmt.setDate(contParam++, (manProcessoItem.getValidadeInicial() == null ? null 
                : new Date(manProcessoItem.getValidadeInicial().getTime())));
        pstmt.setDate(contParam++, (manProcessoItem.getValidadeFinal() == null ? null 
                : new Date(manProcessoItem.getValidadeFinal().getTime())));
        pstmt.setLong(contParam++, manProcessoItem.getSeqOperacaoGrade());
        pstmt.setLong(contParam++, manProcessoItem.getSeqProcesso());
        if (manProcessoItem.getSeqProcessoPrototipo() == 0) {
            pstmt.setString(contParam++, null);
        } else {
            pstmt.setLong(contParam++, manProcessoItem.getSeqProcessoPrototipo());
        }
        pstmt.setString(contParam++, manProcessoItem.getTextoOperacao());
        pstmt.setString(contParam++, manProcessoItem.getTipTempo());
        pstmt.setString(contParam++, manProcessoItem.getConsideraLocalDocum());
        pstmt.setString(contParam++, manProcessoItem.getPlanejaOperacao());
        boolean toReturn = (pstmt.executeUpdate() == 1);
        pstmt.close();
        return toReturn;
    }
    
    public List<ManProcessoItem> listar(ManProcessoItem manProcessoItem) 
            throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        
        List<ManProcessoItem> toReturn = new LinkedList<>();
        String sql = " SELECT EMPRESA, ITEM, CONTEUDO_GRADE_1, CONTEUDO_GRADE_2, CONTEUDO_GRADE_3, "
                + "           CONTEUDO_GRADE_4, CONTEUDO_GRADE_5, ROTEIRO, ROTEIRO_ALTERNATIVO, SEQ_OPERACAO, "
                + "           PRIORIDADE, OPERACAO, CENTRO_TRABALHO, ARRANJO, CENTRO_CUSTO, QTD_TEMPO, QTD_PECAS_CICLO, "
                + "           QTD_TEMPO_SETUP, APONTAR_OPERACAO, IMPRIMIR_OPERACAO, OPERACAO_FINAL, PCT_RETRABALHO, "
                + "           VALIDADE_INICIAL, VALIDADE_FINAL, SEQ_OPERACAO_GRADE, SEQ_PROCESSO, SEQ_PROCESSO_PROTOTIPO, "
                + "           TEXTO_OPERACAO, TIP_TEMPO, CONSIDERA_LOCAL_DOCUM, PLANEJA_OPERACAO "
                + "    FROM   MAN_PROCESSO_ITEM " 
                + "    WHERE  EMPRESA = ? "
                + "    AND    ITEM = RPAD(?,15) "
                + "    ORDER BY SEQ_OPERACAO "; 
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        pstmt.setString(1, manProcessoItem.getEmpresa());
        pstmt.setString(2, manProcessoItem.getItem());
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            ManProcessoItem m = new ManProcessoItem();
            m.setEmpresa(rs.getString("EMPRESA"));
            m.setItem(rs.getString("ITEM"));
            m.setConteudoGrade1(rs.getString("CONTEUDO_GRADE_1"));
            m.setConteudoGrade2(rs.getString("CONTEUDO_GRADE_2"));
            m.setConteudoGrade3(rs.getString("CONTEUDO_GRADE_3"));
            m.setConteudoGrade4(rs.getString("CONTEUDO_GRADE_4"));
            m.setConteudoGrade5(rs.getString("CONTEUDO_GRADE_5"));
            m.setRoteiro(rs.getString("ROTEIRO"));
            m.setRoteiroAlternativo(rs.getInt("ROTEIRO_ALTERNATIVO"));
            m.setSeqOperacao(rs.getLong("SEQ_OPERACAO"));
            m.setPrioridade(rs.getLong("PRIORIDADE"));
            m.setOperacao(rs.getString("OPERACAO"));
            m.setCentroTrabalho(rs.getString("CENTRO_TRABALHO"));
            m.setArranjo(rs.getString("ARRANJO"));
            m.setCentroCusto(rs.getInt("CENTRO_CUSTO"));
            m.setQtdTempo(rs.getBigDecimal("QTD_TEMPO"));
            m.setQtdPecasCiclo(rs.getBigDecimal("QTD_PECAS_CICLO"));
            m.setQtdTempoSetup(rs.getBigDecimal("QTD_TEMPO_SETUP"));
            m.setApontarOperacao(rs.getString("APONTAR_OPERACAO"));
            m.setImprimirOperacao(rs.getString("IMPRIMIR_OPERACAO"));
            m.setOperacaoFinal(rs.getString("OPERACAO_FINAL"));
            m.setPctRetrabalho(rs.getBigDecimal("PCT_RETRABALHO"));
            m.setValidadeInicial(rs.getDate("VALIDADE_INICIAL"));
            m.setValidadeFinal(rs.getDate("VALIDADE_FINAL"));
            m.setSeqOperacaoGrade(rs.getLong("SEQ_OPERACAO_GRADE"));
            m.setSeqProcesso(rs.getLong("SEQ_PROCESSO"));
            m.setSeqProcessoPrototipo(rs.getLong("SEQ_PROCESSO_PROTOTIPO"));
            m.setTextoOperacao(rs.getString("TEXTO_OPERACAO"));
            m.setTipTempo(rs.getString("TIP_TEMPO"));
            m.setConsideraLocalDocum(rs.getString("CONSIDERA_LOCAL_DOCUM"));
            m.setPlanejaOperacao(rs.getString("PLANEJA_OPERACAO"));
            toReturn.add(m);
        }
        
        return toReturn;
        
    }
    
}
