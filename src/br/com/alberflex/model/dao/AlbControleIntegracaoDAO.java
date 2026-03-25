/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbControleIntegracaoDTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedList;
import java.util.List;

public class AlbControleIntegracaoDAO {

    public List<AlbControleIntegracaoDTO> Busca(String maxLinha, String pkEntidade, String entidade, String Opera, String integra, String fluxo) {
        List<AlbControleIntegracaoDTO> toReturn = new LinkedList<AlbControleIntegracaoDTO>();

        String Operacao = "";
        if (Opera.equals("Inserir")) {
            Operacao = "I";
        }
        if (Opera.equals("Alterar")) {
            Operacao = "U";
        }
        if (Opera.equals("Deletar")) {
            Operacao = "D";
        }
        
        String sql = "SELECT id, cod_empresa,entidade,pk_entidade, operacao,  integr_processada, Nvl( to_Char(fluxo_entrada_saida) , ' ') AS fluxo_entrada_saida ,\n"
                + " Nvl( to_Char(id_ploomes) , ' ') AS id_ploomes,  Nvl( To_Char(data_registro) , ' ') AS data_registro\n"
                + " FROM alb_api_controle_integracao WHERE cod_empresa = cod_empresa "
                + (entidade.equals("todos") ? "" : " AND entidade = '" + entidade + "'")
                + (Opera.equals("todos") ? "" : " AND operacao = '" + Operacao + "'")
                + (pkEntidade.equals("") ? "" : " AND pk_entidade LIKE '%" + pkEntidade + "%'")
                + (integra.equals("todos") ? "" : " AND integr_processada = '" + integra + "'")
                + (fluxo.equals("todos") ? "" : " AND fluxo_entrada_saida = '" + fluxo + "'")
                + " AND ROWNUM <= " + maxLinha + " ";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                AlbControleIntegracaoDTO dto = new AlbControleIntegracaoDTO();
                dto.setId(rs.getString("id"));
                dto.setCod_empresa(rs.getString("cod_empresa"));
                dto.setEntidade(rs.getString("entidade"));
                dto.setPk_entidade(rs.getString("pk_entidade"));
                dto.setOperacao(rs.getString("operacao"));
                dto.setIntegr_processada(rs.getString("integr_processada"));
                dto.setFluxo_entrada_saida(rs.getString("fluxo_entrada_saida"));
                dto.setId_ploomes(rs.getString("id_ploomes"));
                dto.setData_registro(rs.getString("data_registro"));
                toReturn.add(dto);
            }
            rs.close();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
        return toReturn;
    }

    public void Deleta(String id) {
        String sql = " DELETE FROM alb_api_controle_integracao WHERE id = " + id + "";
        try {
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            System.out.println(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
    }

    public void Insert(String entidade, String pkEntidade, String Operador, String integra, String fluxo) {
        String sql = " INSERT INTO alb_api_controle_integracao VALUES (alb_seq_api_controle_integr.nextval, '01', '" + entidade + "','" + pkEntidade + "','" + Operador.substring(0, 1) + "','" + integra + "','" + fluxo + "',NULL,SYSDATE) ";
        try {
            System.out.println(sql);
            PreparedStatement stmt = (new DataBase()).getOraclePreparedStatement(sql);
            stmt.execute();
            stmt.close();
        } catch (Exception e) {
            System.out.println("ERRO " + e);
        }
    }

}
