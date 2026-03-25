/*
 * tblPedidoLock.java
 *
 * Created on 14 de Setembro de 2006, 11:28
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Tabelas;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import sistema.Tabela;
import util.Data;

/**
 *
 * @author fveloso
 */
public class tblPedidoLock extends Tabela {
    
    /** Creates a new instance of tblPedidoLock */
    public tblPedidoLock() {
        setTabelas("logix.alb_pedido_bloq");
        setCampos(new String[] {    "cod_empresa",
                                    "num_pedido",
                                    "tip_lock",
                                    "cod_usuario_lock",
                                    "dat_lock",
                                    "motivo_lock",
                                    "cod_usuario_unlock",
                                    "dat_unlock",
                                    "motivo_unlock"
        });
        setTipos(new String[] { STRING,
                                INTEGER,
                                STRING,
                                STRING,
                                TIMESTAMP,
                                STRING,
                                STRING,
                                TIMESTAMP,
                                STRING
        });
        setVarchar2CharSID(sysVariaveis.getSID());
    }
    
    public boolean Incluir(int pedido, String tipo, String motivo) {
        boolean ok = false;
        
        tblPedidoLock ped = new tblPedidoLock();
        ped.setCampos(new String[] {    "cod_empresa",
                                        "num_pedido",
                                        "tip_lock",
                                        "cod_usuario_lock",
                                        "dat_lock",
                                        "motivo_lock"
        });
        
        ped.setTipos(new String[] { STRING,
                                    INTEGER,
                                    STRING,
                                    STRING,
                                    TIMESTAMP,
                                    STRING
        });
        
        Date data = new Date();
        Data dtaformat = new Data();
        
        List param = new ArrayList();
        param.add( "01" );
        param.add( pedido );
        param.add( tipo );
        param.add( sysVariaveis.getUser() );
        param.add( dtaformat.getDate2Timestamp(data) );
        param.add( motivo );
        
        ped.setParam(param);
        ped.setAutoCommit(false);
        
        if ( ped.Insert() == 1 ) {
            ped.commit();
            ok = true;
        } else {
            ped.rollback();
            ok = false;
        }
        
        ped.setAutoCommit(true);
        
        return ok;
    }
    
    public boolean Liberar(int pedido, String tipo, String motivo, Date dat_lock) {
        boolean ok = false;
        
        tblPedidoLock ped = new tblPedidoLock();
        ped.setCampos(new String[] {    "cod_usuario_unlock",
                                        "dat_unlock",
                                        "motivo_unlock"
        });
        ped.setTipos(new String[] { STRING,
                                    TIMESTAMP,
                                    STRING
        });
        ped.setWhere("cod_empresa = ? and num_pedido = ? and tip_lock = ? and dat_lock = ?");
        
        Date data = new Date();
        Data dtaformat = new Data();
        
        List param = new ArrayList();
        param.add( sysVariaveis.getUser() );
        param.add( dtaformat.getDate2Timestamp(data) );
        param.add( motivo );
        param.add( "01" );
        param.add( new Integer(pedido) );
        param.add( tipo );
        param.add( dtaformat.getDate2Timestamp(dat_lock) );
        
        ped.setParam(param);
        ped.setAutoCommit(false);
        
        if ( ped.Update() == 1 ) {
            ped.commit();
            ok = true;
        } else {
            ped.rollback();
            ok = false;
        }
        
        ped.setAutoCommit(true);
        
        return ok;
    }

    public boolean Liberar(int pedido, String tipo, String motivo) {
        boolean ok = false;
        
        tblPedidoLock ped = new tblPedidoLock();
        ped.setCampos(new String[] {    "cod_usuario_unlock",
                                        "dat_unlock",
                                        "motivo_unlock"
        });
        ped.setTipos(new String[] { STRING,
                                    TIMESTAMP,
                                    STRING
        });
        ped.setWhere("cod_empresa = ? and num_pedido = ? and tip_lock = ? and cod_usuario_unlock is null");
        
        Date data = new Date();
        Data dtaformat = new Data();
        
        List param = new ArrayList();
        param.add( sysVariaveis.getUser() );
        param.add( dtaformat.getDate2Timestamp(data) );
        param.add( motivo );
        param.add( "01" );
        param.add( new Integer(pedido) );
        param.add( tipo );
        
        ped.setParam(param);
        ped.setAutoCommit(false);
        ped.setDEBUG(true);
        
        if ( ped.Update() == 1 ) {
            ped.commit();
            ok = true;
        } else {
            ped.rollback();
            ok = false;
        }
        
        ped.setAutoCommit(true);
        
        return ok;
    }
    
    public int getStatus(int pedido) {
        /**
         * Valores de retorno:
         * - 0 = Sem registro
         * - 1 = Liberado, mas possui registro
         * - 2 = Bloqueado
         */
        int result = 0;

        tblPedidoLock ped = new tblPedidoLock();
        ped.setWhere("cod_empresa = ? and num_pedido = ? and dat_unlock is null");
        
        List param = new ArrayList();
        param.add( "01" );
        param.add( new Integer(pedido) );
        
        ped.setParam(param);
        
        if ( ped.Buscar() ) {
            result = 2;
        } else {
            ped.Clear();
            ped.setWhere("cod_empresa = ? and num_pedido = ?");

            param.clear();
            param.add( "01" );
            param.add( new Integer(pedido) );
            
            ped.setParam(param);
            
            if ( ped.Buscar() ) {
                result = 1;
            }
        }
        return result;
    }

    public boolean isLock(int pedido, String tipo, String codEmpresa) {

        tblPedidoLock ped = new tblPedidoLock();
            ped.setWhere("cod_empresa = ? and tip_lock = ? and num_pedido = ? and dat_unlock is null and dat_lock = (SELECT Max(dat_lock) FROM alb_pedido_bloq WHERE num_pedido = ?)");
        
        List param = new ArrayList();
        param.add(codEmpresa);
        param.add(tipo);
        param.add(new Integer(pedido));
        param.add(new Integer(pedido));
        
        ped.setParam(param);
        
        return (ped.Buscar());
    }        
    
    public void Filtrar(int pedido) {
        this.setWhere("cod_empresa = ? and num_pedido = ?");
        
        List param = new ArrayList();
        param.add( "01" );
        param.add( new Integer(pedido) );
        
        this.setParam(param);
    }
    
    
}
