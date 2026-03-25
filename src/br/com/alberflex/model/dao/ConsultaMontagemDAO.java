/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.AlbFretePorPedidoDTO;
import br.com.alberflex.model.dto.ConsultaMontagemDTO;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.Data;

/**
 *
 * @author ppereira
 */
public class ConsultaMontagemDAO {

    public String buscaPorcentagemCarga(int carga, String ck) {
        String toReturn = "0 %";
        String campo = "";
        String sql = "";
        if (ck.equals("checagem1_data")) {
            campo = "por_ck1";
            sql = "  SELECT \n"
                    + " Nvl(floor((SELECT SUM(" + campo + ") FROM alb_tabela_porcentagem WHERE id_parametro = " + carga + ") / \n"
                    + " (SELECT Count(*) FROM alb_tabela_porcentagem WHERE id_parametro = " + carga + ")),0) AS por FROM dual ";
        }
        if (ck.equals("checagem2_data")) {
            campo = "por_ck2";
            sql = "  SELECT \n"
                    + " Nvl(floor((SELECT SUM(" + campo + ") FROM alb_tabela_porcentagem WHERE id_parametro = " + carga + ") / \n"
                    + " (SELECT Count(*) FROM alb_tabela_porcentagem WHERE id_parametro = " + carga + ")),0) AS por FROM dual ";
        }
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = rs.getString("por") + " %";
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return toReturn;
    }

