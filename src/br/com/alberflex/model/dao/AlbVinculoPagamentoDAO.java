package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbGenericoDTO;
import br.com.alberflex.model.dto.AlbVinculoPagamentoDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author ppereira
 */
public class AlbVinculoPagamentoDAO {

    public List<AlbVinculoPagamentoDTO> Busca(String doc, Date ini, Date fim, String tipo, String repre) {
        List<AlbVinculoPagamentoDTO> toReturn = new LinkedList<AlbVinculoPagamentoDTO>();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String dataFormatada = dateFormat.format(ini);
        String dataFormatada1 = dateFormat.format(fim);
        String sql = " SELECT A.cod_empresa,"
                + " A.num_docum,"
                + " nvl(To_Char(A.dat_emis,'dd/mm/yyyy'),' ') AS dat_emis,"
                + " A.ies_tip_docum,"
                + " A.val_liquido,"
                + " A.num_pedido,"
                + " B.num_seq_docum,"
                + " nvl(To_Char(B.dat_pgto,'dd/mm/yyyy'),' ') AS dat_pgto,"
                + " B.val_pago, "
                //+ " C.val_servico_pago,"
                + " (SELECT comissao FROM ALB_COMIS_CONTROLE WHERE num_pedido = A.num_pedido AND versao_atual = 'S') AS comissao, "
                + " (B.val_pago * ((SELECT comissao FROM ALB_COMIS_CONTROLE WHERE num_pedido = A.num_pedido AND versao_atual = 'S')/100)) AS servico_pago,"
                + " nvl(To_Char(C.dat_pagto_serv,'dd/mm/yyyy'),' ') AS dat_pagto_serv,"
                + " C.ad_pagto,"
                + " C.nf_pagto, A.cod_repres_1 \n"
                + " FROM docum A, docum_pgto B, alb_docum_servico C\n"
                + " WHERE A.cod_empresa = B.cod_empresa(+)\n"
                + " AND B.cod_empresa = C.cod_empresa(+)\n"
                + " AND A.num_docum = B.num_docum(+)\n"
                + " AND A.ies_tip_portador = B.ies_tip_portador(+)\n"
                + " AND B.num_docum = C.num_docum(+)\n"
                + " AND B.num_seq_docum = C.num_seq_docum(+)\n"
                + " AND B.ies_tip_portador = 'B' \n"
                + (repre.equals("") ? "" : " AND A.cod_repres_1 = '" + repre + "' ")
                + " AND A.ies_tip_docum like '%" + tipo + "%' "
                + " AND A.num_docum like '%" + doc + "%' "
                + " AND dat_emis between to_date( '" + dataFormatada + "', 'dd/mm/yyyy') and to_date( '" + dataFormatada1 + "', 'dd/mm/yyyy') "
                + " ORDER BY num_docum, num_seq_docum ";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbVinculoPagamentoDTO dto = new AlbVinculoPagamentoDTO();
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setNum_docum(rs.getString("num_docum"));
                dto.setDat_emis(rs.getString("dat_emis"));
                dto.setIes_tip_docum(rs.getString("ies_tip_docum"));
                dto.setVal_liquido(rs.getString("val_liquido"));
                dto.setNum_pedido(rs.getString("num_pedido"));
                dto.setNum_seq_docum(rs.getString("num_seq_docum"));
                dto.setDat_pgto(rs.getString("dat_pgto"));
                dto.setVal_pago(rs.getString("val_pago"));
                dto.setVal_servico_pago(rs.getString("servico_pago")); //val_servico_pago
                dto.setDat_pagto_serv(rs.getString("dat_pagto_serv"));
                dto.setAd_pagto(rs.getString("ad_pagto"));
                dto.setNf_pagto(rs.getString("nf_pagto"));
                dto.setComissao(rs.getString("comissao"));
                dto.setCod_repres_1(rs.getString("cod_repres_1"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbGenericoDTO> BuscaNota(String doc) {
        List<AlbGenericoDTO> toReturn = new LinkedList<AlbGenericoDTO>();
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        String sql = " SELECT A.num_nf,A.ser_nf,A.cod_fornecedor,raz_social,num_ad FROM nf_sup A, FORNECEDOR B, ad_mestre C \n"
                + " WHERE A.cod_fornecedor = B.cod_fornecedor(+) \n"
                + " AND  A.cod_fornecedor = C.cod_fornecedor(+) \n"
                + " AND A.ser_nf = C.ser_nf(+)\n"
                + " AND Trim(TO_CHAR(A.num_nf)) = Trim(TO_CHAR(C.num_nf))\n"
                + " AND A.num_nf like '%" + doc + "%'";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbGenericoDTO dto = new AlbGenericoDTO();
                dto.setColuna1(rs.getString("num_nf"));
                dto.setColuna2(rs.getString("ser_nf"));
                dto.setColuna3(rs.getString("cod_fornecedor"));
                dto.setColuna4(rs.getString("raz_social"));
                dto.setColuna5(rs.getString("num_ad"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public String insertAlbDocumServ(
            String num_docum,
            String num_seq_docum,
            String tipo_docum,
            String num_pedido,
            String dat_pagto_docum,
            String val_pagto_docum,
            String val_base_servico,
            String val_servico_pago,
            String dat_pagto_serv,
            String ad_pagto,
            String nf_pagto) {
        String returno = "";
        String sql = " INSERT INTO alb_docum_servico VALUES ("
                + "'01', "
                + "'" + num_docum.trim() + "',"
                + "'" + num_seq_docum.trim() + "',"
                + "'" + tipo_docum.trim() + "',"
                + "" + num_pedido.trim() + ","
                + "'" + dat_pagto_docum + "',"
                + "" + val_pagto_docum + ","
                + "" + val_base_servico + ","
                + "" + val_servico_pago + ","
                + "'" + dat_pagto_serv + "',"
                + "'" + ad_pagto + "',"
                + "'" + nf_pagto + "'"
                + ") ";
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

        public String deleteAlbDocumServ(
            String num_docum,
            String num_seq_docum) {
        String returno = "";
        String sql = " DELETE FROM alb_docum_servico WHERE cod_empresa = '01' "
                + " AND num_docum = '"+num_docum+"' "
                + " AND num_seq_docum = '"+num_seq_docum+"' ";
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
        
//    public boolean existeMontagemDeCarga(int num_pedido) {
//        boolean valor = false;
//        String sql = "SELECT Count(*) FROM alb_montagem_carga WHERE num_pedido = ? ";
//        try {
//            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
//            stmt.setInt(1, num_pedido);
//            ResultSet rs = stmt.executeQuery();
//            while (rs.next()) {
//                if (rs.getInt(1) > 0) {
//                    valor = true;
//                }
//            }
//            rs.close();
//            stmt.close();
//        } catch (Exception e) {
//        }
//        return valor;
//    }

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
