/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.thread;

import API.sysVariaveis;
import br.com.alberflex.model.dao.ItemDAO;
import br.com.alberflex.dba.DataBase;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ddalalibera
 */
public class thrAcompanhamentoPedidos extends Observable implements Runnable {

    private static int sequencia = 0;
    private String tabela;
    private String tabelaEstoq;
    private String pedIni;
    private String pedFim;
    private String datIni;
    private String datFim;
    private String grades;
    private int linhas;
    private int perc;
    private int numNiveis = 0;
    private String codEmpresa;
    private boolean producao;

    public static int getSeq() {
        return ++sequencia;
    }

    public String grades(String grade1, String grade2, String grade3, String grade4, String grade5) {
        grades = " ";
        if (grade1 != null && !grade1.equals("")) {
            grades = "_" + grade1.trim();
        }
        if (grade2 != null && !grade2.equals("")) {
            grades += "_" + grade2.trim();
        }
        if (grade3 != null && !grade3.equals("")) {
            grades += "_" + grade3.trim();
        }
        if (grade4 != null && !grade4.equals("")) {
            grades += "_" + grade4.trim();
        }
        if (grade5 != null && !grade5.equals("")) {
            grades += "_" + grade5.trim();
        }
        return grades;
    }

    public thrAcompanhamentoPedidos(Observer obs, String codEmpresa, String pedIni, String pedFim, String datIni, String datFim, int maxNiveis, boolean producao) {
        addObserver(obs);
        numNiveis = maxNiveis;
        this.tabela = criarTabelaUser();
        this.tabelaEstoq = criarTabelaEstoq();
        this.pedIni = pedIni;
        this.pedFim = pedFim;
        this.datIni = datIni;
        this.datFim = datFim;
        this.codEmpresa = codEmpresa;
        this.producao = producao;
    }

