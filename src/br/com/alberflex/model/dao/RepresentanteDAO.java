package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.Representante;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author cmestre
 */

public class RepresentanteDAO extends DataBase  {


    public RepresentanteDAO() throws SQLException {

    }   

    /**
    *	O método retorna a listagem de todos os Representantes.
    *	@author             Vinicius Serpa
    *	@since 18/12/2008
    *	@version 1
    *	@return             Retorna um List de Representantes
    */
    public List<Representante> getLista(String codEmpresa) throws SQLException, ClassNotFoundException, IOException {
        List<Representante> repres = new ArrayList<Representante>();
        String sql =
                " SELECT   r.cod_repres, " +
                "          r.raz_social, " +
                "          r.nom_guerra, " +
                "          Nvl(e_mail, '') email, " +
                "          Nvl(email_secund, '') email_secund " +
                " FROM     logix.alb_rma ar, " +
                "          logix.representante r, " +
                "          logix.fornecedor f, " +
                "          logix.fornec_compl fc " +
                " WHERE    ar.cod_repres = r.cod_repres " +
                " AND      r.num_cgc = f.num_cgc_cpf " +
                " AND      f.cod_fornecedor = fc.cod_fornecedor " +
                " and     ar.cod_empresa = ? ";
        PreparedStatement ps = getOraclePreparedStatement(sql);
        ps.setString(1, codEmpresa);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Representante r = new Representante();
            r.setCodRepres(rs.getInt("cod_repres"));
            r.setRazSocial(rs.getString("raz_social"));
            r.setNomGuerra(rs.getString("nom_guerra"));
            r.setEmail(rs.getString("email"));
            r.setEmailSecund(rs.getString("email_secund"));
            repres.add(r);
        }
        rs.close();
        return repres;
    }   

    /**
    *	O método retorna um Representante determinado pelo código.
    *	@author             Vinicius Serpa
    *	@since 18/12/2008
    *	@version 1
    *   @param codRepres    Código do Representante que será selecionado
    *	@return             Retorna um Representante
    */
    public Representante getRepres(int codRepres) throws SQLException, ClassNotFoundException, IOException {
        String sql =
                " SELECT   r.cod_repres, " +
                "          r.raz_social, " +
                "          r.nom_guerra, " +
                "          Nvl(e_mail, ' ') email, " +
                "          Nvl(email_secund, ' ') email_secund " +
                " FROM     logix.representante r, " +
                "          logix.fornecedor f, " +
                "          logix.fornec_compl fc " +
                " WHERE    r.num_cgc = f.num_cgc_cpf " +
                " AND      f.cod_fornecedor = fc.cod_fornecedor " +
                " AND      r.cod_repres = ? ";
        PreparedStatement stmt = getOraclePreparedStatement(sql);
        stmt.setInt(1, codRepres);
        ResultSet rs = stmt.executeQuery();
        Representante r = new Representante();
        while (rs.next()) {   
            r.setCodRepres(rs.getInt("cod_repres"));
            r.setRazSocial(rs.getString("raz_social"));
            r.setNomGuerra(rs.getString("nom_guerra"));
            r.setEmail(rs.getString("email"));
            r.setEmailSecund(rs.getString("email_secund"));
        }
        rs.close();
        stmt.close();
        return r;
    }
    
    public Representante getRepresentante(int codRepres) {
        
        Representante toReturn = null;
        
        String sql = " SELECT cod_repres, raz_social, ies_nivel, Nvl(nom_guerra,' ') AS nom_guerra "
                   + "   FROM representante "
                   + "  WHERE cod_repres = ? ";
        
        try {
            
            PreparedStatement pstmt = DataBase.getOraclePreparedStatement(sql);
            pstmt.setInt(1, codRepres);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                toReturn = new Representante();
                toReturn.setCodRepres(rs.getInt("cod_repres"));
                toReturn.setRazSocial(rs.getString("raz_social"));
                toReturn.setNivelRepres(rs.getString("ies_nivel"));
                toReturn.setNomGuerra(rs.getString("nom_guerra"));
            }
            
            rs.close();
            pstmt.close();
            
        } catch (ClassNotFoundException ex) {
            toReturn = null;
            Logger.getLogger(RepresentanteDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            toReturn = null;
            Logger.getLogger(RepresentanteDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            toReturn = null;
            Logger.getLogger(RepresentanteDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return toReturn;
        
    }

}
