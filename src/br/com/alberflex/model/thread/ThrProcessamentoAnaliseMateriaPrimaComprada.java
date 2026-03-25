package br.com.alberflex.model.thread;

import br.com.alberflex.model.bo.AnaliseMateriaPrimaCompradaBO;
import br.com.alberflex.model.bo.ItemSupBO;
import br.com.alberflex.model.dto.AnaliseMateriaPrima;
import br.com.alberflex.model.dto.AnaliseMateriaPrimaComprada;
import br.com.alberflex.model.dto.ItemSup;
import br.com.alberflex.model.exception.NegocioException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Thread que executa os processamentos da classe ..model.bo.AnaliseMateriaPrimaCompradaBO
 * @author Israel Murat Corrêa
 * @since  09/11/2020
 */
public class ThrProcessamentoAnaliseMateriaPrimaComprada extends Observable implements Runnable {

    protected AnaliseMateriaPrimaCompradaBO boAnaliseMatPrima;
    
    public ThrProcessamentoAnaliseMateriaPrimaComprada(Observer obs, AnaliseMateriaPrimaCompradaBO boAnaliseMatPrima) {
        addObserver(obs);
        setChanged();
        this.boAnaliseMatPrima = boAnaliseMatPrima;
    }
    
    @Override
    public void run() {
        // Executa de acordo com o tipo.
        switch (boAnaliseMatPrima.getTipo()) {
            case POR_ORCAMENTO:
                try {
                    processarPorOrcamento();
                } catch (NegocioException | IOException | ClassNotFoundException | SQLException ex) {
                    Logger.getLogger(ThrProcessamentoAnaliseMateriaPrimaComprada.class.getName()).log(Level.SEVERE, null, ex);
                    notifyObservers(ex);
                    setChanged();
                    notifyObservers(100);
                    setChanged();
                }
                break;
            case POR_PEDIDO:
                try {
                    processarPorPedido();
                } catch (NegocioException | IOException | ClassNotFoundException | SQLException ex) {
                    Logger.getLogger(ThrProcessamentoAnaliseMateriaPrimaComprada.class.getName()).log(Level.SEVERE, null, ex);
                    notifyObservers(ex);
                    setChanged();
                    notifyObservers(100);
                    setChanged();
                }
                break;
            case PEDIDOS_POR_PERIODO:
                try {
                    processarPedidosPorPeriodo();
                } catch (NegocioException | IOException | ClassNotFoundException | SQLException ex) {
                    Logger.getLogger(ThrProcessamentoAnaliseMateriaPrimaComprada.class.getName()).log(Level.SEVERE, null, ex);
                    notifyObservers(ex);
                    setChanged();
                    notifyObservers(100);
                    setChanged();
                }
                break;    
            default:
                break;
        }
        if (boAnaliseMatPrima.getAlertas() != null && !boAnaliseMatPrima.getAlertas().trim().isEmpty()) {
            // Se houve alertas no processamento, envia para o Observer.
            notifyObservers(boAnaliseMatPrima.getAlertas().trim());
            setChanged();
        }
    }
    
    private void processarPorOrcamento() throws ClassNotFoundException, IOException, SQLException, NegocioException {
        // Notifica Observer para atualizar a barra de progresso na tela.
        notifyObservers(10);
        setChanged();
        // Retorna lista com as matérias-prima do orçamento.
        List<AnaliseMateriaPrima> itensSuper = boAnaliseMatPrima.listarMatPrimaPorOrcamento(boAnaliseMatPrima.getOrcamento());
        notifyObservers(60);
        setChanged();
        for (AnaliseMateriaPrima itemSuper : itensSuper) {
            // Verifica se é item comprado (ITEM_SUP).
            ItemSup itemComprado = new ItemSupBO().buscarItemSup(itemSuper.getMateriaPrima());
            if (itemComprado instanceof ItemSup) {
                //// Se é item comprado, adiciona ao List.
                // Adiciona descrição do item.
                boAnaliseMatPrima.adicionarDescricaoMatPrima(itemComprado);
                AnaliseMateriaPrimaComprada analiseSup = new AnaliseMateriaPrimaComprada(
                        itemSuper.getEmpresa(), itemComprado, itemSuper.getEstoque(), 
                        itemSuper.getEstrutGrade(), itemSuper.getSaldoEstoque(), 
                        itemSuper.getSaldoNecessidade(), itemSuper.getQtdNecessaria(),
                        itemSuper.getSaldoTotal()
                );
                analiseSup.setOrcamento(itemSuper.getOrcamento());
                boAnaliseMatPrima.getAnaliseComprados().add(analiseSup);
            }
        }
        notifyObservers(90);
        setChanged();
        boAnaliseMatPrima.agruparItens(boAnaliseMatPrima.getAnaliseComprados());
        notifyObservers(boAnaliseMatPrima.getAnaliseComprados());
        setChanged();
        notifyObservers(100);
        setChanged();
    }
    