    public void run() {
        int oldPedido = 0;
        List<Double> qtdEstoq = new ArrayList<Double>();
        
        String sql = " SELECT COUNT(Nvl(v.item_componente, PI.COD_ITEM)) "
                + " FROM PED_ITENS PI, PED_ITENS_GRADE PIG ,ITEM I, PEDIDOS P, ALB_MRP_DEM_GRADE A, vdp_estrut_grade v  "
                + " WHERE PI.COD_EMPRESA = PIG.COD_EMPRESA(+) "
                + " AND PI.COD_EMPRESA = v.EMPRESA(+) "
                + " AND PI.COD_ITEM = v.ITEM(+) "
                + " AND PI.COD_EMPRESA = I.COD_EMPRESA "
                + " AND PI.COD_EMPRESA = P.COD_EMPRESA "
                + " AND PI.NUM_PEDIDO = P.NUM_PEDIDO"
                + " AND Nvl(v.item_componente, PI.COD_ITEM) = I.COD_ITEM "
                + " AND PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_ATEND - PI.QTD_PECAS_CANCEL > 0 "
                + " AND PI.NUM_PEDIDO = PIG.NUM_PEDIDO(+) "
                + " AND PI.NUM_SEQUENCIA = PIG.NUM_SEQUENCIA(+) "
                + " AND PI.COD_EMPRESA = ? "
//                + " AND PI.COD_EMPRESA = '01' "
                + " AND P.COD_NAT_OPER <1000 "
                + " AND P.IES_SIT_PEDIDO = 'N' "
                + " AND P.COD_EMPRESA = A.COD_EMPRESA "
                + " AND P.NUM_PEDIDO = A.NUM_DOCUM "   
                + " AND PI.NUM_PEDIDO BETWEEN ? AND ? ";

        if (producao) {
            sql += " AND A.PRZ_ENTREGA BETWEEN ? AND ? ";
        } else {
            sql += " AND PI.PRZ_ENTREGA BETWEEN ? AND ? ";
        }

        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, pedIni);
            stmt.setString(3, pedFim);
            stmt.setString(4, datIni);
            stmt.setString(5, datFim);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                linhas = rs.getInt(1);
            }
            rs.close();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        }

        sql = " SELECT PI.NUM_PEDIDO AS PEDIDO, Nvl(v.item_componente, PI.COD_ITEM) AS ITEM,I.DEN_ITEM DESCRICAO, "
                + "(PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_ATEND - PI.QTD_PECAS_CANCEL)  * Nvl(v.qtd_necessaria,1) as QTD, "
                + "Nvl(v.grade_componente_1,PIG.COD_GRADE_1) AS cod_grade_1, "
                + "Nvl(v.grade_componente_2,PIG.COD_GRADE_2) AS cod_grade_2, "
                + "Nvl(v.grade_componente_3,PIG.COD_GRADE_3) AS cod_grade_3, "
                + "Nvl(v.grade_componente_4,PIG.COD_GRADE_4) AS cod_grade_4, "
                + "Nvl(v.grade_componente_5,PIG.COD_GRADE_5) AS cod_grade_5, "; 
        
        /* #46502
        if (producao) {
            sql += "A.PRZ_ENTREGA";
        } else {
            sql += "PI.PRZ_ENTREGA";
        } */
        sql += " A.PRZ_ENTREGA AS DATA_PROD, PI.PRZ_ENTREGA AS DATA_CLI ";
        
        sql += " FROM PED_ITENS PI, PED_ITENS_GRADE PIG ,ITEM I, PEDIDOS P, ALB_MRP_DEM_GRADE A, vdp_estrut_grade v "
                + " WHERE PI.COD_EMPRESA = PIG.COD_EMPRESA(+) "
                + " AND PI.COD_EMPRESA = v.EMPRESA(+) "
                + " AND PI.COD_ITEM = v.ITEM(+) "
                + " AND PI.COD_EMPRESA = I.COD_EMPRESA "
                + " AND PI.COD_EMPRESA = P.COD_EMPRESA "
                + " AND PI.NUM_PEDIDO = P.NUM_PEDIDO"
                + " AND Nvl(v.item_componente, PI.COD_ITEM) = I.COD_ITEM "
                + " AND PI.QTD_PECAS_SOLIC - PI.QTD_PECAS_ATEND - PI.QTD_PECAS_CANCEL > 0 "
                + " AND PI.NUM_PEDIDO = PIG.NUM_PEDIDO(+) "
                + " AND PI.NUM_SEQUENCIA = PIG.NUM_SEQUENCIA(+) "
                + " AND PI.COD_EMPRESA = ? "
