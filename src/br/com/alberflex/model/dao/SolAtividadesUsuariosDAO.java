package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.SolAtividadesUsuarios;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class SolAtividadesUsuariosDAO {
    public List<SolAtividadesUsuarios> getUsuarios(List<String> grupos) {
        List<SolAtividadesUsuarios> lst = new LinkedList<SolAtividadesUsuarios>();
        
        try {
            
            String sql = "select au.cod_usuario, au.cod_grupo, decode(u.nom_funcionario, null, 'Não Encontrado', u.nom_funcionario) as nom_funcionario "
                    + "from sol_atividades_usuarios au, "
                    + "     usuarios u "
                    + "where rpad(au.cod_usuario,8) = u.cod_usuario(+) "
                    + "and ( au.cod_grupo = ? ";
            
            for ( int i=1; i<grupos.size(); i++ ) {
                sql += "or au.cod_grupo = ? ";
            }
            
            sql += " ) "
                    + "order by decode(u.nom_funcionario, null, 'Não Encontrado', u.nom_funcionario) ";
            
            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, grupos.get(0));
            
            for ( int i=1; i<grupos.size(); i++ ) {
                pmst.setString(i+1, grupos.get(i));
            }
            
            ResultSet rs = pmst.executeQuery();
            
            while ( rs.next() ) {
                SolAtividadesUsuarios usu = new SolAtividadesUsuarios();
                usu = popular(rs, usu);
                lst.add(usu);
            }
            
            rs.close();
            pmst.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return lst;
    }
    
    private SolAtividadesUsuarios popular(ResultSet rs, SolAtividadesUsuarios usu ) throws SQLException {
        usu.setCodGrupo(rs.getString("cod_grupo"));
        usu.setCodUsuario(rs.getString("cod_usuario"));
        usu.setNomUsuario(rs.getString("nom_funcionario"));
        return usu;
    }
    
}
