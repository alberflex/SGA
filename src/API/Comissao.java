/*
 * Comissao.java
 *
 * Created on 28 de Junho de 2006, 07:47
*/

package API;

// import Tabelas.tblComisCalc;
import Tabelas.tblComissaoControle;
import Tabelas.tblPedidosItens;
import Tabelas.Vendas.tblFornecedor;
import Tabelas.Vendas.tblPed_Itens_Rem;
import Tabelas.Vendas.tblNat_Operacao;
import br.com.alberflex.model.dao.AlbComisAlteraDAO;
import br.com.alberflex.model.dao.ComissaoRevendaDAO;
import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dao.RepresentanteDAO;
import br.com.alberflex.model.dto.AlbComisAltera;
import br.com.alberflex.model.dto.AlbComisControle;
import br.com.alberflex.model.dto.Representante;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import sistema.Database;


/**
 *
 * @author fveloso
 */
public class Comissao {
    
    Database db = new Database();
    private final ComissaoRevendaDAO comissaoRevendaDAO = new ComissaoRevendaDAO();
   
    public boolean Processa( int numpedido, String usuario, String codEmpresa ) {
       try {
            Database db = new Database();
            if ( db.link() == null ) {
                db.Conectar();
            }
            PreparedStatement pmst = db.link().prepareCall("{call logix.alb_calc_comis_lgx10(?, ?, ?)}");
            pmst.setInt(1, numpedido);
            pmst.setString(2, usuario);
            pmst.setString(3, codEmpresa);
            
            pmst.execute();
            
       } catch ( Exception exp ) { 
           exp.printStackTrace(); 
           return false;
       }
       return true;
    }
    
    public boolean ProcessaBatch( int numpedido, String usuario, String codEmpresa ) {
       try {
            Database db = new Database();
            if ( db.link() == null ) {
                db.Conectar();
            }
            PreparedStatement pmst = db.link().prepareCall("{call logix.alb_calc_comis_lgx10_dig(?, ?, ?)}");
            pmst.setInt(1, numpedido);
            pmst.setString(2, usuario);
            pmst.setString(3, codEmpresa);
            
            pmst.execute();
            
       } catch ( Exception exp ) { 
           exp.printStackTrace(); 
           return false;
       }
       return true;
    }
    