//                + " AND PI.COD_EMPRESA = '01' "
                + " AND P.COD_NAT_OPER <1000 "
                + " AND P.IES_SIT_PEDIDO = 'N' "
                + " AND P.COD_EMPRESA = A.COD_EMPRESA "
                + " AND P.NUM_PEDIDO = A.NUM_DOCUM "
                + " AND PI.NUM_PEDIDO BETWEEN ? AND ? ";
        
        if (producao) {
            sql += " AND A.PRZ_ENTREGA BETWEEN ? AND ? "
                    + " ORDER BY A.PRZ_ENTREGA,PI.NUM_PEDIDO ";
        } else {
            sql += " AND PI.PRZ_ENTREGA BETWEEN ? AND ? "
                    + " ORDER BY PI.PRZ_ENTREGA,PI.NUM_PEDIDO ";
        }

        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, codEmpresa);
            stmt.setString(2, pedIni);
            stmt.setString(3, pedFim);
            stmt.setString(4, datIni);
            stmt.setString(5, datFim);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                if (oldPedido != rs.getInt("PEDIDO")) {
                    oldPedido = rs.getInt("PEDIDO");
                    sequencia = 0;
                }

                String sql1 = " INSERT INTO " + tabela
                      //+ " VALUES(?,?,?,?,?,?,?,?,?,?,?,?) "; #46502
                        + " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

                PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);

                stm.setString(1, codEmpresa);
                stm.setString(2, rs.getString("PEDIDO"));
                stm.setInt(3, 1);
                stm.setString(4, rs.getString("ITEM"));
                if (rs.getString("COD_GRADE_1") != null) {
                    grades = grades(rs.getString("COD_GRADE_1").trim(), rs.getString("COD_GRADE_2").trim(),
                            rs.getString("COD_GRADE_3").trim(), rs.getString("COD_GRADE_4").trim(), rs.getString("COD_GRADE_5").trim());
                } else {
                    grades = " ";
                }
                stm.setString(5, grades);
                stm.setString(6, rs.getString("DESCRICAO"));
                stm.setDouble(7, rs.getDouble("QTD"));
                qtdEstoq = qtdEstoq(rs.getString("ITEM"), rs.getString("COD_GRADE_1"), rs.getString("COD_GRADE_2"),
                        rs.getString("COD_GRADE_3"), rs.getString("COD_GRADE_4"), rs.getString("COD_GRADE_5"), rs.getDouble("QTD"));
                stm.setDouble(8, qtdEstoq.get(0));
                stm.setDouble(9, qtdEstoq.get(1));
                stm.setInt(10, getSeq());
                
                /*stm.setDate(11, rs.getDate("PRZ_ENTREGA"));
                stm.setDouble(12, ((100 * qtdEstoq.get(0)) / rs.getDouble("QTD"))); #46502  */
                stm.setDate(11, rs.getDate("DATA_PROD"));
                stm.setDate(12, rs.getDate("DATA_CLI"));
                stm.setDouble(13, ((100 * qtdEstoq.get(0)) / rs.getDouble("QTD")));
                if (producao){
                    stm.setString(14, "S");
                } else {
                    stm.setString(14, "N");
                }
                
                stm.execute();
                stm.close();
                if (numNiveis > 0 && (rs.getDouble("QTD")  - qtdEstoq.get(0)) > 0) {
                    /* #46502
                    listComponItens(rs.getString("PEDIDO"), rs.getString("ITEM").trim(), 2, rs.getString("COD_GRADE_1"), rs.getString("COD_GRADE_2"),
                            rs.getString("COD_GRADE_3"), rs.getString("COD_GRADE_4"), rs.getString("COD_GRADE_5"), (rs.getDouble("QTD") - qtdEstoq.get(0)), tabela, rs.getDate("PRZ_ENTREGA"), 1);*/
                    listComponItens(rs.getString("PEDIDO"), rs.getString("ITEM").trim(), 2, rs.getString("COD_GRADE_1"), rs.getString("COD_GRADE_2"), rs.getString("COD_GRADE_3"), rs.getString("COD_GRADE_4"), 
                            rs.getString("COD_GRADE_5"), (rs.getDouble("QTD") - qtdEstoq.get(0)), tabela, rs.getDate("DATA_PROD"), rs.getDate("DATA_CLI"), 1);
                }
                qtdEstoq.clear();

                perc = rs.getRow() * 100 / linhas;
                setChanged();
                notifyObservers(perc);
                setChanged();
                notifyObservers(rs.getRow() + "/" + linhas);
            }

            rs.close();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /* #46502
    public void listComponItens(String pedido, String item, int count, String grade1, String grade2, String grade3, String grade4, String grade5, Double qtd, String tabela, Date data, int nivel) { */
    public void listComponItens(String pedido, String item, int count, String grade1, String grade2, String grade3, String grade4, String grade5, Double qtd, String tabela, Date dataProd, Date dataCli, int nivel) {
        List<Double> qtdEstoq = new ArrayList<Double>();
        String sql = " SELECT EG.COD_ITEM_COMPON AS ITEM, I.DEN_ITEM AS DESCRICAO, EG.QTD_NECESSARIA AS QTD, "
                + " EG.COD_GRADE_1, EG.COD_GRADE_2, EG.COD_GRADE_3, EG.COD_GRADE_4, EG.COD_GRADE_5 "
                + " FROM ESTRUT_GRADE EG, ITEM I "
                + " WHERE EG.COD_EMPRESA = I.COD_EMPRESA "
                + " AND      I.COD_ITEM = EG.COD_ITEM_COMPON "
                + " AND      EG.COD_ITEM_PAI = rpad(?, 15,' ') "
                + " AND      EG.COD_EMPRESA = ? "
//                + " AND      EG.COD_EMPRESA = '01' "
                + " AND     (EG.COD_GRADE_1 = ? OR EG.COD_GRADE_1 = ' ') "
                + " AND     (EG.COD_GRADE_2 = ? OR EG.COD_GRADE_2 = ' ') "
                + " AND     (EG.COD_GRADE_3 = ? OR EG.COD_GRADE_3 = ' ') "
                + " AND     (EG.COD_GRADE_4 = ? OR EG.COD_GRADE_4 = ' ') "
                + " AND     (EG.COD_GRADE_5 = ? OR EG.COD_GRADE_5 = ' ') "
                + " AND     ((EG.dat_validade_ini IS NULL AND EG.dat_validade_fim IS NULL) "
                + " OR (EG.dat_validade_ini IS NULL AND EG.dat_validade_fim >= SYSDATE) "
                + " OR (EG.dat_validade_fim IS NULL AND EG.dat_validade_ini <= SYSDATE) "
                + " OR (SYSDATE BETWEEN EG.dat_validade_ini AND EG.dat_validade_fim))";

        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, item);
            stmt.setString(2, sysVariaveis.getCodEmpresa());
            stmt.setString(3, grade1);
            stmt.setString(4, grade2);
            stmt.setString(5, grade3);
            stmt.setString(6, grade4);
            stmt.setString(7, grade5);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String sql1 = " INSERT INTO " + tabela
                        //+ " VALUES(?,?,?,?,?,?,?,?,?,?,?,?) "; #46502
                          + " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

                PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);

                String values = "";
                stm.setString(1, sysVariaveis.getCodEmpresa());
                values += "'" + sysVariaveis.getCodEmpresa() + "',";
                stm.setString(2, pedido);
                values += "'" + pedido + "',";
                stm.setInt(3, count);
                values += count + ",";
                stm.setString(4, rs.getString("ITEM"));
                values += "'" + rs.getString("ITEM") + "',";
                //if (!rs.getString("ITEM").substring(0, 2).equals("PE")) {
                if (!(new ItemDAO()).getNumGrades(sysVariaveis.getCodEmpresa(), rs.getString("ITEM"))[0].equals("0")) {
                    grades = grades(rs.getString("COD_GRADE_1").trim(), rs.getString("COD_GRADE_2").trim(),
                            rs.getString("COD_GRADE_3").trim(), rs.getString("COD_GRADE_4").trim(), rs.getString("COD_GRADE_5").trim());
                } else {
                    grades = " ";
                }
                stm.setString(5, grades);
                values += "'" + grades + "',";
                stm.setString(6, rs.getString("DESCRICAO"));
                values += "'" + rs.getString("DESCRICAO") + "',";
                stm.setDouble(7, rs.getDouble("QTD") * qtd);
                values += rs.getDouble("QTD") * qtd + ",";
                if (qtd > 0) {
                    qtdEstoq = qtdEstoq(rs.getString("ITEM"), rs.getString("COD_GRADE_1"), rs.getString("COD_GRADE_2"),
                            rs.getString("COD_GRADE_3"), rs.getString("COD_GRADE_4"), rs.getString("COD_GRADE_5"), rs.getDouble("QTD") * qtd);
                } else {
                    qtdEstoq.add(0.0);
                    qtdEstoq.add(0.0);
                }
                stm.setDouble(8, qtdEstoq.get(0));
                values += qtdEstoq.get(0) + ",";
                stm.setDouble(9, qtdEstoq.get(1));
                values += qtdEstoq.get(1) + ",";
                int seq = getSeq();
                stm.setInt(10, seq);
                values += seq + ",";
                
              /*#46502
                stm.setDate(11, (java.sql.Date) data);
                if (qtd != 0 && qtdEstoq.get(0) != 0 && rs.getDouble("QTD") != 0) {
                    stm.setDouble(12, ((100 * qtdEstoq.get(0)) / (rs.getDouble("QTD") * qtd)));
                } else {
                    stm.setDouble(12, 0);
                }*/
                stm.setDate(11, (java.sql.Date) dataProd);
                values += (java.sql.Date) dataProd + ",";
                stm.setDate(12, (java.sql.Date) dataCli);
                values += (java.sql.Date) dataCli + ",";
                if (qtd != 0 && qtdEstoq.get(0) != 0 && rs.getDouble("QTD") != 0) {
                    stm.setDouble(13, ((100 * qtdEstoq.get(0)) / (rs.getDouble("QTD") * qtd)));
                    values += ((100 * qtdEstoq.get(0)) / (rs.getDouble("QTD") * qtd)) + ",";
                } else {
                    stm.setDouble(13, 0);
                    values += 0 + ",";
                }
                if (producao){
                    stm.setString(14, "S");
                    values += "'S',";
                } else {
                    stm.setString(14, "N");
                    values += "'N'";
                }
                
                //// Habilitar try/catch para debug.
                //try {
                System.out.println("------------------------------------------------------");
                System.out.println("insert into " + tabela + " values (" + values + ")");
                stm.execute();
                stm.close();
                //} catch(Exception e) {
                //    System.out.println("Aqui");
                //}

                if (nivel < numNiveis) {
                    /* #46502
                    listComponItens(pedido, rs.getString("ITEM").trim(), count + 1, rs.getString("COD_GRADE_1"), rs.getString("COD_GRADE_2"),
                            rs.getString("COD_GRADE_3"), rs.getString("COD_GRADE_4"), rs.getString("COD_GRADE_5"), (rs.getDouble("QTD") - qtdEstoq.get(0)) * qtd, tabela, data, nivel + 1);*/
                    
                    /* Erro identificado - aneto/icorrea - #47588 - 27/11/1989
                     * listComponItens(pedido, rs.getString("ITEM").trim(), count + 1, rs.getString("COD_GRADE_1"), rs.getString("COD_GRADE_2"), rs.getString("COD_GRADE_3"), 
                            rs.getString("COD_GRADE_4"), rs.getString("COD_GRADE_5"), (rs.getDouble("QTD") - qtdEstoq.get(0)) * qtd, tabela, dataProd, dataCli, nivel + 1);*/
                    listComponItens(pedido, rs.getString("ITEM").trim(), count + 1, rs.getString("COD_GRADE_1"), rs.getString("COD_GRADE_2"), rs.getString("COD_GRADE_3"), 
                            rs.getString("COD_GRADE_4"), rs.getString("COD_GRADE_5"), ((rs.getDouble("QTD") * qtd)  - qtdEstoq.get(0)), tabela, dataProd, dataCli, nivel + 1);
                }

            }

            rs.close();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public String criarTabelaUser() {
        String tabela = "ALB_TMP_" + sysVariaveis.getUser().toUpperCase() + "_SVEN027";

        String sql = " SELECT TABLE_NAME "
                + " FROM USER_TABLES "
                + " WHERE TABLE_NAME = ? ";
        try {
            PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stm.setString(1, tabela);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                String sql1 = " DROP TABLE " + tabela;
                PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
                stmt.execute();
                stmt.close();
            }
            
            //// #50773 - icorrea - 18/05/2020 
            // Alterado campo DESCRICAO p/ 120 caracteres devido a atualização do Logix
            //// #50892 - icorrea - 08/06/2020
            // Alterado campo NUM_SEQ p/ NUMBER(9,0) - quantidade anterior estava insuficiente.
            String sql1 = " CREATE TABLE " + tabela + " ("
                    + "  COD_EMPRESA    VARCHAR2(2)  NOT NULL, "
                    + "  NUM_PEDIDO     NUMBER(6,0)  NOT NULL, "
                    + "  COD_NIVEL      NUMBER(4,0)  NOT NULL, "
                    + "  COD_ITEM       VARCHAR2(15) NOT NULL, "
                    + "  GRADES         VARCHAR2(50) NULL,"
                    + "  DESCRICAO      VARCHAR2(120) NOT NULL, "
                    + "  QTD_NECESS     NUMBER(14,7) NOT NULL, "
                    + "  QTD_ESTOQ      NUMBER(14,7) NOT NULL, "
                    + "  QTD_RESERV     NUMBER(14,7) NOT NULL, "
                    + "  NUM_SEQ        NUMBER(9,0)  NOT NULL, "
                    
                  /* #46502
                    + "  DATA           DATE         NOT NULL, " 
                    + "  PERC           NUMBER(14,7) NOT NULL, " */
                    + "  DATA_PROD        DATE         NOT NULL, "
                    + "  DATA_CLI         DATE         NOT NULL, "
                    + "  PERC             NUMBER(14,7) NOT NULL, "
                    + "  FILTRO_PRODUCAO  VARCHAR(1)   NOT NULL, "
                    
                  //+ "  constraint " + tabela + "_pk primary key (cod_empresa, num_pedido, num_seq,data) )"; #46502
                    + "  constraint " + tabela + "_pk primary key (cod_empresa, num_pedido, num_seq, data_prod, data_cli) )";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
            stmt.execute();
            stmt.close();

            rs.close();
            stm.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        /* #47194 - azullo/icorrea */
        if(tabela.equals("ALB_TMP_ANETO_SVEN027")){
            this.grantPrivileges(tabela);
        }
        
        return tabela;
    }
    
    public void grantPrivileges(String tabela) {
        /* #47194 - azullo/icorrea */
        
	String sql = " GRANT SELECT ON " + tabela + " TO aneto ";
	try {
            PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            rs.close();

	} catch (ClassNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
	} catch (FileNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
	} catch (IOException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
	} catch (SQLException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
	}
   
    }

    public String criarTabelaEstoq() {
        String tabela1 = "ALB_TMP_" + sysVariaveis.getUser().toUpperCase() + "_ESTOQ_SVEN027";

        String sql = " SELECT TABLE_NAME "
                + " FROM USER_TABLES "
                + " WHERE TABLE_NAME = ? ";
        try {
            PreparedStatement stm = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stm.setString(1, tabela1);
            ResultSet rs = stm.executeQuery();

            while (rs.next()) {
                String sql1 = " DROP TABLE " + tabela1;
                PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
                stmt.execute();
                stmt.close();
            }
            String sql1 = " CREATE TABLE " + tabela1 + " ( "
                    + " cod_empresa CHAR(2)        NOT NULL, "
                    + " cod_item    CHAR(15)       NOT NULL, "
                    + " cod_grade_1 CHAR(15)       NOT NULL, "
                    + " cod_grade_2 CHAR(15)       NOT NULL, "
                    + " cod_grade_3 CHAR(15)       NOT NULL, "
                    + " cod_grade_4 CHAR(15)       NOT NULL, "
                    + " cod_grade_5 CHAR(15)       NOT NULL, "
                    + " qtd_estoq   NUMBER(14,7)   NOT NULL, "
                    + " QTD_RESERV  NUMBER(14,7)   NOT NULL, "
                    + " constraint " + tabela1.substring(0, 27) + "_pk PRIMARY KEY (cod_empresa,cod_item,cod_grade_1,cod_grade_2,"
                    + " cod_grade_3 ,cod_grade_4,cod_grade_5"
                    + "))";

            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
            stmt.execute();
            stmt.close();

            /* Solicitação Neto - icorrea - 06/11/2018 - Incluído tabela ITEM e alterado forma de verificar o local de estoque
            sql1 = " INSERT INTO " + tabela1 + " "
                    + " SELECT              EL.COD_EMPRESA, "
                    + "                     EL.COD_ITEM, "
                    + "                     ELE.COD_GRADE_1, "
                    + "                     ELE.COD_GRADE_2, "
                    + "                     ELE.COD_GRADE_3, "
                    + "                     ELE.COD_GRADE_4, "
                    + "                     ELE.COD_GRADE_5, "
                    + "                     SUM (DECODE (ELE.QTD_SALDO,NULL,EL.QTD_SALDO,ELE.QTD_SALDO))AS QTD, "
                    + "                     '0' "
                    + " FROM                ESTOQUE E, ESTOQUE_LOTE EL, ESTOQUE_LOTE_ENDER ELE "
                    + " WHERE               E.COD_EMPRESA = EL.COD_EMPRESA "
                    + " AND                 E.COD_ITEM = EL.COD_ITEM "
                    + " AND                 EL.COD_ITEM = ELE.COD_ITEM(+) "
                    + " AND                 EL.COD_LOCAL = ELE.COD_LOCAL(+) "
                    + " AND                 not EL.COD_LOCAL in ('TERCEIROS','INATIVO','INVENTARIO','AMOSTRA','GARANTIA') "
                    + " GROUP BY            EL.COD_EMPRESA,EL.COD_ITEM,"
                    + "                     ELE.COD_GRADE_1, "
                    + "                     ELE.COD_GRADE_2, ELE.COD_GRADE_3, "
                    + "                     ELE.COD_GRADE_4, ELE.COD_GRADE_5 "; */
            
            //// #48453 - icorrea - 06/05/2019
            // Inclusão da função NVL nos campos das grades.
            sql1 = " INSERT INTO " + tabela1 + " "
                    + " SELECT              EL.COD_EMPRESA, "
                    + "                     EL.COD_ITEM, "
                    + "                     NVL(ELE.COD_GRADE_1, ' ') AS COD_GRADE_1, "
                    + "                     NVL(ELE.COD_GRADE_2, ' ') AS COD_GRADE_2, "
                    + "                     NVL(ELE.COD_GRADE_3, ' ') AS COD_GRADE_3, "
                    + "                     NVL(ELE.COD_GRADE_4, ' ') AS COD_GRADE_4, "
                    + "                     NVL(ELE.COD_GRADE_5, ' ') AS COD_GRADE_5, "
                    + "                     SUM (DECODE (ELE.QTD_SALDO,NULL,EL.QTD_SALDO,ELE.QTD_SALDO))AS QTD, "
                    + "                     '0' "
                    + " FROM                ESTOQUE E, ESTOQUE_LOTE EL, ESTOQUE_LOTE_ENDER ELE, ITEM I "
                    + " WHERE               E.COD_EMPRESA = EL.COD_EMPRESA "
                    + " AND                 EL.COD_EMPRESA = ELE.COD_EMPRESA(+)"
                    + " AND                 E.COD_ITEM = EL.COD_ITEM "
                    + " AND                 EL.COD_ITEM = ELE.COD_ITEM(+) "
                    + " AND                 EL.COD_LOCAL = ELE.COD_LOCAL(+) "
                    + " AND                 EL.COD_EMPRESA = I.COD_EMPRESA "
                    + " AND                 EL.COD_EMPRESA = '01' "
                    + " AND                 EL.COD_ITEM = I.COD_ITEM "
                    //+ " AND                 EL.COD_LOCAL = I.COD_LOCAL_ESTOQ " - Retirado por solicitação Neto - azullo/icorrea - 22/04/2019
                    //+ " AND                 I.COD_LOCAL_ESTOQ IN ('ALM.02','ALM.03','ALM.05','ALM.06','MONTAGEM 1','MONTAGEM 2','MECANICA','MARCENARIA','IMPORTADOS','PLAT.01','DEP.FECHAD','INJPLAST01','TAPECARIA','ALMMONT.01','INJESPUMA') " // #53312 - 04/11/2021 - ppereira
                    + " AND                 EL.COD_LOCAL IN (SELECT cod_local FROM ALB_LOCAIS_MRP) "   // #53312 - 04/11/2021 - ppereira
                    + " GROUP BY            EL.COD_EMPRESA,EL.COD_ITEM,"
                    + "                     ELE.COD_GRADE_1, "
                    + "                     ELE.COD_GRADE_2, ELE.COD_GRADE_3, "
                    + "                     ELE.COD_GRADE_4, ELE.COD_GRADE_5 ";
            
            stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql1);
            stmt.execute();
            stmt.close();

            rs.close();
            stm.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        /* #47194 - azullo/icorrea */
        if(tabela1.equals("ALB_TMP_ANETO_ESTOQ_SVEN027")){
            this.grantPrivileges(tabela1);
        }
        
        return tabela1;
    }

    public List qtdEstoq(String item, String grade1, String grade2, String grade3, String grade4, String grade5, double qtdNecess) {
        List<Double> toReturn = new ArrayList<Double>();
        toReturn.add(0.0);
        toReturn.add(0.0);
        String sql = " SELECT QTD_ESTOQ, QTD_RESERV FROM " + tabelaEstoq + " "
                + " WHERE    COD_EMPRESA = ? "
                + " AND      COD_ITEM = RPAD(?, 15,' ') "
                + " AND     (COD_GRADE_1 = ? OR COD_GRADE_1 = ' ') "
                + " AND     (COD_GRADE_2 = ? OR COD_GRADE_2 = ' ') "
                + " AND     (COD_GRADE_3 = ? OR COD_GRADE_3 = ' ') "
                + " AND     (COD_GRADE_4 = ? OR COD_GRADE_4 = ' ') "
                + " AND     (COD_GRADE_5 = ? OR COD_GRADE_5 = ' ') ";

        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setString(1, sysVariaveis.getCodEmpresa());
            stmt.setString(2, item);
            stmt.setString(3, grade1);
            stmt.setString(4, grade2);
            stmt.setString(5, grade3);
            stmt.setString(6, grade4);
            stmt.setString(7, grade5);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                toReturn.clear();

                if (rs.getDouble("QTD_ESTOQ") >= qtdNecess) {
                    toReturn.add(qtdNecess);
                } else {
                    toReturn.add(rs.getDouble("QTD_ESTOQ"));
                }
                toReturn.add(rs.getDouble("QTD_RESERV"));
                updateEstoq(item, grade1, grade2, grade3, grade4, grade5, toReturn.get(0));
            }

            rs.close();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }

    public void updateEstoq(String item, String grade1, String grade2, String grade3, String grade4, String grade5, double qtd) {
        String sql = " UPDATE " + tabelaEstoq + " "
                + " SET      QTD_ESTOQ = QTD_ESTOQ - ?, "
                + "          QTD_RESERV = QTD_RESERV + ?  "
                + " WHERE    COD_EMPRESA = ? "
                + " AND      COD_ITEM = RPAD(?, 15,' ') "
                + " AND     (COD_GRADE_1 = ? OR COD_GRADE_1 = ' ') "
                + " AND     (COD_GRADE_2 = ? OR COD_GRADE_2 = ' ') "
                + " AND     (COD_GRADE_3 = ? OR COD_GRADE_3 = ' ') "
                + " AND     (COD_GRADE_4 = ? OR COD_GRADE_4 = ' ') "
                + " AND     (COD_GRADE_5 = ? OR COD_GRADE_5 = ' ') ";

        try {
            PreparedStatement stmt = DataBase.getOracleConnection(sysVariaveis.getSID()).prepareStatement(sql);
            stmt.setDouble(1, qtd);
            stmt.setDouble(2, qtd);
            stmt.setString(3, sysVariaveis.getCodEmpresa());
            stmt.setString(4, item);
            stmt.setString(5, grade1);
            stmt.setString(6, grade2);
            stmt.setString(7, grade3);
            stmt.setString(8, grade4);
            stmt.setString(9, grade5);

            stmt.execute();
            stmt.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(thrAcompanhamentoPedidos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
