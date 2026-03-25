/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.thread;

import br.com.alberflex.model.bo.ConfiguracaoFiscal;
import br.com.alberflex.model.dao.AlbMontagemPedidosDAO;
import br.com.alberflex.model.dao.DualDAO;
import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dto.PedItensGrade;
import br.com.alberflex.model.dto.Pedido;
import br.com.alberflex.model.dto.PedidoMontLayout;
import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import br.com.alberflex.util.Data;
import util.logix.tabela.ModeloTabelaDTM_SVEN030_31;

/**
 *
 * @author icorrea
 * Criada em 08/02/2019
 * #47908
 * 
 */

public class ThrCarregarPedidosVendas extends Observable implements Runnable{
    
    private final String codEmpresa;
    private final String tipoVenda;
    private final ModeloTabelaDTM_SVEN030_31 dtmTabela;
    private int estado;
    private int numPedido;
    private ConfiguracaoFiscal config;
    
    public ThrCarregarPedidosVendas(Observer obs, String codEmpresa, String tipoVenda, ModeloTabelaDTM_SVEN030_31 dtmTabela){
        addObserver(obs);
        this.codEmpresa = codEmpresa;
        this.tipoVenda = tipoVenda;
        this.dtmTabela = dtmTabela;
        this.estado = 0;
    }
    
    // |-> #48158 - icorrea - 08/04/2019
    // |-- Adicionado parâmetro ConfiguracaoFiscal config
    public ThrCarregarPedidosVendas(Observer obs, String codEmpresa, int numPedido, String tipoVenda, ModeloTabelaDTM_SVEN030_31 dtmTabela, ConfiguracaoFiscal config){
        addObserver(obs);
        this.codEmpresa = codEmpresa;
        this.numPedido = numPedido;
        this.tipoVenda = tipoVenda;
        this.dtmTabela = dtmTabela;
        this.estado = 0;
        this.config = config;
    }
    
