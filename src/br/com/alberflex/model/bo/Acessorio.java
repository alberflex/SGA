/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.InventarioMaquinasSoftwaresDAO;
import br.com.alberflex.model.dto.InventarioMaquinasSoftwares;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author azullo
 */
public class Acessorio extends InventarioTI{
       
    protected int codAcessorio;
    protected String NumSerie;
    protected String tipoAcessorio;
    protected String marcaAcessorio;
    protected String ModeloAcessorio;
    protected String StatusAcessorio;
    protected int NotaFiscalAcessorio;
    protected Date dataCompraAcessorio;
    protected int numPatrimonio;
    private List<InventarioMaquinasSoftwares> lstAcessorios;
    
    public Acessorio(){
        this.dtoConsulta = new InventarioMaquinasSoftwares();
        this.dtoAtualizacao = new InventarioMaquinasSoftwares();
        this.lstAcessorios = new LinkedList<InventarioMaquinasSoftwares>();
    }
    
    @Override
    public void getCadastroAcessorio() {
        if (this.dtoConsulta == null){
            this.dtoConsulta = new InventarioMaquinasSoftwares();
            this.dtoConsulta.setCodAcessorio(this.codAcessorio);
            this.dtoConsulta.setNumSerie(this.NumSerie);
        }
        
        super.getCadastroAcessorio();
        if (this.dtoConsulta != null){
            this.popular();
        } else {
            this.limpar();
        }
    }
    
    public void cadastrarAcessorio(){
        String numSerieSel = this.NumSerie;
        this.getCadastroAcessorio();
        if (this.dtoConsulta != null){
            this.erros += "Acessorio: Acessório já cadastrado.\n"; 
        } else {
            try {
                new InventarioMaquinasSoftwaresDAO().inserirAcessorio(this.dtoAtualizacao);
                this.NumSerie = numSerieSel;
                this.getCadastroAcessorio();
            } catch (SQLException ex) {
                Logger.getLogger(Acessorio.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Acessorio: " + ex + "\n";
            }
        }
    }
    
    public void alterarAcessorio(){
        this.getCadastroAcessorio();
        if (this.dtoConsulta == null){
            this.erros += "Acessorio: Acessório não cadastrado.\n";
        } else {
            try {
                if (new InventarioMaquinasSoftwaresDAO().atualizarAcessorio(this.dtoAtualizacao)){
                    this.getCadastroAcessorio();
                }
            } catch (SQLException ex) {
                Logger.getLogger(Acessorio.class.getName()).log(Level.SEVERE, null, ex);
                this.erros += "Acessorio: " + ex + "\n"; 
            }
        }
    }
    
    @Override
    public void popular() {
        this.codAcessorio = this.dtoConsulta.getCodAcessorio();
        this.NumSerie = this.dtoConsulta.getNumSerie();
        this.tipoAcessorio = this.dtoConsulta.getTipoAcessorio();
        this.ModeloAcessorio = this.dtoConsulta.getModeloAcessorio();
        this.StatusAcessorio = this.dtoConsulta.getStatusAcessorio();
        this.NotaFiscalAcessorio = this.dtoConsulta.getNfAcessorio();
        this.dataCompraAcessorio = this.dtoConsulta.getDataCompraAcessorio();
        this.marcaAcessorio = this.dtoConsulta.getMarcaAcessorio();
        this.numPatrimonio = this.dtoConsulta.getNumPatrimonio();
    }
    
    @Override
    public void limpar(){
        this.codAcessorio = 0;
        this.NumSerie = "";
        this.tipoAcessorio = "";
        this.ModeloAcessorio = "";
        this.StatusAcessorio = "";
        this.NotaFiscalAcessorio = 0;
        this.dataCompraAcessorio = null;
        this.marcaAcessorio = "";
        this.numPatrimonio = 0;
    }
    
    public void getListaAcessorios(){
        this.lstAcessorios.clear();
        try {
            this.lstAcessorios = new InventarioMaquinasSoftwaresDAO().listarAcessorios();
        } catch (SQLException ex) {
            Logger.getLogger(Acessorio.class.getName()).log(Level.SEVERE, null, ex);
            this.erros += "Acessorio: " + ex + "\n";
        }
    }

    public int getCodAcessorio() {
        return codAcessorio;
    }

    public void setCodAcessorio(int codAcessorio) {
        this.codAcessorio = codAcessorio;
        this.dtoAtualizacao.setCodAcessorio(codAcessorio);
        this.dtoConsulta.setCodAcessorio(codAcessorio);
    }

    public String getNumSerie() {
        return NumSerie;
    }

    public void setNumSerie(String NumSerie) {
        this.NumSerie = NumSerie;
        this.dtoAtualizacao.setNumSerie(NumSerie);
        this.dtoConsulta.setNumSerie(NumSerie);
    }

    public String getTipoAcessorio() {
        return tipoAcessorio;
    }

    public void setTipoAcessorio(String tipoAcessorio) {
        this.tipoAcessorio = tipoAcessorio;
        this.dtoAtualizacao.setTipoAcessorio(tipoAcessorio);
    }

    public String getMarcaAcessorio() {
        return marcaAcessorio;
    }

    public void setMarcaAcessorio(String marcaAcessorio) {
        this.marcaAcessorio = marcaAcessorio;
        this.dtoAtualizacao.setMarcaAcessorio(marcaAcessorio);
    }

    public String getModeloAcessorio() {
        return ModeloAcessorio;
    }

    public void setModeloAcessorio(String ModeloAcessorio) {
        this.ModeloAcessorio = ModeloAcessorio;
        this.dtoAtualizacao.setModeloAcessorio(ModeloAcessorio);
    }

    public String getStatusAcessorio() {
        return StatusAcessorio;
    }

    public void setStatusAcessorio(String StatusAcessorio) {
        this.StatusAcessorio = StatusAcessorio;
        this.dtoAtualizacao.setStatusAcessorio(StatusAcessorio);
    }

    public int getNotaFiscalAcessorio() {
        return NotaFiscalAcessorio;
    }

    public void setNotaFiscalAcessorio(int NotaFiscalAcessorio) {
        this.NotaFiscalAcessorio = NotaFiscalAcessorio;
        this.dtoAtualizacao.setNfAcessorio(NotaFiscalAcessorio);
    }

    public Date getDataCompraAcessorio() {
        return dataCompraAcessorio;
    }

    public void setDataCompraAcessorio(Date dataCompraAcessorio) {
        this.dataCompraAcessorio = dataCompraAcessorio;
        this.dtoAtualizacao.setDataCompraAcessorio(dataCompraAcessorio);
    }

    public int getNumPatrimonio() {
        return numPatrimonio;
    }

    public void setNumPatrimonio(int numPatrimonio) {
        this.numPatrimonio = numPatrimonio;
        this.dtoAtualizacao.setNumPatrimonio(numPatrimonio);
    }

    public List<InventarioMaquinasSoftwares> getLstAcessorios() {
        return lstAcessorios;
    }

}
