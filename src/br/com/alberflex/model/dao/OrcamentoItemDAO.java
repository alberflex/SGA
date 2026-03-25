package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbGrade;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ItemProduto;
import br.com.alberflex.model.dto.Orcamento;
import br.com.alberflex.model.dto.OrcamentoItem;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Israel Murat Corrêa
 * @since  20/10/2020
 * Classe de persistência, referente à classe ...model.dto.OrcamentoItem
 */
public class OrcamentoItemDAO {
    
    public void exportarItensArquivoCSV(List<OrcamentoItem> itens, File file) throws IOException {
        FileWriter fWriter = null;
        BufferedWriter bufWriter = null;
        try {
            fWriter = new FileWriter(file);
            bufWriter = new BufferedWriter(fWriter);
            String delim = ";";
            // Escreve cabeçalho
            bufWriter.append("COD_ITEM" + delim + "COD_GRADE_1" + delim + "COD_GRADE_2" + delim + "COD_GRADE_3" 
                    + delim + "COD_GRADE_4" + delim + "COD_GRADE_5" + delim + "QTD_PECAS_SOLIC" + delim + "PRE_UNIT" 
                    + delim + "NOM_AMBIENTE" + delim + "NOM_AGRUP" + delim + "IMG_AGRUP" + delim + "QTD_AGRUP" 
                    + delim + "DEN_TEXTO_1" + delim + "DEN_TEXTO_2" + delim + "DEN_TEXTO_3" + delim + "DEN_TEXTO_4" 
                    + delim + "DEN_TEXTO_5\n"
            );
            for (OrcamentoItem item : itens) {
                String codGrade1 = item.getItem().getGrade1() == null ? "" : item.getItem().getGrade1().getCodGrade();
                String codGrade2 = item.getItem().getGrade2() == null ? "" : item.getItem().getGrade2().getCodGrade();
                String codGrade3 = item.getItem().getGrade3() == null ? "" : item.getItem().getGrade3().getCodGrade();
                String codGrade4 = item.getItem().getGrade4() == null ? "" : item.getItem().getGrade4().getCodGrade();
                String codGrade5 = item.getItem().getGrade5() == null ? "" : item.getItem().getGrade5().getCodGrade();
                String precoUnit = item.getPrecoUnit() == null ? "" : item.getPrecoUnit().toString().replace(".", ",");
                String amb = item.getAmbiente() == null ? "" : item.getAmbiente().getNomeAmbiente();
                String descAgrup = "";
                String qtdAgrup = "";
                if (item.getAgrupamento() != null) {
                    descAgrup = item.getAgrupamento().getDescricaoAgrup();
                    qtdAgrup = item.getAgrupamento().getQtdAgrup().toString();
                }
                // Escreve item à item com suas particularidades em cada linha
                bufWriter.append(item.getItem().getCodItem() + delim + codGrade1 + delim + codGrade2 + delim + codGrade3 
                        + delim + codGrade4 + delim + codGrade5 + delim + item.getQtdItem() + delim + precoUnit + delim + amb 
                        + delim + descAgrup + delim + delim + qtdAgrup + delim + delim + delim + delim + delim + "\n"  
                );
            }
        } catch (IOException ex) {
            Logger.getLogger(OrcamentoItemDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (bufWriter != null) bufWriter.close();
            if (fWriter != null) fWriter.close();
        }
        
    }
    
    public List<OrcamentoItem> listarPorOrcamentoFV2(Orcamento orcamento, Orcamento.TiposStatus status) 
            throws ClassNotFoundException, IOException, SQLException {
        
        List<OrcamentoItem> itensOrc = new LinkedList<>();
        PreparedStatement pStmt = null;
        ResultSet rs = null;
  
          String sql = " SELECT prop.cod_empresa, prop.proposta AS num_pedido, propi.num_sequencia, propi.cod_item, "
                + "            Nvl(propi.COD_GRADE_1, ' ') AS COD_GRADE_1, Nvl(propi.COD_GRADE_2, ' ') AS COD_GRADE_2, "
                + "           Nvl(propi.COD_GRADE_3, ' ') AS COD_GRADE_3, Nvl(propi.COD_GRADE_4, ' ') AS COD_GRADE_4,"
                + "           Nvl(propi.COD_GRADE_5, ' ') AS COD_GRADE_5, propi.qtd_agrupamento AS qtd_pecas_solic , propi.pre_unit"
                + "    FROM logix.b2b_proposta prop, logix.b2b_proposta_itens propi"
                + "    WHERE prop.proposta = propi.proposta "
                + "    AND prop.versao = propi.versao"
                + "    AND prop.ultima_versao = 'S' "
                + "    AND    prop.cod_empresa = ? "
                + "    AND    prop.proposta = ? ";
//        if (status != null) {
//            sql += "   AND    propi.IDE_STATUS = ? ";
//        }
        sql += "       ORDER BY propi.num_sequencia ";
        
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            pStmt.setString(contParam++, orcamento.getEmpresa().getCodEmpresa());
            pStmt.setInt(contParam++, orcamento.getNumOrcamento());
//            if (status != null) {
//                pStmt.setString(contParam++, status.getAbreviacao());
//            }
            rs = pStmt.executeQuery();
            while (rs.next()) {
                OrcamentoItem orcItem = new OrcamentoItem();
                Empresa empresa = new Empresa(rs.getString("COD_EMPRESA"));
                orcItem.setEmpresa(empresa);
                orcItem.setOrcamento(new Orcamento(empresa, rs.getInt("NUM_PEDIDO")));
                orcItem.setNumSequencia(rs.getInt("NUM_SEQUENCIA"));
                orcItem.setItem(new ItemProduto(empresa, rs.getString("COD_ITEM").trim(), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_1").trim()), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_2").trim()), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_3").trim()), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_4").trim()), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_5").trim()))
                );
                orcItem.setQtdItem(rs.getBigDecimal("QTD_PECAS_SOLIC"));
                orcItem.setPrecoUnit(rs.getBigDecimal("PRE_UNIT"));
                itensOrc.add(orcItem);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(OrcamentoItemDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        
        return itensOrc;
        
    } 
    public List<OrcamentoItem> listarPorOrcamento(Orcamento orcamento, Orcamento.TiposStatus status) 
            throws ClassNotFoundException, IOException, SQLException {
        
        List<OrcamentoItem> itensOrc = new LinkedList<>();
        PreparedStatement pStmt = null;
        ResultSet rs = null;
        String sql = " SELECT FVI.COD_EMPRESA, FVI.NUM_PEDIDO, FVI.NUM_SEQUENCIA, FVI.COD_ITEM, "
                + "           Nvl(FVIG.COD_GRADE_1, ' ') AS COD_GRADE_1, Nvl(FVIG.COD_GRADE_2, ' ') AS COD_GRADE_2, "
                + "           Nvl(FVIG.COD_GRADE_3, ' ') AS COD_GRADE_3, Nvl(FVIG.COD_GRADE_4, ' ') AS COD_GRADE_4, "
                + "           Nvl(FVIG.COD_GRADE_5, ' ') AS COD_GRADE_5, FVI.QTD_PECAS_SOLIC, FVI.PRE_UNIT "
                + "    FROM   FVLECOM.LEC_PED_DIG_MEST FVP, FVLECOM.LEC_PED_DIG_ITEM FVI, FVLECOM.LEC_PED_DIG_GRADE FVIG "
                + "    WHERE  FVP.COD_EMPRESA = FVI.COD_EMPRESA "
                + "    AND    FVP.NUM_PEDIDO = FVI.NUM_PEDIDO "
                + "    AND    FVI.COD_EMPRESA = FVIG.COD_EMPRESA(+) "
                + "    AND    FVI.NUM_PEDIDO = FVIG.NUM_PEDIDO(+) "
                + "    AND    FVI.NUM_SEQUENCIA = FVIG.NUM_SEQUENCIA(+) "
                + "    AND    FVP.COD_EMPRESA = ? "
                + "    AND    FVP.NUM_PEDIDO = ? ";
        if (status != null) {
            sql += "   AND    FVP.IDE_STATUS = ? ";
        }
        sql += "       ORDER BY FVI.NUM_SEQUENCIA ";
        
        try {
            pStmt = DataBase.getOraclePreparedStatement(sql);
            int contParam = 1;
            pStmt.setString(contParam++, orcamento.getEmpresa().getCodEmpresa());
            pStmt.setInt(contParam++, orcamento.getNumOrcamento());
            if (status != null) {
                pStmt.setString(contParam++, status.getAbreviacao());
            }
            rs = pStmt.executeQuery();
            while (rs.next()) {
                OrcamentoItem orcItem = new OrcamentoItem();
                Empresa empresa = new Empresa(rs.getString("COD_EMPRESA"));
                orcItem.setEmpresa(empresa);
                orcItem.setOrcamento(new Orcamento(empresa, rs.getInt("NUM_PEDIDO")));
                orcItem.setNumSequencia(rs.getInt("NUM_SEQUENCIA"));
                orcItem.setItem(new ItemProduto(empresa, rs.getString("COD_ITEM").trim(), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_1").trim()), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_2").trim()), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_3").trim()), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_4").trim()), 
                        new AlbGrade(empresa, rs.getString("COD_GRADE_5").trim()))
                );
                orcItem.setQtdItem(rs.getBigDecimal("QTD_PECAS_SOLIC"));
                orcItem.setPrecoUnit(rs.getBigDecimal("PRE_UNIT"));
                itensOrc.add(orcItem);
            }
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(OrcamentoItemDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        } finally {
            if (pStmt != null) pStmt.close();
            if (rs != null) rs.close();
        }
        
        return itensOrc;
        
    } 
    
}