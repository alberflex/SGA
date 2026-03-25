package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbConfPedidosFaturadosDTO;
import br.com.alberflex.model.dto.AlbGenericoDTO;
import br.com.alberflex.model.dto.AlbVinculoPagamentoDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

public class AlbConfPedidosFaturadosDAO {

    public List<AlbConfPedidosFaturadosDTO> Busca(
            String txDocumento,
            Date ini,
            Date fim,
            String txCNPJ,
            String txCliente,
            String txTransportadora,
            String txCodRepre,
            String txRepre,
            boolean CxEntregaNaoRealizada,
            boolean CxEntregaRealizada,
            boolean CxCanhatoNaoRealizada,
            boolean CxCanhatoRealizada,
            boolean CxCteNaoRealizada,
            boolean CxCteRealizada,
            String txObs, String txPedido
    ) {
        List<AlbConfPedidosFaturadosDTO> toReturn = new LinkedList<AlbConfPedidosFaturadosDTO>();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String dataFormatada = dateFormat.format(ini);
        String dataFormatada1 = dateFormat.format(fim);
        String sql = " SELECT DISTINCT "
                + " A.trans_nota_fiscal,"
                + " A.nota_fiscal, "
                + " E.pedido, "
                + " nvl(To_Char(A.dat_hor_emissao,'dd/mm/yyyy'),' ') AS dat_hor_emissao, "
                + " A.cliente, "
                + " B.nom_cliente,"
                + " C.den_cidade,"
                + " B.cod_cidade, "
                + " A.transportadora,"
                + " A.nom_cliente AS nome_trans, "
                + " NVL(D.cte,' ') AS cte, "
                + " NVL(D.canhoto,' ')AS canhoto,"
                + " NVL(D.entrega,' ')AS entrega, "
                + " NVL(D.obs,' ') AS obs,"
                + " ped.cod_repres, "
                + " rep.raz_social AS nome_repres \n"
                + " FROM (SELECT * FROM FAT_NF_MESTRE a , CLIENTES b WHERE transportadora = cod_cliente(+)) A , CLIENTES B, CIDADES C, alb_conf_pedidos_faturados D, FAT_NF_ITEM E,pedidos ped, representante rep \n"
                + " WHERE 1 = 1 "
                + " AND A.cliente = B.cod_cliente(+) "
                + " AND B.cod_cidade = C.cod_cidade(+) "
                //+ " AND A.empresa = D.cod_empresa(+) "
                + " AND A.nota_fiscal = D.nota_fiscal(+) "
                + " AND A.trans_nota_fiscal = E.trans_nota_fiscal(+) "
                + " AND E.pedido = ped.num_pedido(+)\n"
                + " AND ped.cod_repres = rep.cod_repres(+)"
                + " AND A.empresa = '01' AND ped.cod_empresa = '01' \n"
                + " AND A.sit_nota_fiscal  = 'N' \n"
                + (txDocumento.equals("") ? "" : " AND A.nota_fiscal in (" + txDocumento + ") ")
                + (txCNPJ.equals("") ? "" : " AND A.cliente LIKE '%" + txCNPJ + "%' ")
                + (txCliente.equals("") ? "" : " AND B.raz_social LIKE '%" + txCliente + "%' ")
                + (txTransportadora.equals("") ? "" : " AND A.raz_social LIKE '%" + txTransportadora + "%' ")
                + (txCodRepre.equals("") ? "" : " AND ped.cod_repres in ('" + txCodRepre + "') ")
                + (txRepre.equals("") ? "" : " AND rep.raz_social LIKE '%" + txRepre + "%' ")
                + (txObs.equals("") ? "" : " AND D.obs LIKE '%" + txObs + "%' ")
                + (txPedido.equals("") ? "" : " AND E.pedido LIKE '%" + txPedido + "%' ")
                //+ " AND dat_hor_emissao > '01.10.2023' "
                + " AND ( NVL(D.entrega,' ') IN('" + (CxEntregaRealizada ? "OK" : "") + "','" + (CxEntregaNaoRealizada ? " " : "") + "') OR NVL(D.canhoto,' ') IN('" + (CxCanhatoRealizada ? "OK" : "") + "','" + (CxCanhatoNaoRealizada ? " " : "") + "') OR NVL(D.cte,' ') IN('" + (CxCteRealizada ? "OK" : "") + "','" + (CxCteNaoRealizada ? " " : "") + "') )"
                //+ " AND ( NVL(D.entrega,' ') IN('" + (CxEntregaRealizada ? "OK" : "") + "','" + (CxEntregaNaoRealizada ? " " : "") + "') AND NVL(D.canhoto,' ') IN('" + (CxCanhatoRealizada ? "OK" : "") + "','" + (CxCanhatoNaoRealizada ? " " : "") + "') AND NVL(D.cte,' ') IN('" + (CxCteRealizada ? "OK" : "") + "','" + (CxCteNaoRealizada ? " " : "") + "') )"
                + " AND Trunc(dat_hor_emissao) between to_date( '" + dataFormatada + "', 'dd/mm/yyyy') and to_date( '" + dataFormatada1 + "', 'dd/mm/yyyy')"
                + " ORDER BY A.nota_fiscal";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbConfPedidosFaturadosDTO dto = new AlbConfPedidosFaturadosDTO();
                dto.setTrans_nota_fiscal(rs.getString("trans_nota_fiscal"));
                dto.setNota_fiscal(rs.getString("nota_fiscal"));
                dto.setDat_hor_emissao(rs.getString("dat_hor_emissao"));
                dto.setRaz_social(rs.getString("nom_cliente"));
                dto.setDen_cidade(rs.getString("den_cidade"));
                dto.setCod_uni_feder(rs.getString("cod_cidade"));
                dto.setTransportadora(rs.getString("transportadora"));
                dto.setCte(rs.getString("cte"));
                dto.setCanhoto(rs.getString("canhoto"));
                dto.setEntrega(rs.getString("entrega"));
                dto.setCliente(rs.getString("cliente"));
                dto.setPedido(rs.getString("pedido"));
                dto.setObs(rs.getString("obs"));
                dto.setNome_trans(rs.getString("nome_trans"));
                dto.setCod_repres(rs.getString("cod_repres"));
                dto.setNome_repres(rs.getString("nome_repres"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

//    public List<AlbGenericoDTO> BuscaNota(String doc) {
//        List<AlbGenericoDTO> toReturn = new LinkedList<AlbGenericoDTO>();
//        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
//        String sql = " SELECT A.num_nf,A.ser_nf,A.cod_fornecedor,raz_social,num_ad FROM nf_sup A, FORNECEDOR B, ad_mestre C \n"
//                + " WHERE A.cod_fornecedor = B.cod_fornecedor(+) \n"
//                + " AND  A.cod_fornecedor = C.cod_fornecedor(+) \n"
//                + " AND A.ser_nf = C.ser_nf(+)\n"
//                + " AND Trim(TO_CHAR(A.num_nf)) = Trim(TO_CHAR(C.num_nf))\n"
//                + " AND A.num_nf like '%" + doc + "%'";
//        System.out.println(sql);
//        try {
//            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
//            ResultSet rs = stmt.executeQuery();
//            while (rs.next()) {
//                AlbGenericoDTO dto = new AlbGenericoDTO();
//                dto.setColuna1(rs.getString("num_nf"));
//                dto.setColuna2(rs.getString("ser_nf"));
//                dto.setColuna3(rs.getString("cod_fornecedor"));
//                dto.setColuna4(rs.getString("raz_social"));
//                dto.setColuna5(rs.getString("num_ad"));
//                toReturn.add(dto);
//            }
//            rs.close();
//            stmt.close();
//        } catch (Exception e) {
//            System.out.println("ERRO " + e);
//        }
//        return toReturn;
//    }
    public String insertAlbconfPedidosFaturadosObs(
            String nota,
            String obs) {
        String returno = "";

        existeAlbconfPedidosFaturados(nota);
        String sql = " UPDATE alb_conf_pedidos_faturados SET obs = '" + obs + "' WHERE nota_fiscal = " + nota + " AND cod_empresa = '01' ";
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

    public String insertAlbconfPedidosFaturados(
            String nota,
            String cte,
            String canhoto,
            String entrega) {
        String returno = "";

        existeAlbconfPedidosFaturados(nota);
        String sql = " UPDATE alb_conf_pedidos_faturados SET cte = '" + cte + "',canhoto = '" + canhoto + "',entrega = '" + entrega + "' WHERE nota_fiscal = " + nota + " AND cod_empresa = '01' ";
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

    public String updateAlbconfPedidosFaturados(
            String nota,
            String cte,
            String canhoto,
            String entrega) {
        String returno = "";
        String sql = " UPDATE alb_conf_pedidos_faturados SET cte = '" + cte + "',canhoto = '" + canhoto + "',entrega = '" + entrega + "' WHERE nota_fiscal = " + nota + " AND cod_empresa = '01' ";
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

    public boolean existeAlbconfPedidosFaturados(String nota) {
        boolean valor = false;
        String sql = "SELECT Count(*) FROM alb_conf_pedidos_faturados WHERE nota_fiscal = ? AND cod_empresa = '01'  ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, nota);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {
                    valor = true;
                } else {
                    String sql2 = " INSERT INTO alb_conf_pedidos_faturados VALUES ('01', " + nota + ", '', '', '', '') ";
                    try {
                        System.out.println(sql2);
                        PreparedStatement stmt2 = (new DataBase()).getOraclePreparedStatement(sql2);
                        stmt2.execute();
                        stmt2.close();

                    } catch (Exception e) {
                        System.out.println("ERRO " + e);
                    }
                }
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
        }
        return valor;
    }
//    public boolean isFaltaMontagem(int num_pedido) {
//        boolean valor = false;
//        String sql = " ') ";
//        try {
//            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
//            stmt.setInt(1, num_pedido);
//            ResultSet rs = stmt.executeQuery();
//            if (rs.next()) {
//                valor = true;
//            }
//            rs.close();
//            stmt.close();
//        } catch (Exception e) {
//        }
//        return valor;
//    }
}
