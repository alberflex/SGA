/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbCidades;
import br.com.alberflex.model.dto.AlbConsultaItemForcaVendaDTO;
import br.com.alberflex.model.dto.AlbConsultaOrçamentoForcaVendaDTO;
import br.com.alberflex.model.dto.AlbItemEstrutDTO;
import br.com.alberflex.model.dto.AlbModeloDTO;
import br.com.alberflex.model.dto.AlbRepFamiliaDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author ppereira
 */
public class AlbConsultaForcaVendasDAO {

    //DTO AlbConsultaOrçamentoForcaVendaDTO
    //DTO AlbConsultaItemForcaVendaDTO
    public List<AlbConsultaOrçamentoForcaVendaDTO> BuscaOrcamento(String pedido, String lista, String codPG, String codNat, String codRep, String validado, String nomeUsuario, String nomeCliente, String DataIni, String DataFim) {
        List<AlbConsultaOrçamentoForcaVendaDTO> toReturn = new LinkedList<AlbConsultaOrçamentoForcaVendaDTO>();

        String sql = " SELECT \n"
                + " nvl(cod_empresa,' ') AS cod_empresa,\n"
                + " nvl(nom_cliente,' ') AS nom_cliente,\n"
                + " nvl(num_pedido,'0') AS num_pedido,\n"
                + " nvl(nom_usuario,' ') AS nom_usuario,\n"
                + " nvl(cod_nat_oper,'0') AS cod_nat_oper,\n"
                + " nvl(To_Char(dat_emis_repres,'dd/mm/yyyy'),' ') AS dat_emis_repres,\n"
                + " nvl(cod_cliente,' ') AS cod_cliente,\n"
                + " nvl(cod_repres,'0') AS cod_repres,\n"
                + " nvl(ies_comissao,' ') AS ies_comissao,\n"
                + " nvl(ies_finalidade,' ') AS ies_finalidade,\n"
                + " nvl(ies_preco,' ') AS ies_preco,\n"
                + " nvl(num_list_preco,'0') AS num_list_preco,\n"
                + " nvl(cod_cnd_pgto,'0') AS cod_cnd_pgto,\n"
                + " nvl(pct_desc_financ,'0') AS pct_desc_financ,\n"
                + " nvl(num_pedido_cli,' ') AS num_pedido_cli,\n"
                + " nvl(num_pedido_repres,' ') AS num_pedido_repres,\n"
                + " nvl(ies_frete,'0') AS ies_frete,\n"
                + " nvl(cod_transpor,' ') AS cod_transpor,\n"
                + " nvl(cod_consig,' ') AS cod_consig,\n"
                + " nvl(ies_embal_padrao,' ') AS ies_embal_padrao,\n"
                + " nvl(ies_tip_entrega,'0') AS ies_tip_entrega,\n"
                + " nvl(To_Char(dat_prazo_entrega,'dd/mm/yyyy'),' ') AS dat_prazo_entrega,\n"
                + " nvl(pct_comissao,'0') AS pct_comissao,\n"
                + " nvl(ies_sit_pedido,' ') AS ies_sit_pedido,\n"
                + " nvl(cod_tip_venda,'0') AS cod_tip_venda,\n"
                + " nvl(cod_moeda,'0') AS cod_moeda,\n"
                + " nvl(pct_desc_adic,'0') AS pct_desc_adic,\n"
                + " nvl(To_Char(dat_digitacao,'dd/mm/yyyy'),' ') AS dat_digitacao,\n"
                + " nvl(pct_frete,'0') AS pct_frete,\n"
                + " nvl(pct_desc_bruto,'0') AS pct_desc_bruto,\n"
                + " nvl(cod_tip_carteira,' ') AS cod_tip_carteira,\n"
                + " nvl(hora_digitacao,' ') AS hora_digitacao,\n"
                + " nvl(ide_status,' ') AS ide_status,\n"
                + " nvl(cod_motivo,'0') AS cod_motivo,\n"
                + " nvl(obs_baixa,' ') AS obs_baixa,\n"
                + " nvl(idc_variacao,'0') AS idc_variacao,\n"
                + " nvl(tipo_data,' ') AS tipo_data,\n"
                + " nvl(cod_tipo_orcto,' ') AS cod_tipo_orcto,\n"
                + " nvl(sit_comercial,'0') AS sit_comercial,\n"
                + " nvl(cod_vendedor,' ') AS cod_vendedor,\n"
                + " nvl(cod_original_opcao,' ') AS cod_original_opcao,\n"
                + " nvl(cod_repres_adic,'0') AS cod_repres_adic,\n"
                + " nvl(ies_validado,' ') AS ies_validado,\n"
                + " nvl(num_pedido_pai,'0') AS num_pedido_pai,\n"
                + " nvl(cod_empresa_pai,' ') AS cod_empresa_pai,\n"
                + " nvl(cod_oportunidade,'0') AS cod_oportunidade,\n"
                + " nvl(email,' ') AS email,\n"
                + " nvl(telefone,' ') AS telefone,\n"
                + " nvl(contato,' ') AS contato,\n"
                + " nvl(num_pedido_logix,'0') AS num_pedido_logix,\n"
                + " nvl(To_Char(dat_finalizacao,'dd/mm/yyyy'),' ') AS dat_finalizacao,\n"
                + " nvl(observacoes,' ') AS observacoes\n"
                + " FROM fvlecom.lec_ped_dig_mest \n"
                + " WHERE cod_empresa = '01' \n"
                + " AND dat_emis_repres >= '" + DataIni + "' AND dat_emis_repres <= '" + DataFim + "' \n"
                + (pedido.equals("") ? " " : "AND num_pedido in (" + pedido + ") ")
                + (lista.equals("") ? " " : " AND num_list_preco in (" + lista + ") ")
                + (codPG.equals("") ? " " : " AND cod_cnd_pgto in (" + codPG + ") ")
                + (codNat.equals("") ? " " : " AND cod_nat_oper in (" + codNat + ") ")
                + (codRep.equals("") ? " " : " AND cod_repres in (" + codRep + ") ")
                + (validado.equals("") ? " " : " AND ies_validado in ('" + validado + "') ")
                + (nomeUsuario.equals("") ? " " : " AND UPPER(nom_usuario) LIKE '%" + nomeUsuario.toUpperCase() + "%' ")
                + (nomeCliente.equals("") ? " " : " AND UPPER(nom_cliente) LIKE '%" + nomeCliente.toUpperCase() + "%' ")
                + "ORDER BY To_Date (dat_emis_repres) ";

        // System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbConsultaOrçamentoForcaVendaDTO dto = new AlbConsultaOrçamentoForcaVendaDTO();
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setNom_cliente(rs.getString("nom_cliente"));
                dto.setNum_pedido(rs.getString("num_pedido"));
                dto.setNom_usuario(rs.getString("nom_usuario"));
                dto.setCod_nat_oper(rs.getString("cod_nat_oper"));
                dto.setDat_emis_repres(rs.getString("dat_emis_repres"));
                dto.setCod_cliente(rs.getString("cod_cliente"));
                dto.setCod_repres(rs.getString("cod_repres"));
                dto.setIes_comissao(rs.getString("ies_comissao"));
                dto.setIes_finalidade(rs.getString("ies_finalidade"));
                dto.setIes_preco(rs.getString("ies_preco"));
                dto.setNum_list_preco(rs.getString("num_list_preco"));
                dto.setCod_cnd_pgto(rs.getString("cod_cnd_pgto"));
                dto.setPct_desc_financ(rs.getString("pct_desc_financ"));
                dto.setNum_pedido_cli(rs.getString("num_pedido_cli"));
                dto.setNum_pedido_repres(rs.getString("num_pedido_repres"));
                dto.setIes_frete(rs.getString("ies_frete"));
                dto.setCod_transpor(rs.getString("cod_transpor"));
                dto.setCod_consig(rs.getString("cod_consig"));
                dto.setIes_embal_padrao(rs.getString("ies_embal_padrao"));
                dto.setIes_tip_entrega(rs.getString("ies_tip_entrega"));
                dto.setDat_prazo_entrega(rs.getString("dat_prazo_entrega"));
                dto.setIes_sit_pedido(rs.getString("ies_sit_pedido"));
                dto.setCod_tip_venda(rs.getString("cod_tip_venda"));
                dto.setCod_moeda(rs.getString("cod_moeda"));
                dto.setPct_desc_adic(rs.getString("pct_desc_adic"));
                dto.setDat_digitacao(rs.getString("dat_digitacao"));
                dto.setPct_frete(rs.getString("pct_frete"));
                dto.setPct_desc_bruto(rs.getString("pct_desc_bruto"));
                dto.setCod_tip_carteira(rs.getString("cod_tip_carteira"));
                dto.setHora_digitacao(rs.getString("hora_digitacao"));
                dto.setIde_status(rs.getString("ide_status"));
                dto.setCod_motivo(rs.getString("cod_motivo"));
                dto.setObs_baixa(rs.getString("obs_baixa"));
                dto.setIdc_variacao(rs.getString("idc_variacao"));
                dto.setTipo_data(rs.getString("tipo_data"));
                dto.setCod_tipo_orcto(rs.getString("cod_tipo_orcto"));
                dto.setSit_comercial(rs.getString("sit_comercial"));
                dto.setCod_vendedor(rs.getString("cod_vendedor"));
                dto.setCod_original_opcao(rs.getString("cod_original_opcao"));
                dto.setCod_repres_adic(rs.getString("cod_repres_adic"));
                dto.setIes_validado(rs.getString("ies_validado"));
                dto.setNum_pedido_pai(rs.getString("num_pedido_pai"));
                dto.setCod_empresa_pai(rs.getString("cod_empresa_pai"));
                dto.setCod_oportunidade(rs.getString("cod_oportunidade"));
                dto.setEmail(rs.getString("email"));
                dto.setTelefone(rs.getString("telefone"));
                dto.setContato(rs.getString("contato"));
                dto.setNum_pedido_logix(rs.getString("num_pedido_logix"));
                dto.setDat_finalizacao(rs.getString("dat_finalizacao"));
                dto.setObservacoes(rs.getString("observacoes"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbConsultaItemForcaVendaDTO> BuscaItensDoOrcamento(String pedido, String codItem, String DescItem) {
        List<AlbConsultaItemForcaVendaDTO> toReturn = new LinkedList<AlbConsultaItemForcaVendaDTO>();
        String sql = "SELECT \n"
                + "nvl(lpdi.cod_empresa,' ') AS cod_empresa, \n"
                + "nvl(lpdi.num_pedido,'0') AS num_pedido, \n"
                + "nvl(lpdi.num_sequencia,'0') AS num_sequencia, \n"
                + "nvl(lpdi.cod_item,' ') AS cod_item, \n"
                + "nvl(lpdg.cod_grade_1,' ') AS cod_grade_1, \n"
                + "nvl(lpdg.cod_grade_2,' ') AS cod_grade_2, \n"
                + "nvl(lpdg.cod_grade_3,' ') AS cod_grade_3, \n"
                + "nvl(lpdg.cod_grade_4,' ') AS cod_grade_4, \n"
                + "nvl(lpdg.cod_grade_5,' ') AS cod_grade_5, \n"
                + "nvl(lpdi.qtd_pecas_solic,'0') AS qtd_pecas_solic, \n"
                + "nvl(lpdi.pre_unit,'0') AS pre_unit, \n"
                + "nvl(lpdi.pct_desc_adic,'0') AS pct_desc_adic, \n"
                + "nvl(To_Char(lpdi.prz_entrega,'dd/mm/yyyy'),' ') AS prz_entrega, \n"
                + "nvl(lpdi.den_item,' ') AS den_item, \n"
                + "nvl(lpdi.den_item_reduz,' ') AS den_item_reduz, \n"
                + "nvl(lpdi.ies_situacao,' ') AS ies_situacao, \n"
                + "nvl(lpdi.cod_unid_med,' ') AS cod_unid_med, \n"
                + "nvl(lpdi.ide_bonificacao,' ') AS ide_bonificacao, \n"
                + "nvl(lpdi.val_frete_unit,'0') AS val_frete_unit, \n"
                + "nvl(lpdi.ies_autorizado,' ') AS ies_autorizado, \n"
                + "nvl(lpdi.cod_ambiente,'0') AS cod_ambiente, \n"
                + "nvl(lpdi.qtd_estoque,'0') AS qtd_estoque, \n"
                + "nvl(lpdi.pre_orig,'0') AS pre_orig, \n"
                + "nvl(lpdi.cod_agrup,'0') AS cod_agrup, \n"
                + "nvl(lpdi.pre_manual,' ') AS pre_manual, \n"
                + "nvl(lpdi.tem_tabela,' ') AS tem_tabela, \n"
                + "nvl(lpdg.num_seq_grad,'0') AS num_seq_grad, \n"
                + "nvl(i.cod_cla_fisc,' ') AS cod_cla_fisc  "
                + "FROM fvlecom.lec_ped_dig_item lpdi , lec_ped_dig_grade lpdg, item i \n"
                + "WHERE lpdi.cod_empresa = lpdg.cod_empresa(+) \n"
                + "AND lpdi.num_pedido = lpdg.num_pedido(+) \n"
                + "AND lpdi.num_sequencia = lpdg.num_sequencia(+) \n"
                + "AND lpdi.cod_empresa = i.cod_empresa(+) \n"
                + "AND lpdi.cod_item  = i.cod_item(+) \n"
                + "AND lpdi.num_pedido in (" + pedido + ") \n"
                + (codItem.equals("") ? " " : " AND UPPER(lpdi.cod_item) LIKE '%" + codItem.toUpperCase() + "%' ")
                + (DescItem.equals("") ? " " : " AND UPPER(lpdi.den_item) LIKE '%" + DescItem.toUpperCase() + "%' ");
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbConsultaItemForcaVendaDTO dto = new AlbConsultaItemForcaVendaDTO();
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setNum_pedido(rs.getString("num_pedido"));
                dto.setNum_sequencia(rs.getString("num_sequencia"));
                dto.setCod_item(rs.getString("cod_item"));
                dto.setCod_grade_1(rs.getString("cod_grade_1"));
                dto.setCod_grade_2(rs.getString("cod_grade_2"));
                dto.setCod_grade_3(rs.getString("cod_grade_3"));
                dto.setCod_grade_4(rs.getString("cod_grade_4"));
                dto.setCod_grade_5(rs.getString("cod_grade_5"));
                dto.setQtd_pecas_solic(rs.getString("qtd_pecas_solic"));
                dto.setPre_unit(rs.getString("pre_unit"));
                dto.setPct_desc_adic(rs.getString("pct_desc_adic"));
                dto.setPrz_entrega(rs.getString("prz_entrega"));
                dto.setDen_item(rs.getString("den_item"));
                dto.setDen_item_reduz(rs.getString("den_item_reduz"));
                dto.setIes_situacao(rs.getString("ies_situacao"));
                dto.setCod_unid_med(rs.getString("cod_unid_med"));
                dto.setIde_bonificacao(rs.getString("ide_bonificacao"));
                dto.setVal_frete_unit(rs.getString("val_frete_unit"));
                dto.setIes_autorizado(rs.getString("ies_autorizado"));
                dto.setCod_ambiente(rs.getString("cod_ambiente"));
                dto.setQtd_estoque(rs.getString("qtd_estoque"));
                dto.setPre_orig(rs.getString("pre_orig"));
                dto.setCod_agrup(rs.getString("cod_agrup"));
                dto.setPre_manual(rs.getString("pre_manual"));
                dto.setTem_tabela(rs.getString("tem_tabela"));
                dto.setNum_seq_grad(rs.getString("num_seq_grad"));
                dto.setCod_cla_fisc(rs.getString("cod_cla_fisc"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public void CorrigePrecoTabela(int orcamento) {
        try {
            String sql = "{ CALL LOGIX.alb_pr_corrige_preco_tabela(?) }";
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setInt(1, orcamento);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            System.out.println("ERRO CALL LOGIX.alb_pr_corrige_preco_tabela" + ex);
        }
    }

    public void ValidarOcamento(int orcamento) {
        try {
            String sql = "SELECT alb_fvlecom_val_pedido('01',?) FROM DUAL";
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setInt(1, orcamento);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            System.out.println("ERRO ao validar orçamento" + ex);
        }
    }

    public String BuscaCodigos(int orcamento) {
        String texto = "";
        try {
            String sql = "SELECT num_pedido, nom_cliente,l.cod_repres,raz_social,cod_vendedor,cod_repres_adic, num_list_preco \n"
                    + " FROM lec_ped_dig_mest l, representante r \n"
                    + " WHERE l.cod_repres = r.cod_repres\n"
                    + " AND cod_empresa = ? "
                    + " AND num_pedido = ? ";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setInt(2, orcamento);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                texto = rs.getString("cod_repres").trim() + "," + rs.getString("cod_vendedor").trim() + "," + rs.getString("cod_repres_adic").trim() + "," + rs.getString("num_list_preco").trim();
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return texto;
    }

    public String BuscaNome(String repre) {
        String texto = "";
        try {
            String sql = " SELECT raz_social FROM representante WHERE cod_repres = ? ";
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, repre);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                texto = rs.getString("raz_social").trim();
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return texto;
    }

    public void AlterarRepresentantes(int cod_repres, int cod_vendedor, int cod_repres_adic, int num_pedido, int tabela) {
        String sql = " UPDATE fvlecom.lec_ped_dig_mest \n"
                + " SET cod_repres = ? , cod_vendedor = ? ,cod_repres_adic = ? , num_list_preco = ? \n"
                + " WHERE cod_empresa = ? \n"
                + " AND num_pedido = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setInt(1, cod_repres);
            stmt.setInt(2, cod_vendedor);
            stmt.setInt(3, cod_repres_adic);
            stmt.setInt(4, tabela);
            stmt.setString(5, sysVariaveis.getCodEmpresa());
            stmt.setInt(6, num_pedido);
            stmt.execute();
            stmt.close();
            JOptionPane.showMessageDialog(null, "Alterado com Suscesso");
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<AlbItemEstrutDTO> BuscaEM(String item, String grade1, String grade2, String grade3, String grade4, String grade5, String qtd) {
        List<AlbItemEstrutDTO> toReturn = new LinkedList<AlbItemEstrutDTO>();
//        String sql = "SELECT * FROM alb_vs_item_estrut \n"
//                + "WHERE empresa = '01'\n"
//                //+ "AND item_componente = '"+item+"'\n"
//                + (item.equals("")?"":"AND item_componente = '"+item+"'")
//                + (grade1.equals("")?"":"AND grade_componente_1 = '"+grade1+"'")
//                + (grade2.equals("")?"":"AND grade_componente_2 = '"+grade2+"'")
//                + (grade3.equals("")?"":"AND grade_componente_3 = '"+grade3+"'")
//                + (grade4.equals("")?"":"AND grade_componente_4 = '"+grade4+"'")
//                + (grade5.equals("")?"":"AND grade_componente_5 = '"+grade5+"'")
//                + (qtd.equals("")?"":"AND qtd_necessaria = "+qtd+"")
//                ;
        String sql = "SELECT * FROM alb_vs_item_estrut WHERE item in \n"
                + "(SELECT DISTINCT item FROM alb_vs_item_estrut \n"
                + " WHERE empresa = '01' \n"
                + (item.equals("") ? "" : " AND item_componente = '" + item + "'")
                + (grade1.equals("") ? "" : " AND grade_componente_1 = '" + grade1 + "'")
                + (grade2.equals("") ? "" : " AND grade_componente_2 = '" + grade2 + "'")
                + (grade3.equals("") ? "" : " AND grade_componente_3 = '" + grade3 + "'")
                + (grade4.equals("") ? "" : " AND grade_componente_4 = '" + grade4 + "'")
                + (grade5.equals("") ? "" : " AND grade_componente_5 = '" + grade5 + "'")
                + (qtd.equals("") ? "" : " AND qtd_necessaria = " + qtd + " )");
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbItemEstrutDTO dto = new AlbItemEstrutDTO();
                dto.setEmpresa(rs.getString("empresa"));
                dto.setItem(rs.getString("item"));
                dto.setItem_componente(rs.getString("item_componente"));
                dto.setGrade_componente_1(rs.getString("grade_componente_1"));
                dto.setGrade_componente_2(rs.getString("grade_componente_2"));
                dto.setGrade_componente_3(rs.getString("grade_componente_3"));
                dto.setGrade_componente_4(rs.getString("grade_componente_4"));
                dto.setGrade_componente_5(rs.getString("grade_componente_5"));
                dto.setQtd_necessaria(rs.getString("qtd_necessaria"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbItemEstrutDTO> BuscaPrimeira(String item, String grade1, String grade2, String grade3, String grade4, String grade5, String qtd) {
        List<AlbItemEstrutDTO> toReturn = new LinkedList<AlbItemEstrutDTO>();
        String sql = " SELECT DISTINCT A.item ,B.QTD_ITEM FROM alb_vs_item_estrut A , (SELECT item,Count(item) AS QTD_ITEM FROM alb_vs_item_estrut GROUP BY ITEM ) B \n"
                + " WHERE empresa = '01' AND A.item = B.item \n"
                + (item.equals("") ? " AND Trim(item_componente) is null " : " AND Trim(item_componente) = '" + item + "'")
                + (grade1.equals("") ? " AND Trim(grade_componente_1) is null " : " AND Trim(grade_componente_1) = '" + grade1 + "'")
                + (grade2.equals("") ? " AND Trim(grade_componente_2) is null " : " AND Trim(grade_componente_2) = '" + grade2 + "'")
                + (grade3.equals("") ? " AND Trim(grade_componente_3) is null " : " AND Trim(grade_componente_3) = '" + grade3 + "'")
                + (grade4.equals("") ? " AND Trim(grade_componente_4) is null " : " AND Trim(grade_componente_4) = '" + grade4 + "'")
                + (grade5.equals("") ? " AND Trim(grade_componente_5) is null " : " AND Trim(grade_componente_5) = '" + grade5 + "'")
                + (qtd.equals("") ? " AND Trim(qtd_necessaria) is null " : " AND Trim(qtd_necessaria) = '" + qtd + "' ")
                + " ORDER BY item  ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbItemEstrutDTO dto = new AlbItemEstrutDTO();
                dto.setItem(rs.getString("item"));
                dto.setQtd_item(rs.getString("QTD_ITEM"));
                toReturn.add(dto);

            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public boolean BuscaSegundo(String item, String grade1, String grade2, String grade3, String grade4, String grade5, String qtd, String EM) {
        boolean toReturn = false;
        String sql = "SELECT DISTINCT item FROM alb_vs_item_estrut \n"
                + " WHERE empresa = '01' \n"
                + " AND item =  '" + EM + "' "
                + (item.equals("") ? " AND Trim(item_componente) is null " : " AND Trim(item_componente) = '" + item + "'")
                + (grade1.equals("") ? " AND Trim(grade_componente_1) is null " : " AND Trim(grade_componente_1) = '" + grade1 + "'")
                + (grade2.equals("") ? " AND Trim(grade_componente_2) is null " : " AND Trim(grade_componente_2) = '" + grade2 + "'")
                + (grade3.equals("") ? " AND Trim(grade_componente_3) is null " : " AND Trim(grade_componente_3) = '" + grade3 + "'")
                + (grade4.equals("") ? " AND Trim(grade_componente_4) is null " : " AND Trim(grade_componente_4) = '" + grade4 + "'")
                + (grade5.equals("") ? " AND Trim(grade_componente_5) is null " : " AND Trim(grade_componente_5) = '" + grade5 + "'")
                + (qtd.equals("") ? " AND Trim(qtd_necessaria) is null " : " AND Trim(qtd_necessaria) = '" + qtd + "' ")
                + " ORDER BY item  ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
//            ResultSet rs = stmt.executeQuery();
//            while (rs.next()) {
//                 toReturn.add(rs.getString("item"));
//            }
            if (stmt.executeUpdate() == 1) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbRepFamiliaDTO> BuscaFamilia() {
        List<AlbRepFamiliaDTO> toReturn = new LinkedList<AlbRepFamiliaDTO>();
        String sql = "SELECT A.cod_empresa,A.cod_repres,B.raz_social,A.cod_familia \n"
                + "FROM fvlecom.lec_repr_fam A,logix.representante B \n"
                + "WHERE A.cod_repres = B.cod_repres ORDER BY A.cod_repres , A.cod_empresa ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbRepFamiliaDTO dto = new AlbRepFamiliaDTO();
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setCod_repres(rs.getString("cod_repres"));
                dto.setRaz_social(rs.getString("raz_social"));
                dto.setCod_familia(rs.getString("cod_familia"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public boolean ExisteFamilha(String empresa, String repre, String familia) {
        boolean toReturn = false;
        String sql = " SELECT * FROM fvlecom.lec_repr_fam WHERE cod_empresa = ? AND cod_repres = ? AND cod_familia = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, empresa);
            stmt.setString(2, repre);
            stmt.setString(3, familia);
            if (stmt.executeUpdate() == 1) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public boolean ExisteCidadePorRegiao(String empresa, String uf, String codCidade) {
        boolean toReturn = false;
        String sql = " SELECT * FROM alb_tabela_preco_var_uf WHERE cod_empresa = ? AND cod_uni_feder = ? AND cod_cidade = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, empresa);
            stmt.setString(2, uf);
            stmt.setString(3, codCidade);
            if (stmt.executeUpdate() == 1) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public void CadastrarFamilia(String empresa, String repre, String familia) {
        String sql = " INSERT INTO fvlecom.lec_repr_fam VALUES (?, ?, ?) ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, empresa);
            stmt.setString(2, repre);
            stmt.setString(3, familia);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void CadastrarCidadePorRegiao(String empresa, String uf, String codCidade, String frete) {
        String sql = " INSERT INTO alb_tabela_preco_var_uf VALUES (?, ?, ?, ?) ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, empresa);
            stmt.setString(2, uf);
            stmt.setString(3, (codCidade.equals("TODOS") ? null : codCidade));
            stmt.setString(4, frete);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void ExcluirFamilia(String empresa, String repre, String familia) {
        String sql = " DELETE FROM fvlecom.lec_repr_fam WHERE cod_empresa = ? AND cod_repres = ? AND cod_familia = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, empresa);
            stmt.setString(2, repre);
            stmt.setString(3, familia);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void ExcluirCidadePorRegiao(String empresa, String uf, String codCidade) {
        System.out.println(codCidade);
        String sql = " DELETE FROM alb_tabela_preco_var_uf WHERE cod_empresa = ? AND cod_uni_feder = ? AND  " + (codCidade.trim().equals("") ? " cod_cidade IS NULL" : " cod_cidade = '" + codCidade.trim() + "'");
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, empresa);
            stmt.setString(2, uf);
//            stmt.setString(3, codCidade);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<AlbRepFamiliaDTO> BuscaComissao() {
        List<AlbRepFamiliaDTO> toReturn = new LinkedList<AlbRepFamiliaDTO>();
        String sql = " SELECT * FROM logix.alb_comis_vendedor ORDER BY cod_repres ,  cod_vendedor , cod_nat_oper ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbRepFamiliaDTO dto = new AlbRepFamiliaDTO();
                dto.setCod_repres(rs.getString("cod_repres"));
                dto.setCod_vendedor(rs.getString("cod_vendedor"));
                dto.setCod_nat_oper(rs.getString("cod_nat_oper"));
                dto.setPerc_comis(rs.getString("perc_comis"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbRepFamiliaDTO> BuscaUsuairo(String usuario, String nome) {
        List<AlbRepFamiliaDTO> toReturn = new LinkedList<AlbRepFamiliaDTO>();
        String sql = " SELECT cod_usuario,nom_usuario FROM fvlecom.usuario_lecom WHERE  1 = 1 "
                + (usuario.equals("") ? "" : " AND Upper(cod_usuario) like '%" + usuario.toUpperCase() + "%' ")
                + (nome.equals("") ? "" : " AND Upper(nom_usuario) like '%" + nome.toUpperCase() + "%' ") + "ORDER BY nom_usuario";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbRepFamiliaDTO dto = new AlbRepFamiliaDTO();
                dto.setCod_usuario(rs.getString("cod_usuario"));
                dto.setNom_usuario(rs.getString("nom_usuario"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<String> BuscaRepresentante() {
        List<String> toReturn = new LinkedList<String>();
        String sql = " SELECT cod_repres||'-'||raz_social  AS repre FROM REPRESENTANTE ORDER BY cod_repres";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getString("repre"));
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbRepFamiliaDTO> BuscaUsuairoTabela(String usuario, String nome) {
        List<AlbRepFamiliaDTO> toReturn = new LinkedList<AlbRepFamiliaDTO>();
        String sql = " SELECT A.cod_empresa,B.cod_usuario,B.nom_usuario,A.num_list_preco \n"
                + "FROM fvlecom.usuario_lista_preco A, fvlecom.usuario_lecom B WHERE A.cod_usuario = B.cod_usuario  "
                + (usuario.equals("") ? "" : " AND Upper(B.cod_usuario) like '%" + usuario.toUpperCase() + "%' ")
                + (nome.equals("") ? "" : " AND Upper(B.nom_usuario) like '%" + nome.toUpperCase() + "%' ") + " ORDER BY B.nom_usuario";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbRepFamiliaDTO dto = new AlbRepFamiliaDTO();
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setCod_usuario(rs.getString("cod_usuario"));
                dto.setNom_usuario(rs.getString("nom_usuario"));
                dto.setNum_list_preco(rs.getString("num_list_preco"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbModeloDTO> BuscaNatOper() {
        List<AlbModeloDTO> toReturn = new LinkedList<AlbModeloDTO>();
        String sql = " SELECT cod_nat_oper,den_nat_oper FROM nat_operacao ORDER BY cod_nat_oper ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbModeloDTO dto = new AlbModeloDTO();
                dto.setCodigo(rs.getString("cod_nat_oper"));
                dto.setDescricao(rs.getString("den_nat_oper"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbModeloDTO> BuscaCondPg() {
        List<AlbModeloDTO> toReturn = new LinkedList<AlbModeloDTO>();
        String sql = " SELECT cod_cnd_pgto,den_cnd_pgto FROM cond_pgto ORDER BY cod_cnd_pgto ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbModeloDTO dto = new AlbModeloDTO();
                dto.setCodigo(rs.getString("cod_cnd_pgto"));
                dto.setDescricao(rs.getString("den_cnd_pgto"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<String> BuscaCondPgSelecionada(String id) {
        List<String> toReturn = new LinkedList<String>();
        String sql = " SELECT cod_cond_pgto FROM  FVLECOM.lec_repr_cond_pgto WHERE cod_repres = " + id + " ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getString("cod_cond_pgto"));
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<String> BuscaNatOperSelecionada(String id) {
        List<String> toReturn = new LinkedList<String>();
        String sql = " SELECT cod_nat_oper FROM FVLECOM.lec_repr_nat_oper  WHERE cod_repres = " + id + " ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getString("cod_nat_oper"));
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public boolean ExisteTabelaParaUsuario(String empresa, String repre, String tabela) {
        boolean toReturn = false;
        String sql = " SELECT * FROM fvlecom.usuario_lista_preco WHERE cod_usuario = ? AND num_list_preco = ? AND cod_empresa = ?";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, repre);
            stmt.setString(2, tabela);
            stmt.setString(3, empresa);
            if (stmt.executeUpdate() == 1) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public void DeletarCodPag(String id) {
        String sql = " DELETE FROM FVLECOM.lec_repr_cond_pgto WHERE cod_repres = " + id + "";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            System.out.println(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
    }

    public void InsertCodPag(String repre, String id) {
        String sql = "INSERT INTO FVLECOM.lec_repr_cond_pgto VALUES (" + repre + "," + id + ")";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
    }

    public void DeletarNatOper(String id) {
        String sql = " DELETE FROM FVLECOM.lec_repr_nat_oper WHERE cod_repres = " + id + "";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            System.out.println(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
    }

    public void InsertNatOper(String repre, String id) {
        String sql = "INSERT INTO FVLECOM.lec_repr_nat_oper VALUES (" + repre + "," + id + ")";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
    }

    public boolean ExisteComissao(String repre, String vendedor, String oper) {
        boolean toReturn = false;
        String sql = " SELECT * FROM logix.alb_comis_vendedor WHERE cod_repres = ? AND cod_vendedor = ? AND cod_nat_oper = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, repre);
            stmt.setString(2, vendedor);
            stmt.setString(3, oper);
            if (stmt.executeUpdate() == 1) {
                toReturn = true;
            }
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public void CadastrarComissao(String repre, String vendedor, String oper, String comis) {
        String sql = " INSERT INTO  logix.alb_comis_vendedor VALUES (?, ?, ?, " + comis + ") ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, repre);
            stmt.setString(2, vendedor);
            stmt.setString(3, oper);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void CadastrarTabelaUsuario(String empresa, String repre, String tabela) {
        String sql = " INSERT INTO fvlecom.usuario_lista_preco VALUES (?, ?, ?) ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, empresa);
            stmt.setString(2, repre);
            stmt.setString(3, tabela);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir tabela.");
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void TrocarTabela(String listaOld, String listaNew) {
        String sql = " UPDATE  fvlecom.usuario_lista_preco SET num_list_preco = ? WHERE num_list_preco = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, listaNew);
            stmt.setString(2, listaOld);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao inserir tabela.");
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void DeletarTabelaUsuario(String empresa, String repre, String tabela) {
        String sql = " delete FROM fvlecom.usuario_lista_preco WHERE cod_usuario = ? AND num_list_preco = ? AND cod_empresa = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, repre);
            stmt.setString(2, tabela);
            stmt.setString(3, empresa);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao Deletar tabela.");
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void AtualizarComissao(String repre, String vendedor, String oper, String comis) {
        String sql = " UPDATE alb_comis_vendedor SET perc_comis = " + comis + " WHERE cod_repres = ? AND cod_vendedor = ? AND cod_nat_oper = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, repre);
            stmt.setString(2, vendedor);
            stmt.setString(3, oper);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void ExcluirComissao(String repre, String vendedor, String oper) {
        String sql = " DELETE FROM logix.alb_comis_vendedor WHERE cod_repres = ? AND cod_vendedor = ? AND cod_nat_oper = ? ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.setString(1, repre);
            stmt.setString(2, vendedor);
            stmt.setString(3, oper);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public String BuscaCampo(String campo) {
        String texto = "";
        try {
            String sql = "SELECT " + campo + " FROM alb_prz_entrega ";

            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                texto = rs.getString(campo).trim();
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return texto;
    }

    public String BuscaCampoPrazo() {
        String texto = "";
        try {
            String sql = "SELECT prazo_entrega FROM FVLECOM.alb_rel_condicoes_orcto WHERE orcamento = 'orcamento_sp'";
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                texto = rs.getString("prazo_entrega").trim();
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return texto;
    }

    public void AtualizarCampo(String campo, String valor) {
        String sql = " UPDATE alb_prz_entrega SET " + campo + " = '" + valor + "' ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void AtualizarCampoPrazo(String valor) {
        String sql = " UPDATE FVLECOM.ALB_REL_CONDICOES_ORCTO SET prazo_entrega = '" + valor + "' ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void exec() {
        String sql = " call fvlecom.alb_prz_ent_atualiza() ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
            System.out.println("exec ok");
        } catch (Exception ex) {
            Logger.getLogger(AlbConsultaForcaVendasDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<AlbCidades> BuscaCidades(String empresa, String uf, String cidade) {
        List<AlbCidades> toReturn = new LinkedList<AlbCidades>();
        String sql = " SELECT cod_empresa,A.cod_uni_feder,A.cod_cidade,den_cidade,var_tabela FROM alb_tabela_preco_var_uf A , cidades B "
                + " WHERE A.cod_cidade = B.cod_cidade(+) "
                + " AND A.cod_empresa = '" + empresa + "' "
                + (uf.equals("TODOS") ? "" : " AND A.cod_uni_feder = '" + uf + "'")
                + (cidade.equals("TODOS") ? "" : " AND A.cod_cidade = '" + cidade + "'")
                + "";
        System.out.println(sql);
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbCidades dto = new AlbCidades();
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setCod_uni_feder(rs.getString("cod_uni_feder"));
                dto.setCod_cidade(rs.getString("cod_cidade"));
                dto.setDen_cidade(rs.getString("den_cidade"));
                dto.setVar_tabela(rs.getString("var_tabela"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public List<AlbCidades> BuscaCodigosCidades(String uf) {
        List<AlbCidades> toReturn = new LinkedList<AlbCidades>();
        String sql = " SELECT cod_cidade,den_cidade FROM cidades WHERE 1 = 1"
                + (uf.equals("TODOS") ? "" : " AND cod_uni_feder = '" + uf + "'")
                + " ORDER BY cod_uni_feder"
                + "";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbCidades dto = new AlbCidades();
                dto.setCod_cidade(rs.getString("cod_cidade"));
                dto.setDen_cidade(rs.getString("den_cidade"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

}
