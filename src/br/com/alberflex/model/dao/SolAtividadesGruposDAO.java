package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.SolAtividadesGrupos;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class SolAtividadesGruposDAO  {
    
    public List<SolAtividadesGrupos> getGrupos() {
        List<SolAtividadesGrupos> lst = new LinkedList<SolAtividadesGrupos>();
        
        try {
            
            String sql = "select g.cod_grupo, g.den_grupo "
                    + "from sol_atividades_grupos g, "
                    + "     sol_atividades_grp_sup gs "
                    + "where g.cod_grupo = gs.cod_grupo "
                    + "and gs.cod_supervisor = ? "
                    + "order by g.den_grupo ";
            
            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getUser());
            ResultSet rs = pmst.executeQuery();
            
            while ( rs.next() ) {
                SolAtividadesGrupos grp = new SolAtividadesGrupos();
                grp = popular(rs, grp);
                lst.add(grp);
            }
            
            rs.close();
            pmst.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return lst;
    }
    
    private SolAtividadesGrupos popular( ResultSet rs, SolAtividadesGrupos grp ) throws SQLException {
        grp.setCodGrupo(rs.getString("cod_grupo"));
        grp.setDenGrupo(rs.getString("den_grupo"));
        return grp;
    }
    
}
