/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Empresa;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 * @author icorrea
 * @version 2.0
 * @update 05/02/2020 - icorrea
 */
public class EmpresaDAO {
    
    private Empresa popular(ResultSet rs) throws SQLException {
        Empresa e = new Empresa();
        e.setCodEmpresa(rs.getString("COD_EMPRESA"));
        e.setDenEmpresa(rs.getString("DEN_EMPRESA"));
        e.setDenReduz(rs.getString("DEN_REDUZ"));
        e.setEndEmpresa(rs.getString("END_EMPRESA"));
        e.setDenBairro(rs.getString("DEN_BAIRRO"));
        e.setDenMunic(rs.getString("DEN_MUNIC"));
        e.setUniFeder(rs.getString("UNI_FEDER"));
        e.setInsEstadual(rs.getString("INS_ESTADUAL"));
        e.setNumCgc(rs.getString("NUM_CGC"));
        e.setNumCaixaPostal(rs.getString("NUM_CAIXA_POSTAL"));
        e.setCodCep(rs.getString("COD_CEP"));
        e.setNumTelefone(rs.getString("NUM_TELEFONE"));
        e.setNumTelex(rs.getString("NUM_TELEX"));
        e.setNumFax(rs.getString("NUM_FAX"));
        e.setEndTelegraf(rs.getString("END_TELEGRAF"));
        e.setNumRegJunta(rs.getString("NUM_REG_JUNTA"));
        e.setDatIncluJunta(rs.getDate("DAT_INCLU_JUNTA"));
        e.setIesFilial(rs.getString("IES_FILIAL"));
        e.setDatFundacao(rs.getDate("DAT_FUNDACAO"));
        e.setCodCliente(rs.getString("COD_CLIENTE"));
        return e;
    }
    
    public String getEmpresa(String vCNPJ){
        String codEmpresa = "";
        
        if (vCNPJ.length() == 14){
            vCNPJ = "0" + vCNPJ;
        }
        
        String sql = " SELECT cod_empresa FROM empresa "
                   + "     WHERE cod_cliente = ?" ;

        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, vCNPJ);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                codEmpresa = rs.getString("cod_empresa");
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return codEmpresa;
    }
    
    public List<Empresa> listar() throws ClassNotFoundException, IOException, FileNotFoundException, SQLException {
        List<Empresa> toReturn = new LinkedList<>();
        String sql = " SELECT COD_EMPRESA, DEN_EMPRESA, DEN_REDUZ, END_EMPRESA, DEN_BAIRRO, DEN_MUNIC, UNI_FEDER, "
                + "           INS_ESTADUAL, NUM_CGC, NUM_CAIXA_POSTAL, COD_CEP, NUM_TELEFONE, NUM_TELEX, NUM_FAX, "
                + "           END_TELEGRAF, NUM_REG_JUNTA, DAT_INCLU_JUNTA, IES_FILIAL, DAT_FUNDACAO, COD_CLIENTE " 
                + "    FROM   EMPRESA "
                + "    ORDER BY COD_EMPRESA ";
        PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        while (rs.next()) {
            toReturn.add(this.popular(rs));
        }
        return toReturn;
    }
    
}
