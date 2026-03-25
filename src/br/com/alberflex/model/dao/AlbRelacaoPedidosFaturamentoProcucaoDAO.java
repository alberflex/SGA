package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbRelacaoPedidosFaturamentoProducaoDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;

public class AlbRelacaoPedidosFaturamentoProcucaoDAO {

    public List<AlbRelacaoPedidosFaturamentoProducaoDTO> BuscaVinculo(boolean MostrarPedidosJaFinalizados) {
        List<AlbRelacaoPedidosFaturamentoProducaoDTO> toReturn = new LinkedList<AlbRelacaoPedidosFaturamentoProducaoDTO>();
        String sql = "SELECT * FROM Alb_vinculo_ped_Fat_Pro order by pedido_fat";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbRelacaoPedidosFaturamentoProducaoDTO dto = new AlbRelacaoPedidosFaturamentoProducaoDTO();
                dto.setPedido_fat(rs.getString("pedido_fat"));
                dto.setPedido_pro(rs.getString("pedido_pro"));
                dto.setCliente(rs.getString("nom_cliente"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbRelacaoPedidosFaturamentoProducaoDTO> BuscaItemPedidoVinculo(String ped) {
        List<AlbRelacaoPedidosFaturamentoProducaoDTO> toReturn = new LinkedList<AlbRelacaoPedidosFaturamentoProducaoDTO>();
        String sql = "SELECT num_pedido,num_sequencia,cod_item,pre_unit,qtd_pecas_solic,qtd_pecas_atend,qtd_pecas_cancel "
                + " FROM ped_itens  WHERE num_pedido = " + ped + " ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbRelacaoPedidosFaturamentoProducaoDTO dto = new AlbRelacaoPedidosFaturamentoProducaoDTO();
                dto.setPedido(rs.getString("num_pedido"));
                dto.setSeq(rs.getString("num_sequencia"));
                dto.setCod_item(rs.getString("cod_item"));
                dto.setPre_unit(rs.getString("pre_unit"));
                dto.setQtd_solic(rs.getString("qtd_pecas_solic"));
                dto.setQtd_atend(rs.getString("qtd_pecas_atend"));
                dto.setQtd_cancel(rs.getString("qtd_pecas_cancel"));
                dto.setQtd_cancel(rs.getString("qtd_pecas_cancel"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public String GravarCombincao(String fat, String pro) {
        String returno = "";
        String sql = " INSERT INTO Alb_vinculo_ped_Fat_Pro VALUES ('01', " + fat + ", " + pro + ",(SELECT nom_cliente FROM clientes WHERE cod_cliente = (SELECT cod_cliente FROM pedidos  WHERE num_pedido = " + fat + ")))";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            returno = "OK";
        } catch (Exception e) {
            System.out.println("ERRO " + e);
            returno = "ERRO " + e;
        }
        return returno;
    }

    public String DeletarCombinacao(String fat, String pro, String cli) {
        String returno = "";
        String sql = " delete from Alb_vinculo_ped_Fat_Pro where pedido_fat = " + fat + " AND pedido_pro = " + pro + " AND trim(nom_cliente) = '" + cli.trim() + "'";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            returno = "OK";
        } catch (Exception e) {
            System.out.println("ERRO " + e);
            returno = "ERRO " + e;
        }
        return returno;
    }

    public int ConsultaPedProducao(String ped) {
        int returno = 0;
        String sql = "SELECT  Sum(qtd_pecas_solic - qtd_pecas_cancel) AS QTD FROM ped_itens  WHERE num_pedido = " + ped + " ";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                returno = rs.getInt("QTD");
            }
            System.out.println("pro " + returno);
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return returno;
    }

    public int ConsultaPedFaturamento(String ped) {
        int returno = 0;
        String sql = "SELECT  Sum(qtd_pecas_solic - qtd_pecas_atend) AS QTD FROM ped_itens  WHERE num_pedido = " + ped + " ";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                returno = rs.getInt("QTD");
            }
            System.out.println("fat " + returno);
//            stmt.execute();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return returno;
    }

    public int isPedido(String ped) {
        int returno = 0;
        String sql = " SELECT count(*) as QTD FROM pedidos WHERE num_pedido = " + ped + " ";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
                        ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                returno = rs.getInt("QTD");
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return returno;
    }
    
    
        public int isMesmocliente(String fat, String pro) {
        int returno = 0;
        String sql = " SELECT Count(*) AS QTD FROM DUAL WHERE (SELECT cod_cliente  FROM pedidos  WHERE num_pedido =  "+fat+") = (SELECT cod_cliente  FROM pedidos  WHERE num_pedido =  "+pro+")    ";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
                        ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                returno = rs.getInt("QTD");
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return returno;
    }
    
}
