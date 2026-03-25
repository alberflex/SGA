/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.CadastroRegiaoDTO;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author ppereira
 */
public class albCadastroRegiaoDAO {
    
    
    public List<CadastroRegiaoDTO> Busca (String codRegiao,String denRegiao) {
    List<CadastroRegiaoDTO> toReturn = new LinkedList<CadastroRegiaoDTO>();
    String sql = " SELECT * FROM alb_regiao WHERE cod_regiao LIKE ? AND UPPER(den_regiao) LIKE ? ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, "%"+codRegiao+"%");
        stmt.setString(2, "%"+denRegiao+"%");
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            CadastroRegiaoDTO dto = new CadastroRegiaoDTO();
            dto.setCod_regiao(rs.getInt("cod_regiao"));
            dto.setDen_regiao(rs.getString("den_regiao"));
            toReturn.add(dto);
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    
    public boolean ExisteCadastroNaTabela() throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_regiao ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {toReturn = true;}}
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
        return toReturn;
    }
    
        public boolean ExisteCadastroNaTabelaRegiaoCidade(String cod_regiao) throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_cidade_regiao WHERE Trim(cod_regiao) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, cod_regiao);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {toReturn = true;}}
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
        return toReturn;
    }
        
    public void UpdadeNomeRegiaoTabelaRegiaoCidade(String denRegiao, String codRegiao) throws IOException {
        String sql = " UPDATE alb_cidade_regiao SET den_regiao = ? "
                + " WHERE Trim(cod_regiao) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, denRegiao);
            stmt.setString(2, codRegiao);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
        
        
    public int NovoID() throws IOException {
        int toReturn = 0;
        String sql = "SELECT max(COD_REGIAO + 1) FROM alb_regiao ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = rs.getInt(1);}
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
        return toReturn ;
    }
        public boolean NomeRegiaoJaFoiGravado(String den_regiao) throws IOException {
        boolean toReturn = false;
        String sql = " SELECT count(den_regiao) FROM alb_regiao where Trim(den_regiao) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, den_regiao);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {toReturn = true;}}
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
        return toReturn;
    }
    
        public void InsertCodRegiao(int codRegiao, String denRegiao) throws IOException{
        String sql = " INSERT INTO alb_regiao "
                + " VALUES (?,?)";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, codRegiao);
            stmt.setString(2, denRegiao);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }  
        
    public void UpdadeCodRegiao(String denRegiao, String codRegiao) throws IOException {
        String sql = " UPDATE alb_regiao SET den_regiao = ? "
                + " WHERE Trim(cod_regiao) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, denRegiao);
            stmt.setString(2, codRegiao);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
            
    public void DeleteCodRegiao (String codRegiao) throws IOException{
         String sql = "DELETE from alb_regiao "
                 + " WHERE Trim(cod_regiao)  = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codRegiao);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
    
}
