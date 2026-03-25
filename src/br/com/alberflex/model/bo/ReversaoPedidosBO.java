/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AlbComisAlteraDAO;
import br.com.alberflex.model.dao.AlbComisCalculoDAO;
import br.com.alberflex.model.dao.AlbComisControleDAO;
import br.com.alberflex.model.dao.PedDuplicataDAO;
import br.com.alberflex.model.dao.AlbReversaoPedidosDAO;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AlbComisAltera;
import br.com.alberflex.model.dto.AlbComisCalculo;
import br.com.alberflex.model.dto.AlbComisControle;
import br.com.alberflex.model.dto.PedDuplicata;
import br.com.alberflex.model.dto.AlbReversaoPedidos;
import br.com.alberflex.util.Data;
import java.awt.Component;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 * @author icorrea
 * @since 13/01/2020
 * @version 1.0
 */
public class ReversaoPedidosBO {
    
    private AlbReversaoPedidos reversPed;
    private AlbReversaoPedidos reversPedCons; // utilizado para consultas
    private final AlbReversaoPedidosDAO daoReversPed = new AlbReversaoPedidosDAO();
    private final Connection con = DataBase.getConexao();
    private String erros = "";
    private Component gui;
    private boolean processado;
    public static final String TIPO_REVERSAO_1 = "CARREGAMENTO";
    public static final String TIPO_REVERSAO_2 = "ROTEIRO_CALCULO";
    public static final String TIPO_REVERSAO_3 = "COMISSAO_FIXADA";
    private List<AlbReversaoPedidos> listaReversoes;
    
