/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.ParametroFreteDTO;
import br.com.alberflex.model.dto.ParametroFreteMinMaxDTO;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author ppereira
 */
public class ParametrosFreteDAO {
  
    public List<ParametroFreteDTO> Busca (String den_transpor,String denCidade, String id_parametro, String cod_transpor, String cod_cidade) {
    List<ParametroFreteDTO> toReturn = new LinkedList<ParametroFreteDTO>();
    String sql = " SELECT * FROM alb_parametro_frete WHERE UPPER(den_transpor) LIKE ? AND UPPER(den_cidade) LIKE ? AND UPPER(id_parametro) LIKE ? AND UPPER(cod_transpor) LIKE ? AND UPPER(cod_cidade) LIKE ? ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, "%"+den_transpor+"%");
        stmt.setString(2, "%"+denCidade+"%");
        stmt.setString(3, "%"+id_parametro+"%");
        stmt.setString(4, "%"+cod_transpor+"%");
        stmt.setString(5, "%"+cod_cidade+"%");
        
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            ParametroFreteDTO dto = new ParametroFreteDTO();
            dto.setId_parametro(rs.getInt("id_parametro"));
            dto.setCod_transpor(rs.getString("cod_transpor"));
            dto.setDen_transpor(rs.getString("den_transpor"));
            dto.setCod_cidade(rs.getString("cod_cidade"));
            dto.setDen_cidade(rs.getString("den_cidade"));
            toReturn.add(dto);
        }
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
    
    public List<String> BuscaTransportadora () {
    List<String> toReturn = new LinkedList<String>();
    String sql = " SELECT * FROM CLIENTES WHERE COD_TIP_CLI = '99' OR cod_cliente = '060656774000105' ORDER BY nom_cliente ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            toReturn.add(rs.getString("nom_cliente"));
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    
    
    public List<String> BuscaRegiao () {
    List<String> toReturn = new LinkedList<String>();
    String sql = " SELECT den_regiao FROM alb_regiao ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            toReturn.add(rs.getString("den_regiao"));
        }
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
    
    public String BuscaCodTransportadora (String nom_cliente) {
    String toReturn = "";
    String sql = " SELECT * FROM CLIENTES WHERE trim(nom_cliente) = ? ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, nom_cliente);
        ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = rs.getString("cod_cliente");}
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
    
        public boolean ExisteCadastroNaTabela() throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_parametro_frete ";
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
        
    public int NovoID() throws IOException {
        int toReturn = 0;
        String sql = "SELECT max(id_parametro + 1) FROM alb_parametro_frete ";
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
    
        public boolean ExisteEsteCadastroNaTabela(String cod_transpor, String cod_cidade) throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_parametro_frete WHERE Trim(cod_transpor) = ? AND Trim(cod_cidade) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, cod_transpor);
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
        
    public void InsertParametrosFrete(int id_parametro, String cod_empresa, String cod_transpor, String den_transpor, String codCidade, String denCidade, BigDecimal fixo_1, BigDecimal fixo_2, BigDecimal fixo_3, BigDecimal acada_kg, BigDecimal acada_valor, BigDecimal acima_kg, BigDecimal acima_valor, BigDecimal suframa, String cid_reg,BigDecimal acadaM3,BigDecimal valorcadaM3,BigDecimal acadakgPorc,BigDecimal porcTotalNf) throws IOException{
        String sql = " INSERT INTO alb_parametro_frete "
                + " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id_parametro);
            stmt.setString(2, cod_empresa);
            stmt.setString(3, cod_transpor);
            stmt.setString(4, den_transpor);
            stmt.setString(5, codCidade);
            stmt.setString(6, denCidade);
            stmt.setBigDecimal(7, fixo_1);
            stmt.setBigDecimal(8, fixo_2);
            stmt.setBigDecimal(9, fixo_3);
            stmt.setBigDecimal(10, acada_kg);
            stmt.setBigDecimal(11, acada_valor);
            stmt.setBigDecimal(12, acima_kg);
            stmt.setBigDecimal(13, acima_valor);
            stmt.setBigDecimal(14, suframa);
            stmt.setString(15, cid_reg);
            stmt.setBigDecimal(16, acadaM3);
            stmt.setBigDecimal(17, valorcadaM3);
            stmt.setBigDecimal(18, acadakgPorc);
            stmt.setBigDecimal(19, porcTotalNf);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
            System.out.println(ex);
        } catch (ClassNotFoundException ex){
            System.out.println(ex);
        }
    } 
    
