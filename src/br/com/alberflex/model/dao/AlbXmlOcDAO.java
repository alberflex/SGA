/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbXmlOc;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import sistema.Database;

/**
 *
 * @author icorrea
 */
public class AlbXmlOcDAO extends DataBase {
    
    public boolean insertAlbXmlOc(LinkedList<AlbXmlOc> lstDados) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException {
        // Insere os dados na tabela ALB_XML_OC
        
        AlbXmlOc a = new AlbXmlOc();
        int ins = 0;
        boolean Erro = false;
        boolean toReturn = false;
        Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
        con.setAutoCommit(false);
        PreparedStatement stmt;
        
        try {
            
            for (int i = 0; i < lstDados.size(); i++){
                a = lstDados.get(i);
                
                if (!verificaRegistro(a.getCodEmpresa(), a.getNumNF(), a.getCodFornecedor(), a.getCodItemFornec())){
                    if (!Erro){
                        
                        String sql = " INSERT INTO alb_xml_oc "
                                   + "        ( cod_empresa, " 
                                   + "          num_nf, "
                                   + "          num_seq_nf, "
                                   + "          cod_fornecedor, " 
                                   + "          cod_item_fornec, "
                                   + "          den_item_fornec, "
                                   + "          cst, "
                                   + "          cod_cfop, "
                                   + "          perc_ipi, "
                                   + "          qtd_item, "
                                   + "          val_unit, "
                                   + "          ies_situa,"
                                   + "          data_inclusao ) "
                                   + "  VALUES (?,?,?,?,?,?,?,?,?,?,?,'P',trunc(sysdate)) ";

                        stmt = con.prepareStatement(sql);
                        stmt.setString(1, a.getCodEmpresa());
                        stmt.setInt(2, a.getNumNF());
                        stmt.setInt(3, a.getNumSeqNf());
                        stmt.setString(4, a.getCodFornecedor());
                        stmt.setString(5, a.getCodItemFornec());
                        stmt.setString(6, a.getDenItemFornec());
                        stmt.setString(7, a.getCodST());
                        stmt.setInt(8, a.getCodCFOP());
                        stmt.setBigDecimal(9, a.getPerIPI());
                        stmt.setBigDecimal(10, a.getQtdItem());
                        stmt.setBigDecimal(11, a.getValUnit());

                        ins = stmt.executeUpdate();
                        if (ins <=0){
                            Erro = true;
                            i = lstDados.size();
                        }
                    }
                }
            }

            if (Erro){
                con.rollback();
                toReturn = false;
            } else {
                con.commit();
                con.setAutoCommit(true);
                toReturn = true;
            }

        } catch (SQLException ex) {
            Logger.getLogger(AlbXmlOcDAO.class.getName()).log(Level.SEVERE, null, ex);
            con.rollback();
        } catch (Exception ex){
            Logger.getLogger(AlbXmlOcDAO.class.getName()).log(Level.SEVERE, null, ex);
            con.rollback();
        }

        return toReturn;
    }
    
