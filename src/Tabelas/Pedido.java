/*
 * Esta classe simula uma classe do modelo DAO.
 * A classe oficial será incluída no projeto Catálogo.
 */

package Tabelas;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author cmestre
 */
public class Pedido extends Tabela {

    private int numPedido;
    private String codEmpresa;

    // Getters e Setters
    public int getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(int numPedido) {
        this.numPedido = numPedido;
    }

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }



    // Construtores
    public Pedido() {
        setTabelas("logix.pedidos p, logix.ped_itens pi, logix.item i");        
        setWhereFix("p.num_pedido = pi.num_pedido and p.cod_empresa = pi.cod_empresa and pi.cod_empresa = i.cod_empresa and pi.cod_item = i.cod_item");
        setOrder("p.num_pedido");
        setVarchar2CharSID(sysVariaveis.getSID());
        
        setCampos(new String[] { 
                "p.cod_empresa",
                "p.num_pedido"
        });
        
        setTipos(new String[]{ 
            STRING,
            STRING
        });        
    }
    
    public Pedido(int numPedido, String codEmpresa) {
        setTabelas("logix.pedidos p, logix.ped_itens pi, logix.item i");        
        setWhereFix("p.num_pedido = pi.num_pedido and p.cod_empresa = pi.cod_empresa and pi.cod_empresa = i.cod_empresa and pi.cod_item = i.cod_item");
        setOrder("p.num_pedido");
        setVarchar2CharSID(sysVariaveis.getSID());
        
        setCampos(new String[] { 
                "p.cod_empresa",
                "p.num_pedido"
        });
        
        setTipos(new String[]{ 
            STRING,
            STRING
        });
        setCodEmpresa(codEmpresa);
        setNumPedido(numPedido);
    }
    
    // Métodos
    public int getQtdEstofados() {
        
        int qtdEstofados = 0;
        List param = new ArrayList();
        Pedido pedido = new Pedido();
        
        pedido.setCampos(new String[] {"sum(pi.qtd_pecas_solic - pi.qtd_pecas_cancel - pi.qtd_pecas_atend) as qtd"});
        pedido.setTipos(new String[]{INTEGER});        
        
        pedido.setWhere(
                " i.cod_familia in ('049', '050', '051', '052', '053', '054','055','056') " +
                " and pi.qtd_pecas_solic - pi.qtd_pecas_cancel > pi.qtd_pecas_atend " +
                " and p.num_pedido = ? " +
                " and p.cod_empresa = ? "
                );
        
        param.add(this.getNumPedido());
        param.add(this.getCodEmpresa());
        pedido.setParam(param);
        
        if (pedido.Buscar()) {
            qtdEstofados = pedido.getInt("qtd");
        } 
        
        return qtdEstofados;
    }
       
    public boolean isBloqueado() {
        
        boolean bloqueado = false;
        Tabela t = new Tabela();
        List param = new ArrayList();
        
        param.add(this.getCodEmpresa());
        param.add(this.getNumPedido());
        
        t.setTabelas("logix.alb_pedido_bloq");        
        t.setWhereFix("dat_unlock IS NULL and cod_empresa = ? and num_pedido = ?");
        t.setVarchar2CharSID(sysVariaveis.getSID());      
        t.setCampos(new String[] { "p.cod_empresa" });        
        t.setTipos(new String[]{ STRING });
        
        if (t.Buscar()) {
            if (t.getRows() > 0) {
                bloqueado = true;
            }
        }
        
        return bloqueado;
        
    }
    
    public boolean isAprovadoFinanceiro() {
        
        boolean aprovado = false;
        Tabela t = new Tabela();
        List param = new ArrayList();
        
        param.add(this.getCodEmpresa());
        param.add(this.getNumPedido());
        
        t.setTabelas("logix.alb_comis_controle");        
        t.setWhereFix("versao_atual = 'S' AND aprovado = 'S' AND aprova_financ = 'S' and cod_empresa = ? AND num_pedido = ?");
        t.setVarchar2CharSID(sysVariaveis.getSID());      
        t.setCampos(new String[] { "num_pedido" });        
        t.setTipos(new String[]{ INTEGER });
        
        if (t.Buscar()) {
            if (t.getRows() > 0) {
                aprovado = true;
            }
        }
        
        return aprovado;
        
    }
        
    public boolean isMontado(String tipoItem, String codEmpresa) {
        
        boolean ok = false;
        
        List param = new ArrayList();
        param.add(codEmpresa);
        param.add(this.getNumPedido()); 
        param.add(tipoItem);
        
        Tabela t = new Tabela();
        t.setTabelas("logix.alb_pedido_montagem");        
        t.setCampos(new String[] { "num_pedido" });
        t.setWhereFix("cod_empresa = ? and num_pedido = ? and ies_tipo = ?");
        t.setTipos(new String[]{ INTEGER });
        t.setParam(param);
        
        if (t.Buscar()) {
            if (t.getRows() > 0) {
                ok = true;
            }
        }    
        
        return ok;
    }
    
    public boolean isMontado() {
        
        boolean ok = false;   
        boolean m = true;
        boolean e = true;
                
        if (this.isEstofados()) {
            
            List param = new ArrayList();
            param.add(this.getCodEmpresa());
            param.add(this.getNumPedido());
            param.add("E");
            
            Tabela t = new Tabela();
            t.setTabelas("logix.alb_pedido_montagem");        
            t.setCampos(new String[] { "num_pedido" });
            t.setTipos(new String[]{ INTEGER });
            t.setWhereFix("cod_empresa = ? and num_pedido = ? and ies_tipo = ?");
            t.setParam(param);

            if (t.Buscar()) {
                if (t.getRows() > 0) {
                    e = true;
                } else {
                    e = false;
                }
            }
        }
        
        if (this.isMoveis()) {
            
            List param = new ArrayList();
            param.add(this.getCodEmpresa());
            param.add(this.getNumPedido());
            param.add("M");
            
            Tabela t = new Tabela();
            t.setTabelas("logix.alb_pedido_montagem");        
            t.setCampos(new String[] { "num_pedido" });
            t.setTipos(new String[]{ INTEGER });
            t.setWhereFix("cod_empresa = ? and num_pedido = ? and ies_tipo = ?");
            t.setParam(param);

            if (t.Buscar()) {
                if (t.getRows() > 0) {
                    m = true;
                } else {
                    m = false;
                }
            }
        }                    
        
        if (m && e) {
            ok = true;
        } else {
            ok = false;
        }
        
        return ok;
    }
    
    public boolean isEstofados() {
        
        boolean ok = false;        
        List param = new ArrayList();
        param.add(this.getCodEmpresa());
        param.add(this.getNumPedido());
        
        Tabela t = new Tabela();
        t.setTabelas("logix.pedidos p, logix.ped_itens pi, logix.item i");        
        t.setCampos(new String[] { "pi.cod_item" });
        t.setTipos(new String[]{ INTEGER });
        t.setWhereFix("p.cod_empresa = pi.cod_empresa AND p.num_pedido = pi.num_pedido AND pi.cod_empresa = i.cod_empresa AND pi.cod_item = i.cod_item AND i.cod_familia IN ('049', '050', '051', '052', '053', '054','055','056') and cod_empresa = ? AND p.num_pedido = ?");
        t.setParam(param);
        
        if (t.Buscar()) {
            if (t.getRows() > 0) {
                ok = true;
            }
        }    
        
        return ok;
        
    }
    
    public boolean isMoveis() {
        
        boolean ok = false;        
        List param = new ArrayList();
        param.add(this.getCodEmpresa());
        param.add(this.getNumPedido());
        
        Tabela t = new Tabela();
        t.setTabelas("logix.pedidos p, logix.ped_itens pi, logix.item i");        
        t.setCampos(new String[] { "pi.cod_item" });
        t.setTipos(new String[]{ INTEGER });
        t.setWhereFix("p.cod_empresa = pi.cod_empresa AND p.num_pedido = pi.num_pedido AND pi.cod_empresa = i.cod_empresa AND pi.cod_item = i.cod_item AND i.cod_familia NOT IN ('049', '050', '051', '052', '053', '054','055','056') and cod_empresa = ? AND p.num_pedido = ?");
        t.setParam(param);
        
        if (t.Buscar()) {
            if (t.getRows() > 0) {
                ok = true;
            }
        }    
        
        return ok;
        
    }        
    
}