    public void consultar() {
        if (validarDados("C")) {
            try {
                reversPedCons = daoReversPed.getReversaoPedidos(reversPed);
                /*if (reversPedCons == null) {
                    erros += " - Pedido não encontrado!\n";
                }*/
            } catch (IOException | ClassNotFoundException | SQLException ex) {
                erros += " - Erro ao buscar dados: " + ex.getMessage() + "\n";
                Logger.getLogger(ReversaoPedidosBO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    public void incluir() {
        this.processado = false;
        if (this.validarDados("I")) {
            if (this.validarPedido("I")) {
                try {
                    con.setAutoCommit(false);
                    if (daoReversPed.atualizarVersaoAtual(con, reversPed)) {
                        reversPed.setNumVersao(reversPedCons.getNumVersao() + 1);
                        reversPed.setUsuSolic(sysVariaveis.getUser());
                        reversPed.setDatSolic(Data.getDataHoraBanco());
                        if (daoReversPed.inserirReversaoPedidos(con, reversPed)) {
                            con.commit();
                            this.processado = true;
                        } else {
                            erros += " - Erro ao incluir!\n";
                            con.rollback();
                        }
                    } else {
                        erros += " - Erro ao atualizar histórico!\n";
                        con.rollback();
                    }
                } catch (SQLException ex) {
                    erros += " - Erro ao incluir: " + ex.getMessage() + "\n";
                    Logger.getLogger(ReversaoPedidosBO.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
    public void alterar(AlbReversaoPedidos revPedCamposChave) {
        this.processado = false;
        if (this.validarDados("A")) {
            if (this.validarPedido("A")) {
                try {
                    con.setAutoCommit(false);
                    reversPed.setUsuSolic(sysVariaveis.getUser());
                    reversPed.setDatSolic(Data.getDataHoraBanco());
                    revPedCamposChave.setVersaoAtual("S");
                    if (daoReversPed.atualizarReversaoPedidos(con, revPedCamposChave, reversPed)) {
                        con.commit();
                        this.processado = true;
                    } else {
                        con.rollback();
                        erros += "Reversão do pedido não encontrada ou já foi aprovada!\n";
                    }
                } catch (SQLException ex) {
                    erros += " - Erro ao atualizar!\n";
                    Logger.getLogger(ReversaoPedidosBO.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
    public void excluir() {
        this.processado = false;
        if (this.validarDados("E")) {
            try {
                con.setAutoCommit(false);
                if (daoReversPed.excluirReversaoPedidos(con, reversPed)) {
                    con.commit();
                    this.processado = true;
                } else {
                    con.rollback();
                    erros += "Reversão do pedido não encontrada ou já foi aprovada!\n";
                }
            } catch (SQLException ex) {
                erros += " - Erro ao excluir: " + ex.getMessage() + "\n";
                Logger.getLogger(ReversaoPedidosBO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
    public void aprovar() {
        
        this.processado = false;
        
        if (reversPed instanceof AlbReversaoPedidos) {
            
            try {
                con.setAutoCommit(false);
                boolean prosseguir;
                
                // Verifica se o pedido tem comissão aprovada
                AlbComisControle c = new AlbComisControle();
                c.setCodEmpresa(reversPed.getCodEmpresa());
                c.setNumPedido(reversPed.getNumPedido());
                c.setVersaoAtual("S");
                ComisControleBO boComisControle = new ComisControleBO(c);
                if (boComisControle.isPedidoComisAprovada()) {
                    erros += " - Reversão " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                            + " - " + reversPed.getOperCalculo() + ": Pedido tem comissão aprovada, "
                            + "primeiro precisa solicitar a reversão ao Financeiro!\n";
                } else {
                    erros += boComisControle.getErros();
                }
                
                prosseguir = (erros.trim().isEmpty());
                
                if (prosseguir) {
                
                    prosseguir = false;
                    switch (reversPed.getTipoReversao()) {

                        case TIPO_REVERSAO_1:
                            if (reversPed.getComisControle() != null) {
                                if (new AlbComisControleDAO().reverterCarregamento(con, reversPed.getComisControle())) {
                                    prosseguir = true;
                                } else {
                                    con.rollback();
                                    erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                                            + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, " 
                                            + "erro ao reverter aprovação do carregamento!\n";
                                }
                            } else {
                                erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                                        + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, "
                                        + "dados não encontrados!\n";
                            }
                            break;

                        case TIPO_REVERSAO_2:

                            if (reversPed.getComisCalculo() != null) {

                                AlbComisCalculoDAO daoComisCalculo = new AlbComisCalculoDAO();

                                // Salva histórico.
                                if (daoComisCalculo.inserirAlbComisCalculoHist(con, reversPed.getComisCalculo())) {

                                    // Processa a reversão
                                    if (daoComisCalculo.excluirAlbComisCalculo(con, reversPed.getComisCalculo())) {
                                        prosseguir = true;
                                        reversPed.setLog("Historico salvo na tabela ALB_COMIS_CALCULO_HIST");
                                    } else {
                                        con.rollback();
                                        erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                                                + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, " 
                                                + "erro ao reverter aprovação do roteiro de cálculo!\n";
                                    }

                                } else {
                                    con.rollback();
                                    erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                                                + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, " 
                                                + "erro ao salvar histórico do roteiro de cálculo!\n";
                                }

                            } else {
                                erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                                        + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, "
                                        + "dados não encontrados!\n";
                            }
                            break;

                        case TIPO_REVERSAO_3:

                            if (reversPed.getComisAltera() != null) {

                                AlbComisAlteraDAO daoComisAltera = new AlbComisAlteraDAO();

                                // Salva histórico.
                                if (daoComisAltera.inserirAlbComisAlteraHist(con, reversPed.getComisAltera())) {

                                    // Processa a reversão
                                    if (daoComisAltera.excluirAlbComisAltera(con, reversPed.getComisAltera())) {
                                        prosseguir = true;
                                        reversPed.setLog("Historico salvo na tabela ALB_COMIS_ALTERA_HIST");
                                    } else {
                                        con.rollback();
                                        erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                                                + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, " 
                                                + "erro ao reverter aprovação da comissão fixada!\n";
                                    }

                                } else {
                                    con.rollback();
                                    erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                                                + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, " 
                                                + "erro ao salvar histórico da comissão fixada!\n";
                                }

                            } else {
                                erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                                        + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, " 
                                        + "dados não encontrados!\n";
                            }
                            break;

                        default:
                            break;

                    }
                
                }
                
                // Se processo de reversão efetuado com sucesso, aprova a reversão. 
                if (prosseguir) {
                    reversPed.setAprovado("S");
                    reversPed.setUsuAprov(sysVariaveis.getUser());
                    reversPed.setDatAprov(Data.getDataHoraBanco());
                    if (daoReversPed.aprovacaoReversao(con, reversPed)) {
                        this.processado = true;
                        con.commit();
                    } else {
                        con.rollback();
                        erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                                + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, "
                                + "erro na aprovação da reversão!\n";
                    }
                }
                
            } catch (SQLException ex) {
                erros += " - " + reversPed.getNumPedido() + " - " + reversPed.getTipoReversao() 
                        + " - " + reversPed.getOperCalculo() + ": Aprovação de reversão abortada, "
                        + "erro(s) ao aprovar: " + ex.getMessage() + "\n";
                Logger.getLogger(ReversaoPedidosBO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
    }
    
    private boolean validarPedido(String processo) {
        
        erros = "";
        boolean validado = false;
        
        if (reversPed instanceof AlbReversaoPedidos) {
            
            try {
                
                this.consultar();
                if (reversPedCons instanceof AlbReversaoPedidos) {
                    // Validar aprovação da reversão
                    switch (processo) {
                        case "I":
                            if (reversPedCons.getAprovado() == null) {
                                erros += " - Pedido já possui solicitação de reversão aguardando aprovação!\n";
                            }
                            break;
                        case "A":
                        case "E":
                            if (reversPedCons.getAprovado() != null) {
                                erros += " - Solicitação de reversão já passou pelo processo de aprovação!\n";
                            }
                            break;
                        default:
                            break;
                    }
                } else {
                    // Primeira inclusão, inicializa num_versao
                    reversPedCons = new AlbReversaoPedidos();
                    reversPedCons.setNumVersao(0);
                }
                
                if (erros.trim().isEmpty()) { 
                
                    // Verifica se o pedido tem duplicata.
                    List<PedDuplicata> lstPedDuplic = this.buscarDuplicatas();
                    boolean prosseguir = false;
                    if (lstPedDuplic.isEmpty()) {
                        prosseguir = true;
                    } else {
                        if (JOptionPane.showConfirmDialog(gui, "Pedido tem duplicata no financeiro, deseja prosseguir com a reversão?", 
                                "Atenção", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == 0) {
                            prosseguir = true;
                        }
                    }

                    if (prosseguir) {

                        AlbComisControle comisControle = new AlbComisControle();
                        comisControle.setCodEmpresa(reversPed.getCodEmpresa());
                        comisControle.setNumPedido(reversPed.getNumPedido());
                        comisControle.setVersaoAtual("S");
                        
                        // Verifica se o pedido tem comissão aprovada
                        ComisControleBO boComisControle = new ComisControleBO(comisControle);
                        if (boComisControle.isPedidoComisAprovada()) {
                            erros += " - Pedido tem comissão aprovada, "
                                        + "primeiro precisa solicitar a reversão ao Financeiro!\n";
                        } else {
                            erros += boComisControle.getErros();
                        }

                        switch (reversPed.getTipoReversao()) {
                            
                            case TIPO_REVERSAO_1:
                                
                                if (comisControle instanceof AlbComisControle) {
                                    
                                    // Verifica se o pedido está com o processo da expedição aprovado.
                                    comisControle = new AlbComisControleDAO().getAlbComisControle(comisControle);
                                    if (comisControle.getAprovaExped() != null 
                                            && comisControle.getUsuAprovaExped() != null 
                                            && comisControle.getDataAprovaExped() != null) {
                                        validado = erros.trim().isEmpty();
                                    } else {
                                        erros += " - Pedido não está com o processo de expedição aprovado!\n";
                                    }
                                    
                                } else {
                                    erros += " - Pedido não tem comissão calculada!\n";
                                }
                                break;
                                
                            case TIPO_REVERSAO_2:    
                                
                                AlbComisCalculo c = new AlbComisCalculo();
                                c.setCodEmpresa(reversPed.getCodEmpresa());
                                c.setNumPedido(reversPed.getNumPedido());
                                c.setCodOperac(reversPed.getOperCalculo());
                                
                                c = new AlbComisCalculoDAO().getAlbComisCalculo(c);
                                if (c instanceof AlbComisCalculo) {
                                    if (c.getAprovador() != null && c.getDatAprov() != null) {
                                        validado = erros.trim().isEmpty();
                                    } else {
                                        erros += " - Pedido não está aprovado no Roteiro de cálculo (SVEN009)!\n";
                                    }
                                } else {
                                    erros += " - Pedido não foi processado no Roteiro de cálculo (SVEN009)!\n";
                                }
                                break;
                                
                            case TIPO_REVERSAO_3:
                                
                                AlbComisAltera a = new AlbComisAltera();
                                a.setCodEmpresa(reversPed.getCodEmpresa());
                                a.setNumPedido(reversPed.getNumPedido());
                                a.setNumNf(0);
                                
                                a = new AlbComisAlteraDAO().getAlbComisAltera(a);
                                if (a instanceof AlbComisAltera) {
                                    if (a.getSituacao().equals("A")) {
                                        validado = erros.trim().isEmpty();
                                    } else {
                                        erros += " - Pedido não tem comissão fixada aprovada (SVEN012)!\n";
                                    }
                                } else {
                                    erros += " - Pedido não tem comissão fixada (SVEN012)!\n";
                                }
                                break;
                                
                            default:
                                break;
                                
                        }

                    }
                
                }
                
            } catch (ClassNotFoundException | IOException | SQLException ex) {
                erros += " - Erro ao buscar dados: " + ex.getMessage() + "\n";
                Logger.getLogger(ReversaoPedidosBO.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        } else {
            erros += " - Erro ao validar pedido!\n";
        }
        
        return validado;
        
    }
    
    private boolean validarDados(String processo) {
        
        boolean validado;
        erros = "";
        
        // Valida num. pedido.
        try{
            Integer.parseInt(reversPed.getNumPedido());
        } catch(NumberFormatException ex) {
            erros += " - Número do pedido inválido!\n";
            Logger.getLogger(ReversaoPedidosBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        // Valida tipo reversão
        if (reversPed.getTipoReversao().trim().isEmpty()) {
            erros += " - Tipo de reversão deve ser selecionado!\n";
        }
        
        // Valida operação de cálculo.
        if (reversPed.getOperCalculo() == null || reversPed.getOperCalculo().isEmpty()) {
            erros += " - Uma operação deve ser selecionada!\n";
        }
        
        if (processo.equals("I") || processo.equals("A")) {
            
            // Valida preenchimento do motivo.
            if (reversPed.getMotivo().trim().isEmpty()) {
                erros += " - Motivo deve ser preenchido!\n";
            }
            if (reversPed.getMotivo().trim().length() > 200) {
                erros += " - Motivo deve ter no máximo 200 caracteres!\n";
            }
            
        }
        
        validado = (erros.trim().isEmpty());
        return validado;
        
    }
    
    public void listarPendenteAprovacao() {
        
        try {
            listaReversoes = daoReversPed.getReversaoPedidosAprovacao(reversPed);
            
            if (listaReversoes.size() > 0) {
                
                for (AlbReversaoPedidos r : listaReversoes) {
                    
                    // Busca duplicatas do pedido
                    reversPed.setCodEmpresa(r.getCodEmpresa());
                    reversPed.setNumPedido(r.getNumPedido());
                    r.setListPedDuplicata(this.buscarDuplicatas());
                    
                    //Busca dados da reversão
                    switch (r.getTipoReversao()) {
                        case TIPO_REVERSAO_1:
                            AlbComisControle comisControle = new AlbComisControle();
                            comisControle.setCodEmpresa(r.getCodEmpresa());
                            comisControle.setNumPedido(r.getNumPedido());
                            comisControle.setVersaoAtual("S");
                            comisControle = new AlbComisControleDAO().getAlbComisControle(comisControle);
                            if (comisControle instanceof AlbComisControle) {
                                r.setComisControle(comisControle);
                            }
                            break;
                        case TIPO_REVERSAO_2:
                            AlbComisCalculo comisCalculo = new AlbComisCalculo();
                            comisCalculo.setCodEmpresa(r.getCodEmpresa());
                            comisCalculo.setNumPedido(r.getNumPedido());
                            comisCalculo.setCodOperac(r.getOperCalculo());
                            comisCalculo = new AlbComisCalculoDAO().getAlbComisCalculo(comisCalculo);
                            if (comisCalculo instanceof AlbComisCalculo) {
                                r.setComisCalculo(comisCalculo);
                            }
                            break;
                        case TIPO_REVERSAO_3:
                            AlbComisAltera comisAltera = new AlbComisAltera();
                            comisAltera.setCodEmpresa(r.getCodEmpresa());
                            comisAltera.setNumPedido(r.getNumPedido());
                            comisAltera = new AlbComisAlteraDAO().getAlbComisAltera(comisAltera);
                            if (comisAltera instanceof AlbComisAltera) {
                                r.setComisAltera(comisAltera);
                            }
                            break;
                        default:
                            break;    
                    }
                    
                }
            } else {
                erros += " - Dados não encontrados!\n";
            }
        } catch (IOException | ClassNotFoundException | SQLException ex) {
            erros += " - Erro ao buscar dados! " + ex.getMessage() + "\n";
            Logger.getLogger(ReversaoPedidosBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    private List<PedDuplicata> buscarDuplicatas() {
        List<PedDuplicata> lstPedDuplic = new LinkedList<>();
        PedDuplicata pedDuplict = new PedDuplicata();
        pedDuplict.setCodEmpresa(reversPed.getCodEmpresa());
        pedDuplict.setNumPedido(reversPed.getNumPedido());
        try {
            lstPedDuplic = new PedDuplicataDAO().getPedDuplicata(pedDuplict);
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            erros += " - Erro ao buscar dados: " + ex.getMessage() + "\n";
            Logger.getLogger(ReversaoPedidosBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lstPedDuplic;
    }

    public AlbReversaoPedidos getReversPedCons() {
        return reversPedCons;
    }

    public void setReversPed(AlbReversaoPedidos reversPed) {
        this.reversPed = reversPed;
        // Insere dados automaticamente
        if (this.reversPed.getCodEmpresa() == null || this.reversPed.getCodEmpresa().isEmpty()) {
            this.reversPed.setCodEmpresa(sysVariaveis.getCodEmpresa());
        }
        if (this.reversPed.getVersaoAtual() == null || this.reversPed.getVersaoAtual().isEmpty()) {
            this.reversPed.setVersaoAtual("S");
        }
    }

    public String getErros() {
        return erros;
    }

    public void setGui(Component gui) {
        this.gui = gui;
    }

    public boolean isProcessado() {
        return processado;
    }

    public List<AlbReversaoPedidos> getListaReversoes() {
        return listaReversoes;
    }
    
}
