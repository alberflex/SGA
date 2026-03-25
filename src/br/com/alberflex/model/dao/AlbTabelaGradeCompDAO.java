package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbTabelaGradeComp;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class AlbTabelaGradeCompDAO {
    
    public int getQtdGrades(String codEmpresa, String codItem) {
        int qtd = 0;
        
        try {
        String sql = "select max(num_grade) as qtd "
                + "from alb_tabela_grade_comp "
                + "where cod_item = rpad(?, 15) "
                + "and cod_empresa = rpad(?,2) ";
        
        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, codItem);
        pmst.setString(2, codEmpresa);
        
        ResultSet rs = pmst.executeQuery();
        
        if ( rs.next() ) {
            qtd = rs.getInt("qtd");
        }
        
        rs.close();
        pmst.close();
        
        } catch ( Exception ex ) {
            ex.printStackTrace();
        }
        
        return qtd;
    }
    
    public List<AlbTabelaGradeComp> getConteudoGrades(String codEmpresa, String codItem, int numGrade) {
        List<AlbTabelaGradeComp> itens = new LinkedList<AlbTabelaGradeComp>();
        AlbTabelaGradeComp gradeComp;
        
        try {
        String sql = "select * "
                + "from alb_tabela_grade_comp "
                + "where cod_item = rpad(?, 15) "
                + "and cod_empresa = rpad(?,2) "
                + "and num_grade = ? "
                + "order by con_grade ";
        
        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, codItem);
        pmst.setString(2, codEmpresa);
        pmst.setInt(3, numGrade);
        
        ResultSet rs = pmst.executeQuery();
        
        while ( rs.next() ) {
            gradeComp = new AlbTabelaGradeComp();
            gradeComp = popular(rs, gradeComp);
            itens.add(gradeComp);
        }
        
        rs.close();
        pmst.close();
        
        } catch ( Exception ex ) {
            ex.printStackTrace();
        }
        
        return itens;
    }

    public BigDecimal getValor(AlbTabelaGradeComp item) {
        BigDecimal valor = BigDecimal.ZERO;
        
        try {
        String sql = "select valor "
                + "from alb_tabela_grade_comp "
                + "where cod_item = rpad(?, 15) "
                + "and cod_empresa = rpad(?, 2) "
                + "and num_grade = ? "
                + "and con_grade = rpad(?,15)";
        
        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, item.getCodItem());
        pmst.setString(2, item.getCodEmpresa());
        pmst.setInt(3, item.getNumGrade());
        pmst.setString(4, item.getConGrade());
        
        ResultSet rs = pmst.executeQuery();
        
        if ( rs.next() ) {
            valor = rs.getBigDecimal("valor");
        }
        
        rs.close();
        pmst.close();
        
        } catch ( Exception ex ) {
            ex.printStackTrace();
        }
        
        return valor;
    }
    
    public int atualizarValor(AlbTabelaGradeComp item) {
        
        int qtd = 0;
        
        try {
        String sql = "update alb_tabela_grade_comp "
                + "set valor = ? "
                + "where cod_item = rpad(?, 15) "
                + "and cod_empresa = rpad(?, 2) "
                + "and num_grade = ? "
                + "and con_grade = rpad(?,15) ";
        
        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setBigDecimal(1,item.getValor());
        pmst.setString(2, item.getCodItem());
        pmst.setString(3, item.getCodEmpresa());
        pmst.setInt(4, item.getNumGrade());
        pmst.setString(5, item.getConGrade());
        
        qtd = pmst.executeUpdate();
        
        pmst.close();
        
        } catch ( Exception ex ) {
            ex.printStackTrace();
        }
        
        return qtd;
    }


    public List<AlbTabelaGradeComp> getConteudoGrades(String codEmpresa, String codItem) {
        List<AlbTabelaGradeComp> itens = new LinkedList<AlbTabelaGradeComp>();
        AlbTabelaGradeComp gradeComp;
        
        try {
        String sql = "select * "
                + "from alb_tabela_grade_comp "
                + "where cod_item = rpad(?, 15) "
                + "and cod_empresa = rpad(?,2) "
                + "order by con_grade";
        
        PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
        pmst.setString(1, codItem);
        pmst.setString(2, codEmpresa);
        
        ResultSet rs = pmst.executeQuery();
        
        while ( rs.next() ) {
            gradeComp = new AlbTabelaGradeComp();
            gradeComp = popular(rs, gradeComp);
            itens.add(gradeComp);
        }
        
        rs.close();
        pmst.close();
        
        } catch ( Exception ex ) {
            ex.printStackTrace();
        }
        
        return itens;
    }
    
    private AlbTabelaGradeComp popular(ResultSet rs, AlbTabelaGradeComp gradeComp ) throws SQLException {
        gradeComp.setCodEmpresa(rs.getString("cod_empresa"));
        gradeComp.setCodItem(rs.getString("cod_item"));
        gradeComp.setNumGrade(rs.getInt("num_grade"));
        gradeComp.setConGrade(rs.getString("con_grade"));
        gradeComp.setValor(rs.getBigDecimal("valor"));
        
        return gradeComp;
    }
}
