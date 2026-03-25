/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AcompanhamentoPedidos;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ddalalibera
 */
public class AcompanhamentoPedidosDAO {

    public List<AcompanhamentoPedidos> listPedidos(String tabela, boolean cenario, String codCenario) {
        List<AcompanhamentoPedidos> toReturn = new LinkedList<AcompanhamentoPedidos>();
        
        /* #46502
        String sql = " SELECT     DISTINCT A.NUM_PEDIDO AS PEDIDO, A.DATA, C.NOM_CLIENTE AS CLIENTE ,(" */
        String sql = " SELECT     DISTINCT A.NUM_PEDIDO AS PEDIDO, A.DATA_PROD, A.DATA_CLI, C.NOM_CLIENTE AS CLIENTE, A.FILTRO_PRODUCAO, ("
                + "                                                 SELECT     (Sum(qtd_estoq)*100)/Sum(qtd_necess) FROM " + tabela + " "
                //+ "                                                 WHERE      cod_nivel = 1 AND num_pedido = a.num_pedido "  Correção - #49039
                + "                                                  WHERE      cod_empresa = a.cod_empresa " 
                + "                                                    AND      cod_nivel = 1 "
                + "                                                    AND      num_pedido = a.num_pedido "
                + "                                                    AND      data_prod = a.data_prod "
                + "                                                    AND      data_cli = a.data_cli ";

        if (cenario) {
            sql += "                                                AND        COD_USUARIO = ? "
                 + "                                                AND        COD_CENARIO = ? ";
        }

        sql += "                                                    ) as perc"
                + "    FROM       " + tabela + " A, PEDIDOS P, CLIENTES C "
                + "    WHERE      A.COD_EMPRESA = P.COD_EMPRESA "
                + "    AND        A.NUM_PEDIDO = P.NUM_PEDIDO "
                + "    AND        P.COD_CLIENTE = C.COD_CLIENTE ";
        if (cenario) {
            sql += "   AND        COD_USUARIO = ? "
                    + " AND        COD_CENARIO = ? ";
        }
        
        /* #46502
        sql += "    ORDER BY   A.DATA, A.NUM_PEDIDO "; */
        sql += "    ORDER BY   A.DATA_PROD, A.DATA_CLI, A.NUM_PEDIDO ";
        
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            if (cenario) {
                //stmt.setString(1, StrMethods.rpad(sysVariaveis.getUser()," ", 8));
                stmt.setString(1, sysVariaveis.getUser());
                stmt.setString(2, codCenario);
                stmt.setString(3, sysVariaveis.getUser());
                stmt.setString(4, codCenario);
            }
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                AcompanhamentoPedidos set = new AcompanhamentoPedidos();
                set.setPedido(rs.getInt("PEDIDO"));
                set.setCliente(rs.getString("CLIENTE"));
                
                /* #46502
                set.setData(rs.getDate("DATA")); */
                set.setDataProd(rs.getDate("DATA_PROD"));
                set.setDataCli(rs.getDate("DATA_CLI"));
                set.setPerc(rs.getDouble("PERC"));
                set.setFiltroProducao(rs.getString("FILTRO_PRODUCAO"));
                
                toReturn.add(set);
            }

