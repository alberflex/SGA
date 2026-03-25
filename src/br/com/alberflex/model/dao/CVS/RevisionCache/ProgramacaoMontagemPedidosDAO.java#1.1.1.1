package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import static br.com.alberflex.dba.DataBase.getOraclePreparedStatement;
import br.com.alberflex.model.dto.AlbPrevisaoSven15DTO;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.Pedido;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProgramacaoMontagemPedidosDAO {
    String numPeido = "";

    public List<Pedido> getPedido(String pedido) {
        List<Pedido> lst = new LinkedList<Pedido>();

        try {

            String sql = " SELECT DISTINCT M.NUM_DOCUM, C.COD_CLIENTE, C.NOM_CLIENTE, "
                    + " TO_CHAR(M.PRZ_ENTREGA,'DD/MM/YYYY') AS PRZ_ENTREGA "
                    + " FROM ALB_MRP_DEM_GRADE M, PEDIDOS P, CLIENTES C  "
                    + " WHERE M.COD_EMPRESA = P.COD_EMPRESA "
                    + " AND M.NUM_DOCUM = P.NUM_PEDIDO "
                    + " AND P.COD_CLIENTE = C.COD_CLIENTE  "
                    + " AND m.cod_empresa = ? "
                    + " AND M.NUM_DOCUM = rpad(?,10)";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setString(2, pedido);
            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                Pedido p = new Pedido();

                p.setNumPedido(rs.getString("num_docum").trim());
                p.setCliente(new Cliente(rs.getString("COD_CLIENTE"), rs.getString("NOM_CLIENTE")));
                p.setDatPedido(rs.getString("PRZ_ENTREGA"));

                lst.add(p);
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lst;
    }

    public List<Pedido> getPedidoIntervalo(String de_pedido, String ate_pedido, String order_by) {
        List<Pedido> lst = new LinkedList<Pedido>();

        try {

            String sql = " SELECT DISTINCT M.NUM_DOCUM, C.COD_CLIENTE, C.NOM_CLIENTE, "
                    + " TO_CHAR(M.PRZ_ENTREGA,'DD/MM/YYYY') AS PRZ_ENTREGA "
                    + " FROM MRP_DEM_GRADE M, PEDIDOS P, CLIENTES C  "
                    + " WHERE M.COD_EMPRESA = P.COD_EMPRESA "
                    + " AND M.NUM_DOCUM = P.NUM_PEDIDO "
                    + " AND P.COD_CLIENTE = C.COD_CLIENTE  "
                    + " AND m.cod_empresa = ? "
                    + " AND M.NUM_DOCUM >= rpad(?,10) "
                    + " AND M.NUM_DOCUM <= rpad(?,10) "
                    + " order by ? ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setString(2, de_pedido);
            pmst.setString(3, ate_pedido);
            pmst.setString(4, order_by);
            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                Pedido p = new Pedido();

                p.setNumPedido(rs.getString("num_docum").trim());
                p.setCliente(new Cliente(rs.getString("COD_CLIENTE"), rs.getString("NOM_CLIENTE")));
                p.setDatPedido(rs.getString("PRZ_ENTREGA"));

                lst.add(p);
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lst;
    }

    public List<Pedido> getPedidoIntervaloData(String de_data, String ate_data, String order_by) {
        List<Pedido> lst = new LinkedList<Pedido>();

        try {

            String sql = " SELECT DISTINCT M.NUM_DOCUM, C.COD_CLIENTE, C.NOM_CLIENTE, "
                    + " TO_CHAR(M.PRZ_ENTREGA,'DD/MM/YYYY') AS PRZ_ENTREGA "
                    + " FROM MRP_DEM_GRADE M, PEDIDOS P, CLIENTES C  "
                    + " WHERE M.COD_EMPRESA = P.COD_EMPRESA "
                    + " AND M.NUM_DOCUM = P.NUM_PEDIDO "
                    + " AND P.COD_CLIENTE = C.COD_CLIENTE  "
                    + " AND m.cod_empresa = ? "
                    + " AND M.PRZ_ENTREGA >= ? "
                    + " AND M.PRZ_ENTREGA <= ? "
                    + " order by ? ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setString(2, de_data);
            pmst.setString(3, ate_data);
            pmst.setString(4, order_by);
            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                Pedido p = new Pedido();

                p.setNumPedido(rs.getString("num_docum").trim());
                p.setCliente(new Cliente(rs.getString("COD_CLIENTE"), rs.getString("NOM_CLIENTE")));
                p.setDatPedido(rs.getString("PRZ_ENTREGA"));

                lst.add(p);
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lst;
    }

    public List<Pedido> getPedidoIntervaloDataEmissao(String de_data, String ate_data, String order_by) {
        List<Pedido> lst = new LinkedList<Pedido>();

        try {

            String sql = " SELECT DISTINCT M.NUM_DOCUM, C.COD_CLIENTE, C.NOM_CLIENTE, "
                    + " TO_CHAR(M.PRZ_ENTREGA,'DD/MM/YYYY') AS PRZ_ENTREGA "
                    + " FROM MRP_DEM_GRADE M, PEDIDOS P, CLIENTES C  "
                    + " WHERE M.COD_EMPRESA = P.COD_EMPRESA "
                    + " AND M.NUM_DOCUM = P.NUM_PEDIDO "
                    + " AND P.COD_CLIENTE = C.COD_CLIENTE  "
                    + " AND m.cod_empresa = ? "
                    + " AND P.DAT_EMIS_REPRES >= ? "
                    + " AND P.DAT_EMIS_REPRES <= ? "
                    + " order by ? ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setString(2, de_data);
            pmst.setString(3, ate_data);
            pmst.setString(4, order_by);
            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                Pedido p = new Pedido();

                p.setNumPedido(rs.getString("num_docum").trim());
                p.setCliente(new Cliente(rs.getString("COD_CLIENTE"), rs.getString("NOM_CLIENTE")));
                p.setDatPedido(rs.getString("PRZ_ENTREGA"));

                lst.add(p);
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lst;
    }

        public List<AlbPrevisaoSven15DTO> BuscaFreteEspecial(String Pedido) {
        List<AlbPrevisaoSven15DTO> lst = new LinkedList<AlbPrevisaoSven15DTO>();
        try {
            String sql = " SELECT * FROM alb_prz_frete_pedido WHERE cod_empresa = ? "+
                   (Pedido.equals("")?"": " AND num_pedido IN("+Pedido+")" );
            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            //pmst.setString(2, Pedido);
            ResultSet rs = pmst.executeQuery();
            while (rs.next()) {
                AlbPrevisaoSven15DTO p = new AlbPrevisaoSven15DTO();
                p.setCod_empresa(rs.getString("cod_empresa"));
                p.setNum_pedido(rs.getString("num_pedido"));
                p.setPrazo(rs.getInt("prazo"));
                lst.add(p);
            }
            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lst;
    }
    public void InsertFreteEspecial(int pedido, int Frete) {
        String sql = " INSERT INTO alb_prz_frete_pedido VALUES ( ? , ? , ? ) " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1,  sysVariaveis.getCodEmpresa());
            pStmt.setInt(2, pedido);
            pStmt.setInt(3,Frete);
            ResultSet rs = pStmt.executeQuery();
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public boolean ExiteFreteEspecial(int Pedido) {
        boolean toReturn = false;
        try {
            String sql = " SELECT count(num_pedido) as num_pedido FROM alb_prz_frete_pedido WHERE cod_empresa = ? AND num_pedido = ? ";
            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
            pmst.setString(1, sysVariaveis.getCodEmpresa());
            pmst.setInt(2, Pedido);          
            ResultSet rs = pmst.executeQuery();
            if (rs.next()) {
                 if(rs.getInt("num_pedido")>0){
                     toReturn=true;
                 };
            }
            rs.close();            
            pmst.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return toReturn;
    }
    
    public void DeleteFreteEspecial(int pedido) {
        String sql = " DELETE FROM alb_prz_frete_pedido WHERE cod_empresa = ? AND num_pedido = ? " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1,  sysVariaveis.getCodEmpresa());
            pStmt.setInt(2, pedido);
            ResultSet rs = pStmt.executeQuery();
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
        
    public boolean updatePrzEntrega(String prz_entrega, String num_pedido) {
        boolean toReturn = false;

        try {

            String sql = " UPDATE ALB_MRP_DEM_GRADE SET PRZ_ENTREGA = ? WHERE cod_empresa = ? AND num_docum = rpad(?,10) ";
            //+ " UPDATE MRP_DEM_GRADE SET PRZ_ENTREGA = ? WHERE cod_empresa = ? AND num_docum = ? ";

            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);

            pmst.setString(1, prz_entrega);
            pmst.setString(2, sysVariaveis.getCodEmpresa());
            pmst.setString(3, num_pedido);

            toReturn = pmst.executeUpdate() > 0;
            
            sql = " UPDATE MRP_DEM_GRADE SET PRZ_ENTREGA = ? WHERE cod_empresa = ? AND num_docum = rpad(?,10) ";

            pmst = DataBase.getOraclePreparedStatement(sql);

            pmst.setString(1, prz_entrega);
            pmst.setString(2, sysVariaveis.getCodEmpresa());
            pmst.setString(3, num_pedido);

            toReturn = pmst.executeUpdate() > 0;

            pmst.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return toReturn;
    }
            
    public Date getDataPrazoFrete(Date data_pedido, int pedido, String operacao) throws ClassNotFoundException, IOException, SQLException {
        Date  Return = null; 
//        String sql = " select dt from (  \n" +
//                "select dt, to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE'''), rownum rn  \n" +
//                "from (  \n" +
//                "select trunc(To_Date( ? )) "+operacao+" level dt  \n" +
//                "from dual  \n" +
//                "connect by level <= 365) x  \n" +
//                "where to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE''') NOT IN ('SÁB','DOM')  \n" +
//                "order by dt asc)  \n" +
//                "where rn = (SELECT prazo FROM alb_prz_frete_uf WHERE uf = (SELECT SubStr(c.cod_cidade,0,2) AS cod_cidade FROM pedidos p, clientes c WHERE p.num_pedido = ? AND p.cod_cliente = c.cod_cliente))" ;        
  
    //VEFICICAR SE E O VALOR NA "alb_prz_frete_pedido" É 0, O ZERO DA ERRO DE FORMULA NO SQL
    boolean zero = false;
    String sql2 ="SELECT prazo FROM alb_prz_frete_pedido WHERE num_pedido = ? ";
            PreparedStatement pStmt2 = DataBase.getOraclePreparedStatement(sql2);
            pStmt2.setInt(1, pedido);
            ResultSet rs2 = pStmt2.executeQuery();
            if (rs2.next()) {
                 if(rs2.getInt("prazo")==0){
                     zero=true;
                 };
            }
            rs2.close();
            pStmt2.close();
            
     //SE O VALOR FOR ZERO, RETORNAR A MESMA DATA DO PEDIDO; (ZERO DA ERRO NO SQL ABAIXO:)       
    if (zero){
        Return = data_pedido;
    }else{
        String sql = " select dt from ( \n "+ 
                "select dt, to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE'''), rownum rn \n "+
                "from ( \n "+
                "select trunc(To_Date( ? )) "+operacao+" level dt \n "+  
                "from dual \n "+  
                "connect by level <= 365) x \n "+  
                "where to_char(dt,'DY', 'nls_language=''BRAZILIAN PORTUGUESE''') NOT IN ('SÁB','DOM') \n "+  
                "order by dt asc) \n "+  
                "where rn = (SELECT Decode( \n "+
                "(SELECT Count(*) FROM alb_prz_frete_pedido WHERE num_pedido = ? ),1, \n "+
                "(SELECT prazo FROM alb_prz_frete_pedido WHERE num_pedido = ? ), \n "+
                "(SELECT prazo FROM alb_prz_frete_uf WHERE uf = (SELECT SubStr(c.cod_cidade,0,2) AS cod_cidade FROM pedidos p, clientes c WHERE p.num_pedido = ? AND p.cod_cliente = c.cod_cliente))) AS cc FROM dual) ";

        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setDate(1, new java.sql.Date(data_pedido.getTime()));
            pStmt.setInt(2, pedido);
            pStmt.setInt(3, pedido);
            pStmt.setInt(4, pedido);
            ResultSet rs = pStmt.executeQuery();
            if (rs.next()) {
                Return = rs.getDate("dt");
            }
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }        
        return Return;

    }
    
    public Date getDataClienteAprovado(int pedido) throws ClassNotFoundException, IOException, SQLException {
        Date  Return = null; 
        String sql = " SELECT data_previsao FROM alb_previsao_sven15 WHERE num_pedido = ? AND status = 'A' " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setInt(1, pedido);
            ResultSet rs = pStmt.executeQuery();
            if (rs.next()) {
                Return = rs.getDate("data_previsao");
            }
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return Return;
    }
    public Date getDataClientePendente(int pedido) throws ClassNotFoundException, IOException, SQLException {
        Date  Return = null; 
        String sql = " SELECT data_previsao FROM alb_previsao_sven15 WHERE num_pedido = ? AND status = 'N' " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setInt(1, pedido);
            ResultSet rs = pStmt.executeQuery();
            if (rs.next()) {
                Return = rs.getDate("data_previsao");
            }
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return Return;
    }
    
    public boolean existeDataClientePendenteN(int pedido) throws ClassNotFoundException, IOException, SQLException {
        boolean  Return = false; 
        String sql = " SELECT Count(*) FROM alb_previsao_sven15 WHERE num_pedido = ? AND status = 'N' " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setInt(1, pedido);
            ResultSet rs = pStmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {Return = true;}}
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return Return;
    }
    public boolean isDataClienteAprovado(int pedido) throws ClassNotFoundException, IOException, SQLException {
        boolean  Return = false; 
        String sql = " SELECT Count(*) FROM alb_previsao_sven15 WHERE num_pedido = ? AND status = 'A' " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setInt(1, pedido);
            ResultSet rs = pStmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt(1) > 0) {Return = true;}}
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return Return;
    }
    public void deletarSolicitacao(int pedido) throws ClassNotFoundException, IOException, SQLException {
        String sql = " DELETE FROM alb_previsao_sven15 WHERE num_pedido = ?  " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setInt(1, pedido);
            ResultSet rs = pStmt.executeQuery();
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public Date getDataClientePedItem(int pedido) throws ClassNotFoundException, IOException, SQLException {
        Date  Return = null; 
        String sql = " SELECT DISTINCT prz_entrega FROM ped_itens  WHERE num_pedido = ? " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setInt(1, pedido);
            ResultSet rs = pStmt.executeQuery();
            if (rs.next()) {
                Return = rs.getDate("prz_entrega");
            }
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return Return;
    }
    
    public Date getDataPedidoProd(int pedido) throws ClassNotFoundException, IOException, SQLException {
        Date  Return = null; 
        String sql = " SELECT prz_entrega FROM ALB_MRP_DEM_GRADE WHERE num_docum = ? " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setInt(1, pedido);
            ResultSet rs = pStmt.executeQuery();
            if (rs.next()) {
                Return = rs.getDate("prz_entrega");
            }
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return Return;
    }
    
    
    
    public void aparovaOuReprevaDataCliente(int pedido, String status) throws ClassNotFoundException, IOException, SQLException {
        String sql = " UPDATE alb_previsao_sven15 SET aprovante = ? , data_aprov = SYSDATE , status = ? WHERE num_pedido = ?  " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setString(1, sysVariaveis.getUser());
            pStmt.setString(2, status);
            pStmt.setInt(3, pedido);
            ResultSet rs = pStmt.executeQuery();
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void alteraDataPedItem(int pedido, Date date) throws ClassNotFoundException, IOException, SQLException {
        String sql = " UPDATE ped_itens SET prz_entrega = ? WHERE num_pedido = ?  " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setDate(1, new java.sql.Date(date.getTime()));
            pStmt.setInt(2, pedido);
            ResultSet rs = pStmt.executeQuery();
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void solicitaNovaDataCliente(int pedido, Date novaData) throws ClassNotFoundException, IOException, SQLException {
        String sql = " INSERT INTO alb_previsao_sven15 VALUES ( ? , ? , ? ,SYSDATE,'','','N') " ;        
        try {
            PreparedStatement pStmt = DataBase.getOraclePreparedStatement(sql);
            pStmt.setInt(1, pedido);
            pStmt.setDate(2, new java.sql.Date(novaData.getTime()));
            pStmt.setString(3, sysVariaveis.getUser());
            ResultSet rs = pStmt.executeQuery();
            rs.close();
            pStmt.close();
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            Logger.getLogger(PedidoDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
       public List<AlbPrevisaoSven15DTO> BuscaSolicitacaoPedidosSve15(String Status, String numPedido) {
        List<AlbPrevisaoSven15DTO> dto = new LinkedList<AlbPrevisaoSven15DTO>();
        numPeido = numPedido;
        String pedido;
        if (numPeido.equals("")){
            pedido = "";
        }else{
            pedido = " AND num_pedido IN ( "+ numPeido +" ) ";
        }
            if (Status.equals("Pendente")){
                Status = "'N'";
            }
            if (Status.equals("Aprovado")){
                Status = "'A'";
            }
            if (Status.equals("Reprovado")){
                Status = "'R'";
            }
            
        try {
            String sql = " SELECT num_pedido, \n" +
                    "nvl(To_Char(data_previsao,'dd/mm/yyyy'),' ') AS data_previsao, \n" +
                    "solicitante, \n" +
                    "nvl(To_Char(data_solic,'dd/mm/yyyy'),' ') AS data_solic, \n" +
                    "nvl(aprovante,' ') AS aprovante, \n" +
                    "nvl(To_Char(data_aprov,'dd/mm/yyyy'),' ') AS data_aprov, \n" +
                    "status" +
                    " FROM alb_previsao_sven15 WHERE status IN("+Status+") "+pedido+" ORDER BY num_pedido ";
            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
           // pmst.setString(1, Status);
            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                AlbPrevisaoSven15DTO p = new AlbPrevisaoSven15DTO();
                p.setNum_pedido(rs.getString("num_pedido").trim());
                p.setData_previsao(rs.getString("data_previsao").trim());
                p.setSolicitante(rs.getString("solicitante").trim());
                p.setData_solic(rs.getString("data_solic").trim());
                p.setAprovante(rs.getString("aprovante").trim());
                p.setData_aprov(rs.getString("data_aprov").trim());
                p.setStatus(rs.getString("status").trim());
                dto.add(p);
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return dto;
    }
       
       
        public List<AlbPrevisaoSven15DTO> BuscaSolicitacaoPedidosSve15HISTORICO(String Status, String numPedido) {
        List<AlbPrevisaoSven15DTO> dto = new LinkedList<AlbPrevisaoSven15DTO>();
        numPeido = numPedido;
        String pedido;
        if (numPeido.equals("")){
            pedido = "";
        }else{
            pedido = " AND num_pedido IN ( "+ numPeido +" ) ";
        }           
        try {
            String sql = " SELECT num_pedido, \n" +
                    "nvl(To_Char(data_previsao,'dd/mm/yyyy'),' ') AS data_previsao, \n" +
                    "solicitante, \n" +
                    "nvl(To_Char(data_solic,'dd/mm/yyyy'),' ') AS data_solic, \n" +
                    "nvl(aprovante,' ') AS aprovante, \n" +
                    "nvl(To_Char(data_aprov,'dd/mm/yyyy'),' ') AS data_aprov, \n" +
                    "status" +
                    " FROM alb_previsao_sven15 WHERE status IN('A','R')"+pedido+" ORDER BY num_pedido ";
            PreparedStatement pmst = DataBase.getOraclePreparedStatement(sql);
           // pmst.setString(1, Status);
            ResultSet rs = pmst.executeQuery();

            while (rs.next()) {
                AlbPrevisaoSven15DTO p = new AlbPrevisaoSven15DTO();
                p.setNum_pedido(rs.getString("num_pedido").trim());
                p.setData_previsao(rs.getString("data_previsao").trim());
                p.setSolicitante(rs.getString("solicitante").trim());
                p.setData_solic(rs.getString("data_solic").trim());
                p.setAprovante(rs.getString("aprovante").trim());
                p.setData_aprov(rs.getString("data_aprov").trim());
                p.setStatus(rs.getString("status").trim());
                dto.add(p);
            }

            rs.close();
            pmst.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return dto;
    }
    
    
}
