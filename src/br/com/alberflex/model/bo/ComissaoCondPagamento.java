/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import API.sysVariaveis;
import br.com.alberflex.model.dto.AlbComisCndPgto;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 * Comissões condições de pagamento
 * @author Israel Murat Corrêa
 * @since 16/03/2019
 * @version 1.0
 */
public class ComissaoCondPagamento extends CondicaoPagamento {
    
    private BigDecimal percentAtual;
    private BigDecimal percentNovo;
    private boolean pendenteAprovacao;
    private String pendencias;
    private String usuSolicitante;
    private String tipoProcesso;
    private String tipoProcessoAprov;
    private String motivo;
    private boolean processado;
    private List<AlbComisCndPgto> listaAprovacoes;
    private String descProcesso;
    private String mensagemErros;
    
    public void buscarPercentualComissao(){
        
        AlbComisCndPgto dtoComis = (AlbComisCndPgto) super.daoCond.getAlbComisCndPgto(super.getCodCondPagto());
        this.percentAtual = null;

        if (dtoComis != null) {
            this.percentAtual = dtoComis.getPercentual();
        }
        
    }
    
    public void aprovar(){
        
        boolean status = false;
        this.mensagemErros = "";
        
        try {
            
            super.getConexaoBanco().setAutoCommit(false);
            this.buscarAprovacaoPendente();
            
            if (this.isPendenteAprovacao()) {
            
                status = this.definirVersaoAtual();
                
                if (status) {
                
                    switch (this.tipoProcessoAprov) {
                        case "I":
                            status = super.daoCond.inserirAlbComisCndPgto(super.getConexaoBanco(), super.getCodCondPagto(), this.percentNovo);
                            break;
                        case "A":
                            status = super.daoCond.atualizarPercComissao(super.getConexaoBanco(), super.getCodCondPagto(), this.percentNovo);
                            break;
                        case "E":
                            status = super.daoCond.excluirAlbComisCndPgto(super.getConexaoBanco(), super.getCodCondPagto());
                            break;
                        default:
                            status = false;
                            break;
                    }

                    if (status) {
                        status = super.daoCond.atualizarComissaoAprov(super.getConexaoBanco(), super.getCodCondPagto(), BigDecimal.ZERO, "", true);
                    }
                
                }
            
            }
            
            if (status) {
                super.getConexaoBanco().commit();
            } else {
                super.getConexaoBanco().rollback();
            }
            super.getConexaoBanco().setAutoCommit(true);
            
        } catch (SQLException ex) {
            status = false;
            Logger.getLogger(ComissaoCondPagamento.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        if (!status) {
            this.mensagemErros += "Cond. Pagamento " + super.getCodCondPagto() + ": Erro ao aprovar.\n";
        }
        
    }
    
    public void incluirParaAprovacao() {
        
        boolean status = false;
        if (this.validarDados()) {
            
            String Msg = "";
            
            if (this.tipoProcesso.equals("I") || this.tipoProcesso.equals("A")) {
                
                this.buscarAprovacaoPendente();
                
                if (this.isPendenteAprovacao()){
                    
                    if (this.tipoProcessoAprov.equals("I") || this.tipoProcessoAprov.equals("A")) {
                        if (sysVariaveis.getUser().equals(this.usuSolicitante) || this.permissaoEspecial()) {
                            Object[] options = {"Sim", "N\343o"};
                            if (JOptionPane.showOptionDialog(super.getCompon(), "Cond. Pagto já tem percentual de comissão pendente de aprovação.\n"
                                    + "Deseja alterar?", "ATENÇÃO!", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null, options, options[0]) == 0) {
                                status = super.daoCond.atualizarComissaoAprov(super.getConexaoBanco(), super.getCodCondPagto(), 
                                        this.percentNovo, this.motivo, false);
                            }
                        } else {
                            Msg += "Já existe uma solicitação feita pelo usuário " + this.usuSolicitante + " pendente de aprovação.\n"
                                 + "Apenas o próprio usuário ou um gestor pode alterar!"    ;
                        }
                    } else {
                        Msg += "Já existe outro processo pendente de aprovação para esta cond. pagamento, não permitido incluir outro processo!";
                    }
                    
                } else {
                    status = super.daoCond.inserirComissaoAprov(super.getConexaoBanco(), super.getCodCondPagto(), this.tipoProcesso, 
                            this.percentNovo, this.motivo);
                }
            }
            
            if (status) {
                JOptionPane.showMessageDialog(super.getCompon(), "Incluído para aprovação!", "Sucesso!", JOptionPane.INFORMATION_MESSAGE);
            } else {
                if (Msg.isEmpty()) {
                    JOptionPane.showMessageDialog(super.getCompon(), "Erro ao incluir para aprovação!", "Erro!", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(super.getCompon(), Msg, "Erro!", JOptionPane.ERROR_MESSAGE);
                }
            }
            
        }
        this.processado = status;
        
    }
    
    public void incluirExclusaoParaAprovacao(){
        
        boolean status = false;
        
        if (this.validarDados()) {
            
            this.buscarAprovacaoPendente();
            String Msg = "";

            if (this.isPendenteAprovacao()) {
                Msg += "Cond. Pagto. possui percentual de comissão pendente de aprovação, não permitido excluir.";
            } else {
                status = super.daoCond.inserirComissaoAprov(super.getConexaoBanco(), super.getCodCondPagto(), this.tipoProcesso, 
                        this.percentAtual, this.motivo);
            }

            if (status) {
                JOptionPane.showMessageDialog(super.getCompon(), "Incluído processo de exclusão para aprovação!", 
                        "Sucesso!", JOptionPane.INFORMATION_MESSAGE);
            } else {
                if (Msg.isEmpty()) {
                    JOptionPane.showMessageDialog(super.getCompon(), "Erro ao excluir!", "Erro!", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(super.getCompon(), Msg, "Erro!", JOptionPane.ERROR_MESSAGE);
                }
            }
        
        }
        this.processado = status;
        
    }
    
    public void excluirPendenteAprovacao(){
        boolean status = false;
        this.buscarAprovacaoPendente();
        if (this.isPendenteAprovacao()) {
            if (sysVariaveis.getUser().equals(this.usuSolicitante) || this.permissaoEspecial()) {
                status = super.daoCond.excluirAlbComisCndPgtoAprov(super.getConexaoBanco(), this.getCodCondPagto(), false, false);
                if (status) {
                    JOptionPane.showMessageDialog(super.getCompon(), "Exclusão efetuada com sucesso!", "Sucesso!", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(super.getCompon(), "Erro ao excluir!", "Erro!", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(super.getCompon(), "Apenas o usuário solicitante " + this.usuSolicitante + " "
                        + "ou um gestor pode excluir esta solicitação!", "Erro!", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(super.getCompon(), "Não há percentual pendente de aprovação para esta cond. pgto.!", "Erro!", 
                    JOptionPane.ERROR_MESSAGE);
        }
        this.processado = status; 
    }
    
    public void buscarAprovacaoPendente(){
        
        if (this.tipoProcesso == null || this.tipoProcesso.isEmpty()) {
            this.tipoProcesso = "C";
        }
        
        AlbComisCndPgto dtoComisCond = (AlbComisCndPgto) super.daoCond.getAlbComisCndPgtoAprov(super.getCodCondPagto(), false, false, false);
        if (dtoComisCond instanceof AlbComisCndPgto) {
            this.usuSolicitante = dtoComisCond.getUsuarioSolicitante();
            this.tipoProcessoAprov = dtoComisCond.getTipoProcesso();
            this.pendenteAprovacao = true;
            if (this.tipoProcessoAprov.equals("E")) {
                this.pendencias = "Cond. Pgto. " + super.getCodCondPagto() + " está com aprovação de exclusão pendente!";
            } else {
                this.pendencias = "Cond. Pgto. " + super.getCodCondPagto() + " está com aprovação pendente!";
            }
            if (this.tipoProcesso.equals("C")) {
                this.percentNovo = dtoComisCond.getPercentual();
                this.motivo = dtoComisCond.getMotivo();
            }
        } else {
            this.usuSolicitante = "";
            this.tipoProcessoAprov = "";
            this.pendenteAprovacao = false;
            this.pendencias = "";
            if (this.tipoProcesso.equals("C")) {
                this.percentNovo = null;
                this.motivo = "";
            }
        }
        
    }
    
    public void listarAprovacaoPendente(){
        this.listaAprovacoes = (List<AlbComisCndPgto>) super.daoCond.getAlbComisCndPgtoAprov(0, false, false, true);
        this.pendenteAprovacao = (this.listaAprovacoes.size() > 0);
    }
    
    public void DescreverProcessos() {
        switch (this.tipoProcesso) {
            case "I":
                this.descProcesso = "Inclusão";
                break;
            case "A":
                this.descProcesso = "Alteração";
                break;
            case "E":
                this.descProcesso = "Exclusão";
                break;
            default:
                this.descProcesso = "";
                break;
        }
    }
    
    private boolean definirVersaoAtual(){
        boolean status = false;
        List<AlbComisCndPgto> lstDados = (List<AlbComisCndPgto>) super.daoCond.getAlbComisCndPgtoAprov(super.getCodCondPagto(), true, true, true);
        
        if (lstDados != null) {
            int contReg = lstDados.size();
            if (contReg > 0) {
                status = super.daoCond.atualizarVersaoAprov(super.getConexaoBanco(), super.getCodCondPagto(), contReg);
            } else {
                status = true;
            }
        }
        
        return status;
    }
    
    private boolean validarDados(){
        
        boolean Validado;
        String Msg = "";
        
        if (!this.tipoProcesso.equals("E") && this.percentNovo == null) {
            Msg += "---> Percentual deve ser informado.\n";
        }
        if (this.motivo == null || this.motivo.isEmpty()) {
            Msg += "---> Campo MOTIVO deve ser preenchido.\n";
        } else {
            if (this.motivo.length() > 200){
                Msg += "---> Campo MOTIVO deve ter no máximo 200 caracteres.\n";
            }
        }
        
        if (Msg.isEmpty()) {
            Validado = true;
        } else {
            Validado = false;
            JOptionPane.showMessageDialog(super.getCompon(), "Erro na validação, por favor verificar o(s) motivo(s) abaixo:\n"
                    + Msg, "Erro de validação!", JOptionPane.ERROR_MESSAGE);
        }
        
        return Validado;
        
    }
    
    private boolean permissaoEspecial() {
        
        // Permissão de aprovação SVEN001.
        boolean Permissao = (sysVariaveis.getUserGrant("COMISAPROVA") > 1);
        return Permissao;
        
    }

    public BigDecimal getPercentAtual() {
        return percentAtual;
    }

    public void setPercentAtual(BigDecimal percentAtual) {
        this.percentAtual = percentAtual;
    }

    public BigDecimal getPercentNovo() {
        return percentNovo;
    }

    public void setPercentNovo(BigDecimal percentNovo) {
        this.percentNovo = percentNovo;
    }

    public boolean isPendenteAprovacao() {
        return pendenteAprovacao;
    }

    public void setPendenteAprovacao(boolean pendenteAprovacao) {
        this.pendenteAprovacao = pendenteAprovacao;
    }

    public String getPendencias() {
        return pendencias;
    }

    public void setPendencias(String pendencias) {
        this.pendencias = pendencias;
    }

    public String getTipoProcesso() {
        return tipoProcesso;
    }

    public void setTipoProcesso(String tipoProcesso) {
        this.tipoProcesso = tipoProcesso;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public boolean isProcessado() {
        return processado;
    }

    public List<AlbComisCndPgto> getListaAprovacoes() {
        return listaAprovacoes;
    }

    public String getDescProcesso() {
        return descProcesso;
    }

    public String getUsuSolicitante() {
        return usuSolicitante;
    }

    public String getTipoProcessoAprov() {
        return tipoProcessoAprov;
    }

    public String getMensagemErros() {
        return mensagemErros;
    }
    
}