            rs.close();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return toReturn;
    }

    /* #46502
    public List<AcompanhamentoPedidos> listItens(int pedido, String tabela, String data, int nivel, String codCenario, boolean isCenario) { */
    public List<AcompanhamentoPedidos> listItens(int pedido, String tabela, String dataProd, String dataCli, int nivel, String codCenario, boolean isCenario, boolean producao) {
        
        List<AcompanhamentoPedidos> toReturn = new LinkedList<AcompanhamentoPedidos>();
        if (pedido == 0) {
            
            /* #46502
            String sql = " SELECT    Min(num_pedido) AS pedido "
                    + " FROM         " + tabela + " "
                    + " WHERE        data IN( "
                    + "                 SELECT Min(data) "
                    + "                 FROM " + tabela + " ) "; */
            String sql = " SELECT    Min(num_pedido) AS pedido "
                    + "    FROM      " + tabela + " ";
                    if (producao){
                        sql += "    WHERE     data_prod IN( "
                             + "                SELECT Min(data_prod) ";
                    } else {
                        sql += "    WHERE     data_cli IN( "
                             + "                SELECT Min(data_cli) ";
                    }        
                            
                    sql += "                    FROM " + tabela + " ) ";
            
            try {
                PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);

                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    String sql1 = " SELECT cod_nivel, cod_item, grades, descricao, qtd_necess, qtd_estoq,qtd_reserv, perc "
                            + " FROM       " + tabela
                            + " WHERE      NUM_PEDIDO = ? ";
                    
                    //// Adicionado icorrea - #49039
                    if (producao){
                        sql1 += " AND        data_prod = ? ";
                    } else {
                        sql1 += " AND        data_cli = ? ";
                    }
                    
                    if (nivel > 0) {
                        sql1 += " AND      cod_nivel <= ? ";
                        if (isCenario) {
                            sql1 += " AND      COD_USUARIO <= ? "
                                    + " AND    COD_CENARIO = ? ";
                        }
                    } else {
                        if (isCenario) {
                            sql1 += " AND      COD_USUARIO <= ? "
                                    + " AND    COD_CENARIO = ? ";
                        }
                    }
                    sql1 += " ORDER BY   NUM_PEDIDO,NUM_SEQ,COD_NIVEL,COD_ITEM ";

                    PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);

                    stm.setString(1, rs.getString("PEDIDO"));
                    
                    /* Adicionado datas - icorrea - #49039
                    if (nivel > 0) {
                        stm.setInt(2, nivel);
                        if (isCenario) {
                            stm.setString(3, sysVariaveis.getUser());
                            stm.setString(4, codCenario);
                        }
                    } else {
                        if (isCenario) {
                            stm.setString(2, sysVariaveis.getUser());
                            stm.setString(3, codCenario);
                        }
                    }*/
                    if (producao){
                        stm.setString(2, dataProd);
                    } else {
                        stm.setString(2, dataCli);
                    }
                    if (nivel > 0) {
                        stm.setInt(3, nivel);
                        if (isCenario) {
                            stm.setString(4, sysVariaveis.getUser());
                            stm.setString(5, codCenario);
                        }
                    } else {
                        if (isCenario) {
                            stm.setString(3, sysVariaveis.getUser());
                            stm.setString(4, codCenario);
                        }
                    }
                    
                    ResultSet rs1 = stm.executeQuery();

                    while (rs1.next()) {
                        AcompanhamentoPedidos set = new AcompanhamentoPedidos();
                        set.setNivel(rs1.getInt("COD_NIVEL"));
                        set.setItem(rs1.getString("COD_ITEM"));
                        set.setGrades(rs1.getString("GRADES"));
                        set.setDescricao(rs1.getString("DESCRICAO"));
                        set.setQtdNecess(rs1.getDouble("qtd_necess"));
                        set.setQtdEstoq(rs1.getDouble("qtd_estoq"));
                        set.setQtdReservado(rs1.getDouble("qtd_reserv"));
                        set.setPerc(rs1.getDouble("PERC"));
                        toReturn.add(set);
                    }
                    rs1.close();
                    stm.close();
                }

                rs.close();
                stmt.close();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (FileNotFoundException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            
            /* #46502
            String sql1 = " SELECT cod_nivel,cod_item, grades, descricao,qtd_necess, qtd_estoq,qtd_reserv,perc "
                    + " FROM       " + tabela
                    + " WHERE      num_pedido = ? "
                    + " AND        data = ? "; */
            String sql1 = " SELECT cod_nivel,cod_item, grades, descricao,qtd_necess, qtd_estoq,qtd_reserv,perc "
                    + " FROM       " + tabela
                    + " WHERE      num_pedido = ? ";
            if (producao){
                sql1 += " AND        data_prod = ? ";
            } else {
                sql1 += " AND        data_cli = ? ";
            }
            
            if (nivel > 0) {
                sql1 += " AND      cod_nivel <= ? ";
                if (isCenario) {
                    sql1 += " AND      COD_USUARIO <= ? "
                            + " AND    COD_CENARIO = ? ";
                }
            } else {
                if (isCenario) {
                    sql1 += " AND      COD_USUARIO <= ? "
                            + " AND    COD_CENARIO = ? ";
                }
            }
            sql1 += " ORDER BY NUM_PEDIDO,NUM_SEQ,COD_NIVEL,COD_ITEM ";
            try {
                PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);

                stm.setInt(1, pedido);
                
                /* #46502
                stm.setString(2, data); */
                if (producao){
                    stm.setString(2, dataProd);
                } else {
                    stm.setString(2, dataCli);
                }
                
                if (nivel > 0) {
                    stm.setInt(3, nivel);
                    if (isCenario) {
                        stm.setString(4, sysVariaveis.getUser());
                        stm.setString(5, codCenario);
                    }
                } else {
                    if (isCenario) {
                        stm.setString(3, sysVariaveis.getUser());
                        stm.setString(4, codCenario);
                    }
                }

                ResultSet rs1 = stm.executeQuery();

                while (rs1.next()) {
                    AcompanhamentoPedidos set = new AcompanhamentoPedidos();
                    set.setNivel(rs1.getInt("COD_NIVEL"));
                    set.setItem(rs1.getString("COD_ITEM"));
                    set.setGrades(rs1.getString("GRADES"));
                    set.setDescricao(rs1.getString("DESCRICAO"));
                    set.setQtdNecess(rs1.getDouble("qtd_necess"));
                    set.setQtdEstoq(rs1.getDouble("qtd_estoq"));
                    set.setQtdReservado(rs1.getDouble("qtd_reserv"));
                    set.setPerc(rs1.getDouble("PERC"));
                    toReturn.add(set);
                }
                rs1.close();
                stm.close();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (FileNotFoundException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return toReturn;
    }

    public List comboCenario() {
        List toReturn = new ArrayList();
        toReturn.add(" ");
        String sql = "SELECT DISTINCT(COD_CENARIO) FROM ALB_PED_CENARIO WHERE COD_USUARIO = ? ORDER BY COD_CENARIO";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            //stmt.setString(1, StrMethods.rpad(sysVariaveis.getUser()," ", 8));
            stmt.setString(1, sysVariaveis.getUser());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn.add(rs.getString("COD_CENARIO"));
            }

            rs.close();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public void gravarCenario(String tabela, String codCenario) throws Exception {
        String sql = " INSERT INTO ALB_PED_CENARIO "
                + "    SELECT     COD_EMPRESA, "
                + "               '" + codCenario + "' AS COD_CENARIO, "
                + "               '" + sysVariaveis.getUser() + "' AS COD_USUARIO, "
                + "               NUM_PEDIDO, "
                + "               cod_nivel, "
                + "               COD_ITEM, "
                + "               GRADES, "
                + "               DESCRICAO, "
                + "               QTD_NECESS, "
                + "               QTD_ESTOQ, "
                + "               QTD_RESERV, "
                + "               NUM_SEQ, "
                
             /* #46502
                + "               DATA, "
                + "               PERC " */
                + "               DATA_PROD, "
                + "               DATA_CLI, "
                + "               PERC, "
                + "               FILTRO_PRODUCAO "
                
                + "   FROM        " + tabela;
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.execute();
            stmt.close();

        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(AcompanhamentoPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
            throw new Exception(ex.getMessage());
        }
    }

    public void excluirCenario(String cenario) {
        String sql = " DELETE FROM     ALB_PED_CENARIO "
                + "    WHERE           COD_CENARIO = ? "
                + "    AND             COD_USUARIO = ?";
        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, cenario);
            stmt.setString(2, sysVariaveis.getUser());
            stmt.execute();
            stmt.close();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(AlbTabelaPrecoAprovDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    /* #46502
    public List getNumPedidosConsumidores(String codEmpresa, String codItem, String grades, String tabela) { */
    public List getNumPedidosConsumidores(String codEmpresa, String codItem, String grades, String tabela, boolean producao) {
        List pedidos = new LinkedList();

        try {
            /* #46502
            String sql = "SELECT distinct num_pedido, data FROM " + tabela + " "
                    + "WHERE cod_empresa = ? "
                    + "and COD_ITEM = rpad(?,15) "
                    + "AND grades = ? "
                    + "AND QTD_ESTOQ > 0 "
                    + "ORDER BY data"; */
            String sql = "";
            if (producao){
                sql = " SELECT distinct num_pedido, data_prod FROM " + tabela + " "
                    + " WHERE cod_empresa = ? "
                    + " and COD_ITEM = rpad(?,15) "
                    + " AND grades = ? "
                    + " AND QTD_ESTOQ > 0 "
                    + " ORDER BY data_prod " ;
            } else {
                sql = " SELECT distinct num_pedido, data_cli FROM " + tabela + " "
                    + " WHERE cod_empresa = ? "
                    + " and COD_ITEM = rpad(?,15) "
                    + " AND grades = ? "
                    + " AND QTD_ESTOQ > 0 "
                    + " ORDER BY data_cli" ;
            }
            
            PreparedStatement pmst = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            pmst.setString(1, codEmpresa);
            pmst.setString(2, codItem);
            pmst.setString(3, grades);

            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                pedidos.add(rs.getInt("num_pedido"));
            }

            rs.close();
            pmst.close();

        } catch (Exception ex) {
            Logger.getLogger(AcompanhamentoPedidosDAO.class.getName()).log(Level.SEVERE, null, ex);
        }

        return pedidos;
    }
}