    public List<ConsultaMontagemDTO> BuscaMontagemDaCarga(String data_cadastroIni, String data_cadastroFin) {
        List<ConsultaMontagemDTO> toReturn = new LinkedList<ConsultaMontagemDTO>();
        String sql = " SELECT id_parametro,den_transpor,den_cidade2,frete_total,cubagem_toltal,peso_total,valor_total, To_Char(data_cadastro,'dd/mm/yyyy') AS data_cadastro, To_Char(data_carregamento,'dd/mm/yyyy') AS data_carregamento ,  Nvl(placa,' ') AS placa "
                + " FROM alb_montagem_carga "
                //                +" AND UPPER(frete_total) LIKE ? "
                + " WHERE data_carregamento >= '" + data_cadastroIni + "' AND data_carregamento <= '" + data_cadastroFin + "' AND cod_empresa = '01' "
                //                +" AND UPPER(den_transpor) LIKE ? "
                //                +" AND UPPER(den_cidade2) LIKE ? "
                + " GROUP BY id_parametro,den_transpor,den_cidade2,frete_total,cubagem_toltal,peso_total,valor_total,usuario,data_cadastro,data_carregamento, placa ORDER BY id_parametro ";

        try {
            //System.out.println(sql);
            PreparedStatement stmt = getOraclePreparedStatement(sql);
//        stmt.setString(1, "%"+id_parametro+"%");
//        stmt.setString(2, "%"+frete_total+"%");
            //  stmt.setString(1, data_cadastroIni);
            //  stmt.setString(2, data_cadastroFin);
//        stmt.setString(5, "%"+den_transpor+"%");
//        stmt.setString(6, "%"+den_cidade2+"%");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ConsultaMontagemDTO dto = new ConsultaMontagemDTO();
                dto.setId_parametro(rs.getInt("id_parametro"));
                dto.setCubagem_toltal(rs.getBigDecimal("cubagem_toltal"));
                dto.setPeso_total(rs.getBigDecimal("peso_total"));
                dto.setValor_total(rs.getBigDecimal("valor_total"));
                dto.setFrete_total(rs.getBigDecimal("frete_total"));
                dto.setData_cadastro(rs.getString("data_cadastro"));
                dto.setDen_transpor(rs.getString("den_transpor"));
                dto.setDen_cidade2(rs.getString("den_cidade2"));
                dto.setData_carregamento(rs.getString("data_carregamento"));
                dto.setPlaca(rs.getString("placa"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return toReturn;
    }

    public List<AlbFretePorPedidoDTO> BuscaFretePorPedido(int id) {
        List<AlbFretePorPedidoDTO> toReturn = new LinkedList<AlbFretePorPedidoDTO>();
        String sql = " SELECT * FROM alb_frete_por_pedido where id_carga = ? ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbFretePorPedidoDTO dto = new AlbFretePorPedidoDTO();
                dto.setId_carga(rs.getString("id_carga"));
                dto.setPedido(rs.getString("pedido"));
                dto.setCod_cidade(rs.getString("cod_cidade"));
                dto.setTotal_valor(rs.getString("total_valor"));
                dto.setTotal_cube(rs.getString("total_cube"));
                dto.setTotal_peso(rs.getString("total_peso"));
                dto.setPor_alber(rs.getString("por_alber"));
                dto.setFrete_alber(rs.getString("frete_alber"));
                dto.setFrete_frac(rs.getString("frete_frac"));
                dto.setFrete_calculado(rs.getString("frete_calculado"));
                dto.setFrete_cobrado(rs.getString("frete_cobrado"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return toReturn;
    }

    public List<ConsultaMontagemDTO> BuscaFV(String id_parametro, String num_pedido, String cod_item, String frete_total, String usuario, String data_cadastroIni, String data_cadastroFin, String den_transpor, String den_cidade2) {
        List<ConsultaMontagemDTO> toReturn = new LinkedList<ConsultaMontagemDTO>();
        String sql = " SELECT id_parametro,num_pedido,den_transpor,den_cidade2,frete_total,cubagem_toltal,peso_total,valor_total,usuario,To_Char(data_cadastro,'dd/mm/yyyy') AS data_cadastro "
                + " FROM alb_montagem_carga_fv "
                + " WHERE id_parametro LIKE ? "
                + " AND UPPER(num_pedido) LIKE ? "
                + " AND UPPER(cod_item) LIKE ? "
                + " AND UPPER(frete_total) LIKE ? "
                + " AND UPPER(usuario) LIKE ? "
                + " AND data_cadastro >= ? AND data_cadastro <= ? "
                + " AND UPPER(den_transpor) LIKE ? "
                + " AND UPPER(den_cidade2) LIKE ? "
                + " GROUP BY id_parametro,num_pedido,den_transpor,den_cidade2,frete_total,cubagem_toltal,peso_total,valor_total,usuario,data_cadastro ORDER BY id_parametro ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, "%" + id_parametro + "%");
            stmt.setString(2, "%" + num_pedido + "%");
            stmt.setString(3, "%" + cod_item + "%");
            stmt.setString(4, "%" + frete_total + "%");
            stmt.setString(5, "%" + usuario + "%");
            stmt.setString(6, data_cadastroIni);
            stmt.setString(7, data_cadastroFin);
            stmt.setString(8, "%" + den_transpor + "%");
            stmt.setString(9, "%" + den_cidade2 + "%");

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ConsultaMontagemDTO dto = new ConsultaMontagemDTO();
                dto.setId_parametro(rs.getInt("id_parametro"));
                dto.setNum_pedido(rs.getInt("num_pedido"));
                dto.setCubagem_toltal(rs.getBigDecimal("cubagem_toltal"));
                dto.setPeso_total(rs.getBigDecimal("peso_total"));
                dto.setValor_total(rs.getBigDecimal("valor_total"));
                dto.setFrete_total(rs.getBigDecimal("frete_total"));
                dto.setUsuario(rs.getString("usuario"));
                dto.setData_cadastro(rs.getString("data_cadastro"));
                dto.setDen_transpor(rs.getString("den_transpor"));
                dto.setDen_cidade2(rs.getString("den_cidade2"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return toReturn;
    }

    public List<ConsultaMontagemDTO> BuscaPedidosDaMontagemDaCarga(String id_parametro) {
        List<ConsultaMontagemDTO> toReturn = new LinkedList<ConsultaMontagemDTO>();
        String sql = " SELECT  id_parametro, cod_empresa,num_pedido, num_sequencia, cod_item,qtd, cubagem,c_total,peso,p_total,valor_und,v_total,cod_cidade,den_cidade,nom_cliente,den_transpor,den_cidade2,\n"
                + " frete_total,cubagem_toltal,peso_total,valor_total,fixo_1,fixo_2,fixo_3,acada_kg,acada_valor,acima_kg,acima_valor, suframa,v_min,v_max, v_valor,usuario,\n"
                + " To_Char(data_cadastro,'dd/mm/yyyy') AS data_cadastro ,\n"
                + " To_Char(data_carregamento,'dd/mm/yyyy') AS data_carregamento ,\n"
                + " nvl(placa,' ') AS placa, \n"
                + " nvl(checagem1,' ') AS checagem1, \n"
                + " nvl(checagem2,' ') AS checagem2, \n"
                + " nvl(status,' ') AS status, \n"
                + " nvl(obs1,' ') AS obs1, \n"
                + " nvl(obs2,' ') AS obs2, \n"
                + " acada_m3,acada_valor_m3,acada_kg_porc,porc_valor_nf,nvl(text_formula,' ') AS text_formula, nvl(qtd_env,0) AS qtd_env "
                + " FROM alb_montagem_carga \n"
                + " WHERE id_parametro = ? \n"
                + " AND cod_empresa = ? ORDER BY num_pedido ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, id_parametro);
            stmt.setString(2, sysVariaveis.getCodEmpresa());

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ConsultaMontagemDTO dto = new ConsultaMontagemDTO();
                dto.setId_parametro(rs.getInt("id_parametro"));
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setNum_pedido(rs.getInt("num_pedido"));
                dto.setNum_sequencia(rs.getString("num_sequencia"));
                dto.setCod_item(rs.getString("cod_item"));
                dto.setQtd(rs.getBigDecimal("qtd"));
                dto.setCubagem(rs.getBigDecimal("cubagem"));
                dto.setC_total(rs.getBigDecimal("c_total"));
                dto.setPeso(rs.getBigDecimal("peso"));
                dto.setP_total(rs.getBigDecimal("p_total"));
                dto.setValor_und(rs.getBigDecimal("valor_und"));
                dto.setV_total(rs.getBigDecimal("v_total"));
                dto.setCod_cidade(rs.getString("cod_cidade"));
                dto.setCubagem_toltal(rs.getBigDecimal("cubagem_toltal"));
                dto.setPeso_total(rs.getBigDecimal("peso_total"));
                dto.setValor_total(rs.getBigDecimal("valor_total"));
                dto.setFrete_total(rs.getBigDecimal("frete_total"));
                dto.setFixo_1(rs.getBigDecimal("fixo_1"));
                dto.setFixo_2(rs.getBigDecimal("fixo_2"));
                dto.setFixo_3(rs.getBigDecimal("fixo_3"));
                dto.setAcada_kg(rs.getBigDecimal("acada_kg"));
                dto.setAcada_valor(rs.getBigDecimal("acada_valor"));
                dto.setAcima_kg(rs.getBigDecimal("acima_kg"));
                dto.setAcima_valor(rs.getBigDecimal("acima_valor"));
                dto.setSuframa(rs.getBigDecimal("suframa"));
                dto.setV_min(rs.getBigDecimal("v_min"));
                dto.setV_max(rs.getBigDecimal("v_max"));
                dto.setV_valor(rs.getBigDecimal("v_valor"));
                dto.setNom_cliente(rs.getString("nom_cliente"));
                dto.setDen_cidade(rs.getString("den_cidade"));
                dto.setUsuario(rs.getString("usuario"));
                dto.setData_cadastro(rs.getString("data_cadastro"));
                dto.setDen_transpor(rs.getString("den_transpor"));
                dto.setDen_cidade2(rs.getString("den_cidade2"));
                dto.setData_carregamento(rs.getString("data_carregamento"));
                dto.setPlaca(rs.getString("placa"));
                dto.setObs1(rs.getString("obs1"));
                dto.setObs2(rs.getString("obs2"));

                dto.setAcada_m3(rs.getBigDecimal("acada_m3"));
                dto.setAcada_valor_m3(rs.getBigDecimal("acada_valor_m3"));
                dto.setAcada_kg_porc(rs.getBigDecimal("acada_kg_porc"));
                dto.setPorc_valor_nf(rs.getBigDecimal("porc_valor_nf"));
                dto.setText_formula(rs.getString("text_formula"));
                dto.setQtd_env(rs.getInt("qtd_env"));

                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return toReturn;
    }

    public List<ConsultaMontagemDTO> Busca2FV(String id_parametro) {
        List<ConsultaMontagemDTO> toReturn = new LinkedList<ConsultaMontagemDTO>();
        String sql = " SELECT  id_parametro, cod_empresa,num_pedido, num_sequencia, cod_item,qtd, cubagem,c_total,peso,p_total,valor_und,v_total,cod_cidade,den_cidade,nom_cliente,den_transpor,den_cidade2,\n"
                + " frete_total,cubagem_toltal,peso_total,valor_total,fixo_1,fixo_2,fixo_3,acada_kg,acada_valor,acima_kg,acima_valor, suframa,v_min,v_max, v_valor,usuario,\n"
                + " To_Char(data_cadastro,'dd/mm/yyyy') AS data_cadastro ,\n"
                + " FROM alb_montagem_carga_fv "
                + " WHERE id_parametro = ? ";

        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, id_parametro);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ConsultaMontagemDTO dto = new ConsultaMontagemDTO();
                dto.setId_parametro(rs.getInt("id_parametro"));
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setNum_pedido(rs.getInt("num_pedido"));
                dto.setCod_item(rs.getString("cod_item"));
                dto.setQtd(rs.getBigDecimal("qtd"));
                dto.setCubagem(rs.getBigDecimal("cubagem"));
                dto.setC_total(rs.getBigDecimal("c_total"));
                dto.setPeso(rs.getBigDecimal("peso"));
                dto.setP_total(rs.getBigDecimal("p_total"));
                dto.setValor_und(rs.getBigDecimal("valor_und"));
                dto.setV_total(rs.getBigDecimal("v_total"));
                dto.setCod_cidade(rs.getString("cod_cidade"));
                dto.setCubagem_toltal(rs.getBigDecimal("cubagem_toltal"));
                dto.setPeso_total(rs.getBigDecimal("peso_total"));
                dto.setValor_total(rs.getBigDecimal("valor_total"));
                dto.setFrete_total(rs.getBigDecimal("frete_total"));
                dto.setFixo_1(rs.getBigDecimal("fixo_1"));
                dto.setFixo_2(rs.getBigDecimal("fixo_2"));
                dto.setFixo_3(rs.getBigDecimal("fixo_3"));
                dto.setAcada_kg(rs.getBigDecimal("acada_kg"));
                dto.setAcada_valor(rs.getBigDecimal("acada_valor"));
                dto.setAcima_kg(rs.getBigDecimal("acima_kg"));
                dto.setAcima_valor(rs.getBigDecimal("acima_valor"));
                dto.setSuframa(rs.getBigDecimal("suframa"));
                dto.setV_min(rs.getBigDecimal("v_min"));
                dto.setV_max(rs.getBigDecimal("v_max"));
                dto.setV_valor(rs.getBigDecimal("v_valor"));
                dto.setNom_cliente(rs.getString("nom_cliente"));
                dto.setDen_cidade(rs.getString("den_cidade"));
                dto.setUsuario(rs.getString("usuario"));
                dto.setData_cadastro(rs.getString("data_cadastro"));
                dto.setDen_transpor(rs.getString("den_transpor"));
                dto.setDen_cidade2(rs.getString("den_cidade2"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return toReturn;
    }

    public void InsertMontagemCarga(int id_parametro, String cod_empresa, int num_pedido, String seq, String cod_item, BigDecimal qtd, BigDecimal qtdEnv, BigDecimal cubagem, BigDecimal c_total, BigDecimal peso, BigDecimal p_total, BigDecimal valor_und, BigDecimal v_total, String cod_cidade, String den_cidade, String nom_cliente, String den_transpor, String den_cidade2, BigDecimal frete_total, BigDecimal cubagem_toltal, BigDecimal peso_total, BigDecimal valor_total, BigDecimal fixo_1, BigDecimal fixo_2, BigDecimal fixo_3, BigDecimal acada_kg, BigDecimal acada_valor, BigDecimal acima_kg, BigDecimal acima_valor, BigDecimal suframa, BigDecimal min, BigDecimal max, BigDecimal minmaxvalor, String usuario, String dataCarregamento, String placa, BigDecimal txtAcadaM3, BigDecimal txtValorAcadaM3, BigDecimal txtAcadaKgNF, BigDecimal txtPorcentagemNF, String txtMemoriaCalculo, String obs1, String obs2) throws IOException {
        String sql = " INSERT INTO alb_montagem_carga "
                + " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,To_Char(SYSDATE,'dd/mm/yyyy'),?,?,'','','',?,?,'','','','',?,?,?,?,?,?) ";
        try {
            System.out.println("INSERT INTO alb_montagem_carga VALUES (" + id_parametro + "," + cod_empresa + "," + num_pedido + "," + seq + "," + cod_item + ","
                    + "" + qtd + "," + cubagem + "," + c_total + "," + peso + "," + p_total + "," + valor_und + "," + v_total + "," + cod_cidade.trim() + "," + den_cidade.trim() + ","
                    + "" + nom_cliente.trim() + "," + den_transpor.trim() + "," + den_cidade2.trim() + "," + frete_total + "," + cubagem_toltal + "," + peso_total + "," + valor_total + "," + fixo_1 + "," + fixo_2 + "," + fixo_3 + ""
                    + "," + acada_kg + "," + acada_valor + "," + acima_kg + "," + acima_valor + "," + suframa + "," + min + "," + max + "," + minmaxvalor + "," + usuario + ""
                    + ",To_Char(SYSDATE,'dd/mm/yyyy')," + dataCarregamento + "," + placa + ",'','',''," + obs1 + "," + obs2 + ",'','','',''," + txtAcadaM3 + "," + txtValorAcadaM3 + ","
                    + "" + txtAcadaKgNF + "," + txtPorcentagemNF + "," + txtMemoriaCalculo + "," + qtdEnv + ")");
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id_parametro);
            stmt.setString(2, cod_empresa);
            stmt.setInt(3, num_pedido);
            stmt.setString(4, seq);
            stmt.setString(5, cod_item);
            stmt.setBigDecimal(6, qtd);
            stmt.setBigDecimal(7, cubagem);
            stmt.setBigDecimal(8, c_total);
            stmt.setBigDecimal(9, peso);
            stmt.setBigDecimal(10, p_total);
            stmt.setBigDecimal(11, valor_und);
            stmt.setBigDecimal(12, v_total);
            stmt.setString(13, cod_cidade.trim());
            stmt.setString(14, den_cidade.trim());
            stmt.setString(15, nom_cliente.trim());
            stmt.setString(16, den_transpor.trim());
            stmt.setString(17, den_cidade2.trim());
            stmt.setBigDecimal(18, frete_total);
            stmt.setBigDecimal(19, cubagem_toltal);
            stmt.setBigDecimal(20, peso_total);
            stmt.setBigDecimal(21, valor_total);
            stmt.setBigDecimal(22, fixo_1);
            stmt.setBigDecimal(23, fixo_2);
            stmt.setBigDecimal(24, fixo_3);
            stmt.setBigDecimal(25, acada_kg);
            stmt.setBigDecimal(26, acada_valor);
            stmt.setBigDecimal(27, acima_kg);
            stmt.setBigDecimal(28, acima_valor);
            stmt.setBigDecimal(29, suframa);
            stmt.setBigDecimal(30, min);
            stmt.setBigDecimal(31, max);
            stmt.setBigDecimal(32, minmaxvalor);
            stmt.setString(33, usuario);
            stmt.setDate(34, (new Data()).getDateSQL(dataCarregamento, "dd/MM/yyyy"));
            stmt.setString(35, placa);
            stmt.setString(36, obs1);
            stmt.setString(37, obs2);
            stmt.setBigDecimal(38, txtAcadaM3);
            stmt.setBigDecimal(39, txtValorAcadaM3);
            stmt.setBigDecimal(40, txtAcadaKgNF);
            stmt.setBigDecimal(41, txtPorcentagemNF);
            stmt.setString(42, txtMemoriaCalculo);
            stmt.setBigDecimal(43, qtdEnv);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
            System.out.println(" ERRO SQLException " + ex);
        } catch (ClassNotFoundException ex) {
            System.out.println(" ERRO ClassNotFoundException " + ex);
        }
    }

    public void InsertMontagemCargaFV(int id_parametro, String cod_empresa, int num_pedido, String cod_item, BigDecimal qtd, BigDecimal cubagem, BigDecimal c_total, BigDecimal peso, BigDecimal p_total, BigDecimal valor_und, BigDecimal v_total, String cod_cidade, String den_cidade, String nom_cliente, String den_transpor, String den_cidade2, BigDecimal frete_total, BigDecimal cubagem_toltal, BigDecimal peso_total, BigDecimal valor_total, BigDecimal fixo_1, BigDecimal fixo_2, BigDecimal fixo_3, BigDecimal acada_kg, BigDecimal acada_valor, BigDecimal acima_kg, BigDecimal acima_valor, BigDecimal suframa, BigDecimal min, BigDecimal max, BigDecimal minmaxvalor, String usuario) throws IOException {
        String sql = " INSERT INTO alb_montagem_carga_fv "
                + " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, Sysdate) ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id_parametro);
            stmt.setString(2, cod_empresa);
            stmt.setInt(3, num_pedido);
            stmt.setString(4, cod_item);
            stmt.setBigDecimal(5, qtd);
            stmt.setBigDecimal(6, cubagem);
            stmt.setBigDecimal(7, c_total);
            stmt.setBigDecimal(8, peso);
            stmt.setBigDecimal(9, p_total);
            stmt.setBigDecimal(10, valor_und);
            stmt.setBigDecimal(11, v_total);
            stmt.setString(12, cod_cidade);
            stmt.setString(13, den_cidade);
            stmt.setString(14, nom_cliente);
            stmt.setString(15, den_transpor);
            stmt.setString(16, den_cidade2);
            stmt.setBigDecimal(17, frete_total);
            stmt.setBigDecimal(18, cubagem_toltal);
            stmt.setBigDecimal(19, peso_total);
            stmt.setBigDecimal(20, valor_total);
            stmt.setBigDecimal(21, fixo_1);
            stmt.setBigDecimal(22, fixo_2);
            stmt.setBigDecimal(23, fixo_3);
            stmt.setBigDecimal(24, acada_kg);
            stmt.setBigDecimal(25, acada_valor);
            stmt.setBigDecimal(26, acima_kg);
            stmt.setBigDecimal(27, acima_valor);
            stmt.setBigDecimal(28, suframa);
            stmt.setBigDecimal(29, min);
            stmt.setBigDecimal(30, max);
            stmt.setBigDecimal(31, minmaxvalor);
            stmt.setString(32, usuario);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
    }

    public void DeleteMontagemFrete(String id_parametro) throws IOException {
        String sql = "DELETE from alb_montagem_carga "
                + " WHERE Trim(id_parametro)  = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, id_parametro);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
    }

    public void DeleteFretePorPedido(int id_parametro) throws IOException {
        String sql = "DELETE  FROM alb_frete_por_pedido WHERE id_carga = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id_parametro);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
    }

    public void DeleteTabelaPorcentagemm(int id_parametro) throws IOException {
        String sql = "DELETE from alb_tabela_porcentagem "
                + " WHERE id_parametro  = " + id_parametro + " ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
        } catch (ClassNotFoundException ex) {
        }
    }

    public void DeletelOGMontagemFrete(String id_parametro) throws IOException {
        String sql = "DELETE from alb_log_montagem_carga "
                + " WHERE Trim(id_parametro)  = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, id_parametro);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
            System.out.println(ex);
        } catch (ClassNotFoundException ex) {
            System.out.println(ex);
        }
    }

    public void DeleteFreteProPedido(int id_parametro) throws IOException {
        String sql = "DELETE from alb_frete_por_pedido "
                + " WHERE id_carga  = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id_parametro);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
            System.out.println(ex);
        } catch (ClassNotFoundException ex) {
            System.out.println(ex);
        }
    }

    public void UpdateCodEmpresa(int id) {
        String sql = " UPDATE alb_montagem_carga SET cod_empresa = '99' WHERE id_parametro = ? ";
        try {
            try {
                PreparedStatement stmt;
                stmt = getOraclePreparedStatement(sql);
                stmt.setInt(1, id);
                stmt.execute();
                stmt.close();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(ConsultaMontagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(ConsultaMontagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void DeleteMontagemFreteFV(String id_parametro) throws IOException {
        String sql = "DELETE from alb_montagem_carga_fv "
                + " WHERE Trim(id_parametro)  = ? ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setString(1, id_parametro);
            stmt.execute();
            stmt.close();
        } catch (SQLException ex) {
            System.out.println(ex);
        } catch (ClassNotFoundException ex) {
            System.out.println(ex);
        }
    }

    public void UpdateObs1(int id, String obs) {
        String sql = " UPDATE alb_montagem_carga SET obs1 = ? WHERE id_parametro = ? ";
        try {
            try {
                PreparedStatement stmt;
                stmt = getOraclePreparedStatement(sql);
                stmt.setString(1, obs);
                stmt.setInt(2, id);
                stmt.execute();
                stmt.close();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(ConsultaMontagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(ConsultaMontagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public String SelectObs1(int id) {
        String toReturn = "";
        String sql = " Select Nvl(obs1,' ')AS obs1 from alb_montagem_carga WHERE id_parametro = ? ";
        try {
            try {
                PreparedStatement stmt;
                stmt = getOraclePreparedStatement(sql);
                stmt.setInt(1, id);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    toReturn = rs.getString("obs1");
                }
                stmt.close();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(ConsultaMontagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(ConsultaMontagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return toReturn;
    }

    public String SelectIdNovo() {
        String toReturn = "";
        String sql = " SELECT Nvl(Max(id_parametro)+1,1)AS id_parametro FROM alb_montagem_carga ";
        try {
            try {
                PreparedStatement stmt;
                stmt = getOraclePreparedStatement(sql);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    toReturn = rs.getString("id_parametro");
                }
                stmt.close();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(ConsultaMontagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(ConsultaMontagemDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return toReturn;
    }

    public void InsertLogMontagem(int id_parametro, String data, String usuario, String log) throws ParseException {
        String sql = " INSERT INTO alb_log_montagem_carga VALUES (?,To_Date('" + data + "','DD/MM/YYYY HH24:MI:SS'),?,?) ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id_parametro);
            stmt.setString(2, usuario);
            stmt.setString(3, log);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            System.out.println("erro InsertLogMontagem  -- " + ex);
        }
    }

    public void InsertFretePorPedido(int id_parametro, int pedido, String codCidade, BigDecimal tValor, BigDecimal tCube, BigDecimal tpeso, int porc, BigDecimal freteAlber, BigDecimal fretefrac, BigDecimal fretecalc, BigDecimal freteCobra) throws ParseException {
        String sql = " INSERT INTO alb_frete_por_pedido VALUES (?,?,?,?,?,?,?,?,?,?,?) ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id_parametro);
            stmt.setInt(2, pedido);
            stmt.setString(3, codCidade);
            stmt.setBigDecimal(4, tValor);
            stmt.setBigDecimal(5, tCube);
            stmt.setBigDecimal(6, tpeso);
            stmt.setInt(7, porc);
            stmt.setBigDecimal(8, freteAlber);
            stmt.setBigDecimal(9, fretefrac);
            stmt.setBigDecimal(10, fretecalc);
            stmt.setBigDecimal(11, freteCobra);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            System.out.println("erro InsertLogMontagem  -- " + ex);
        }
    }

    public List<ConsultaMontagemDTO> BuscaLog(int id) {
        List<ConsultaMontagemDTO> toReturn = new LinkedList<ConsultaMontagemDTO>();
        String sql = " SELECT To_Char(data,'dd/mm/yyyy hh24:mm:ss') AS data , cod_usuario, acao FROM alb_log_montagem_carga WHERE id_parametro = ? ORDER BY data ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                ConsultaMontagemDTO dto = new ConsultaMontagemDTO();
                dto.setData(rs.getString("data"));
                dto.setCod_usuario(rs.getString("cod_usuario"));
                dto.setAcao(rs.getString("acao"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return toReturn;
    }

    public List<String> buscaQtdNecessariaVdpEstrutGrade(String item) {
        List<String> toReturn = new LinkedList<String>();
        String sql = " SELECT qtd_necessaria FROM vdp_estrut_grade WHERE item = '" + item + "' ";
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getString("qtd_necessaria"));
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println(e);
        }
        return toReturn;
    }

    public void InsertTabelaPorcentagem(int id_parametro) {
        String sql = " INSERT INTO alb_tabela_porcentagem (id_parametro,num_pedido,por_ck0,por_ck1,por_ck2)\n"
                + "SELECT DISTINCT " + id_parametro + ", num_pedido,null,null,null FROM alb_montagem_carga WHERE id_parametro = " + id_parametro + " ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            System.out.println("erro InsertLogMontagem  -- " + ex);
        }
    }

    public void DeleteTabelaPorcentagem(int id_parametro) {
        String sql = " DELETE FROM alb_tabela_porcentagem WHERE id_parametro = " + id_parametro + " ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            System.out.println("erro InsertLogMontagem  -- " + ex);
        }
    }

    public String NomeCliente(int pedido) {
        String toReturn = "";
        String sql = " SELECT nom_cliente FROM clientes WHERE cod_cliente = (SELECT cod_cliente FROM pedidos WHERE num_pedido = " + pedido + ") ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn = rs.getString("nom_cliente");
            }
            stmt.execute();
            stmt.close();
            return toReturn;
        } catch (Exception ex) {
            System.out.println("erro InsertLogMontagem  -- " + ex);
        }
        return "";
    }

}
