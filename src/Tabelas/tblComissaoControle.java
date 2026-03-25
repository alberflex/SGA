/*
 * tblComissaoControle.java
 *
 * Created on 23 de Junho de 2006, 08:23
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.Comissao;
import API.sysVariaveis;
import br.com.alberflex.model.dao.PedidoDAO;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblComissaoControle extends Tabela {
    
    /** Creates a new instance of tblComissaoControle */
    public tblComissaoControle() {
            setTabelas("logix.alb_comis_controle c, logix.alb_comis_ctrl_itens i");
        
        setCampos(new String[] { "c.cod_empresa",
            "c.num_pedido",
            "c.cod_usuario",
            "c.data",
            "c.num_versao",
            "c.versao_atual",
            "c.vr_tab_mercadoria",
            "c.vr_tab_cnd_pgto",
            "c.vr_tab_desc_icms",
            "c.vr_tab_frete",
            "c.vr_ped_venda",
            "c.vr_ped_ipi",
            "c.over",
            "c.indice",
            "c.frete_SP",
            "c.frete_fora",
            "c.comissao",
            "c.situacao",
            "c.aprovado",
            "c.rev_fin_user",
            "c.rev_fin_data",
            "c.rev_com_user",
            "c.rev_com_data",
            "c.cod_repres1",
            "c.cod_repres2",
            "c.cod_repres3",
            "c.com_repres1",
            "c.com_repres2",
            "c.com_repres3",
            "i.num_sequencia",
            "i.cod_item",
            "i.cod_grade",
            "i.qtd",
            "i.vr_venda",
            "i.vr_tabela",
            "i.perc_ipi"
        } );
        
        setTipos( new String[] { STRING,
            INTEGER,
            STRING,
            TIMESTAMP,
            INTEGER,
            STRING,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            STRING,
            STRING,
            STRING,
            TIMESTAMP,
            STRING,
            TIMESTAMP,
            INTEGER,
            INTEGER,
            INTEGER,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            INTEGER,
            STRING,
            STRING,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL,
            BIGDECIMAL
        });
        
        setWhereFix("c.cod_empresa = i.cod_empresa and c.num_pedido = i.num_pedido and c.num_versao = i.num_versao");
        
        setOrder("c.num_pedido, i.num_sequencia");
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public void setSemItem(boolean opcao) {
        
        if ( opcao ) {
            setTabelas("logix.alb_comis_controle c");

            setCampos(new String[] { 
                "c.cod_empresa",
                "c.num_pedido",
                "c.cod_usuario",
                "c.data",
                "c.num_versao",
                "c.versao_atual",
                "c.vr_tab_mercadoria",
                "c.vr_tab_cnd_pgto",
                "c.vr_tab_desc_icms",
                "c.vr_tab_frete",
                "c.vr_ped_venda",
                "c.vr_ped_ipi",
                "c.over",
                "c.indice",
                "c.frete_SP",
                "c.frete_fora",
                "c.comissao",
                "c.situacao",
                "c.aprovado",
                "c.rev_fin_user",
                "c.rev_fin_data",
                "c.rev_com_user",
                "c.rev_com_data",
                "c.cod_repres1",
                "c.cod_repres2",
                "c.cod_repres3",
                "c.com_repres1",
                "c.com_repres2",
                "c.com_repres3"
            } );

            setTipos( new String[] { 
                STRING,
                INTEGER,
                STRING,
                TIMESTAMP,
                INTEGER,
                STRING,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                STRING,
                STRING,
                STRING,
                TIMESTAMP,
                STRING,
                TIMESTAMP,
                INTEGER,
                INTEGER,
                INTEGER,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL
            });

            setWhereFix(null);

            setOrder("c.num_pedido");
            
        } else {
            setTabelas("logix.alb_comis_controle c, logix.alb_comis_ctrl_itens i");

            setCampos(new String[] { "c.cod_empresa",
                "c.num_pedido",
                "c.cod_usuario",
                "c.data",
                "c.num_versao",
                "c.versao_atual",
                "c.vr_tab_mercadoria",
                "c.vr_tab_cnd_pgto",
                "c.vr_tab_desc_icms",
                "c.vr_tab_frete",
                "c.vr_ped_venda",
                "c.vr_ped_ipi",
                "c.over",
                "c.indice",
                "c.frete_SP",
                "c.frete_fora",
                "c.comissao",
                "c.situacao",
                "c.aprovado",
                "c.rev_fin_user",
                "c.rev_fin_data",
                "c.rev_com_user",
                "c.rev_com_data",
                "c.cod_repres1",
                "c.cod_repres2",
                "c.cod_repres3",
                "c.com_repres1",
                "c.com_repres2",
                "c.com_repres3",
                "i.num_sequencia",
                "i.cod_item",
                "i.cod_grade",
                "i.qtd",
                "i.vr_venda",
                "i.vr_tabela",
                "i.perc_ipi"
            } );

            setTipos( new String[] { STRING,
                INTEGER,
                STRING,
                TIMESTAMP,
                INTEGER,
                STRING,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                STRING,
                STRING,
                STRING,
                TIMESTAMP,
                STRING,
                TIMESTAMP,
                INTEGER,
                INTEGER,
                INTEGER,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                INTEGER,
                STRING,
                STRING,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL,
                BIGDECIMAL
            });

            setWhereFix("c.cod_empresa = i.cod_empresa and c.num_pedido = i.num_pedido and c.num_versao = i.num_versao");

            setOrder("c.num_pedido, i.num_sequencia");
        }
        
    }
    
    public boolean getCalculado( int numpedido, String codEmpresa ) {
        
       tblComissaoControle ctrl = new tblComissaoControle();
       List ctrlparam = new ArrayList();
       ctrlparam.add(codEmpresa);
       ctrlparam.add(numpedido);
       
       ctrl.setWhere("c.cod_empresa = ? and c.num_pedido = ? and versao_atual = 'S' and c.aprovado = 'S'");
       ctrl.setParam(ctrlparam);
       
       return ctrl.Buscar();
    }
    
    public boolean getAprovadoComer( int numpedido, String codEmpresa ) {
        
       tblComissaoControle ctrl = new tblComissaoControle();
       List ctrlparam = new ArrayList();
       ctrlparam.add(codEmpresa);
       ctrlparam.add(numpedido);
       
       ctrl.setWhere("c.cod_empresa = ? and c.num_pedido = ? and versao_atual = 'S' and c.aprovado = 'S' and c.rev_fin_user is null");
       ctrl.setParam(ctrlparam);
       
       return ctrl.Buscar();
    }
        
    public boolean getAprovadoFinanc(int numpedido, String codEmpresa) {
        
        tblComissaoControle ctrl = new tblComissaoControle();
        List ctrlparam = new ArrayList();
        ctrlparam.add(numpedido);
        ctrlparam.add(codEmpresa);
        ctrl.setWhere("c.num_pedido = ? and c.cod_empresa = ? and versao_atual = 'S' and c.aprovado = 'S' and c.aprova_financ = 'S'");
        ctrl.setParam(ctrlparam);
        
        return ctrl.Buscar();
        
    }

    public boolean getAprovadoExped(int numpedido, String codEmpresa) {
       
        tblComissaoControle ctrl = new tblComissaoControle();
        List ctrlparam = new ArrayList();
        ctrlparam.add(codEmpresa);
        ctrlparam.add(numpedido);
       
        ctrl.setWhere("c.cod_empresa = ? and c.num_pedido = ? and c.aprovado = 'S' and c.aprova_financ = 'S' and c.aprova_exped = 'S'");
        ctrl.setParam(ctrlparam);
       
        return ctrl.Buscar();
        
    }
    
    public String getSituacao( int numpedido, String codEmpresa ) {
        
       tblComissaoControle ctrl = new tblComissaoControle();
       ctrl.setSemItem(true);
       
       List ctrlparam = new ArrayList();
       ctrlparam.add(codEmpresa);
       ctrlparam.add(numpedido);
       
       ctrl.setWhere("c.cod_empresa = ? and c.num_pedido = ? and c.versao_atual = 'S'");
       ctrl.setParam(ctrlparam);
       
       if ( ctrl.Buscar() ) {
           return ctrl.getString("situacao");    
       } else {
           return null;
       }
    }

    public boolean comissaoZero( int numpedido, String codEmpresa ) {
       
        boolean eZero;
        
        tblComissaoControle ctrl = new tblComissaoControle();
        ctrl.setSemItem(true);

        List ctrlparam = new ArrayList();
        ctrlparam.add(codEmpresa);
        ctrlparam.add(numpedido);
        ctrl.setWhere("c.cod_empresa = ? and c.num_pedido = ? and c.versao_atual = 'S' and nvl(c.comissao, 0) <> 0");
        ctrl.setParam(ctrlparam);

        ctrl.Buscar();

        if (ctrl.getRows() > 0) {
            eZero = false;
        } else {
            eZero = true;
        }

        return eZero;
    }
    
    public void Filtrar( int numpedido, String codEmpresa ) {
        List ctrlparam = new ArrayList();
        ctrlparam.add(codEmpresa);
        ctrlparam.add(numpedido);
       
        this.setWhere("c.cod_empresa = ? and c.num_pedido = ? and c.versao_atual = 'S'");
        this.setParam(ctrlparam);
    }
    
    public void FiltrarAberto( int numpedido, String codEmpresa ) {
        List ctrlparam = new ArrayList();
        ctrlparam.add(codEmpresa);
        ctrlparam.add(numpedido);
       
        this.setWhere("c.cod_empresa = ? and c.num_pedido = ? and c.versao_atual = 'S' and aprovado = 'N'");
        this.setParam(ctrlparam);
    }
    
    public void setAprovado(int numpedido, String usuario, String codEmpresa) throws SQLException, ClassNotFoundException, IOException {

        // Nao permite liberar se o pedido estiver bloqueado.         
        br.com.alberflex.model.dto.Pedido ped = new br.com.alberflex.model.dto.Pedido();
        PedidoDAO pedDAO = new PedidoDAO();
        ped.setCodEmpresa(codEmpresa);
        ped.setNumPedido(Integer.toString(numpedido));

        if (!pedDAO.isBloqueado(ped)) {

            Comissao comis = new Comissao();
            String sitcomis = comis.getConsistencia(numpedido, codEmpresa);

            tblComissaoControle ctrl = new tblComissaoControle();
            ctrl.setTabelas("logix.alb_comis_controle");
            ctrl.setCampos(new String[]{"aprovado","cod_usuario", "data"});
            ctrl.setTipos(new String[]{STRING, STRING, TIMESTAMP});

            tblComissaoControle lerComis = new tblComissaoControle();
            lerComis.setSemItem(true);
            lerComis.Filtrar(numpedido, codEmpresa);
            if ( lerComis.Buscar() ) {
               tblPedidosItens lgxPed = new tblPedidosItens();
                if ( !sitcomis.equals("ok") ) {
                    JOptionPane.showMessageDialog(null,sitcomis);
                } else {
                   if ( !lgxPed.setComissao(numpedido, lerComis.getBigDecimal("com_repres1"), codEmpresa) ) {
                       JOptionPane.showMessageDialog(null,"Não foi possível aprovar o pedido " + numpedido + ".\nFavor verificar divergências.");
                   } else {
                       lgxPed.Clear();
                       lgxPed.Filtrar(numpedido, codEmpresa);
                       lgxPed.Buscar();
                       if ( lgxPed.getInt("cod_repres_adic") > 0 ) {
                           tblComisCompl lgxCompl = new tblComisCompl();
                           if ( !lgxCompl.setComissao(numpedido, codEmpresa, lerComis.getBigDecimal("com_repres2"), lerComis.getInt("cod_repres3"), lerComis.getBigDecimal("com_repres3")) ) {
                               JOptionPane.showMessageDialog(null,"Não foi possível aprovar o pedido " + numpedido + ".\nFavor verificar divergências.");
                           } else {
                               List ctrlparam = new ArrayList();
                               ctrlparam.add("S");
                               ctrlparam.add(usuario);
                               ctrlparam.add( (new Data()).getDate2Timestamp(new Date())  );
                               ctrlparam.add(codEmpresa);
                               ctrlparam.add(numpedido);

                               ctrl.setWhere("cod_empresa = ? and num_pedido = ? and versao_atual = 'S' and situacao = 'OK'");
                               ctrl.setParam(ctrlparam);

                               ctrl.setAutoCommit(false);
                               if ( ctrl.Update() == 1 ) {
                                   ctrl.commit();
                               } else {
                                   JOptionPane.showMessageDialog(null, "Não foi possível aprovar o pedido " + numpedido + ".\nFavor verificar divergências.");
                                   ctrl.rollback();
                               }
                               ctrl.setAutoCommit(true);
                           }
                       } else {
                           List ctrlparam = new ArrayList();
                           ctrlparam.add("S");
                           ctrlparam.add(usuario);
                           ctrlparam.add( (new Data()).getDate2Timestamp(new Date())  );
                           ctrlparam.add(codEmpresa);
                           ctrlparam.add(numpedido);

                           ctrl.setWhere("cod_empresa = ? and num_pedido = ? and versao_atual = 'S' and situacao = 'OK'");
                           ctrl.setParam(ctrlparam);

                           ctrl.setAutoCommit(false);
                           if ( ctrl.Update() == 1 ) {
                               ctrl.commit();
                           } else {
                               JOptionPane.showMessageDialog(null, "Não foi possível aprovar o pedido " + numpedido + ".\nFavor verificar divergências.");
                               ctrl.rollback();
                           }
                           ctrl.setAutoCommit(true);
                       }
                   }
                }

            } else {
               JOptionPane.showMessageDialog(null, "Não foi possível aprovar o pedido " + numpedido + ".\nFavor verificar divergências.");
            }

        } else {

            // Ira mostrar se bloqueado, usuario que bloqueou e observacoes.
            JOptionPane.showMessageDialog(null, "Pedido " + ped.getNumPedido() + " não pode ser aprovado pois foi bloqueado por " + pedDAO.getUsuarioBloqueio(ped) + " devido ao motivo: " + pedDAO.getMotivoBloqueio(ped).trim());
        }
    }
    
    public void setAprovadoFinanc( int numpedido, String usuario, String codEmpresa ) {
        
        // Seta os valores para aprova_financ, dat_aprova_financ, usu_aprova_financ 
        
        tblComissaoControle ctrl = new tblComissaoControle();
        ctrl.setTabelas("logix.alb_comis_controle");
        ctrl.setCampos(new String[]{"aprova_financ", "usu_aprova_financ", "dat_aprova_financ"});
        ctrl.setTipos(new String[]{STRING, STRING, TIMESTAMP});
        
        List ctrlparam = new ArrayList();
        ctrlparam.add("S");
        ctrlparam.add(usuario);
        ctrlparam.add( (new Data()).getDate2Timestamp(new Date())  );
        ctrlparam.add(codEmpresa);
        ctrlparam.add(numpedido);

        ctrl.setWhere("cod_empresa = ? and num_pedido = ? and versao_atual = 'S' and situacao = 'OK'");
        ctrl.setParam(ctrlparam);

        ctrl.setAutoCommit(false);
        if ( ctrl.Update() == 1 ) {
            ctrl.commit();
        } else {
            JOptionPane.showMessageDialog(null, "Não foi possível aprovar o pedido " + numpedido + ".\nFavor verificar divergências.");
            ctrl.rollback();
        }
        ctrl.setAutoCommit(true);   
 
    }
    
    public void setAprovadoExped(int numPedido, String usuario, JCheckBox componente, String codEmpresa) throws SQLException, IOException, ClassNotFoundException {

        boolean embaladoTotal;
        boolean aprovadoComercial;
        boolean aprovadoFinanceiro;
        boolean bloqueado;

        // Só aprova se pedido está liberado e 100% apontado
        br.com.alberflex.model.dto.Pedido p = new br.com.alberflex.model.dto.Pedido();
        p.setNumPedido(Integer.toString(numPedido));
        p.setCodEmpresa(codEmpresa);
        PedidoDAO pdao = new PedidoDAO();

        embaladoTotal = pdao.isEmbaladoMontagem(p);
        aprovadoComercial = pdao.isAprovadoComercial(p);
        aprovadoFinanceiro = pdao.isAprovadoFinanceiro(p);
        bloqueado = pdao.isBloqueado(p);

        //embaladoTotal &&
        if ( embaladoTotal && aprovadoComercial && aprovadoFinanceiro && !bloqueado) {

            // Seta os valores para aprova_exped, dat_aprova_exped, usu_aprova_exped
            tblComissaoControle ctrl = new tblComissaoControle();
            ctrl.setTabelas("logix.alb_comis_controle");
            ctrl.setCampos(new String[]{"aprova_exped", "usu_aprova_exped", "dat_aprova_exped"});
            ctrl.setTipos(new String[]{STRING, STRING, TIMESTAMP});

            List ctrlparam = new ArrayList();
            ctrlparam.add("S");
            ctrlparam.add(usuario);
            ctrlparam.add( (new Data()).getDate2Timestamp(new Date())  );
            ctrlparam.add(codEmpresa);
            ctrlparam.add(numPedido);

            ctrl.setWhere("cod_empresa = ? and num_pedido = ? and versao_atual = 'S' and situacao = 'OK' and aprovado = 'S' and aprova_financ = 'S'");
            ctrl.setParam(ctrlparam);

            ctrl.setAutoCommit(false);
            if ( ctrl.Update() == 1 ) {
                ctrl.commit();
                componente.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(null, "O pedido " + numPedido + " deve ser aprovado pelo Financeiro antes de ser aprovado pela Expedição!.");
                ctrl.rollback();
            }
            ctrl.setAutoCommit(true);            

        } else {
            
            // Informa ao usuário sobre a divergência com o pedido
            String mensagem = "Foram encontradas divergências com o pedido " + numPedido + ": \n";

            //if (!embaladoTotal) mensagem += " não embalado\n";
            if (!embaladoTotal) mensagem += " não embalado\n";
            if (!aprovadoComercial) mensagem += " não aprovado pelo comercial\n";
            if (!aprovadoFinanceiro) mensagem += " não aprovado pelo financeiro\n";
            if (bloqueado) mensagem += " bloqueado no sga\n";

            JOptionPane.showMessageDialog(null, mensagem);
        }
 
    }
    
    // Alterado de void para boolean - icorrea - 22/01/2020
    public boolean setReversaoFinanc(int numpedido, String usuario, String motivo, String codEmpresa) {
       
        boolean processado = false;
        tblComissaoControle ctrl = new tblComissaoControle();
        ctrl.setTabelas("logix.alb_comis_controle");
        ctrl.setCampos(new String[]{"rev_fin_user", "rev_fin_data", "aprova_financ", "rev_fin_motivo"});
        ctrl.setTipos(new String[]{STRING, TIMESTAMP, STRING, STRING});

        List ctrlparam = new ArrayList();
        ctrlparam.add(usuario);
        ctrlparam.add( (new Data()).getDate2Timestamp(new Date())  );
        ctrlparam.add("N");
        ctrlparam.add(motivo);
        ctrlparam.add(codEmpresa);
        ctrlparam.add(numpedido);

        ctrl.setWhere("cod_empresa = ? and num_pedido = ? and versao_atual = 'S' and aprovado = 'S'");
        ctrl.setParam(ctrlparam);

        ctrl.setAutoCommit(false);
        if ( ctrl.Update() == 1 ) {
            ctrl.commit();
            processado = true;
        } else {
            JOptionPane.showMessageDialog(null, "Não foi possível reverter o pedido " + numpedido + ".\nFavor verificar divergências.");
            ctrl.rollback();
        }
        ctrl.setAutoCommit(true);
        return processado;
        
    }
    
    // Alterado de void para boolean - icorrea - 22/01/2020
    public boolean setReversaoComl(int numpedido, String usuario, String motivo, String codEmpresa) {
        boolean processado = false;
        tblComissaoControle ctrl = new tblComissaoControle();
        ctrl.setTabelas("logix.alb_comis_controle");
        ctrl.setCampos(new String[]{"rev_com_user", "rev_com_data", "aprovado", "rev_com_motivo"});
        ctrl.setTipos(new String[]{STRING, TIMESTAMP, STRING, STRING});

        List ctrlparam = new ArrayList();
        ctrlparam.add(usuario);
        ctrlparam.add((new Data()).getDate2Timestamp(new Date()));
        ctrlparam.add("N");
        ctrlparam.add(motivo);
        ctrlparam.add(codEmpresa);
        ctrlparam.add(numpedido);

        ctrl.setWhere("cod_empresa = ? and num_pedido = ? and versao_atual = 'S' and aprovado = 'S'");
        ctrl.setParam(ctrlparam);

        ctrl.setAutoCommit(false);
        if (ctrl.Update() == 1) {
            ctrl.commit();
            processado = true;
        } else {
            JOptionPane.showMessageDialog(null, "Não foi possível reverter o pedido " + numpedido + ".\nFavor verificar divergências.");
            ctrl.rollback();
        }
       ctrl.setAutoCommit(true);
       return processado;
    }
    
    public boolean setComissao( int num_pedido, int cod_repres1, BigDecimal com_repres1, int cod_repres2, BigDecimal com_repres2, int cod_repres3, BigDecimal com_repres3, String codEmpresa ) {
        Tabela tmpComis = new Tabela();
        tmpComis.setTabelas("logix.alb_comis_controle");
        tmpComis.setCampos( new String[]{ "cod_repres1", "com_repres1", "cod_repres2", "com_repres2", "cod_repres3", "com_repres3"} );
        tmpComis.setTipos(new String[]{ INTEGER, BIGDECIMAL, INTEGER, BIGDECIMAL, INTEGER, BIGDECIMAL });
        tmpComis.setWhere("cod_empresa = ? and num_pedido = ? and versao_atual = 'S'");
        
        List paramTmp = new ArrayList();
        paramTmp.add(cod_repres1);
        paramTmp.add(com_repres1);
        paramTmp.add(cod_repres2);
        paramTmp.add(com_repres2);
        paramTmp.add(cod_repres3);
        paramTmp.add(com_repres3);
        paramTmp.add(codEmpresa);
        paramTmp.add(num_pedido);
        
        tmpComis.setParam(paramTmp);
        tmpComis.setAutoCommit(false);
        
        if ( tmpComis.Update() == 1 ) {
            tmpComis.commit();
            return true;
        } else {
            tmpComis.rollback();
            JOptionPane.showMessageDialog(null,"Erro na divisão da comissão.","ERRO!", JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

}
