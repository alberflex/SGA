/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.MontagemDaCargaDTO;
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
public class MontagemDaCargaDAO {

    public List<MontagemDaCargaDTO> Busca(String numPedido) {
        List<MontagemDaCargaDTO> toReturn = new LinkedList<MontagemDaCargaDTO>();

//        String sql = "SELECT AA.cod_empresa, AA.num_pedido,BB.num_sequencia, BB.cod_item, NVL(EE.cubagem, 0) AS cubagem ,NVL(EE.peso, 0) AS peso,(BB.qtd_pecas_solic - BB.qtd_pecas_cancel) AS qtd, BB.pre_unit, ((BB.qtd_pecas_solic - BB.qtd_pecas_cancel) * BB.pre_unit) AS valor , DD.cod_cidade, DD.den_cidade, CC.nom_cliente "
//                + " FROM pedidos AA,PED_ITENS BB,clientes CC, cidades DD, ALB_CADASTRO_CUBAGEM_PESO EE"
//                + " WHERE AA.num_pedido = ? "
//                + " AND AA.num_pedido = BB.num_pedido "
//                + " AND BB.cod_item = EE.cod_item(+) "
//                + " AND AA.cod_cliente = CC.cod_cliente "
//                + " AND CC.cod_cidade = DD.cod_cidade ";
        String sql = " SELECT \n"
                + " AA.cod_empresa, \n"
                + " AA.num_pedido,\n"
                + " BB.num_sequencia, \n"
                + " BB.cod_item,\n"
                + " (BB.qtd_pecas_solic - BB.qtd_pecas_cancel - Nvl(FF.qtd_env,0)) AS qtd,                                                                    \n"
                + " BB.pre_unit , \n"
                + " ((BB.qtd_pecas_solic - BB.qtd_pecas_cancel) * BB.pre_unit) AS valor\n"
                + " ,  NVL(EE.cubagem, 0) AS cubagem ,NVL(EE.peso, 0) AS peso, DD.cod_cidade, DD.den_cidade, CC.nom_cliente  \n"
                + " FROM \n"
                + " pedidos AA,\n"
                + " PED_ITENS BB,\n"
                + " (\n"
                + " SELECT cod_empresa,num_pedido,num_sequencia,cod_item, Sum(qtd_env) qtd_env \n"
                + " FROM alb_montagem_carga WHERE num_pedido = "+numPedido+" AND cod_empresa = '01' \n"
                + " GROUP BY  cod_empresa,num_pedido,num_sequencia,cod_item \n"
               // + " HAVING Sum(qtd_env) <> Sum(qtd)\n"
                + " ) FF , clientes CC, cidades DD, ALB_CADASTRO_CUBAGEM_PESO EE \n"
                + " WHERE AA.num_pedido = "+numPedido+" \n"
                + " AND AA.num_pedido = BB.num_pedido       \n"
                + " AND BB.cod_empresa = FF.cod_empresa (+)  \n"
                + " AND BB.num_pedido = FF.num_pedido (+)                                                      \n"
                + " AND BB.num_sequencia = FF.num_sequencia (+)            \n"
                + " AND BB.cod_item  = FF.cod_item (+) \n"
                + " AND BB.cod_item = EE.cod_item(+)  \n"
                + " AND AA.cod_cliente = CC.cod_cliente     \n"
                + " AND CC.cod_cidade = DD.cod_cidade                                                        \n"
                + " AND (BB.qtd_pecas_solic - BB.qtd_pecas_cancel - Nvl(FF.qtd_env,0)) > 0 ORDER BY num_sequencia "
                //+ " AND (BB.qtd_pecas_solic - Nvl(FF.qtd_env,0)) > 0 ORDER BY num_sequencia "
                ;
        System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            //   stmt.setString(1, numPedido);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                MontagemDaCargaDTO dto = new MontagemDaCargaDTO();
                dto.setCodEmpresa(rs.getString("cod_empresa"));
                dto.setNumPedido(rs.getString("num_pedido"));
                dto.setNum_sequencia(rs.getString("num_sequencia"));
                dto.setCodItem(rs.getString("cod_item"));
                dto.setCubagem(rs.getBigDecimal("cubagem"));
                dto.setPeso(rs.getBigDecimal("peso"));
                dto.setPre_unit(rs.getBigDecimal("pre_unit"));
                dto.setValor(rs.getBigDecimal("valor"));
                dto.setCodCidade(rs.getString("cod_cidade"));
                dto.setDenCidade(rs.getString("den_cidade"));
                dto.setNomCliente(rs.getString("nom_cliente"));
                dto.setQtdItem(rs.getString("qtd"));

                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return toReturn;
    }

