/*
 * tblEntregaLog.java
 *
 * Created on 22 de Agosto de 2006, 11:33
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblAlbAvisoMail extends Tabela {
    
    /** Creates a new instance of tblEntregaLog */
    public tblAlbAvisoMail() {
        setTabelas("logix.alb_aviso_mail");
        setCampos(new String[]{"dat_registro", "sistema", "remetente", "destinatario", "assunto", "mensagem"});
        setTipos(new String[]{TIMESTAMP, STRING, STRING, STRING, STRING, STRING});
    }

    public void incluir(String remetente, String destinatario, String assunto, String mensagem) {

        Timestamp datAtual = new Timestamp((new Date()).getTime());
        
        List param = new ArrayList();
        param.add(datAtual);
        param.add("SGA");
        param.add(remetente);
        param.add(destinatario);
        param.add(assunto);
        param.add(mensagem);

        tblAlbAvisoMail tmpTab = new tblAlbAvisoMail();
        tmpTab.setParam(param);
        tmpTab.setAutoCommit(false);

        if ( tmpTab.Insert() == 1 ) {
            tmpTab.commit();
        } else {
            tmpTab.rollback();
        }

    }
    
    // Inclui registro de carregamento na alb_aviso_mail para representante 
    public void incluirLogCarregamentoRepres(int pNumPedido, Timestamp pDatAnterior, String pDatNova, String pJustificativa, String pEMailDestino, String pNumPedRepres, String pNomCliente) {
        
        List param = new ArrayList();        
        String eMailOrigem = "";
        String mensagem = "";                
        Data datAnterior = new Data();
        Data datNova = new Data();
        String eMailAssunto = "ALTERACAO PRAZO CARREGAMENTO DIARIO";
        String sistema = "SGA";
        Timestamp datAtual = new Timestamp((new Date()).getTime());
        
        datAnterior.setData(pDatAnterior);
        datNova.setData((new Data()).getDateSQL(pDatNova, "dd/MM/yyyy"));                
        
        eMailOrigem = "vendas@alberflex.com.br";//manter
        mensagem =  "<html>" +
                    "<BODY>" +
                    "<b>Pedido:</b> " + pNumPedido + "<br>" +
                    "<b>Pedido Repres:</b> " + pNumPedRepres + "<br>" +
                    "<b>Cliente:</b> " + pNomCliente + "<br>" +
                    "<b>Data anterior:</b> " + datAnterior.getDia() + "/" + (datAnterior.getMes() + 1) + "/" + datAnterior.getAno() + "<br>" +
                    "<b>Nova data:</b> " + datNova.getDia() + "/" + (datNova.getMes() + 1) + "/" + datNova.getAno() + "<br>";                                                
        if (pJustificativa.length() > 1) {
            mensagem += "Justificativa: " + pJustificativa + "<br>";
        }
        mensagem += "</BODY>" +
                    "</html>";                            
                       
        param.add(datAtual);
        param.add(sistema);
        param.add(eMailOrigem);
        param.add(pEMailDestino);
        param.add(eMailAssunto);
        param.add(mensagem);                
        
        tblAlbAvisoMail tmpTab = new tblAlbAvisoMail();
        tmpTab.setParam(param);
        tmpTab.setAutoCommit(false);
        
        if ( tmpTab.Insert() == 1 ) {
            tmpTab.commit();
        } else {
            tmpTab.rollback();
        }
        
    }
    
    // Inclui registro na alb_aviso_mail para colaboradores
    public void incluirLogCarregamento(int pNumPedido, Timestamp pDatAnterior, String pDatNova, String pJustificativa) {
        
        List param = new ArrayList();        
        String eMailOrigem = "";
        String mensagem = "";                
        Data datAnterior = new Data();
        Data datNova = new Data();
        String eMailDestino = "sistemas@alberflex.ind.br";//logix_carregamento@alberflex.com.br
        String sistema = "SGA";
        Timestamp datAtual = new Timestamp((new Date()).getTime());
        
        datAnterior.setData(pDatAnterior);
        datNova.setData((new Data()).getDateSQL(pDatNova, "dd/MM/yyyy"));
                        
        eMailOrigem = "oracle@alberflex.ind.br";//oracle@alberflex.com.br
        mensagem = "O pedido " + pNumPedido + " teve prazo de entrega alterado de " + datAnterior.getDia() + "/" + (datAnterior.getMes() + 1) + "/" + datAnterior.getAno() + " para " + datNova.getDia() + "/" + (datNova.getMes() + 1) + "/" + datNova.getAno() + " por " + sysVariaveis.getUser() + ". ";
        if (pJustificativa.length() > 1) {
            mensagem += "Justificativa: " + pJustificativa;
        }                                 
                       
        param.add(datAtual);
        param.add(sistema);
        param.add(eMailOrigem);
        param.add(eMailDestino);
        param.add("ALTERACAO PRAZO CARREGAMENTO DIARIO");
        param.add(mensagem);                
        
        tblAlbAvisoMail tmpTab = new tblAlbAvisoMail();
        tmpTab.setParam(param);
        tmpTab.setAutoCommit(false);
        
        if ( tmpTab.Insert() == 1 ) {
            tmpTab.commit();
        } else {
            tmpTab.rollback();
        }
    }
}
