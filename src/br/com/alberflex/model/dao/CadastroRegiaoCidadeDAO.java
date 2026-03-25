/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.CadastroRegiaoCidadeDTO;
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
public class CadastroRegiaoCidadeDAO {
    
    public List<CadastroRegiaoCidadeDTO> Busca (String denRegiao,String denCidade,String uf, String id_reg_cid, String cod_regiao, String cod_cidade) {
    List<CadastroRegiaoCidadeDTO> toReturn = new LinkedList<CadastroRegiaoCidadeDTO>();
    String sql = " SELECT * FROM alb_cidade_regiao WHERE UPPER(den_regiao) LIKE ? AND UPPER(den_cidade) LIKE ? AND UPPER(uf) LIKE ? AND UPPER(id_reg_cid) LIKE ? AND UPPER(cod_regiao) LIKE ? AND UPPER(cod_cidade) LIKE ? ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, "%"+denRegiao+"%");
        stmt.setString(2, "%"+denCidade+"%");
        stmt.setString(3, "%"+uf+"%");
        stmt.setString(4, "%"+id_reg_cid+"%");
        stmt.setString(5, "%"+cod_regiao+"%");
        stmt.setString(6, "%"+cod_cidade+"%");
        
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            CadastroRegiaoCidadeDTO dto = new CadastroRegiaoCidadeDTO();
            dto.setId_reg_cid(rs.getInt("id_reg_cid"));
            dto.setCod_regiao(rs.getString("cod_regiao"));
            dto.setDen_regiao(rs.getString("den_regiao"));
            dto.setUf(rs.getString("uf"));
            dto.setCod_cidade(rs.getString("cod_cidade"));
            dto.setDen_cidade(rs.getString("den_cidade"));
            toReturn.add(dto);
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    
    public List<CadastroRegiaoDTO> BuscaRegiao () {
    List<CadastroRegiaoDTO> toReturn = new LinkedList<CadastroRegiaoDTO>();
    String sql = " SELECT * FROM alb_regiao ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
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
        
    public String BuscaCodRegiao (String den_regiao) {
    String toReturn = "";
    String sql = " SELECT cod_regiao FROM alb_regiao WHERE trim(den_regiao) = ? ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, den_regiao);
        ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = rs.getString("cod_regiao");}
            rs.close();
            stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    
    public String BuscaCodCidade (String den_cidade, String cod_uni_feder) {
    String toReturn = "";
    String sql = " SELECT cod_cidade FROM cidades WHERE trim(den_cidade) = ? AND trim(cod_uni_feder) = ?  ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, den_cidade);
        stmt.setString(2, cod_uni_feder);
        ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = rs.getString("cod_cidade");}
            rs.close();
            stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
        
    public List<String> BuscaCidade (String Uf) {
    List<String> toReturn = new LinkedList<String>();
    String sql = " SELECT den_cidade FROM cidades WHERE cod_uni_feder = ? ORDER BY cod_cidade ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, Uf);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            toReturn.add(rs.getString("den_cidade"));
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    
    public boolean ExisteCadastroNaTabela() throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_cidade_regiao ";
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
    
    public boolean ExisteEsteCadastroNaTabela(String cod_regiao, String cod_cidade) throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_cidade_regiao WHERE Trim(cod_regiao) = ? AND Trim(cod_cidade) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, cod_regiao);
            stmt.setString(2, cod_cidade);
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
        
    public int NovoID() throws IOException {
        int toReturn = 0;
        String sql = "SELECT max(id_reg_cid + 1) FROM alb_cidade_regiao ";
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
    
    public void UpdadeRegiaoCidade(String cod_regiao, String den_regiao, String uf, String cod_cidade, String den_cidade, String id_reg_cid) throws IOException {
        String sql = " UPDATE alb_cidade_regiao SET cod_regiao = ? , den_regiao = ? , uf = ? , cod_cidade = ? , den_cidade = ? "
                + " WHERE Trim(id_reg_cid) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, cod_regiao);
            stmt.setString(2, den_regiao);
            stmt.setString(3, uf);
            stmt.setString(4, cod_cidade);
            stmt.setString(5, den_cidade);
            stmt.setString(6, id_reg_cid);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
        
    public void InsertCodRegiaoCidade(int id_reg_cid, String codRegiao, String denRegiao, String uf, String codCidade, String denCidade) throws IOException{
        String sql = " INSERT INTO alb_cidade_regiao "
                + " VALUES (?,?,?,?,?,?)";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id_reg_cid);
            stmt.setString(2, codRegiao);
            stmt.setString(3, denRegiao);
            stmt.setString(4, uf);
            stmt.setString(5, codCidade);
            stmt.setString(6, denCidade);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }  
    
    public void DeleteCodRegiaoCidade (String id_reg_cid) throws IOException{
         String sql = "DELETE from alb_cidade_regiao "
                 + " WHERE Trim(id_reg_cid)  = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, id_reg_cid);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
    
}