    public String getConsistencia(int num_pedido, String codEmpresa) {
        String res = "ok";
        tblPedidosItens pedido = new tblPedidosItens();
        tblComissaoControle controle = new tblComissaoControle();
        boolean semcomissao = false;
        
        pedido.Filtrar(num_pedido, codEmpresa);
                
        if (pedido.Buscar()) {
            controle.Filtrar(num_pedido, codEmpresa);
            if (controle.Buscar()) {
                
                // Revenda 
                if (pedido.getInt("ies_finalidade") == 1) {
                    try {
                        String temComissao = comissaoRevendaDAO.temComissaoRevenda(
                                Integer.parseInt(pedido.getString("cod_repres")), pedido.getInt("cod_nat_oper"),pedido.getInt("cod_repres_adic"));
                        ////// Incluido condicoes que pode ter comissao para revenda - icorrea - 02/06/2021 - #52512
                        //if (controle.getBigDecimal("comissao").floatValue() == 0f) {
                        //    res = "ok";
                        //} else {
                        //    res = "Pedido " + num_pedido + " está com comissão, sendo que é revenda.";
                        //}
                        if (temComissao.equals("N") && controle.getBigDecimal("comissao").floatValue() == 0f) {
                            res = "ok";
                        } else if (temComissao.equals("S")) {
                            if (controle.getBigDecimal("comissao").floatValue() > 0f)
                                res = "ok";
                            else
                                res = "Representante deve ter comissão para a operação " + pedido.getInt("cod_nat_oper") + ". "
                                        + "Deve ser parametrizado na rotina de comissão (LOGIX.ALB_CALC_COMIS_LGX10)!";
                        } else {
                            res = "Pedido " + num_pedido + " está com comissão, sendo que é revenda.";
                        }
                    } catch (ClassNotFoundException | IOException | SQLException ex) {
                        Logger.getLogger(Comissao.class.getName()).log(Level.SEVERE, null, ex);
                        res = "Erro ao buscar cadastro da comissão do representante para revenda: " + ex.getMessage();
                    }
                } 
                
                // Não permite aprovação se PEDIDO.IES_COMISSAO = 'N'
                // e ALB_COMIS_CONTROLE.PERCENTUAL > 0
                // e ALB_COMIS_CONTROLE.VERSAO_ATUAL = 'S'
                if (res == "ok") {
                    if (pedido.getString("ies_comissao").equals("N")) {
                        tblComissaoControle ctrl = new tblComissaoControle();
                        if (!ctrl.comissaoZero(num_pedido, codEmpresa)) {
                            res = "***Não foi possível aprovar a comissão do pedido " + num_pedido + " porque o campo COMISSÃO não está marcado.";
                        } else {
                            res = "ok";
                        }
                    } 
                }
                
                // Não permite aprovação se Tipo_Controle = 2
                // e se o cliente não tiver cadastro como fornecedor
                if (res == "ok") {
                    // Verifica Tipo_Controle do pedido
                    tblNat_Operacao Oper = new tblNat_Operacao();
                    Oper.Buscar(pedido.getInt("cod_nat_oper"));
                    if (Oper.getRows() > 0) {
                        if (Oper.getString("ies_tip_controle").equals("2")) {
                            // Verifica se há cadastro como fornecedor
                            tblFornecedor Fornecedor = new tblFornecedor();
                            Fornecedor.Buscar(pedido.getString("num_cgc_cpf"));
                            if (Fornecedor.getRows() > 0) {
                                res = "ok";
                            } else {
                                res = "Não foi possível aprovar a comissão do pedido " + num_pedido + " porque esse cliente não tem cadastro como fornecedor ";
                            }
                        } else {
                            res = "ok";
                        }
                    } else {
                        res = "Tipo de operação não encontrado!";
                    }
                }

                // Não permite aprovação se Tipo_Controle = 2
                // e se o item não tiver motivo de remessa
                if (res == "ok") {
                    // Verifica Tipo_Controle do pedido
                    tblNat_Operacao Oper = new tblNat_Operacao();
                    Oper.Buscar(pedido.getInt("cod_nat_oper"));
                    if (Oper.getRows() > 0) {
                        if (Oper.getString("ies_tip_controle").equals("2")) {
                            // Verifica se há motivo de remessa
                            tblPed_Itens_Rem PedItensRem = new tblPed_Itens_Rem();
                            PedItensRem.FiltrarMotivoRemessa(String.valueOf(num_pedido), codEmpresa);
                            if (PedItensRem.getRows() <= 0) {
                                res = "ok";
                            } else {
                                res = "Não foi possível aprovar a comissão do pedido " + num_pedido + " porque um ou mais itens não estão com o tipo de remessa preenchido.";
                            }
                        } else {
                            res = "ok";
                        }
                    } else {
                        res = "Tipo de operação no encontrado!";
                    }
                }
                
                // Operações que não possuem comissão
                if ( res == "ok" ) {
                    Integer[] natoper = new Integer[]{3, 6, 11, 18, 17, 22, 32, 33, 34, 35, 39, 40, 41, 42, 44, 49, 61, 67, 103, 106, 996, 222};
                    
                    boolean encontrado = false;
                    for ( int i=0; i < natoper.length && !encontrado; i++ ) {
                        if ( natoper[i].intValue() == pedido.getInt("cod_nat_oper") ) {
                            encontrado = true;
                            if ( controle.getBigDecimal("comissao").floatValue() == 0f ) {
                                res = "ok";
                                semcomissao = true;
                            } else {
                                res = "Pedido " + num_pedido + " está com comissão, sendo a operação isenta de cálculo.";
                            }
                        }
                    }
                }
                
                // |-> #48294 - icorrea - 09/04/2019
                // |- Condições de Pagamento sem Comissão
                if ( res == "ok" && !semcomissao ) {
                    Integer[] condPgto = new Integer[]{999};

                    boolean encontrado = false;
                    for ( int i=0; i < condPgto.length && !encontrado; i++ ) {
                        if ( condPgto[i].intValue() == pedido.getInt("cod_cnd_pgto") ) {
                            encontrado = true;
                            if ( controle.getBigDecimal("comissao").floatValue() == 0f ) {
                                res = "ok";
                                semcomissao = true;
                            } else {
                                res = "Pedido " + num_pedido + " está com comissão, sendo a condição de pagamento isenta de cálculo.";
                            }
                        }
                    }
                }
                
                // -> #48221 - 01/04/2019 - icorrea
                // - Representante 99 (Exportacao) nao possui comissao.
                int codRepres1 = Integer.parseInt(pedido.getString("cod_repres"));
                if ( !semcomissao && res == "ok" ) {
                    if (codRepres1 == 99) {
                        if ( controle.getBigDecimal("comissao").floatValue() == 0f ) {
                            semcomissao = true;
                        } else {
                            res = "Pedido " + num_pedido + " não pode ter comissão, pois é um pedido de exportação (representante 99).";
                        }
                    }
                }
                
                // |-> #47688 - 27/03/2019 - icorrea/azullo
                //  - Representantes das lojas Alberflex, com vendedor, possuem comissão diferenciada.
                //// Adicionado representante 142 - #50196 - 10/02/2020 - icorrea
                boolean comisVendedor = false;
                if (!semcomissao && res == "ok" ) {
//////////////////////Alterado para verificar o representante com base no atributo do sysVariaveis, dentro do loop - icorrea - 15/12/2020 - #51852
//                    if (codRepres1 == 1 || codRepres1 == 135 || codRepres1 == 142) {
                    for (Object represFabrica : sysVariaveis.getRepresFabrica()) {
                        if (codRepres1 == Integer.parseInt(represFabrica.toString())) {
                            semcomissao = true; // ----> Desabilita pois usará regra de comissão para vendedores.
                            // Busca comissão de vendedor.
                            comisVendedor = this.isPedidoComComissaoVendedor(num_pedido);
                            // Representante 1 (Direto), permite que não tenha comissão para vendedor.
                            if (!comisVendedor && codRepres1 != 1) {
                                res = "Representante " + codRepres1 + " - " 
                                        + pedido.getString("raz_social").trim() + ", deve ter comissão para vendedor.";
                            }
                            // Se encontrado, sai do loop.
                            break;
                        }
                    }
                }
                
                // |-> #48234 - icorrea - 11/04/2019
                // |- Verifica se tem comissão fixada.
                boolean comissaoFixada = false;
                if (!semcomissao && res == "ok") {
                    AlbComisAltera dtoAltera = new AlbComisAlteraDAO().getAlbComisAlteraAprov(num_pedido, "PE", "A", true);
                    if (dtoAltera instanceof AlbComisAltera) {
                        if (dtoAltera.getRep1PercNovo().compareTo(controle.getBigDecimal("com_repres1")) == 0 &&
                                dtoAltera.getRep2PercNovo().compareTo(controle.getBigDecimal("com_repres2")) == 0 &&
                                dtoAltera.getRep3PercNovo().compareTo(controle.getBigDecimal("com_repres3")) == 0) {
                            comissaoFixada = true;
                        } else {
                            res = "Comissão fixada está diferente da calculada!";
                        }
                    }
                }
                
                // Verifica se a comissão é inferior a 1,5%,
                // solicitando aprovação do usuário autorizado.
                // |-> Alterado em 27/03/2019 - icorrea
                //  - comisVendedor = false --> comissão para vendedores dos repres. 1 (Direto-Fábrica) e 135 (Campinas) não entram nesta verificação.
                //  - Alterado comissão inferior para de 1,5 para 3% (solicitação Beto).
                // |-> Incluído verificação de comissão fixada - icorrea - #48234 - 12/04/2019
                if ( res == "ok" && !comisVendedor ) {
                    if (!(controle.getBigDecimal("comissao").floatValue() == 0f && pedido.getInt("ies_finalidade") == 1)) {
                        if ( (controle.getBigDecimal("comissao").floatValue() < 3f && !semcomissao  ) && !sysVariaveis.getUserGrant("CONFPEDIDOS","E")) {
                            if (!comissaoFixada) {
                                res = "O pedido " + num_pedido + " possui comissao inferior a 3%.\nNecessária aprovação gerencial.";
                            }
                        } else {
                            if ( (controle.getBigDecimal("comissao").floatValue() > 25f && !semcomissao ) && !sysVariaveis.getUserGrant("CONFPEDIDOS","E") ) {
                                if (!comissaoFixada) {
                                    res = "O pedido " + num_pedido + " possui comissao superior a 25%.\nNecessária aprovação gerencial.";
                                    // ANULAR ESSE BLOQUEIO DE 25% ACIMA, CHAMADO #55079 (como ele usa o "res" abaixo como condição, eu so fiz um ok para anular o bloqueio) ppereira
                                    res = "ok";
                                }
                            } else {
                                res = "ok";
                            }
                        }
                    }
                }
                
                //// #48749 - icorrea/fveloso - 28/06/2019
                // Aprovação da comissão com pedido tendo desconto acima de 35%, apenas com aprovação gerencial.
                //// #48773 - icorrea - 01/07/2019
                // Permite aprovação especial, pedidos de revenda ou com cond. pgto 999.
                if (res == "ok") {
                    
                    boolean permiteAprov = false;
                    try {
                        permiteAprov = new PedidoDAO().isPedidoRevenda(num_pedido, pedido.getString("cod_cliente"));
                        if (!permiteAprov) {
                    
                            Integer[] condPgto = new Integer[]{999};
                            boolean encontrado = false;
                            for ( int i=0; i < condPgto.length && !encontrado; i++ ) {
                                if ( condPgto[i].intValue() == pedido.getInt("cod_cnd_pgto") ) {
                                    encontrado = true;
                                }
                            }
                            permiteAprov = encontrado;

                        }
                    } catch (SQLException ex) {
                        permiteAprov = false;
                        Logger.getLogger(Comissao.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    
                    BigDecimal valMinDesc = controle.getBigDecimal("vr_tab_desc_icms").multiply(new BigDecimal("0.65"));
                    if (controle.getBigDecimal("vr_ped_venda").floatValue() < valMinDesc.floatValue() && !sysVariaveis.getUserGrant("CONFPEDIDOS","E")) {
                        if (!permiteAprov) {
                            res = "O pedido está com desconto maior que 35%.\nNecessária aprovação gerencial.";
                        }
                    }
                }
                
                
            } else {
                res = "Pedido " + num_pedido + " não encontrado na tabela de controle de comissao.";
            }
            
        } else {
            res = "Pedido " + num_pedido + " não encontrado na tabela pedidos.";
        }
        
        return res;
    }
    
    public boolean isPedidoComComissaoVendedor(int numPedido) {
        // Regras de comissão de pedidos dos representantes das lojas Alberflex.
        boolean toReturn = false;
        try {
            AlbComisControle ctrlComis = new PedidoDAO().getPedidosControleComissao(numPedido);
            if (ctrlComis != null) {
////////////////// Alterado para verificar o representante com base no atributo do sysVariaveis, dentro do loop - icorrea - 15/12/2020 - #51852
//                // Adicionado representante 142 - #50196 - 10/02/2020 - icorrea
//                //if (ctrlComis.getRepresentante().getCodRepres() == 1 || ctrlComis.getRepresentante().getCodRepres() == 135
//                //            || ctrlComis.getRepresentante().getCodRepres() == 142) {
                for (Object represFabrica : sysVariaveis.getRepresFabrica()) {
                    if (ctrlComis.getRepresentante().getCodRepres() == Integer.parseInt(represFabrica.toString())) {
                        int codRepres2 = ctrlComis.getRepresAdicional().getCodRepres();
                        int codRepres3 = ctrlComis.getCodRepres3();
                        if (codRepres2 > 0 || codRepres3 > 0) {
                            // Busca informações do vendedor.
                            Representante repres = new RepresentanteDAO().getRepresentante(codRepres2);
                            if (repres != null) {
                                // Com vendedor (possui comissão).
                                if (repres.getNivelRepres().equals("03")) {
                                    toReturn = true;
                                    // Específico repres. 142
                                    /* Retirado por erro no processo, será reavaliado futuramente - icorrea - 10/06/2020 - #50895
                                    //// Verificar implementação com a tabela ALB_COMIS_REPRES.
                                    if (ctrlComis.getCodRepres().equals("142")) {
                                    toReturn = false;
                                    if (codRepres2 == 9042 || codRepres2 == 9043) {
                                    toReturn = true;
                                    }
                                    }*/
                                }
                            }
                        }
                        // Se encontrado, sai do loop.
                        break;
                    }
                }
            }
        } catch (SQLException ex) {
            toReturn = false;
            Logger.getLogger(Comissao.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            toReturn = false;
            Logger.getLogger(Comissao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return toReturn;
    }
    
}