    public List<MontagemDaCargaDTO> BuscaFV(String numPedido) {
        List<MontagemDaCargaDTO> toReturn = new LinkedList<MontagemDaCargaDTO>();

        String sql = " SELECT AA.cod_empresa, AA.num_pedido, BB.cod_item, NVL(EE.cubagem, 0) AS cubagem ,NVL(EE.peso, 0) AS peso, BB.qtd_pecas_solic AS qtd, BB.pre_unit, (BB.qtd_pecas_solic * BB.pre_unit) AS valor "
                + " FROM lec_ped_dig_mest AA, lec_ped_dig_item BB, ALB_CADASTRO_CUBAGEM_PESO EE"
                + " WHERE AA.num_pedido = ? "
                + " AND AA.num_pedido = BB.num_pedido "
                + " AND BB.cod_item = EE.cod_item(+) ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, numPedido);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                MontagemDaCargaDTO dto = new MontagemDaCargaDTO();
                dto.setCodEmpresa(rs.getString("cod_empresa"));
                dto.setNumPedido(rs.getString("num_pedido"));
                dto.setCodItem(rs.getString("cod_item"));
                dto.setCubagem(rs.getBigDecimal("cubagem"));
                dto.setPeso(rs.getBigDecimal("peso"));
                dto.setPre_unit(rs.getBigDecimal("pre_unit"));
                dto.setValor(rs.getBigDecimal("valor"));
                dto.setQtdItem(rs.getString("qtd"));

                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return toReturn;
    }

    public List<String> BuscaTransportadora() {
        List<String> toReturn = new LinkedList<String>();
        String sql = " SELECT DISTINCT den_transpor FROM alb_parametro_frete ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getString("den_transpor"));
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return toReturn;
    }

    public boolean ExisteConfiguraçaoPelaCidade(String cod_cidade) throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_tabela_preco_var_uf WHERE Trim(cod_cidade)= ? ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, cod_cidade);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {
                    toReturn = true;
                }
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
        return toReturn;
    }

    public String SelectConfiguraçaoPelaCidade(String cod_cidade) throws IOException {
        String toReturn = "";
        String sql = "SELECT * FROM alb_tabela_preco_var_uf WHERE Trim(cod_cidade)= ? ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, cod_cidade);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = rs.getString("var_tabela");
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
        return toReturn;
    }

    public boolean ExisteConfiguraçaoPelaUF(String cod_uf) throws IOException {
        boolean toReturn = false;
        String sql = "SELECT Count(*) FROM alb_tabela_preco_var_uf WHERE Trim(cod_uni_feder)= ? AND cod_cidade IS NULL ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, cod_uf);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {
                    toReturn = true;
                }
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
        return toReturn;
    }

    public String SelectConfiguraçaoPelaUF(String cod_uf) throws IOException {
        String toReturn = "";
        String sql = "SELECT * FROM alb_tabela_preco_var_uf WHERE Trim(cod_uni_feder)= ? AND cod_cidade IS NULL ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, cod_uf);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = rs.getString("var_tabela");
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
        return toReturn;
    }

}
