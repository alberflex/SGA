package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.CadastroCubagemPesoDTO;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author ppereira
 */
public class CadastroCubagemPesoDAO {

public List<CadastroCubagemPesoDTO> Busca (String codItem) {
    List<CadastroCubagemPesoDTO> toReturn = new LinkedList<CadastroCubagemPesoDTO>();
    String sql = " SELECT * FROM ALB_CADASTRO_CUBAGEM_PESO WHERE UPPER(cod_item) LIKE ? ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, "%"+codItem+"%");
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            CadastroCubagemPesoDTO dto = new CadastroCubagemPesoDTO();
            dto.setCodItem(rs.getString("cod_item"));
            dto.setCodGrade1(rs.getString("cod_grade_1"));
            dto.setCodGrade2(rs.getString("cod_grade_2"));
            dto.setCodGrade3(rs.getString("cod_grade_3"));
            dto.setCodGrade4(rs.getString("cod_grade_4"));
            dto.setCodGrade5(rs.getString("cod_grade_5"));
            dto.setCubagem(rs.getBigDecimal("cubagem"));
            dto.setPeso(rs.getBigDecimal("peso"));
            toReturn.add(dto);
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }

    public boolean ExisteCodItem(String codItem) throws IOException {
        boolean toReturn = false;
        String sql = " SELECT count(cod_item) FROM item where Trim(cod_item) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codItem);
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
    public boolean CodItemJaFoiGravado(String codItem) throws IOException {
        boolean toReturn = false;
        String sql = " SELECT count(cod_item) FROM ALB_CADASTRO_CUBAGEM_PESO where Trim(cod_item) = ?";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codItem);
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
    
    public void InsertCodItemCubagemPeso(String codItem, BigDecimal cubagem, BigDecimal peso) throws IOException{
        String sql = " INSERT INTO ALB_CADASTRO_CUBAGEM_PESO "
                + " VALUES (?,'','','','','',?,?)";
        System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codItem);
            stmt.setBigDecimal(2, cubagem);
            stmt.setBigDecimal(3, peso);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }  
        
    public void UpdadeCodItemCubagemPeso(BigDecimal cubagem, BigDecimal peso, String codItem) throws IOException {
        String sql = " UPDATE ALB_CADASTRO_CUBAGEM_PESO SET cubagem = ?, peso = ? "
                + " WHERE Trim(cod_item) = ? ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setBigDecimal(1, cubagem);
            stmt.setBigDecimal(2, peso);
            stmt.setString(3, codItem);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
            
    public void DeleteCodItemCubagemPeso (String codItem) throws IOException{
         String sql = "DELETE from ALB_CADASTRO_CUBAGEM_PESO "
                 + " WHERE Trim(cod_item) = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, codItem);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex){
        }
    }
    
    public List<String> BuscaCidadeCadastadaTransportadora (String den_transpor) {
    List<String> toReturn = new LinkedList<String>();
    String sql = " SELECT den_cidade FROM alb_parametro_frete WHERE Trim(den_transpor) = ? ORDER BY den_cidade ";
    try {
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setString(1, den_transpor);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            toReturn.add(rs.getString("den_cidade"));
        }
        rs.close();
        stmt.close();
    } catch (Exception e) {}
    return toReturn;
    }
    
}
