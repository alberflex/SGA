/*
 * tblPedidoEntrega.java
 *
 * Created on 17 de Agosto de 2006, 09:05
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import sistema.Database;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblPedidoEntrega extends Tabela {
    
    /** Creates a new instance of tblPedidoEntrega */
    public tblPedidoEntrega() {
        setTabelas("logix.pedidos p, logix.ped_itens i, logix.alb_pedido_entrega e, logix.clientes c, logix.item it");
        setCampos(new String[]{"p.num_pedido", "e.dat_entrega", "i.prz_entrega", "c.nom_cliente"});
        setTipos(new String[]{INTEGER, TIMESTAMP, TIMESTAMP, STRING});
        setWhereFix("p.cod_empresa = i.cod_empresa and " +                
                "p.num_pedido = i.num_pedido and " +
                "i.cod_empresa = it.cod_empresa and " +
                "i.cod_item = it.cod_item and " +
                "p.cod_empresa = e.cod_empresa (+) and " +
                "p.num_pedido = e.num_pedido (+) and " +
                "p.cod_cliente = c.cod_cliente and " +
                "i.qtd_pecas_solic - i.qtd_pecas_atend - i.qtd_pecas_cancel > 0");
        setGroupby("p.num_pedido, e.dat_entrega, i.prz_entrega, c.nom_cliente");
    }
    
    public void Filtar( int num_pedido, String codEmpresa ) {
        this.setWhere("p.cod_empresa = ? and p.num_pedido = ?");
        
        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);
        paramPed.add(num_pedido);
        
        this.setParam(paramPed);
    }

    public void Filtar(String codEmpresa, int de_pedido, int ate_pedido ) {
        this.setWhere("p.cod_empresa = ? and p.num_pedido between ? and ?");
        
        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);
        paramPed.add(de_pedido);
        paramPed.add(ate_pedido);
        
        this.setParam(paramPed);
    }
    
    public void Filtrar(String codEmpresa, String de_data, String ate_data ) {
        this.setWhere("p.cod_empresa = ? and i.prz_entrega between ? and ?");
        
        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);
        paramPed.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(de_data,"dd/MM/yyy")));
        paramPed.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(ate_data,"dd/MM/yyy")));
        
        this.setParam(paramPed);
    }

    public void FiltrarEmissaoPedido(String codEmpresa, String de_data, String ate_data ) {
        this.setWhere("p.cod_empresa = ? and p.dat_pedido between ? and ?");

        List paramPed = new ArrayList();
        paramPed.add(codEmpresa);
        paramPed.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(de_data, "dd/MM/yyy")));
        paramPed.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(ate_data, "dd/MM/yyy")));

        this.setParam(paramPed);
    }

    public void setEntrega(String codEmpresa, int num_pedido, String data_dd_mm_yyyy, boolean permissaoIncluir) {
        
        // Atribui data nova a variável ctrlData
        Data ctrlData = new Data();
        ctrlData.setData( (new Data()).getDateSQL(data_dd_mm_yyyy, "dd/mm/yyyy").getTime() );
        
        // Atribui data limite do pedido a variável datalimite
        Data datalimite = new Data();
        datalimite.setData( (new tblPedidosItens()).getDataLimite(num_pedido, codEmpresa) );
        
        // N�o permite alterar caso data de entrega seja superior a data limite
        if (!permissaoIncluir) {
            if ( ctrlData.getTrunc() > datalimite.getTrunc() ) {
                JOptionPane.showMessageDialog(null, "Atenção!!!\n\nA data de entrega prevista para o pedido " + num_pedido + "\né superior a data limite permitida.", "Estouro de Data Limite", JOptionPane.WARNING_MESSAGE);
            }
        }
        
        // <-- Inicio: Processo de Atualização de data de carregamento -->
        Tabela tblPedItens = new Tabela();
        tblPedItens.setTabelas("logix.ped_itens");
        tblPedItens.setCampos(new String[]{ "prz_entrega"});
        tblPedItens.setTipos(new String[]{TIMESTAMP});
        
        List param = new ArrayList();
        param.add(codEmpresa);
        param.add(num_pedido);
        
        tblPedItens.setWhere("cod_empresa = ? and num_pedido = ?");
        tblPedItens.setParam(param);
        
        if (tblPedItens.Buscar()) {
            
            boolean ok = false;
            boolean diasPrz = false;
            boolean email = false;
            String justificativa = "";
            
            // Atribui��o de datas �s vari�veis do sistema
            Timestamp dtaanterior = tblPedItens.getTimestamp("prz_entrega");                                     
            Data dtHoje = new Data();
            Data przQuinzeDias = new Data();
            przQuinzeDias.setData(przQuinzeDias.getSomaDias(przQuinzeDias.getDate(), 15));
            Data przCarregamentoAtual = new Data();
            przCarregamentoAtual.setData(dtaanterior);
            
            // Instancia objetos de log e aviso de e-mail
            tblAlbAvisoMail avisoMail = new tblAlbAvisoMail();
            tblEntregaLog log = new tblEntregaLog();
            
            // Busca email do representante, n�mero do pedido do representante e nome do cliente
            List param2 = new ArrayList();
           // param2.add(codEmpresa);
            param2.add(num_pedido);
            Tabela tblPedRepres = new Tabela();
            tblPedRepres.setTabelas("logix.pedidos p, logix.representante r, logix.fornecedor f, logix.fornec_compl fc, logix.clientes c");
            tblPedRepres.setWhereFix("p.cod_repres = r.cod_repres and r.num_cgc = f.num_cgc_cpf and f.cod_fornecedor = fc.cod_fornecedor and p.cod_cliente = c.cod_cliente");            
            tblPedRepres.setCampos(new String[] {"nvl(fc.e_mail, '') as e_mail" , "p.num_pedido_repres", "c.nom_cliente"});
            tblPedRepres.setTipos(new String[] {STRING, STRING, STRING});            
            tblPedRepres.setWhere("cod_empresa = '01' and num_pedido = ?");
            tblPedRepres.setParam(param2);                                    
            email = tblPedRepres.Buscar();
            String eMailRepres = "";
            String numPedidoRepres = "";
            String nomCliente = "";
            if (email){
                 eMailRepres = tblPedRepres.getString("e_mail");
                 numPedidoRepres = tblPedRepres.getString("num_pedido_repres");
                 nomCliente = tblPedRepres.getString("nom_cliente");
            }


            // Prepara tabela para atualiza��o
            tblPedItens.Clear();
            param.clear();
            //param.add(codEmpresa);
            //param.add(num_pedido);
            param.add((new Data()).getDate2Timestamp((new Data()).getDateSQL(data_dd_mm_yyyy, "dd/MM/yyyy")));
            param.add(num_pedido);
            tblPedItens.setParam(param);
            tblPedItens.setWhere("cod_empresa = '01' and num_pedido = ?");
            tblPedItens.setAutoCommit(false);
            
            tblPedItens.setDEBUG(true);
            
            // Se prazo de carregamento atual do pedido estiver dentro do prazo de 15 dias  
            if (przCarregamentoAtual.getTrunc() >= dtHoje.getTrunc() && przCarregamentoAtual.getTrunc() <= przQuinzeDias.getTrunc()) {
                // Solicita justificativa do usu�rio
                //justificativa = JOptionPane.showInputDialog(null, "Voc� est� tentando alterar o prazo de carregamento do pedido " + num_pedido + " \ndo dia " + przCarregamentoAtual.getDia() + "/" + (przCarregamentoAtual.getMes() + 1) + "/" + przCarregamentoAtual.getAno() + " para o dia " + data_dd_mm_yyyy + ", por�m esse pedido \nse encontra dentro do prazo de quinze dias. \nInsira uma justificativa:", "Altera��o de Prazo de Carregamento", JOptionPane.QUESTION_MESSAGE);
                //if (!justificativa.equals(null) && justificativa.length() > 0) {
                    justificativa = "Programa��o da Produ��o.";
                    diasPrz = true;   
                    ok = true;
                //} else {
               //   diasPrz = false;
               //     ok = false;
              //  }
            } else {
                ok = true;
                diasPrz = false;
            }
            
            // <!-- Inicio Altera o prazo de carregamento -->                                            
            if (ok) {
                // Atualiza Prazo
                if (tblPedItens.Update() > 0) {                    
                    log.setLog(codEmpresa, num_pedido, dtaanterior, data_dd_mm_yyyy, "PRODUCAO");
                    tblPedItens.commit();                    
                    if (diasPrz) {
                        avisoMail.incluirLogCarregamento(num_pedido, dtaanterior, data_dd_mm_yyyy, justificativa);
                    //    if (eMailRepres.length() > 2) {
                   //        avisoMail.incluirLogCarregamentoRepres(num_pedido, dtaanterior, data_dd_mm_yyyy, justificativa, eMailRepres, numPedidoRepres, nomCliente);
                   //     }
                    } else {
                        avisoMail.incluirLogCarregamento(num_pedido, dtaanterior, data_dd_mm_yyyy, "");
                    }
                } else {
                    tblPedItens.rollback();
                    JOptionPane.showMessageDialog(null, "Erro ao gravar data de entrega", "ERRO!", JOptionPane.ERROR_MESSAGE);
                }                        

             }             
            // <!-- Fim Altera o prazo de carregamento --> 
            
        } else {
            JOptionPane.showMessageDialog(null, "N�o foram encontrados registros de Itens do Pedido " + num_pedido + "!", "ERRO!", JOptionPane.ERROR_MESSAGE);
        }        
        // <-- Fim: Processo de Atualiza��o de data de carregamento -->
        
    }

}