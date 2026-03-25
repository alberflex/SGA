package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbEtiquetaPatrimonioDTO;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AlbEtiquetaPatrimonioDAO {

    public List<AlbEtiquetaPatrimonioDTO> BuscaOrcamento(int pedido) {
        List<AlbEtiquetaPatrimonioDTO> toReturn = new LinkedList<AlbEtiquetaPatrimonioDTO>();
            String sql = " SELECT p.num_pedido,p.num_sequencia,p.cod_item,i.den_item,p.qtd_pecas_solic FROM ped_itens p, item i \n"
                + " WHERE p.cod_empresa = '01' \n"
                + " AND p.cod_empresa = i.cod_empresa \n"
                + " AND p.cod_item = i.cod_item \n"
                + " AND p.num_pedido = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setInt(1, pedido);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbEtiquetaPatrimonioDTO dto = new AlbEtiquetaPatrimonioDTO();
                dto.setNum_pedido(rs.getString("num_pedido"));
                dto.setNum_sequencia(rs.getString("num_sequencia"));
                dto.setCod_item(rs.getString("cod_item"));
                dto.setDen_item(rs.getString("den_item"));
                dto.setQtd_pecas_solic(rs.getString("qtd_pecas_solic"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

  
    public void Incluir(String pedido, String seq, String item, String pessoa, String patrimonio) {
        String sql = " INSERT INTO alb_etiqueta_patrimonio VALUES ((select nvl(max(id),0)+1 from alb_etiqueta_patrimonio ), ?, ?, ?, ?, ?) ";
        try {
                PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
                stmt.setString(1, pedido);
                stmt.setString(2, seq);
                stmt.setString(3, item);
                stmt.setString(4, pessoa);
                stmt.setString(5, patrimonio);
                stmt.execute();
                stmt.close();
            } catch (Exception ex) {
                Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    
        public void ExcuirPedidos(int pedido) {
        String sql = " DELETE alb_etiqueta_patrimonio WHERE num_pedido = ? ";
        try {
                PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
                stmt.setInt(1, pedido);
                stmt.execute();
                stmt.close();
            } catch (Exception ex) {
                Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
        public boolean ExisteEssePedidoNaTabela(int pedido) {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_etiqueta_patrimonio WHERE num_pedido = ? ";

        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setInt(1, pedido);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {toReturn = true;}}
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            System.out.println(ex);
        }
        return toReturn;
        }
    
    
}