    private void processarPorPedido() throws ClassNotFoundException, IOException, SQLException, NegocioException {
        // Notifica Observer para atualizar a barra de progresso na tela.
        notifyObservers(10);
        setChanged();
        // Retorna lista com as matérias-prima do pedido.
        List<AnaliseMateriaPrima> itensSuper = boAnaliseMatPrima.listarMatPrimaPorPedido(boAnaliseMatPrima.getPedido());
        notifyObservers(60);
        setChanged();
        for (AnaliseMateriaPrima itemSuper : itensSuper) {
            // Verifica se é item comprado (ITEM_SUP).
            ItemSup itemComprado = new ItemSupBO().buscarItemSup(itemSuper.getMateriaPrima());
            if (itemComprado instanceof ItemSup) {
                //// Se é item comprado, adiciona ao List.
                // Adiciona descrição do item.
                boAnaliseMatPrima.adicionarDescricaoMatPrima(itemComprado);
                AnaliseMateriaPrimaComprada analiseSup = new AnaliseMateriaPrimaComprada(
                        itemSuper.getEmpresa(), itemComprado, itemSuper.getEstoque(), 
                        itemSuper.getEstrutGrade(), itemSuper.getSaldoEstoque(), 
                        itemSuper.getSaldoNecessidade(), itemSuper.getQtdNecessaria(),
                        itemSuper.getSaldoTotal()
                );
                analiseSup.setPedido(itemSuper.getPedido());
                boAnaliseMatPrima.getAnaliseComprados().add(analiseSup);
            }
        }
        notifyObservers(90);
        setChanged();
        boAnaliseMatPrima.agruparItens(boAnaliseMatPrima.getAnaliseComprados());
        notifyObservers(boAnaliseMatPrima.getAnaliseComprados());
        setChanged();
        notifyObservers(100);
        setChanged();
    }
    
    private void processarPedidosPorPeriodo() throws ClassNotFoundException, IOException, SQLException, NegocioException {
        // Notifica Observer para atualizar a barra de progresso na tela.
        notifyObservers(10);
        setChanged();
        // Retorna lista com as matérias-prima do pedido.
        List<AnaliseMateriaPrima> itensSuper = boAnaliseMatPrima.listarMatPrimaPedidosPorPeriodo(
                boAnaliseMatPrima.getDataInicial(), boAnaliseMatPrima.getDataFinal());
        notifyObservers(60);
        setChanged();
        for (AnaliseMateriaPrima itemSuper : itensSuper) {
            // Verifica se é item comprado (ITEM_SUP).
            ItemSup itemComprado = new ItemSupBO().buscarItemSup(itemSuper.getMateriaPrima());
            if (itemComprado instanceof ItemSup) {
                //// Se é item comprado, adiciona ao List.
                // Adiciona descrição do item.
                boAnaliseMatPrima.adicionarDescricaoMatPrima(itemComprado);
                AnaliseMateriaPrimaComprada analiseSup = new AnaliseMateriaPrimaComprada(
                        itemSuper.getEmpresa(), itemComprado, itemSuper.getEstoque(), 
                        itemSuper.getEstrutGrade(), itemSuper.getSaldoEstoque(), 
                        itemSuper.getSaldoNecessidade(), itemSuper.getQtdNecessaria(),
                        itemSuper.getSaldoTotal()
                );
                analiseSup.setPedido(itemSuper.getPedido());
                boAnaliseMatPrima.getAnaliseComprados().add(analiseSup);
            }
        }
        notifyObservers(90);
        setChanged();
        boAnaliseMatPrima.agruparItens(boAnaliseMatPrima.getAnaliseComprados());
        notifyObservers(boAnaliseMatPrima.getAnaliseComprados());
        setChanged();
        notifyObservers(100);
        setChanged();
    }
    
}