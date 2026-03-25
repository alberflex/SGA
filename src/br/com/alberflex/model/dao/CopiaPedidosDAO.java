/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import br.com.alberflex.dba.DataBase;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ddalalibera
 */
public class CopiaPedidosDAO {

    public boolean verificaPedido(int numPedido, String codEmpresa, boolean online, boolean ckPed) {
        boolean toReturn = false;
        String sql;
        try {
            if (online) {
                sql = " select count(*)"
                        + " from pedidos p, ped_itens pi "
                        + " WHERE   p.num_pedido = pi.num_pedido "
                        + " and     p.cod_empresa = pi.cod_empresa "
                        + " and     p.NUM_PEDIDO = ? "
                        + " and     p.cod_empresa = ? "
                        + (ckPed ? " " : " AND PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_ATEND - PI.QTD_PECAS_CANCEL > 0 ") 
                        //+ " AND PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_ATEND - PI.QTD_PECAS_CANCEL > 0 "
                        ;
            } else {
                sql = " select count(*)"
                        + " from PEDIDO_DIG_MEST p "
                        + " WHERE   p.NUM_PEDIDO = ? "
                        + " and     p.cod_empresa = ? ";
            }
            System.out.println(sql);
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedido);
            stmt.setString(2, codEmpresa);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int linhas = rs.getInt(1);
                if (linhas > 0) {
                    toReturn = true;
                }
            }
            stmt.close();
            rs.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return toReturn;
    }

    public boolean verificaPedidoBatch(int numPedido, String codEmpresa) {
        boolean toReturn = false;
        try {
            String sql = " select count(*)"
                    + " from pedido_dig_mest "
                    + " WHERE   NUM_PEDIDO = ? "
                    + " and     cod_empresa = ? ";
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedido);
            stmt.setString(2, codEmpresa);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int linhas = rs.getInt(1);
                if (linhas > 0) {
                    toReturn = true;
                }
            }
            stmt.close();
            rs.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return toReturn;
    }

    public boolean verificaItens(int numPedido, String codEmpresa, boolean online) {
        boolean toReturn = false;
        try {
            String sql;
            if (online) {
                sql = " select count(*)"
                        + " from ped_itens "
                        + " WHERE   NUM_PEDIDO = ? "
                        + " and     cod_empresa = ? ";
            } else {
                sql = " select count(*)"
                        + " from PEDIDO_DIG_ITEM "
                        + " WHERE   NUM_PEDIDO = ? "
                        + " and     cod_empresa = ? ";
            }
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedido);
            stmt.setString(2, codEmpresa);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int linhas = rs.getInt(1);
                if (linhas > 0) {
                    toReturn = true;
                }
            }
            stmt.close();
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return toReturn;
    }

    public boolean verificaItensBatch(int numPedido, String codEmpresa) {
        boolean toReturn = false;
        try {
            String sql = " select count(*)"
                    + " from pedido_dig_item "
                    + " WHERE   NUM_PEDIDO = ? "
                    + " and     cod_empresa = ? ";
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedido);
            stmt.setString(2, codEmpresa);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int linhas = rs.getInt(1);
                if (linhas > 0) {
                    toReturn = true;
                }
            }
            stmt.close();
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return toReturn;
    }

    public boolean verificaGrade(int numPedido, String codEmpresa) {
        boolean toReturn = false;
        try {
            String sql = " select count(*)"
                    + " from ped_itens_grade "
                    + " WHERE   NUM_PEDIDO = ? "
                    + " and     cod_empresa = ? ";
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedido);
            stmt.setString(2, codEmpresa);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int linhas = rs.getInt(1);
                if (linhas > 0) {
                    toReturn = true;
                }
            }
            stmt.close();
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return toReturn;
    }

    public boolean verificaGradeBatch(int numPedido, String codEmpresa) {
        boolean toReturn = false;
        try {
            String sql = " select count(*)"
                    + " from PED_DIG_ITENS_GRAD "
                    + " WHERE   NUM_PEDIDO = ? "
                    + " and     cod_empresa = ? ";
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedido);
            stmt.setString(2, codEmpresa);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int linhas = rs.getInt(1);
                if (linhas > 0) {
                    toReturn = true;
                }
            }
            stmt.close();
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return toReturn;
    }

    public void insertPedidoItens(int numPedidoOrigem, int numPedidoDestino, String codEmpresa) {
        try {
            String sql = " INSERT INTO pedido_dig_item "
                    + " SELECT COD_EMPRESA," + numPedidoDestino + ",NUM_SEQUENCIA,COD_ITEM,QTD_PECAS_SOLIC,PRE_UNIT,PCT_DESC_ADIC,"
                    + " PCT_DESC_BRUTO,PRZ_ENTREGA,VAL_SEGURO_UNIT,VAL_FRETE_UNIT"
                    + " FROM ped_itens"
                    + " WHERE   NUM_PEDIDO = ? "
                    + " and     cod_empresa = ? ";
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedidoOrigem);
            stmt.setString(2, codEmpresa);
            stmt.execute();

            stmt.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void insertPedItensGrade(int numPedidoOrigem, int numPedidoDestino, String codEmpresa) {
        try {
            String sql = " insert into PED_DIG_ITENS_GRAD "
                    + " SELECT COD_EMPRESA," + numPedidoDestino + ",NUM_SEQUENCIA,COD_ITEM,COD_GRADE_1,COD_GRADE_2,COD_GRADE_3,COD_GRADE_4,COD_GRADE_5, "
                    + " QTD_PECAS_SOLIC "
                    + " FROM ped_itens_grade "
                    + " WHERE   NUM_PEDIDO = ? "
                    + " and     cod_empresa = ? ";
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedidoOrigem);
            stmt.setString(2, codEmpresa);
            stmt.execute();

            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void insertPedidoDigItens(int numPedidoOrigem, int numPedidoDestino, String codEmpresa) {
        try {
            String sql = " INSERT INTO pedido_dig_item "
                    + " SELECT COD_EMPRESA," + numPedidoDestino + ",NUM_SEQUENCIA,COD_ITEM,QTD_PECAS_SOLIC,PRE_UNIT,PCT_DESC_ADIC,"
                    + " PCT_DESC_BRUTO,PRZ_ENTREGA,VAL_SEGURO_UNIT,VAL_FRETE_UNIT"
                    + " FROM pedido_dig_item"
                    + " WHERE   NUM_PEDIDO = ? "
                    + " and     cod_empresa = ? ";
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedidoOrigem);
            stmt.setString(2, codEmpresa);
            stmt.execute();

            stmt.close();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void insertPedDigItensGrade(int numPedidoOrigem, int numPedidoDestino, String codEmpresa) {
        try {
            String sql = " insert into PED_DIG_ITENS_GRAD "
                    + " SELECT COD_EMPRESA," + numPedidoDestino + ",NUM_SEQUENCIA,COD_ITEM,COD_GRADE_1,COD_GRADE_2,COD_GRADE_3,COD_GRADE_4,COD_GRADE_5, "
                    + " QTD_PECAS_SOLIC "
                    + " FROM PED_DIG_ITENS_GRAD "
                    + " WHERE   NUM_PEDIDO = ? "
                    + " and     cod_empresa = ? ";
            PreparedStatement stmt = DataBase.getOraclePreparedStatement(sql);
            stmt.setInt(1, numPedidoOrigem);
            stmt.setString(2, codEmpresa);
            stmt.execute();

            stmt.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