        public void InsertParametrosFreteMinMax(int id_parametro, BigDecimal minima, BigDecimal maxima, BigDecimal valor) throws IOException{
        String sql = " INSERT INTO alb_parametro_frete_min_max "
                + " VALUES (?,?,?,?)";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id_parametro);
            stmt.setBigDecimal(2, minima);
            stmt.setBigDecimal(3, maxima);
            stmt.setBigDecimal(4, valor);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    } 
    
    public void DeleteParametroFrete (String id_parametro) throws IOException{
         String sql = "DELETE from alb_parametro_frete "
                 + " WHERE Trim(id_parametro)  = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, id_parametro);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
    
        public void DeleteParametroFreteMinMax (String id_parametro) throws IOException{
         String sql = "DELETE from alb_parametro_frete_min_max "
                 + " WHERE Trim(id_parametro)  = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, id_parametro);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
              
    public List<ParametroFreteDTO> concultaParametroCX (String id_parametro) {
    List<ParametroFreteDTO> toReturn = new LinkedList<ParametroFreteDTO>();
    String sql = " SELECT * FROM alb_parametro_frete WHERE id_parametro = ? ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, id_parametro);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            ParametroFreteDTO dto = new ParametroFreteDTO();
            dto.setFixo_1(rs.getBigDecimal("fixo_1"));
            dto.setFixo_2(rs.getBigDecimal("fixo_2"));
            dto.setFixo_3(rs.getBigDecimal("fixo_3"));
            dto.setAcada_kg(rs.getBigDecimal("acada_kg"));
            dto.setAcada_valor(rs.getBigDecimal("acada_valor"));
            dto.setAcima_kg(rs.getBigDecimal("acima_kg"));
            dto.setAcima_valor(rs.getBigDecimal("acima_valor"));
            dto.setSuframa(rs.getBigDecimal("suframa"));
            dto.setAcada_m3(rs.getBigDecimal("acada_m3"));
            dto.setValor_acada_m3(rs.getBigDecimal("valor_acada_m3"));
            dto.setAcada_kg_porc(rs.getBigDecimal("acada_kg_porc"));
            dto.setPorc_total_nf(rs.getBigDecimal("porc_total_nf"));
            toReturn.add(dto);
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    
    public void UpdadeParametroFrete(String id_parametro, String cod_transpor, String den_transpor, String cod_cidade, String den_cidade,BigDecimal fixo_1,BigDecimal fixo_2,BigDecimal fixo_3,BigDecimal acada_kg,BigDecimal acada_valor,BigDecimal acima_kg,BigDecimal acima_valor,BigDecimal suframa,String cid_reg,BigDecimal acadaM3,BigDecimal valorcadaM3,BigDecimal acadakgPorc,BigDecimal porcTotalNf) throws IOException {
        String sql = " UPDATE alb_parametro_frete SET cod_transpor = ? , den_transpor = ?, cod_cidade = ? , den_cidade = ? , fixo_1 = ? , fixo_2 = ? , fixo_3 = ?, acada_kg = ? , acada_valor = ? , acima_kg = ? , acima_valor = ? , suframa = ?  , cid_reg = ? ,  acada_m3 = ?, valor_acada_m3 = ?, acada_kg_porc = ?, porc_total_nf = ? "
                + " WHERE id_parametro = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, cod_transpor);
            stmt.setString(2, den_transpor);
            stmt.setString(3, cod_cidade);
            stmt.setString(4, den_cidade);
            stmt.setBigDecimal(5, fixo_1);
            stmt.setBigDecimal(6, fixo_2);
            stmt.setBigDecimal(7, fixo_3);
            stmt.setBigDecimal(8, acada_kg);
            stmt.setBigDecimal(9, acada_valor);
            stmt.setBigDecimal(10, acima_kg);
            stmt.setBigDecimal(11, acima_valor);
            stmt.setBigDecimal(12, suframa);
            stmt.setString(13, cid_reg);
            stmt.setBigDecimal(14, acadaM3);
            stmt.setBigDecimal(15, valorcadaM3);
            stmt.setBigDecimal(16, acadakgPorc);
            stmt.setBigDecimal(17, porcTotalNf);
            stmt.setString(18, id_parametro);
            
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
    
    public List<ParametroFreteMinMaxDTO> BuscaMinMax (String id_parametro) {
    List<ParametroFreteMinMaxDTO> toReturn = new LinkedList<ParametroFreteMinMaxDTO>();
    String sql = " SELECT * FROM alb_parametro_frete_min_max WHERE id_parametro = ? ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, id_parametro);        
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            ParametroFreteMinMaxDTO dto = new ParametroFreteMinMaxDTO();
            dto.setMinima(rs.getBigDecimal("minima"));
            dto.setMaxima(rs.getBigDecimal("maxima"));
            dto.setValor(rs.getBigDecimal("valor"));
            toReturn.add(dto);
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    
    
    public int BuncaIdParametro(String den_transpor,String den_cidade) throws IOException {
        int toReturn = 0;
        String sql = " SELECT id_parametro FROM alb_parametro_frete WHERE Trim(den_transpor) = ? AND Trim(den_cidade) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, den_transpor);
            stmt.setString(2, den_cidade);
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
       
    public List<ParametroFreteDTO> buscaParametrosCalculo (int id_parametro) {
    List<ParametroFreteDTO> toReturn = new LinkedList<ParametroFreteDTO>();
    String sql =  " SELECT * FROM alb_parametro_frete WHERE id_parametro = ? ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, id_parametro);        
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            ParametroFreteDTO dto = new ParametroFreteDTO();
            dto.setFixo_1(rs.getBigDecimal("fixo_1"));
            dto.setFixo_2(rs.getBigDecimal("fixo_2"));
            dto.setFixo_3(rs.getBigDecimal("fixo_3"));
            dto.setAcada_kg(rs.getBigDecimal("acada_kg"));
            dto.setAcada_valor(rs.getBigDecimal("acada_valor"));
            dto.setAcima_kg(rs.getBigDecimal("acima_kg"));
            dto.setAcima_valor(rs.getBigDecimal("acima_valor"));
            dto.setSuframa(rs.getBigDecimal("suframa")); 
            dto.setAcada_m3(rs.getBigDecimal("acada_m3"));
            dto.setValor_acada_m3(rs.getBigDecimal("valor_acada_m3"));
            dto.setAcada_kg_porc(rs.getBigDecimal("acada_kg_porc"));
            dto.setPorc_total_nf(rs.getBigDecimal("porc_total_nf"));
            toReturn.add(dto);
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    
    public List<ParametroFreteMinMaxDTO> buscaParametrosMinMax (int id_parametro, int peso) {
    List<ParametroFreteMinMaxDTO> toReturn = new LinkedList<ParametroFreteMinMaxDTO>();
    String sql =  " SELECT * FROM alb_parametro_frete_min_max WHERE id_parametro = ? AND (minima <= ? AND maxima >= ? ) ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, id_parametro);      
        stmt.setInt(2, peso);
        stmt.setInt(3, peso);
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
            ParametroFreteMinMaxDTO dto = new ParametroFreteMinMaxDTO();
            dto.setValor(rs.getBigDecimal("valor"));
            dto.setMinima(rs.getBigDecimal("minima"));
            dto.setMaxima(rs.getBigDecimal("maxima"));
            toReturn.add(dto);
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    

public boolean ExisteCadastroNaTabelamontagemCargaFV() throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_montagem_carga_fv ";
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
        
public int NovoIDmontagemCargaFV() throws IOException {
        int toReturn = 0;
        String sql = "SELECT max(id_parametro + 1) FROM alb_montagem_carga_fv ";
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
              
    
        
}
