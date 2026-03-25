/*
 * Divergencias.java
 *
 * Created on 28 de Dezembro de 2006, 10:50
 *
 * Divergências possíveis:
 * Licenças Expiradas [fim da validade da licença]
 * Licenças Inutilizadas [licenças concedidas sem o programa estar instalado]
 * Arquivos Proibidos [arquivos em formato mp3, avi e mov]
 * Programas Irregulares [programas sem licença para uso]
 */

package Tabelas.Tecnologia;

import API.sysVariaveis;
import java.util.ArrayList;
import java.util.List;
import sistema.Tabela;

/**
 *
 * @author fveloso
 */
public class Divergencias extends Tabela {
    
    /** Creates a new instance of Divergencias */
    public Divergencias() {
        setTipo("Licenças Expiradas");
    }
    
    public void setTipo(String tipo) {
        if (tipo == "Licenças Expiradas") {
            
            Clear();
            setCampos(new String[] {
                "p.cod_programa",
                "p.den_programa",
                "l.num_licenca",
                "l.cnpj_fornecedor",
                "l.tip_licenca"
            });
            setTipos(new String[]{
                STRING,
                STRING,
                STRING,
                STRING,
                STRING
            });
            setTabelas("intranet.licencas l, intranet.programas p, intranet.computador_licenca cl, intranet.computadores c");
            setWhereFix(" l.cod_programa = p.cod_programa " +
                        " AND     l.cod_programa = cl.cod_programa " +
                        " AND     l.num_licenca = cl.num_licenca " +
                        " AND     l.cnpj_fornecedor = cl.cnpj_fornecedor " +
                        " AND     l.tip_licenca = cl.tip_licenca " +
                        " AND     cl.cod_computador = c.cod_computador " +
                        " AND     l.dat_validade < trunc(sysdate) ");
            setGroupby(" p.cod_programa, p.den_programa, l.num_licenca, l.cnpj_fornecedor, l.tip_licenca ");
            setVarchar2CharSID(sysVariaveis.getSID());
        
        } else if(tipo == "Arquivos Proibidos") {
            
            Clear();
            setCampos(new String[] {
                "C.COD_COMPUTADOR",
                "C.NOM_USUARIO",
                "C.IP_COMPUTADOR"
            });
            setTipos(new String[] {
                INTEGER,
                STRING,
                STRING
            });
            setTabelas("INTRANET.ARQUIVOS_ENCONTRADOS AE, INTRANET.COMPUTADORES C");
            setWhereFix("AE.IP_COMPUTADOR = C.IP_COMPUTADOR");
            setGroupby("C.COD_COMPUTADOR, C.NOM_USUARIO, C.IP_COMPUTADOR");
            setVarchar2CharSID(sysVariaveis.getSID());
            
        } else if(tipo == "Programas Irregulares") {
            
            Clear();
            setDistinct(true);
            setCampos(new String[] {
                "c.cod_computador", 
                "c.nom_usuario", 
                "c.ip_computador",
                "p.cod_programa", 
                "p.den_programa"
            });
            setTipos(new String[]{
                INTEGER,
                STRING,
                STRING,
                STRING,
                STRING
            });
            
            setTabelas("intranet.computadores c, intranet.vw_programa_ip p");
            
            setWhereFix("	not p.den_programa in ('MP3', 'AVI','MOV')" +
                        " and not p.tip_programa in ('D','F','O') " +
                        " and c.ip_computador = p.ip_computador " +
                        " and 	not (c.cod_computador, p.cod_programa) in " +
                        " 		(	select 	l.cod_computador,  " +
                        " 				l.cod_programa " +
                        " 			from 	intranet.computador_licenca l) "
                        );
            setOrder("c.cod_computador, c.nom_usuario, c.ip_computador, p.cod_programa, p.den_programa");
            setVarchar2CharSID(sysVariaveis.getSID());
            
        } else if(tipo == "Licenças Inutilizadas") {
            
            Clear();
            setCampos(new String[] {
                "c.cod_computador", 
                "c.nom_usuario", 
                "c.ip_computador",
                "p.cod_programa",
                "cl.num_licenca",
                "p.den_programa",
                "cl.tip_licenca",
                "cl.cnpj_fornecedor"
            });
            setTipos(new String[]{
                INTEGER,
                STRING,
                STRING,
                STRING,
                STRING,
                STRING,
                STRING,
                STRING
            });
            setTabelas("intranet.computadores c, intranet.computador_licenca cl, intranet.programas p");
            setWhereFix("c.cod_computador = cl.cod_computador " +
                        " and 	cl.cod_programa = p.cod_programa " +
                        " and 	not (c.cod_computador, p.cod_programa) in " +
                        "		 (	select 	c.cod_computador,  " +
                        " 				r.cod_programa " +
                        "    			 from 	intranet.computadores c, " +
                        " 				intranet.programa_registro r, " +
                        "				intranet.programas_instalados i " +
                        "			 where 	i.den_registro = r.den_registro " +
                        "			 and 	i.ip_computador = c.ip_computador " +
                        " 			 and 	not i.den_registro in ('MP3', 'AVI', 'MOV') )");
           setVarchar2CharSID(sysVariaveis.getSID());
        }
    }
    
    public int getCodPrograma() {
        return this.getInt("cod_programa");
    }
    
    public void Filtrar(String ip, String descricao, String tipo) {
        
        List param = new ArrayList();
        String where = "";
        
        if (tipo == "Licenças Expiradas") {
            // num_licenca e den_programa
            if ( descricao != null ) {
                if ( descricao.trim().length() > 0 ) {
                    if ( where.trim().length() > 0 ) {
                        where += " and ";
                    }
                    where += " UPPER(p.den_programa) like UPPER(?)";
                    param.add(descricao.replace("*","%"));
                }
            }
        } else if (tipo == "Arquivos Proibidos") {
            // ip_computador e nom_usuario
            if ( ip != null ) {
                if ( ip.trim().length() > 0 ) {
                    where = "c.ip_computador = ?";
                    param.add(ip);
                }
            }
            if ( descricao != null ) {
                if ( descricao.trim().length() > 0 ) {
                    if ( where.trim().length() > 0 ) {
                        where += " and ";
                    }
                    where += "UPPER(c.nom_usuario) like UPPER(?)";
                    param.add(descricao.replace("*","%"));
                }
            }
        } else if (tipo == "Programas Irregulares") {
            // ip_computador e den_programa
            if ( ip != null ) {
                if ( ip.trim().length() > 0 ) {
                    where = "c.ip_computador = ?";
                    param.add(ip);
                }
            }
            if ( descricao != null ) {
                if ( descricao.trim().length() > 0 ) {
                    if ( where.trim().length() > 0 ) {
                        where += " and ";
                    }
                    where += "UPPER(p.den_programa) like UPPER(?)";
                    param.add(descricao.replace("*","%"));
                }
            }
        } else if (tipo == "Licenças Inutilizadas") {
            // ip_computador e den_programa
            if ( ip != null ) {
                if ( ip.trim().length() > 0 ) {
                    where = "c.ip_computador = ?";
                    param.add(ip);
                }
            }
            if ( descricao != null ) {
                if ( descricao.trim().length() > 0 ) {
                    if ( where.trim().length() > 0 ) {
                        where += " and ";
                    }
                    where += "UPPER(p.den_programa) like UPPER(?)";
                    param.add(descricao.replace("*","%"));
                }
            }
        }
        
        if ( where.trim().length() > 0 ) {
            this.setWhere(where);
            this.setParam(param);
        }
    }
    
}