    @Override
    public void run() {
        
        if (this.tipoVenda.equals("VENDAS_INTERNAS")){
            
            try {
                
                List<Pedido> lstPedidos = new PedidoDAO().getPedidosInternos(this.codEmpresa);
                this.InformaObservador();
                
                int contPedidos = 1;
                int totalPedidos = lstPedidos.size();
                AlbMontagemPedidosDAO daoMont = new AlbMontagemPedidosDAO();
                
                for (int i = 0; i < totalPedidos; i++){
                    
                    Pedido dtoPedidos = lstPedidos.get(i);
                    
                    // Resgata informação para verificar se o pedido já tem itens calculados.
                    String montCalculada = "Não";
                    List<PedItensGrade> lstPedItens = daoMont.listarAlbMontPedidosItens(this.codEmpresa, 
                            Integer.parseInt(dtoPedidos.getNumPedido()));
                    if (lstPedItens.size() > 0) {
                        montCalculada = "Sim";
                    }
                    
                    // Define a versão do cálculo de montagem.
                    Pedido dtoGet = daoMont.getAlbMontPedidosMestre(this.codEmpresa, 
                            Integer.parseInt(dtoPedidos.getNumPedido()));
                    if (dtoGet != null) {
                        dtoPedidos.setNumVersao(dtoGet.getNumVersao());
                    } else {
                        dtoPedidos.setNumVersao(0);
                    }
                    
                    Date dataEntPedido = new Data().toUtilDate(dtoPedidos.getPrzEntrega());
                    int qtdDiasEntregaPed = new DualDAO().getQtdDias(dataEntPedido);
                    Color corFonte;
                    if (qtdDiasEntregaPed <= 1){
                        corFonte = Color.RED;
                    } else if (qtdDiasEntregaPed > 1 && qtdDiasEntregaPed <= 7) {
                        corFonte = Color.BLUE;
                    } else {
                        corFonte = Color.BLACK;
                    }
                    
                    String possuiLayout = "Não";
                    PedidoMontLayout montLayout = new PedidoMontLayout();
                    montLayout.setCodEmpresa(this.codEmpresa);
                    montLayout.setNumPedido(dtoPedidos.getNumPedido());
                    if (daoMont.listarPedLayout(montLayout).size() > 0) {
                        possuiLayout = "Sim";
                    }
                  
                    this.dtmTabela.addRow(new Object[]{ 
                        false, 
                        Integer.parseInt(dtoPedidos.getNumPedido()), 
                        dtoPedidos.getCliente().getNomeCliente(), 
                        dtoPedidos.getPrzEntregaProd(), 
                        dtoPedidos.getPrzEntrega(), 
                        dtoPedidos, 
                        corFonte, 
                        montCalculada, 
                        possuiLayout }
                    );
                    this.estado = (contPedidos * 100) / totalPedidos;
                    this.InformaObservador();
                    contPedidos++;
                }
                
            } catch (SQLException ex) {
                this.estado = 100;
                Logger.getLogger(ThrCarregarPedidosVendas.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
        
        if (this.tipoVenda.equals("ITENS_PED_INTERNOS")){
            
            try {
                
                List<PedItensGrade> lstItensPedido = new PedidoDAO().getItensPedInternos(this.codEmpresa, this.numPedido);
                this.InformaObservador();
                
                int contItensPed = 1;
                int totalItensPed = lstItensPedido.size();
                
                if (totalItensPed > 0) {
                
                    for (int i = 0; i < totalItensPed; i++){

                        PedItensGrade dtoItensPed = lstItensPedido.get(i);
                        String codItemGrade = this.montarCodItem(dtoItensPed.getCodItem(), dtoItensPed.getCodGrade1(), 
                                dtoItensPed.getCodGrade2(), dtoItensPed.getCodGrade3(), dtoItensPed.getCodGrade4(), dtoItensPed.getCodGrade5());
                        //dtoItensPed.setCodItem(codItemGrade);
                        dtoItensPed.setCodItemGrade(codItemGrade);

                        // Resgata informação para verificar se já tem valor de montagem no item.
                        boolean pedidoCalculdo = false;
                        BigDecimal valorMontagem = new BigDecimal("0");
                        PedItensGrade dtoGet = new AlbMontagemPedidosDAO().getAlbMontPedidosItens(this.codEmpresa, 
                                this.numPedido, dtoItensPed.getNumSequencia());
                        if (dtoGet != null){
                            pedidoCalculdo = true;
                            valorMontagem = dtoGet.getValMontagem();
                        }
                        dtoItensPed.setValMontagem(valorMontagem);

                        Color corFonte;
                        Date dataEntPedido = new Data().toUtilDate(dtoItensPed.getPrzEntrega());
                        int qtdDiasEntregaPed = new DualDAO().getQtdDias(dataEntPedido);
                        if (qtdDiasEntregaPed <= 1){
                            corFonte = Color.RED;
                        } else if (qtdDiasEntregaPed > 1 && qtdDiasEntregaPed <= 7) {
                            corFonte = Color.BLUE;
                        } else {
                            corFonte = Color.BLACK;
                        }

                        BigDecimal pctIpi = BigDecimal.ZERO;
                        try {
                            if (config.isIncideTributo()) {
                                pctIpi = config.getIpiItem(dtoItensPed.getCodItem());
                            }
                        } catch(Exception e) {
                            System.out.println(this.numPedido + " - " + dtoItensPed.getCodItemGrade().trim() + " - " + e.getMessage());
                        }

                        // |-> #48158 - icorrea - 08/04/2019
                        // |-- Adicionado pctIpi
                        this.dtmTabela.addRow(new Object[]{ pedidoCalculdo, 
                            //dtoItensPed.getCodItem().trim(), -> #48158 - Alterado p/ getCodItemGrade() 
                            dtoItensPed.getCodItemGrade().trim(),
                            dtoItensPed.getDescItemGrade().trim(), 
                            dtoItensPed.getQtdTotal().setScale(3, RoundingMode.HALF_EVEN), 
                            dtoItensPed.getPreUnit().setScale(2, RoundingMode.HALF_EVEN), 
                            dtoItensPed.getValTabela().setScale(2, RoundingMode.HALF_EVEN),// -> #48158 - Alterado p/ getPreUnit() 
                            dtoItensPed.getValMontagem().setScale(2, RoundingMode.HALF_EVEN),
                            corFonte, 
                            dtoItensPed, 
                            pctIpi
                        });
                        this.estado = (contItensPed * 100) / totalItensPed;
                        this.InformaObservador();
                        contItensPed++;

                    }
                
                } else {
                    this.estado = 100;
                }
                
            } catch (SQLException ex) {
                this.estado = 100;
                Logger.getLogger(ThrCarregarPedidosVendas.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
        
        this.InformaObservador();
        
    }
    
    private void InformaObservador(){
        notifyObservers(this.estado);
        setChanged();
    }
    
    private String montarCodItem(String codItem, String codGrade1, String codGrade2, String codGrade3, String codGrade4, String codGrade5){
        
        if (!codItem.trim().isEmpty()){
            codItem = codItem.trim();
            if (!codGrade1.trim().isEmpty()){
                codItem += "_" + codGrade1.trim();
                if (!codGrade2.trim().isEmpty()){
                    codItem += "_" + codGrade2.trim();
                    if (!codGrade3.trim().isEmpty()){
                        codItem += "_" + codGrade3.trim();
                        if (!codGrade4.trim().isEmpty()){
                            codItem += "_" + codGrade4.trim();
                            if (!codGrade5.trim().isEmpty()){
                                codItem += "_" + codGrade5.trim();
                            }
                        }
                    }
                }
            }
        }
        
        return codItem;
    }
    
}
