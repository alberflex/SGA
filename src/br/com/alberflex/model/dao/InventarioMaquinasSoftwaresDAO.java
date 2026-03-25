/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.dao;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.InventarioMaquinasSoftwares;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author icorrea
 * Criada em 04/12/2017
 * 
 */

public class InventarioMaquinasSoftwaresDAO extends DataBase{
    
    private Connection con;
    
    public InventarioMaquinasSoftwaresDAO(){
        try {
            this.con = getOracleConnection(sysVariaveis.getSID());
            this.con.setAutoCommit(false);
        } catch (SQLException ex) {
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void inserirMaquina(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.maquina "
                      + "   (etiqueta, tipo_maquina, modelo, status, nota_fiscal, tam_hd, memoria_ram, data_compra, processador, observacao, marca, patrimonio) "
                      + "   VALUES "
                      + "   (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setString(1, dtoInvent.getEtiqueta());
            stmt.setString(2, dtoInvent.getTipoMaquina());
            stmt.setString(3, dtoInvent.getModelo());
            stmt.setString(4, dtoInvent.getStatus());
            stmt.setInt(5, dtoInvent.getNfMaquina());
            stmt.setString(6, dtoInvent.getTamHd());
            stmt.setString(7, dtoInvent.getMemoriaRam());
            stmt.setDate(8, (dtoInvent.getDataCompraMaquina() != null ? 
                                new Date(dtoInvent.getDataCompraMaquina().getTime()) :
                                null));
            stmt.setString(9, dtoInvent.getProcessador());
            stmt.setString(10, dtoInvent.getObsMaquina());
            stmt.setString(11, dtoInvent.getMarcaMaquina());
            stmt.setInt(12, dtoInvent.getNumPatrimonio());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        
        stmt.close();
 
    }
    
    public void inserirAcessorio(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.acessorio "
                      + "   (numero_serie, modelo, tipo_acessorio, nota_fiscal, data_compra, status, marca, patrimonio) "
                      + "   VALUES "
                      + "   (?, ?, ?, ?, ?, ?, ?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setString(1, dtoInvent.getNumSerie());
            stmt.setString(2, dtoInvent.getModeloAcessorio());
            stmt.setString(3, dtoInvent.getTipoAcessorio());
            stmt.setInt(4, dtoInvent.getNfAcessorio());
            stmt.setDate(5, (dtoInvent.getDataCompraAcessorio() != null ? 
                                new Date(dtoInvent.getDataCompraAcessorio().getTime()) :
                                null));
            stmt.setString(6, dtoInvent.getStatusAcessorio());
            stmt.setString(7, dtoInvent.getMarcaAcessorio());
            stmt.setInt(8, dtoInvent.getNumPatrimonio());
            

            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        
        stmt.close();
 
    }
    
    public void inserirSoftware(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.software "
                      + "   (descricao, licenca, nota_fiscal, data_compra, tipo_licenca) "
                      + "   VALUES "
                      + "   (?, ?, ?, ?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setString(1, dtoInvent.getDescSoftware());
            stmt.setString(2, dtoInvent.getLicSoftware());
            stmt.setInt(3, dtoInvent.getNfSoftware());
            stmt.setDate(4, (dtoInvent.getDataCompraSoftware() != null ? 
                                new Date(dtoInvent.getDataCompraSoftware().getTime()) :
                                null));
            stmt.setString(5, dtoInvent.getTipoLicenca());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirDepartamento(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.departamento "
                      + "   (descricao) "
                      + "   VALUES (?) ";
        
        try {
            stmt = this.con.prepareStatement(insert);
            stmt.setString(1, dtoInvent.getDescDepartamento());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirUsuarioAD(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.usuario_ad "
                      + "   (cod_usuario, nom_usuario) "
                      + "   VALUES (?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setString(1, dtoInvent.getCodUsuario());
            stmt.setString(2, dtoInvent.getNomeUsuario());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirMaquinaIP(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.maquina_ip "
                      + "   (cod_maquina, endereco_ip, data_atribuicao) "
                      + "   VALUES (?, ?, trunc(?)) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setString(2, dtoInvent.getEnderecoIP());
            stmt.setDate(3, new Date(dtoInvent.getDataIpIni().getTime()));
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirMaquinaIPHist(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.maquina_ip_hist "
                      + "   (cod_maquina, endereco_ip, data_ip_ini) "
                      + "   VALUES (?, ?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setString(2, dtoInvent.getEnderecoIP());
            stmt.setDate(3, new Date(dtoInvent.getDataIpIni().getTime()));
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirDepartamentoUsuario(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.departamento_usuario "
                      + "   (cod_departamento, cod_usuario) "
                      + "   VALUES (?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodDepartamento());
            stmt.setString(2, dtoInvent.getCodUsuario());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirMaquinaSoftware(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.maquina_software "
                      + "   (cod_maquina, cod_software, data_instalacao) "
                      + "   VALUES (?, ?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setInt(2, dtoInvent.getCodSoftware());
            stmt.setDate(3, new Date(dtoInvent.getDataInstSoftware().getTime()));
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirMaquinaSoftwareHist(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.maquina_software_hist "
                      + "   (cod_maquina, cod_software, data_instalacao) "
                      + "   VALUES (?, ?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setInt(2, dtoInvent.getCodSoftware());
            stmt.setDate(3, new Date(dtoInvent.getDataInstSoftware().getTime()));
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirMaquinaUsuario(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.maquina_usuario "
                      + "   (cod_maquina, cod_usuario, data_atribuicao) "
                      + "   VALUES (?, ?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setString(2, dtoInvent.getCodUsuario());
            stmt.setDate(3, new Date(dtoInvent.getDataAtribMaqUsuario().getTime()));
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirMaquinaUsuarioHist(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.maquina_usuario_hist "
                      + "   (cod_maquina, cod_usuario, data_atribuicao) "
                      + "   VALUES (?, ?, ?) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setString(2, dtoInvent.getCodUsuario());
            stmt.setDate(3, new Date(dtoInvent.getDataAtribMaqUsuario().getTime()));
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirMaquinaAcessorio(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.maquina_acessorio "
                      + "   (cod_maquina, cod_acessorio, data_inventario) "
                      + "   VALUES (?, ?, trunc(?)) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setInt(2, dtoInvent.getCodAcessorio());
            stmt.setDate(3, new Date(dtoInvent.getDataInventAcessorio().getTime()));
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public void inserirMaquinaAcessorioHist(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        
        String insert = " INSERT INTO intranet.maquina_acessorio_hist "
                      + "   (cod_maquina, cod_acessorio, data_inventario) "
                      + "   VALUES (?, ?, trunc(?)) ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setInt(2, dtoInvent.getCodAcessorio());
            stmt.setDate(3, new Date(dtoInvent.getDataInventAcessorio().getTime()));
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
    }
    
    public boolean atualizarMaquina(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        
        PreparedStatement stmt = null;
        
        String update = " UPDATE intranet.maquina "
                      + "    SET etiqueta = ?, "
                      + "        tipo_maquina = ?, "
                      + "        modelo = ?, "
                      + "        status = ?, "
                      + "        nota_fiscal = ?, "
                      + "        tam_hd = ?, "
                      + "        memoria_ram = ?, "
                      + "        data_compra = Trunc(?), "
                      + "        processador = ?, "
                      + "        observacao = ?, "
                      + "        marca = ?,"
                      + "        patrimonio = ? "
                      + "  WHERE cod_maquina = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(update);
            stmt.setString(1, dtoInvent.getEtiqueta());
            stmt.setString(2, dtoInvent.getTipoMaquina());
            stmt.setString(3, dtoInvent.getModelo());
            stmt.setString(4, dtoInvent.getStatus());
            stmt.setInt(5, dtoInvent.getNfMaquina());
            stmt.setString(6, dtoInvent.getTamHd());
            stmt.setString(7, dtoInvent.getMemoriaRam());
            stmt.setDate(8, (dtoInvent.getDataCompraMaquina() != null ? 
                                new Date(dtoInvent.getDataCompraMaquina().getTime()) :
                                null));
            stmt.setString(9, dtoInvent.getProcessador());
            stmt.setString(10, dtoInvent.getObsMaquina());
            stmt.setString(11, dtoInvent.getMarcaMaquina());
            stmt.setInt(12, dtoInvent.getNumPatrimonio());
            stmt.setInt(13, dtoInvent.getCodMaquina());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarAcessorio(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        
        PreparedStatement stmt = null;
        
        String update = " UPDATE intranet.acessorio "
                      + "    SET numero_serie = ?, "
                      + "        tipo_acessorio = ?, "
                      + "        modelo = ?, "
                      + "        nota_fiscal = ?, "
                      + "        data_compra = Trunc(?), "
                      + "        status = ?, "
                      + "        marca = ?,"
                      + "        patrimonio = ? "
                      + "  WHERE cod_acessorio = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(update);
            stmt.setString(1, dtoInvent.getNumSerie());
            stmt.setString(2, dtoInvent.getTipoAcessorio());
            stmt.setString(3, dtoInvent.getModeloAcessorio());
            stmt.setInt(4, dtoInvent.getNfAcessorio());
            stmt.setDate(5, (dtoInvent.getDataCompraAcessorio() != null ? 
                                new Date(dtoInvent.getDataCompraAcessorio().getTime()) :
                                null));
            stmt.setString(6, dtoInvent.getStatusAcessorio());
            stmt.setString(7, dtoInvent.getMarcaAcessorio());
            stmt.setInt(8, dtoInvent.getNumPatrimonio());
            stmt.setInt(9, dtoInvent.getCodAcessorio());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarSoftware(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        
        PreparedStatement stmt = null;
        
        String update = " UPDATE intranet.software "
                      + "    SET descricao = ?, " 
                      + "        licenca = ?, "
                      + "        nota_fiscal = ?, "
                      + "        data_compra = Trunc(?), "
                      + "        tipo_licenca = ? "
                      + "  WHERE cod_software = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(update);
            stmt.setString(1, dtoInvent.getDescSoftware());
            stmt.setString(2, dtoInvent.getLicSoftware());
            stmt.setInt(3, dtoInvent.getNfSoftware());
            stmt.setDate(4, (dtoInvent.getDataCompraSoftware() != null ? 
                                new Date(dtoInvent.getDataCompraSoftware().getTime()) :
                                null));
            stmt.setString(5, dtoInvent.getTipoLicenca());
            stmt.setInt(6, dtoInvent.getCodSoftware());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarUsuarioAD(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        
        PreparedStatement stmt = null;
        
        String update = " UPDATE intranet.usuario_ad "
                      + "    SET nom_usuario = ? "
                      + "  WHERE cod_usuario = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(update);
            stmt.setString(1, dtoInvent.getNomeUsuario());
            stmt.setString(2, dtoInvent.getCodUsuario());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarDepartamento(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        
        PreparedStatement stmt = null;
        
        String update = " UPDATE intranet.departamento "
                      + "    SET descricao = ? "
                      + "  WHERE cod_departamento = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(update);
            stmt.setString(1, dtoInvent.getDescDepartamento());
            stmt.setInt(2, dtoInvent.getCodDepartamento());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, e, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarMaquinaIP(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String update = " UPDATE intranet.maquina_ip "
                      + "    SET endereco_ip = ?, "
                      + "        data_atribuicao = Trunc(?) "
                      + "  WHERE cod_maquina = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(update);
            stmt.setString(1, dtoInvent.getEnderecoIP());
            stmt.setDate(2, new Date(dtoInvent.getDataIpIni().getTime()));
            stmt.setInt(3, dtoInvent.getCodMaquina());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    /*public boolean atualizarMaquinaIPHist(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String insert = " UPDATE intranet.maquina_ip_hist "
                      + "    SET cod_maquina = ?, "
                      + "        endereco_ip = ?, "
                      + "        data_ip_ini = Trunc(?) "
                      + "  WHERE cod_maquina = ? "
                      + "    AND data_ip_fim IS NULL ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setString(2, dtoInvent.getEnderecoIP());
            stmt.setDate(3, new Date(dtoInvent.getDataIpIni().getTime()));
            stmt.setInt(4, dtoInvent.getCodMaquina());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }*/
    
    public boolean atualizarMaquinaIPHist(String enderIp) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String insert = " UPDATE intranet.maquina_ip_hist "
                      + "    SET data_ip_fim = Trunc(SYSDATE) "
                      + "  WHERE endereco_ip = ? "
                      + "    AND data_ip_fim IS NULL ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setString(1, enderIp);
            if (stmt.executeUpdate() >= 1) {
                this.con.commit();
                retorno = true;
            } else {
                this.con.rollback();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarMaquinaUsuario(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String update = " UPDATE intranet.maquina_usuario "
                      + "    SET cod_usuario = ?, "
                      + "        data_atribuicao = Trunc(?) "
                      + "  WHERE cod_maquina = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(update);
            stmt.setString(1, dtoInvent.getCodUsuario());
            stmt.setDate(2, new Date(dtoInvent.getDataAtribMaqUsuario().getTime()));
            stmt.setInt(3, dtoInvent.getCodMaquina());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarMaquinaUsuarioHist(String codUsuario) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String insert = " UPDATE intranet.maquina_usuario_hist "
                      + "    SET data_remocao = Trunc(SYSDATE) "
                      + "  WHERE cod_usuario = ? "
                      + "    AND data_remocao IS NULL ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setString(1, codUsuario);
            if (stmt.executeUpdate() >= 1) {
                this.con.commit();
                retorno = true;
            } else {
                this.con.rollback();
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarMaquinaSoftware(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String update = " UPDATE intranet.maquina_software "
                      + "    SET cod_maquina = ?, "
                      + "        data_instalacao = Trunc(?) "
                      + "  WHERE cod_software = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(update);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setDate(2, new Date(dtoInvent.getDataInstSoftware().getTime()));
            stmt.setInt(3, dtoInvent.getCodSoftware());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarMaquinaSoftwareHist(int codSoftware) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String insert = " UPDATE intranet.maquina_software_hist "
                      + "    SET data_remocao = Trunc(SYSDATE) "
                      + "  WHERE cod_software = ? "
                      + "    AND data_remocao IS NULL ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, codSoftware);
            if (stmt.executeUpdate() >= 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarMaquinaAcessorio(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String update = " UPDATE intranet.maquina_acessorio "
                      + "    SET cod_maquina = ?, "
                      + "        data_inventario = Trunc(?) "
                      + "  WHERE cod_acessorio = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(update);
            stmt.setInt(1, dtoInvent.getCodMaquina());
            stmt.setDate(2, new Date(dtoInvent.getDataInventAcessorio().getTime()));
            stmt.setInt(3, dtoInvent.getCodAcessorio());
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean atualizarMaquinaAcessorioHist(int codAcessorio) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String insert = " UPDATE intranet.maquina_acessorio_hist "
                      + "    SET data_remocao = Trunc(SYSDATE) "
                      + "  WHERE cod_acessorio = ? "
                      + "    AND data_remocao IS NULL ";
        
        try {
        
            stmt = this.con.prepareStatement(insert);
            stmt.setInt(1, codAcessorio);
            if (stmt.executeUpdate() >= 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    
    
    
    
    
    
    
    
    public boolean excluirMaquinaIP(int codMaquina) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String delete = " DELETE FROM intranet.maquina_ip "
                      + "  WHERE cod_maquina = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(delete);
            stmt.setInt(1, codMaquina);
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean excluirMaquinaIPHist(int codMaquina) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String delete = " DELETE FROM intranet.maquina_ip_hist "
                      + "  WHERE cod_maquina = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(delete);
            stmt.setInt(1, codMaquina);
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean excluirMaquinaSoftware(int codSoftware) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String delete = " DELETE FROM intranet.maquina_software "
                      + "  WHERE cod_software = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(delete);
            stmt.setInt(1, codSoftware);
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean excluirMaquinaUsuario(int codMaquina) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String delete = " DELETE FROM intranet.maquina_usuario "
                      + "  WHERE cod_maquina = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(delete);
            stmt.setInt(1, codMaquina);
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }
    
    public boolean excluirMaquinaAcessorio(int codAcessorio) throws SQLException{
        boolean retorno = false;
        PreparedStatement stmt = null;
        
        String delete = " DELETE FROM intranet.maquina_acessorio "
                      + "  WHERE cod_acessorio = ? ";
        
        try {
        
            stmt = this.con.prepareStatement(delete);
            stmt.setInt(1, codAcessorio);
            if (stmt.executeUpdate() == 1) {
                this.con.commit();
                retorno = true;
            }
            
        } catch (SQLException e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        } catch (Exception e){
            this.con.rollback();
            e.printStackTrace();
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, e);
        }
        
        stmt.close();
        return retorno;
    }

    
    
    
    
    
    
    
    public InventarioMaquinasSoftwares buscarCadastroMaquina(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codMaquina = 0;
        String Etiqueta = "";
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
            Etiqueta = dtoInvent.getEtiqueta();
        }
        dtoInvent = null;
        
        if (codMaquina > 0 || Etiqueta.length() > 0) {
        
            String sql = " SELECT cod_maquina, " 
                       + "        etiqueta, "
                       + "        tipo_maquina, " 
                       + "        marca, "
                       + "        modelo, "
                       + "        status, "
                       + "        nota_fiscal, " 
                       + "        tam_hd, "
                       + "        memoria_ram, " 
                       + "        data_compra, " 
                       + "        processador, "
                       + "        observacao,"
                       + "        patrimonio "
                       + "   FROM intranet.maquina "
                       + (codMaquina > 0 ? " WHERE cod_maquina = ? " : " WHERE etiqueta = ? ");
            
            try {
                stmt = this.con.prepareStatement(sql);
                if (codMaquina > 0){
                    stmt.setInt(1, codMaquina);
                } else { 
                    stmt.setString(1, Etiqueta);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodMaquina(rs.getInt("cod_maquina"));
                    dtoInvent.setEtiqueta(rs.getString("etiqueta"));
                    dtoInvent.setTipoMaquina(rs.getString("tipo_maquina"));
                    dtoInvent.setMarcaMaquina(rs.getString("marca"));
                    dtoInvent.setModelo(rs.getString("modelo"));
                    dtoInvent.setStatus(rs.getString("status"));
                    dtoInvent.setNfMaquina(rs.getInt("nota_fiscal"));
                    dtoInvent.setTamHd(rs.getString("tam_hd"));
                    dtoInvent.setMemoriaRam(rs.getString("memoria_ram"));
                    dtoInvent.setDataCompraMaquina(rs.getDate("data_compra"));
                    dtoInvent.setProcessador(rs.getString("processador"));
                    dtoInvent.setObsMaquina(rs.getString("observacao"));
                    dtoInvent.setNumPatrimonio(rs.getInt("patrimonio"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroAcessorio(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codAcessorio = 0;
        String numSerie = "";
        
        if (dtoInvent != null){
            codAcessorio = dtoInvent.getCodAcessorio();
            numSerie = dtoInvent.getNumSerie();
        }
        dtoInvent = null;
        
        if (codAcessorio > 0 || numSerie.length() > 0) {
        
            String sql = " SELECT cod_acessorio, " 
                       + "        numero_serie, "
                       + "        tipo_acessorio, " 
                       + "        modelo, "
                       + "        nota_fiscal, "
                       + "        data_compra,"
                       + "        status, "
                       + "        marca,"
                       + "        patrimonio " 
                       + "   FROM intranet.acessorio "
                       + (codAcessorio > 0 ? " WHERE cod_acessorio = ? " : " WHERE numero_serie = ? ");
            
            try {
                stmt = this.con.prepareStatement(sql);
                if (codAcessorio > 0){
                    stmt.setInt(1, codAcessorio);
                } else { 
                    stmt.setString(1, numSerie);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodAcessorio(rs.getInt("cod_acessorio"));
                    dtoInvent.setNumSerie(rs.getString("numero_serie"));
                    dtoInvent.setTipoAcessorio(rs.getString("tipo_acessorio"));
                    dtoInvent.setMarcaAcessorio(rs.getString("marca"));
                    dtoInvent.setModeloAcessorio(rs.getString("modelo"));
                    dtoInvent.setStatusAcessorio(rs.getString("status"));
                    dtoInvent.setNfAcessorio(rs.getInt("nota_fiscal"));
                    dtoInvent.setDataCompraAcessorio(rs.getDate("data_compra"));
                    dtoInvent.setNumPatrimonio(rs.getInt("patrimonio"));
                }
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public void fecharConexao() throws SQLException{
        this.con.close();
    }
    
    public InventarioMaquinasSoftwares buscarCadastroSoftware(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codSoftware = 0;
        String Licenca = "";
        
        if (dtoInvent != null){
            codSoftware = dtoInvent.getCodSoftware();
            Licenca = dtoInvent.getLicSoftware();
        }
        dtoInvent = null;
        
        if (codSoftware > 0 || Licenca.length() > 0) {
        
            String sql = " SELECT cod_software, "
                       + "        descricao, "
                       + "        licenca, "
                       + "        nota_fiscal, "
                       + "        data_compra,"
                       + "        tipo_licenca " 
                       + "   FROM intranet.software "
                       + (codSoftware > 0 ? "  WHERE cod_software = ? " : " WHERE licenca = ? ");
            
            try {
                stmt = this.con.prepareStatement(sql);
                if (codSoftware > 0){
                    stmt.setInt(1, codSoftware);
                } else { 
                    stmt.setString(1, Licenca);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodSoftware(rs.getInt("cod_software"));
                    dtoInvent.setDescSoftware(rs.getString("descricao"));
                    dtoInvent.setLicSoftware(rs.getString("licenca"));
                    dtoInvent.setNfSoftware(rs.getInt("nota_fiscal"));
                    dtoInvent.setDataCompraSoftware(rs.getDate("data_compra"));
                    dtoInvent.setTipoLicenca(rs.getString("tipo_licenca"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroDepartamento(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codDepartamento = 0;
        String descDepartamento = "";
        
        if (dtoInvent != null){
            codDepartamento = dtoInvent.getCodDepartamento();
            descDepartamento = dtoInvent.getDescDepartamento();
            dtoInvent = null;
        }
        
        if (codDepartamento > 0 || descDepartamento.length() > 0) {
        
            String sql = " SELECT cod_departamento, "
                       + "        descricao "
                       + "   FROM intranet.departamento "
                       + (codDepartamento > 0 ? " WHERE cod_departamento = ? " : " WHERE descricao = ? ");
            
            try {
                stmt = this.con.prepareStatement(sql);
                if (codDepartamento > 0){
                    stmt.setInt(1, codDepartamento);
                } else {
                    stmt.setString(1, descDepartamento);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodDepartamento(rs.getInt("cod_departamento"));
                    dtoInvent.setDescDepartamento(rs.getString("descricao"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public List<InventarioMaquinasSoftwares> listarDepartamentos() throws SQLException{
        List<InventarioMaquinasSoftwares> lstDeptos = new LinkedList<InventarioMaquinasSoftwares>();
        InventarioMaquinasSoftwares dtoInvent = new InventarioMaquinasSoftwares();
        PreparedStatement stmt = null;
        
        String sql = " SELECT cod_departamento, "
                   + "        descricao "
                   + "   FROM intranet.departamento "
                   + "  ORDER BY cod_departamento ASC ";

        try {
            stmt = this.con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                dtoInvent = new InventarioMaquinasSoftwares();
                dtoInvent.setCodDepartamento(rs.getInt("cod_departamento"));
                dtoInvent.setDescDepartamento(rs.getString("descricao"));
                lstDeptos.add(dtoInvent);
            }


        } catch (SQLException ex){
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex){
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        stmt.close();
        
        return lstDeptos;
    }
    
    public List<InventarioMaquinasSoftwares> listarAcessorios() throws SQLException{
        List<InventarioMaquinasSoftwares> lstAcess = new LinkedList<InventarioMaquinasSoftwares>();
        InventarioMaquinasSoftwares dtoInvent = new InventarioMaquinasSoftwares();
        PreparedStatement stmt = null;
        
        String sql = " SELECT cod_acessorio, "
                   + "        numero_serie, "
                   + "        tipo_acessorio, "
                   + "        modelo, "
                   + "        nota_fiscal, "
                   + "        data_compra, "
                   + "        status, "
                   + "        marca "
                   + "   FROM intranet.acessorio "
                   + "  WHERE status in ('A','I') "
                   + "  ORDER BY tipo_acessorio, numero_serie ";

        try {
            stmt = this.con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                dtoInvent = new InventarioMaquinasSoftwares();
                dtoInvent.setCodAcessorio(rs.getInt("cod_acessorio"));
                dtoInvent.setNumSerie(rs.getString("numero_serie"));
                dtoInvent.setTipoAcessorio(rs.getString("tipo_acessorio"));
                dtoInvent.setModelo(rs.getString("modelo"));
                dtoInvent.setNfAcessorio(rs.getInt("nota_fiscal"));
                dtoInvent.setDataCompraAcessorio(rs.getDate("data_compra"));
                dtoInvent.setStatusAcessorio(rs.getString("status"));
                dtoInvent.setMarcaAcessorio(rs.getString("marca"));
                lstAcess.add(dtoInvent);
            }


        } catch (SQLException ex){
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex){
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        stmt.close();
        
        return lstAcess;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroUsuarioAD(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        String codUsuario = "";
        
        if (dtoInvent != null){
            codUsuario = dtoInvent.getCodUsuario();
        }
        dtoInvent = null;
        
        if (codUsuario.length() > 0) {
        
            String sql = " SELECT cod_usuario, "
                       + "        nom_usuario "
                       + "   FROM intranet.usuario_ad "
                       + "  WHERE cod_usuario = ? ";
            
            try {
                stmt = this.con.prepareStatement(sql);
                stmt.setString(1, codUsuario);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodUsuario(rs.getString("cod_usuario"));
                    dtoInvent.setNomeUsuario(rs.getString("nom_usuario"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public List<InventarioMaquinasSoftwares> listarUsuariosAD() throws SQLException{
        List<InventarioMaquinasSoftwares> lstUsuarios = new LinkedList<InventarioMaquinasSoftwares>();
        InventarioMaquinasSoftwares dtoInvent = new InventarioMaquinasSoftwares();
        PreparedStatement stmt = null;
        
        String sql = " SELECT cod_usuario, "
                   + "        nom_usuario "
                   + "   FROM intranet.usuario_ad "
                   + "  ORDER BY cod_usuario ASC ";

        try {
            stmt = this.con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                dtoInvent = new InventarioMaquinasSoftwares();
                dtoInvent.setCodUsuario(rs.getString("cod_usuario"));
                dtoInvent.setNomeUsuario(rs.getString("nom_usuario"));
                lstUsuarios.add(dtoInvent);
            }


        } catch (SQLException ex){
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex){
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        stmt.close();
        
        
        return lstUsuarios;
    }
    
    public List<InventarioMaquinasSoftwares> buscarCadastroDeptoUsuario(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        List<InventarioMaquinasSoftwares> lstRetorno = new LinkedList<InventarioMaquinasSoftwares>();
        PreparedStatement stmt = null;
        int codDepartamento = 0;
        String codUsuario = "";
        String sql = "";
        int tipoSelect = 0;
        
        if (dtoInvent != null){
            codDepartamento = dtoInvent.getCodDepartamento();
            codUsuario = dtoInvent.getCodUsuario();
            dtoInvent = null;
        }
        
        if (codDepartamento > 0 && codUsuario.trim().length() > 0) {
        
            sql = " SELECT cod_departamento, "
                + "        cod_usuario "
                + "   FROM intranet.departamento_usuario "
                + "  WHERE cod_departamento = ? "
                + "    AND cod_usuario = ? ";
            
            tipoSelect = 1;
            
        } else {
            
            if (codDepartamento > 0 || codUsuario.length() > 0){
            
                sql = " SELECT cod_departamento, "
                    + "        cod_usuario "
                    + "   FROM intranet.departamento_usuario "
                    + (codDepartamento > 0 ? " WHERE cod_departamento = ? " : "  WHERE cod_usuario = ? ");

                tipoSelect = 2;
                
            }
        }
            
        try {
            stmt = this.con.prepareStatement(sql);
            if (tipoSelect == 1){
                stmt.setInt(1, codDepartamento);
                stmt.setString(2, codUsuario);
            } else if (tipoSelect == 2){
                if (codDepartamento > 0){
                    stmt.setInt(1, codDepartamento);
                } else {
                    stmt.setString(1, codUsuario);
                }
            }
            ResultSet rs = stmt.executeQuery();
            while (rs.next()){
                dtoInvent = new InventarioMaquinasSoftwares();
                dtoInvent.setCodDepartamento(rs.getInt("cod_departamento"));
                dtoInvent.setCodUsuario(rs.getString("cod_usuario"));
                lstRetorno.add(dtoInvent);
            }


        } catch (SQLException ex){
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex){
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        stmt.close();
        
        return lstRetorno;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroMaquinaIP(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codMaquina = 0;
        String enderecoIP = "";
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
            enderecoIP = dtoInvent.getEnderecoIP();
        }
        dtoInvent = null;
        
        if (codMaquina > 0 || enderecoIP.length() > 0) {
        
            String sql = " SELECT cod_maquina, "
                       + "        endereco_ip, "
                       + "        data_atribuicao " 
                       + "   FROM intranet.maquina_ip "
                       + (codMaquina > 0 ? "  WHERE cod_maquina = ? " : " WHERE endereco_ip = ? ");

            try {
                stmt = this.con.prepareStatement(sql);
                if (codMaquina > 0){
                    stmt.setInt(1, codMaquina);
                } else {
                    stmt.setString(1, enderecoIP);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodMaquina(rs.getInt("cod_maquina"));
                    dtoInvent.setEnderecoIP(rs.getString("endereco_ip"));
                    dtoInvent.setDataIpIni(rs.getDate("data_atribuicao"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroEnderecoIPHist(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codMaquina = 0;
        String enderecoIP = "";
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
            enderecoIP = dtoInvent.getEnderecoIP();
            dtoInvent = null;
        }
        
        if (codMaquina > 0 || enderecoIP.length() > 0) {
        
            String sql = " SELECT cod_maquina, "
                       + "        endereco_ip, "
                       + "        data_ip_ini,"
                       + "        data_ip_fim " 
                       + "   FROM intranet.maquina_ip_hist "
                       + (codMaquina > 0 ? " WHERE cod_maquina = ? " : " WHERE endereco_ip = ? ")
                       + "    AND data_ip_fim IS NULL ";

            try {
                stmt = this.con.prepareStatement(sql);
                if (codMaquina > 0){
                    stmt.setInt(1, codMaquina);
                } else {
                    stmt.setString(1, enderecoIP);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodMaquina(rs.getInt("cod_maquina"));
                    dtoInvent.setEnderecoIP(rs.getString("endereco_ip"));
                    dtoInvent.setDataIpIni(rs.getDate("data_ip_ini"));
                    dtoInvent.setDataIpFim(rs.getDate("data_ip_fim"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroMaqSoftware(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codMaquina = 0;
        int codSoftware = 0;
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
            codSoftware = dtoInvent.getCodSoftware();
        }
        dtoInvent = null;
        
        if (codMaquina > 0 || codSoftware > 0) {
        
            String sql = " SELECT cod_maquina, "
                       + "        cod_software, "
                       + "        data_instalacao "
                       + "   FROM intranet.maquina_software "
                       + (codMaquina > 0 ? "  WHERE cod_maquina = ? " : "  WHERE cod_software = ? ");

            try {
                stmt = this.con.prepareStatement(sql);
                if (codMaquina > 0){
                    stmt.setInt(1, codMaquina);
                } else {
                    stmt.setInt(1, codSoftware);
                }
                ResultSet rs = stmt.executeQuery();
                while (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodMaquina(rs.getInt("cod_maquina"));
                    dtoInvent.setCodSoftware(rs.getInt("cod_software"));
                    dtoInvent.setDataInstSoftware(rs.getDate("data_instalacao"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public List<String> listarMaqSoftware(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        List<String> lstRetorno = new LinkedList<String>();
        
        PreparedStatement stmt = null;
        int codMaquina = 0;
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
        }
        dtoInvent = null;
        
        if (codMaquina > 0) {
        
            String sql = " SELECT s.cod_software ||' - '|| s.descricao ||' - '|| s.licenca AS texto "
                       + "   FROM intranet.software s, "
                       + "        intranet.maquina_software ms "
                       + "  WHERE s.cod_software = ms.cod_software "
                       + "    AND ms.cod_maquina = ? "
                       + "  ORDER BY s.cod_software ";

            try {
                stmt = this.con.prepareStatement(sql);
                stmt.setInt(1, codMaquina);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()){
                    lstRetorno.add(rs.getString("texto"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return lstRetorno;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroMaqSoftwareHist(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codMaquina = 0;
        int codSoftware = 0;
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
            codSoftware = dtoInvent.getCodSoftware();
            dtoInvent = null;
        }
        
        if (codMaquina > 0 || codSoftware > 0) {
        
            String sql = " SELECT cod_maquina, "
                       + "        cod_software, "
                       + "        data_instalacao,"
                       + "        data_remocao "
                       + "   FROM intranet.maquina_software_hist "
                       + (codMaquina > 0 ? " WHERE cod_maquina = ? " : " WHERE cod_software = ? ")
                       + "    AND data_remocao IS NULL ";

            try {
                stmt = this.con.prepareStatement(sql);
                if (codMaquina > 0){
                    stmt.setInt(1, codMaquina);
                } else {
                    stmt.setInt(1, codSoftware);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodMaquina(rs.getInt("cod_maquina"));
                    dtoInvent.setCodSoftware(rs.getInt("cod_software"));
                    dtoInvent.setDataInstSoftware(rs.getDate("data_instalacao"));
                    dtoInvent.setDataRemSoftware(rs.getDate("data_remocao"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroMaquinaUsuario(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codMaquina = 0;
        String codUsuario = "";
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
            codUsuario = dtoInvent.getCodUsuario();
            dtoInvent = null;
        }
        
        if (codMaquina > 0 || codUsuario.trim().length() > 0) {
        
            String sql = " SELECT cod_maquina, "
                       + "        cod_usuario, "
                       + "        data_atribuicao "                                                       
                       + "   FROM intranet.maquina_usuario "
                       + ( codMaquina > 0 ? " WHERE cod_maquina = ? " : " WHERE cod_usuario = ? " );

            try {
                stmt = this.con.prepareStatement(sql);
                if (codMaquina > 0){
                    stmt.setInt(1, codMaquina);
                } else {
                    stmt.setString(1, codUsuario);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodMaquina(rs.getInt("cod_maquina"));
                    dtoInvent.setCodUsuario(rs.getString("cod_usuario"));
                    dtoInvent.setDataAtribMaqUsuario(rs.getDate("data_atribuicao"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroMaqUsuarioHist(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codMaquina = 0;
        String codUsuario = "";
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
            codUsuario = dtoInvent.getCodUsuario();
            dtoInvent = null;
        }
        
        if (codMaquina > 0 || codUsuario.trim().length() > 0) {
        
            String sql = " SELECT cod_maquina, "
                       + "        cod_usuario, "
                       + "        data_atribuicao, "
                       + "        data_remocao "                                                       
                       + "   FROM intranet.maquina_usuario_hist "
                       + (codMaquina > 0 ? " WHERE cod_maquina = ? " : " WHERE cod_usuario = ? " )
                       + "    AND data_remocao IS NULL ";

            try {
                stmt = this.con.prepareStatement(sql);
                if (codMaquina > 0){
                    stmt.setInt(1, codMaquina);
                } else {
                    stmt.setString(1, codUsuario);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodMaquina(rs.getInt("cod_maquina"));
                    dtoInvent.setCodUsuario(rs.getString("cod_usuario"));
                    dtoInvent.setDataAtribMaqUsuario(rs.getDate("data_atribuicao"));
                    dtoInvent.setDataRemMaqUsuario(rs.getDate("data_remocao"));
                }
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroMaqAcessorio(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codMaquina = 0;
        int codAcessorio = 0;
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
            codAcessorio = dtoInvent.getCodAcessorio();
            dtoInvent = null;
        }
        
        if (codMaquina > 0 || codAcessorio > 0) {
        
            String sql = " SELECT cod_maquina, "
                       + "        cod_acessorio, "
                       + "        data_inventario "
                       + "   FROM intranet.maquina_acessorio "
                       + ( codMaquina > 0 ? " WHERE cod_maquina = ? " : " WHERE cod_acessorio = ? " );

            try {
                stmt = this.con.prepareStatement(sql);
                if (codMaquina > 0){
                    stmt.setInt(1, codMaquina);
                } else {
                    stmt.setInt(1, codAcessorio);
                }
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodMaquina(rs.getInt("cod_maquina"));
                    dtoInvent.setCodAcessorio(rs.getInt("cod_acessorio"));
                    dtoInvent.setDataInventAcessorio(rs.getDate("data_inventario"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public List<String> listarMaqAcessorio(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        List<String> lstRetorno = new LinkedList<String>();
        
        PreparedStatement stmt = null;
        int codMaquina = 0;
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
        }
        dtoInvent = null;
        
        if (codMaquina > 0) {
        
            String sql = " SELECT a.cod_acessorio ||' - '|| a.tipo_acessorio ||' - '|| a.numero_serie AS texto "
                       + "   FROM intranet.acessorio a, "
                       + "        intranet.maquina_acessorio ma "
                       + "  WHERE a.cod_acessorio = ma.cod_acessorio "
                       + "    AND ma.cod_maquina = ? "
                       + "  ORDER BY a.cod_acessorio ";

            try {
                stmt = this.con.prepareStatement(sql);
                stmt.setInt(1, codMaquina);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()){
                    lstRetorno.add(rs.getString("texto"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return lstRetorno;
    }
    
    public InventarioMaquinasSoftwares buscarCadastroMaqAcessorioHist(InventarioMaquinasSoftwares dtoInvent) throws SQLException{
        PreparedStatement stmt = null;
        int codMaquina = 0;
        int codAcessorio = 0;
        
        if (dtoInvent != null){
            codMaquina = dtoInvent.getCodMaquina();
            codAcessorio = dtoInvent.getCodAcessorio();
            dtoInvent = null;
        }
        
        if (codMaquina > 0 || codAcessorio > 0) {
        
            String sql = " SELECT cod_maquina, "
                       + "        cod_acessorio, "
                       + "        data_inventario,"
                       + "        data_remocao "
                       + "   FROM intranet.maquina_acessorio_hist "
                       + ( codMaquina > 0 ? " WHERE cod_maquina = ? " : " WHERE cod_acessorio = ? " )
                       + "    AND data_remocao IS NULL ";

            try {
                stmt = this.con.prepareStatement(sql);
                stmt.setInt(1, codAcessorio);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()){
                    dtoInvent = new InventarioMaquinasSoftwares();
                    dtoInvent.setCodMaquina(rs.getInt("cod_maquina"));
                    dtoInvent.setCodAcessorio(rs.getInt("cod_acessorio"));
                    dtoInvent.setDataInventAcessorio(rs.getDate("data_inventario"));
                    dtoInvent.setDataRemAcessorio(rs.getDate("data_remocao"));
                }
                
                
            } catch (SQLException ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex){
                Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, ex, "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            stmt.close();
        }
        
        return dtoInvent;
    }
    
    public List<String> getCbxMaquinas(int tipo) {
        List<String> toReturn = new ArrayList<String>();
        String sql = "";
        
        if (tipo == 0){
            sql = " SELECT m.cod_maquina, m.etiqueta "
                + "   FROM intranet.maquina m, "
                + "        intranet.maquina_ip mi, "
                + "        intranet.maquina_acessorio ma, "
                + "        intranet.maquina_software ms, "
                + "        intranet.maquina_usuario mu "
                + "  WHERE m.cod_maquina = mi.cod_maquina(+) "
                + "    AND m.cod_maquina = ma.cod_maquina(+) "
                + "    AND m.cod_maquina = ms.cod_maquina(+) "
                + "    AND m.cod_maquina = mu.cod_maquina(+) "
                + "    AND mi.cod_maquina IS NULL "  
                + "    AND ma.cod_maquina IS NULL "
                + "    AND ms.cod_maquina IS NULL "
                + "    AND mu.cod_maquina IS NULL "
                + "  GROUP BY m.cod_maquina, m.etiqueta "
                + "  ORDER BY m.etiqueta ";
        } else {
            sql = " SELECT m.cod_maquina, m.etiqueta "
                + "   FROM intranet.maquina m, "
                + "        intranet.maquina_ip mi, "
                + "        intranet.maquina_acessorio ma, "
                + "        intranet.maquina_software ms, "
                + "        intranet.maquina_usuario mu "
                + "  WHERE m.cod_maquina = mi.cod_maquina(+) "
                + "    AND m.cod_maquina = ma.cod_maquina(+) "
                + "    AND m.cod_maquina = ms.cod_maquina(+) "
                + "    AND m.cod_maquina = mu.cod_maquina(+) "
                + "    AND NOT (mi.cod_maquina IS NULL AND " 
                + "             ma.cod_maquina IS NULL AND "
                + "             ms.cod_maquina IS NULL AND "
                + "             mu.cod_maquina IS NULL) "
                + "  GROUP BY m.cod_maquina, m.etiqueta "
                + "  ORDER BY m.etiqueta ";
        }
        
        PreparedStatement stmt = null;
        
        try {
            stmt = this.con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getInt("cod_maquina") + " - " + rs.getString("etiqueta"));
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
    
    public List<String> getCbxSoftware() {
        List<String> toReturn = new ArrayList<String>();
        String sql = " SELECT cod_software,licenca,descricao "
                   + " FROM intranet.software "
                   + " ORDER BY descricao ";
        PreparedStatement stmt = null;
        
        try {
            stmt = this.con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getString("cod_software") + " - " + rs.getString("descricao") + " - " + rs.getString("licenca"));
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
    
    public List<String> getCbxUsuario() {
        List<String> toReturn = new ArrayList<String>();
        String sql = " SELECT cod_usuario, nom_usuario "
                   + " FROM intranet.usuario_ad "
                   + " ORDER BY nom_usuario ";
        PreparedStatement stmt = null;
        
        try {
            stmt = this.con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                toReturn.add(rs.getString("cod_usuario") + " - " + rs.getString("nom_usuario") );
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
    
    public String getEtiquetaMaquina(int codMaquina) {
        String toReturn = "";
        String sql = " SELECT etiqueta " 
                   + "   FROM intranet.maquina "
                   + "  WHERE cod_maquina = ? ";
        PreparedStatement stmt = null;
        
        try {
            stmt = this.con.prepareStatement(sql);
            stmt.setInt(1, codMaquina);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                toReturn = rs.getString("etiqueta");
            }
            rs.close();
            stmt.close();
        } catch (SQLException ex) {
            Logger.getLogger(InventarioMaquinasSoftwaresDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
}
