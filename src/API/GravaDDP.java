/*
 * GravaDDP.java
 *
 * Created on 5 de Setembro de 2006, 15:42
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package API;

import Tabelas.tblADocum;
import Tabelas.tblADocumCapa;
import Tabelas.tblComissaoControle;
import Tabelas.tblNFDuplicata;
import Tabelas.tblNFMovtoDupl;
import Tabelas.tblPedidosItens;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import sistema.Database;
import util.Data;

/**
 *
 * @author fveloso
 */
public class GravaDDP {
    private int numpedido = 0;
    private int lote = 0;
    private String codEmpresa ;
    private String error = "";

    /** Creates a new instance of GravaDDP */
    public GravaDDP() {
    }

    public void setCodEmpresa(String codempresa){
        this.codEmpresa = codempresa;
        this.error = "";
    }

    public void setPedido(int pedido) {
        this.numpedido = pedido;
        this.error = "";
    }
    
    public void setLote(int lote) {
        this.lote = lote;
        this.error = "";
    }
    
    public String getError() {
        return this.error;
    }
    
    public boolean execute() {
        boolean result = true;
        Data data = new Data();
        
        // Estabelece Database Sem Auto Commit
        Database db = new Database();
        if ( db.link() == null ) {
            db.Conectar();
        }
        
        try {
            db.link().setAutoCommit(false);
        } catch ( Exception exc ) {
            exc.printStackTrace();
        }
                
        if ( lote == 0 ) {
            result = false;
            this.error = "Não foi possível identificar próximo número de lote";
        }
        
        // Gera NF_MOVTO_DUPL
        if ( result ) {
            tblNFMovtoDupl mvto = new tblNFMovtoDupl();
            if ( !mvto.Incluir(this.numpedido, this.lote) ) {
                result = false;
                this.error = "Não foi possível incluir NF_MOVTO_DUPL.";
            }
        }
        
        // Gera ADOCUM_CAPA
        if ( result ) {
            tblADocumCapa capa = new tblADocumCapa();
            if ( !capa.Incluir(lote, this.codEmpresa) ) {
                result = false;
                this.error = "Não foi possível incluir o lote " + lote + ". <ADOCUM_CAPA>.";
            }
        }
        
        if ( result ) {
            tblNFDuplicata dupl = new tblNFDuplicata();
            tblADocum adoc = new tblADocum();
            
            tblComissaoControle ctrl = new tblComissaoControle();
            ctrl.Filtrar(this.numpedido, this.codEmpresa);
            ctrl.Buscar();
           
            tblPedidosItens ped = new tblPedidosItens();
            ped.Filtrar(this.numpedido, this.codEmpresa);
            ped.Buscar();
            
            CalcParcelas calc = new CalcParcelas();
            List parcelas = new ArrayList();
            parcelas = calc.getParcelas(this.numpedido, this.codEmpresa);
            int ctrlParc = 0;
            
            for ( int xdupl=0; xdupl < parcelas.size(); xdupl += 3) {
                ctrlParc++;
                if ( !dupl.Incluir(this.numpedido, lote, ctrlParc, (BigDecimal)parcelas.get(xdupl+1), (Long)parcelas.get(xdupl)) && result ) {
                    result = false;
                    this.error = "Não foi possível incluir NF_DUPLICATA.";
                }
               
                if ( result ) {
                    //Incluir Na Tabela adocum
                    adoc.Clear();
                    adoc.setCodEmpresa(codEmpresa);
                    adoc.setPedido(this.numpedido);
                    adoc.setLote(lote);
                    adoc.setVencimento(data.getTrunc((Long)parcelas.get(xdupl)));
                    adoc.setDatEmissao(data.getTrunc(ped.getTimestamp("dat_emis_repres").getTime()));
                    adoc.setVrParcelaBruta((BigDecimal)parcelas.get(xdupl+1));
                    adoc.setVrParcelaLiq((BigDecimal)parcelas.get(xdupl+2));
                    adoc.setVrTotNF(ctrl.getBigDecimal("vr_ped_venda"));
                    adoc.setCodCliente(ped.getString("cod_cliente"));
                    adoc.setComis1(ctrl.getInt("cod_repres1"), ctrl.getBigDecimal("com_repres1"));
                    adoc.setComis2(ctrl.getInt("cod_repres2"), ctrl.getBigDecimal("com_repres2"));
                    adoc.setComis3(ctrl.getInt("cod_repres3"), ctrl.getBigDecimal("com_repres3"));
                    adoc.setParcela(ctrlParc);
                    
                    if ( !adoc.Incluir() ) {
                        result = false;
                        this.error = "Teste> Não foi possível incluir ADOCUM.";
                    }                  
                    
                }
            }
            
        }
        
        // Finaliza
        try {
            if ( result ) {
                db.link().commit();
            } else {
                db.link().rollback();
            }
            db.link().setAutoCommit(true);
        } catch ( Exception exc ) {
            exc.printStackTrace();
        }

        return result;
        
    }
    
}