    public boolean defineComplementos(LinkedList<AlbXmlOc> lstDadosUpdate) 
            throws SQLException, ClassNotFoundException, FileNotFoundException, IOException {
        
        // Atualiza os complementos na tabela ALB_XML_OC
        AlbXmlOc dtoAlbXmlOc = new AlbXmlOc();
        int update = 0;
        boolean Erro = false;
        boolean toReturn = false;
        Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
        con.setAutoCommit(false);
        PreparedStatement stmt;
        
        for (int i=0; i < lstDadosUpdate.size(); i++){
            if (!Erro) {
                dtoAlbXmlOc = lstDadosUpdate.get(i);
                String sql = " UPDATE alb_xml_oc "
                           + "    SET cod_tip_despesa = ?, "
                           + "        cod_uni_funcio = ?, "
                           + "        num_conta_deb_desp = rpad(?,23), "
                           + "        cod_comprador = ?, "
                           + "        cod_item = rpad(?,15), "
                           + "        ies_situa = 'A', "
                           + "        data_entrega = ?, "
                           + "        num_seq_itens = ? "
                           + "  WHERE cod_empresa = ? "
                           + "    AND num_nf = ? "
                           + "    AND cod_fornecedor = ? "
                           + "    AND cod_item_fornec = rpad(?,30) "; // Alterado de 15 para 30 - Vinicius Bignardi #52006 15/02/2021

                stmt = con.prepareStatement(sql);
                stmt.setInt(1, dtoAlbXmlOc.getCodTipDespesa());
                stmt.setString(2, dtoAlbXmlOc.getCodUniFuncio());
                stmt.setString(3, dtoAlbXmlOc.getNumContaDebDesp());
                stmt.setInt(4, dtoAlbXmlOc.getCodComprador());
                stmt.setString(5, dtoAlbXmlOc.getCodItem());
                stmt.setDate(6, new java.sql.Date(dtoAlbXmlOc.getDataEntrega().getTime()));
                stmt.setInt(7, dtoAlbXmlOc.getNumSeqItens());
                stmt.setString(8, dtoAlbXmlOc.getCodEmpresa());
                stmt.setInt(9, dtoAlbXmlOc.getNumNF());
                stmt.setString(10, dtoAlbXmlOc.getCodFornecedor());
                stmt.setString(11, dtoAlbXmlOc.getCodItemFornec());

                update = stmt.executeUpdate();
                if (update <=0){
                    Erro = true;
                }
            }
        }
        
        try {
            if (Erro){
                con.rollback();
                toReturn = false;
            } else {
                con.commit();
                con.setAutoCommit(true);
                toReturn = true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(AlbXmlOcDAO.class.getName()).log(Level.SEVERE, null, ex);
            con.rollback();
            toReturn = false;
        } catch (Exception ex){
            Logger.getLogger(AlbXmlOcDAO.class.getName()).log(Level.SEVERE, null, ex);
            con.rollback();
            toReturn = false;
        }

        return toReturn;
    }
    
    public void finalizaProcesso(String codEmpresa, int numNF, String codFornecedor) throws SQLException, ClassNotFoundException, FileNotFoundException, IOException{
        boolean Erro = false;
        int update = 0;
        Connection con = DataBase.getOracleConnection(sysVariaveis.getSID());
        con.setAutoCommit(false);
        PreparedStatement stmt;
        
        try {
            String sql = " UPDATE alb_xml_oc "
                       + "    SET ies_situa = 'L' "
                       + "  WHERE cod_empresa = ? "
                       + "    AND num_nf = ? "
                       + "    AND cod_fornecedor = ? "
                       + "    AND situacao = RPad('OK',10) ";

            stmt = con.prepareStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, numNF);
            stmt.setString(3, codFornecedor);

            update = stmt.executeUpdate();
            if (update <=0){
                Erro = true;
            }
            
            if (Erro){
                con.rollback();
            } else if (update > 0) {
                con.commit();
                con.setAutoCommit(true);
            }

        } catch (SQLException ex) {
            Logger.getLogger(AlbXmlOcDAO.class.getName()).log(Level.SEVERE, null, ex);
            con.rollback();
        } catch (Exception ex){
            Logger.getLogger(AlbXmlOcDAO.class.getName()).log(Level.SEVERE, null, ex);
            con.rollback();
        }
        
    }
    
