/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import br.com.alberflex.model.dto.PedidoAta;
import javax.swing.JOptionPane;

/**
 * Atas de pedidos
 * @author Israel Murat Corrêa
 * @version 1.0
 * @since  09/05/2019
 */
public class PedidoVendaAta extends PedidoVenda {
    
    private String numeroAta;
    private String texto;
    private boolean processado;
    private String msg;
    
    public void consultar() {
        
        this.processado = false;
        PedidoAta dtoPedAta = super.getDaoPedido().getAlbPedidoAta(this.numeroAta);
        if (dtoPedAta instanceof PedidoAta) {
            this.texto = dtoPedAta.getTexto();
            this.processado = true;
        } else {
            this.msg = "Número de ata não cadastrado!";
        }
        
    }
    
    public void cadastrar() {
        
        this.processado = false;
        boolean validado = this.validar("I");
        if (validado) {
            this.processado = super.getDaoPedido().inserirAlbPedidoAta(super.getConexaoBanco(), this.numeroAta, this.texto);
            if (this.processado) {
                JOptionPane.showMessageDialog(super.getCompon(), "Cadastro efetuado com sucesso!", "Sucesso!", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(super.getCompon(), "Erro ao cadastrar!", "Erro!", JOptionPane.ERROR_MESSAGE);
            }
        }
        
    }
    
    public void alterar() {
        
        this.processado = false;
        boolean validado = this.validar("A");
        if (validado) {
            this.processado = super.getDaoPedido().atualizarAlbPedidoAta(super.getConexaoBanco(), this.numeroAta, this.texto);
            if (this.processado) {
                JOptionPane.showMessageDialog(super.getCompon(), "Alteração efetuada com sucesso!", "Sucesso!", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(super.getCompon(), "Erro ao atualizar!", "Erro!", JOptionPane.ERROR_MESSAGE);
            }
        }
        
    }
    
    public void excluir() {
        
        this.processado = false;
        Object[] options = {"Sim", "N\343o"};
        
        if (JOptionPane.showOptionDialog(super.getCompon(), "Confirma a exclusão?", "ATENÇÃO!", JOptionPane.YES_NO_OPTION, 
                JOptionPane.WARNING_MESSAGE, null, options, options[0]) == 0) {
            
            this.processado = super.getDaoPedido().excluirAlbPedidoAta(super.getConexaoBanco(), this.numeroAta);
            if (this.processado) {
                JOptionPane.showMessageDialog(super.getCompon(), "Exclusão efetuada com sucesso!", "Sucesso!", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(super.getCompon(), "Erro ao excluir!", "Erro!", JOptionPane.ERROR_MESSAGE);
            }
            
        } else {
            this.processado = true;
        }
        
    }
    
    private boolean validar(String tipoProcesso) {
        
        boolean validado = false;
        String msgErro = "";
        
        if (this.texto.isEmpty()) {
            msgErro += "---> Informação da ata deve ser preenchida!\n";
        } else {
            if (this.texto.length() > 4000) {
                msgErro += "---> Informação da ata deve ter no máximo 4000 caracteres!\n";
            }
        }
        
        switch (tipoProcesso) {
            case "I":
                if (this.numeroAta.isEmpty()) {
                    msgErro += "---> Número da ata deve ser informado!\n";
                } else {
                    this.consultar();
                    if (this.processado) { 
                        msgErro += "---> Número da ata já está cadastrado!\n";
                    }
                }
                break;
            default:
                break;
        }
        
        if (msgErro.isEmpty()) {
            validado = true;
        } else {
            JOptionPane.showMessageDialog(super.getCompon(), "Erro de validação:\n" + msgErro, "Erro!", JOptionPane.ERROR_MESSAGE);
        }
        
        return validado;
        
    }

    public String getNumeroAta() {
        return numeroAta;
    }

    public void setNumeroAta(String numeroAta) {
        this.numeroAta = numeroAta;
    }

    public String getTexto() {
        return texto;
    }
    
    public void setTexto(String texto) {
        this.texto = texto;
    }

    public boolean isProcessado() {
        return processado;
    }

    public String getMsg() {
        return msg;
    }
    
}