    public LinkedList<AlbXmlOc> getAlbXmlOc(String codEmpresa, int numNF, String codFornecedor, int tipo) {
        // Retorna os dados do XML de acordo com o tipo solicitado.
        
        LinkedList<AlbXmlOc> retDadosXml = new LinkedList<AlbXmlOc>();
        
        try {
            
            String sql = "";
            ResultSet rs = null;
            PreparedStatement stmt = null;
            
            if (tipo == 0){
                
                sql = " SELECT cod_empresa,"
                    + "        num_nf, "
                    + "        cod_fornecedor, "
                    + "        cod_item_fornec, "
                    + "        den_item_fornec, "
                    + "        cst, "
                    + "        cod_cfop, "
                    + "        perc_ipi, "
                    + "        qtd_item, "  
                    + "        val_unit "  
                    + "   FROM alb_xml_oc "
                    + "  WHERE cod_empresa = ? "
                    + "    AND num_nf = ? "
                    + "    AND cod_fornecedor = ? "
                    + "    AND ies_situa IN ('P', 'A') "    
                    + "  ORDER BY num_seq_nf ASC ";
            
                stmt = DataBase.getOraclePreparedStatement(sql);
                stmt.setString(1, codEmpresa);
                stmt.setInt(2, numNF);
                stmt.setString(3, codFornecedor);
                rs = stmt.executeQuery();
                
            } else if (tipo == 1){
                
                sql = " SELECT cod_empresa,"
                    + "        num_nf, "
                    + "        cod_fornecedor, "
                    + "        cod_item_fornec, "
                    + "        den_item_fornec, "
                    + "        cst, "
                    + "        cod_cfop, "
                    + "        perc_ipi, "
                    + "        qtd_item, "  
                    + "        val_unit "    
                    + "   FROM alb_xml_oc "
                    + "  WHERE cod_empresa = ? "
                    + "    AND num_nf = ? "
                    + "    AND cod_fornecedor = ? "
                    + "    AND ies_situa = 'P' "    
                    + "  ORDER BY num_seq_nf ASC ";
            
                stmt = DataBase.getOraclePreparedStatement(sql);
                stmt.setString(1, codEmpresa);
                stmt.setInt(2, numNF);
                stmt.setString(3, codFornecedor);
                rs = stmt.executeQuery();
                
            } else if (tipo == 2){
                
                sql = " SELECT cod_empresa,"
                    + "        num_nf, "
                    + "        cod_fornecedor, "
                    + "        cod_item_fornec, "
                    + "        den_item_fornec, "
                    + "        cst, "
                    + "        cod_cfop, "
                    + "        perc_ipi, "
                    + "        qtd_item, "  
                    + "        val_unit "    
                    + "   FROM alb_xml_oc "
                    + "  WHERE cod_empresa = ? "
                    + "    AND num_nf = ? "
                    + "    AND cod_fornecedor = ? "
                    + "    AND cst LIKE '%60' "
                    + "    AND ies_situa = 'P' "    
                    + "  ORDER BY num_seq_nf ASC ";
            
                stmt = DataBase.getOraclePreparedStatement(sql);
                stmt.setString(1, codEmpresa);
                stmt.setInt(2, numNF);
                stmt.setString(3, codFornecedor);
                rs = stmt.executeQuery();
                
            }
            
            while (rs.next()) {
                AlbXmlOc albxml = new AlbXmlOc();
                albxml.setCodEmpresa(rs.getString("cod_empresa"));
                albxml.setNumNF(rs.getInt("num_nf"));
                albxml.setCodFornecedor(rs.getString("cod_fornecedor"));
                albxml.setCodItemFornec(rs.getString("cod_item_fornec"));
                albxml.setDenItemFornec(rs.getString("den_item_fornec"));
                albxml.setCodST(rs.getString("cst"));
                albxml.setCodCFOP(rs.getInt("cod_cfop"));
                albxml.setPerIPI(rs.getBigDecimal("perc_ipi"));
                albxml.setQtdItem(rs.getBigDecimal("qtd_item"));
                albxml.setValUnit(rs.getBigDecimal("val_unit"));
                retDadosXml.add(albxml);
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return retDadosXml;
    }
    
    public int getNumSeqItens(String codEmpresa, int numNF, String codFornecedor, String codItem) {
        // Retorna a sequencia do agrupamentos dos itens.
        Integer numSeqItens = 0;
        
        try {
            
            String sql = " SELECT cod_empresa, "
                   + "            num_nf, "
                   + "            cod_fornecedor, "
                   + "            cod_item, "
                   + "            Max(num_seq_itens) AS num_seq_itens "
                   + "       FROM alb_xml_oc "
                   + "      WHERE cod_empresa = ? "
                   + "        AND num_nf = ? "
                   + "        AND cod_fornecedor = ? "
                   + "        AND cod_item = rpad(?,15) "
                   + "      GROUP BY cod_empresa, "
                   + "               num_nf, "
                   + "               cod_fornecedor, " 
                   + "               cod_item ";
            
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, numNF);
            stmt.setString(3, codFornecedor);
            stmt.setString(4, codItem);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                numSeqItens = rs.getInt("num_seq_itens");
            }
            rs.close();
            stmt.close();
            if (numSeqItens == null){
                numSeqItens = 0;
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return numSeqItens;
    }
    
    public boolean verificaRegistro(String codEmpresa, int numNF, String codFornecedor, String codItemFornec) {
        // Função usada no próprio DAO, para verificação no momento de fazer o insert.
        boolean toReturn = false;
        int qtd_registros = 0;
        
        try {
            
            String sql = " SELECT Count(*) as qtd "
                       + "   FROM logix.alb_xml_oc "
                       + "  WHERE cod_empresa = ? "
                       + "    AND num_nf = ? "
                       + "    AND cod_fornecedor = ? "
                       + "    AND cod_item_fornec = rpad(?,30) "; // Alterado de 15 para 30 - Vinicius Bignardi #52006 15/02/2021
            
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, numNF);
            stmt.setString(3, codFornecedor);
            stmt.setString(4, codItemFornec);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                qtd_registros = rs.getInt("qtd");
            }
            rs.close();
            stmt.close();
            
            if (qtd_registros == 0) {
                toReturn = false;
            } else {
                toReturn = true;
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }
    
    public boolean verificaPendencias(String codEmpresa, int numNF, String codFornecedor) {
        boolean toReturn = false;
        int qtd_registros = 0;

        try {

        String sql = " SELECT Count(*) as qtd "
                   + "   FROM logix.alb_xml_oc "
                   + "  WHERE cod_empresa = ? "
                   + "    AND num_nf = ? "
                   + "    AND cod_fornecedor = ? "
                   + "    AND ies_situa = 'P' ";
             
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, numNF);
            stmt.setString(3, codFornecedor);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                qtd_registros = rs.getInt("qtd");
            }
            rs.close();
            stmt.close();

            if (qtd_registros == 0) {
                toReturn = true;
            } else {
                toReturn = false;
            } 
            
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return toReturn;
    }
    
    public boolean getAlbAbrirOcXml(String codEmpresa, int numNF, String codFornecedor){
        // Chama a procedure ALB_ABRIR_OC_XML.
        try {
            Database db = new Database();
            if ( db.link() == null ) {
                db.Conectar();
            }
            PreparedStatement pmst = db.link().prepareCall("{call logix.alb_abrir_oc_xml(?, ?, ?, ?)}");
            pmst.setString(1, codEmpresa);
            pmst.setInt(2, numNF);
            pmst.setString(3, codFornecedor);
            pmst.setString(4, sysVariaveis.getUser());
            
            pmst.execute();
            
       } catch ( Exception exp ) { 
           exp.printStackTrace(); 
           return false;
       }
       return true;
    }
    
    public String getOCsAbertas(String codEmpresa, int numNF, String codFornecedor){
        String ordensAbertas = "";
        int cont = 1;
        
        String sql = " SELECT DISTINCT num_oc "
                   + "            FROM alb_xml_oc "
                   + "           WHERE cod_empresa = ? "
                   + "             AND num_nf = ? "
                   + "             AND cod_fornecedor = ? "
                   + "             AND ies_situa = 'R' "
                   + "   ORDER BY num_oc ASC";


        try {
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setInt(2, numNF);
            stmt.setString(3, codFornecedor);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                if (cont == 1) {
                    ordensAbertas = rs.getString("num_oc");
                } else {
                    ordensAbertas += ", " + rs.getString("num_oc");
                }
                cont++;
            }
            rs.close();
            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return ordensAbertas;
    }
    
    // Limpa a tabela alb_xml_oc após a associação dos itens, para evitar o acúmulo de dados desnecessários.
    // Vinicius Bignardi - #52006 15/02/2021
    public boolean limparAlbXmlOc(String codEmpresa, int numNF, String codFornecedor, int situacao) {

        try {

            if (situacao == 0) {
                String sql = " DELETE FROM alb_xml_oc "
                        + " WHERE cod_empresa = ? "
                        + " AND num_nf = ? "
                        + " AND cod_fornecedor = ? "
                        + " AND ies_situa = 'P' ";

                PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
                stmt.setString(1, codEmpresa);
                stmt.setInt(2, numNF);
                stmt.setString(3, codFornecedor);

                ResultSet rs = stmt.executeQuery();

            } else if (situacao == 1) {
                String sql = " DELETE FROM alb_xml_oc "
                        + " WHERE cod_empresa = ? "
                        + " AND num_nf = ? "
                        + " AND cod_fornecedor = ? "
                        + " AND ies_situa IN('P','A') ";

                PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
                stmt.setString(1, codEmpresa);
                stmt.setInt(2, numNF);
                stmt.setString(3, codFornecedor);

                ResultSet rs = stmt.executeQuery();

            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return true;
    }
}
