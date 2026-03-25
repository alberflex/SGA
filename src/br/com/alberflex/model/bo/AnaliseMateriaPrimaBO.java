package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.NecessidadeDAO;
import br.com.alberflex.model.dao.OrcamentoItemDAO;
import br.com.alberflex.model.dao.PedidoItemDAO;
import br.com.alberflex.model.dto.AnaliseMateriaPrima;
import br.com.alberflex.model.dto.Estoque;
import br.com.alberflex.model.dto.EstrutGrade;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.ItemProduto;
import br.com.alberflex.model.dto.Orcamento;
import br.com.alberflex.model.dto.OrcamentoItem;
import br.com.alberflex.model.dto.Pedido;
import br.com.alberflex.model.dto.PedidoItem;
import br.com.alberflex.model.dto.VdpEstrutGrade;
import br.com.alberflex.model.exception.NegocioException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;

/**
 * Classe de negócios, referente à classe ...model.dto.AnaliseMateriaPrima
 * @author Israel Murat Corrêa
 * @since  04/11/2020
 */
public abstract class AnaliseMateriaPrimaBO {

    protected Orcamento orcamento;
    protected Pedido pedido;
    protected TiposAnalise tipo;
    protected String alertas;
    protected Date dataInicial;
    protected Date dataFinal;
    public enum TiposAnalise{POR_ORCAMENTO, POR_PEDIDO, PEDIDOS_POR_PERIODO};
    
    public abstract void analisarPorOrcamento(Orcamento orcamento) throws Exception;
    public abstract void analisarPorPedido(Pedido pedido) throws Exception;
    public abstract void analisarPedidosPorPeriodo(Date dataInicial, Date dataFinal) throws Exception;
    public abstract void agruparItens(List<? extends AnaliseMateriaPrima> itensReceb) throws Exception;
    
    /**
     * @param orcamento
     * @return Matérias-Prima por orçamento. 
     * @throws java.lang.ClassNotFoundException 
     * @throws java.io.IOException 
     * @throws java.sql.SQLException 
     * @throws br.com.alberflex.model.exception.NegocioException 
     */
    public List<AnaliseMateriaPrima> listarMatPrimaPorOrcamento(Orcamento orcamento) 
            throws ClassNotFoundException, IOException, SQLException, NegocioException {
        
        this.alertas = "";
        int qtdCasasDec = 3;
        // Cria o List principal.
        List<AnaliseMateriaPrima> itensAnalise = new LinkedList<>();
        // Lista os itens do orçamento.
        List<OrcamentoItem> itensOrc = new OrcamentoItemDAO().listarPorOrcamentoFV2(orcamento, Orcamento.TiposStatus.ABERTO);
//        List<OrcamentoItem> itensOrc = new OrcamentoItemDAO().listarPorOrcamento(orcamento, Orcamento.TiposStatus.ABERTO);
        if (itensOrc.size() > 0) {
            for (int i = 0; i < itensOrc.size(); i++) {
                OrcamentoItem itemOrc = itensOrc.get(i);
                // Busca estrutura VDP.
                boolean continuar = false;
                List<VdpEstrutGrade> itensEstrutVDP = new VdpEstrutGradeBO().listarEstruturaVDPPorItem(itemOrc.getItem());
                if (itensEstrutVDP.size() > 0) {
                    // Se for item de Estrutura VDP, percorre todos itens da estrutura VDP.
                    for (VdpEstrutGrade vdpEstrut : itensEstrutVDP) {
                        // Cria novo item de orçamento com os dados do item componente da estrutura VDP.
                        OrcamentoItem itemOrcVdp = new OrcamentoItem(
                                itemOrc.getEmpresa(), 
                                itemOrc.getOrcamento(),
                                itemOrc.getNumSequencia()
                        );
                        itemOrcVdp.setItem(
                                new ItemProduto(
                                        itemOrc.getEmpresa(), vdpEstrut.getItemComponente().getCodItem(),
                                        vdpEstrut.getGradeComponente1(), 
                                        vdpEstrut.getGradeComponente2(), 
                                        vdpEstrut.getGradeComponente3(), 
                                        vdpEstrut.getGradeComponente4(), 
                                        vdpEstrut.getGradeComponente5()
                                )
                        );
                        itemOrcVdp.setQtdItem(itemOrc.getQtdItem().multiply(vdpEstrut.getQtdNecessaria()));
                        itensOrc.add(itemOrcVdp);
                    }
                    // Após adicionar os componentes do VDP aos itens do orçamento, remove o item-pai.
                    itensOrc.remove(itemOrc);
                    i--;
                } else {
                    // Se item não tem Estrutura VDP, continua.
                    continuar = true;
                }
                if (continuar) {
                    // Lista a estrutura do item.
                    List<EstrutGrade> itensEstrutura = new EstrutGradeBO()
                            .explodirEstruturaPorQtdProduto(itemOrc.getQtdItem(), itemOrc.getItem());
                    // Percorre o list para identificar os itens que são matéria-prima.
                    for (int j = 0; j < itensEstrutura.size(); j++) {
                        EstrutGrade estrutGrade = itensEstrutura.get(j);
                        for (EstrutGrade estrutCompara : itensEstrutura) {
                            if (estrutGrade.getItemCompon().getCodItem().equals(estrutCompara.getItemPai().getCodItem())) {
                                // Se item tiver componente não é matéria-prima, remove da lista.
                                itensEstrutura.remove(estrutGrade);
                                j--;
                                break;
                            }
                        }
                    }
                    if (itensEstrutura.size() > 0) {
                        // Percorre o List para executar regras da análise em cada item.
                        for (EstrutGrade estrutGrade : itensEstrutura) {
                            AnaliseMateriaPrima analise = new AnaliseMateriaPrima(estrutGrade.getEmpresa(), 
                                    estrutGrade.getItemCompon());
                            analise.setEstrutGrade(estrutGrade);
                            // Adiciona estoque do item e saldo do estoque.
                            Estoque estoque = new EstoqueBO().buscarEstoque(analise.getMateriaPrima());
                            analise.setEstoque(estoque);
                            analise.setSaldoEstoque(estoque.getQtdLiberada()
                                    .subtract(estoque.getQtdImpedida().subtract(estoque.getQtdRejeitada())));
                            if (analise.getSaldoEstoque().scale() > qtdCasasDec) {
                                analise.setSaldoEstoque(analise.getSaldoEstoque().setScale(qtdCasasDec, RoundingMode.HALF_EVEN));
                            }
                            // Adiciona Qtd. Necessária do item
                            analise.setQtdNecessaria(estrutGrade.getQtdNecessaria());
                            if (analise.getQtdNecessaria().scale() > qtdCasasDec) {
                                analise.setQtdNecessaria(analise.getQtdNecessaria().setScale(qtdCasasDec, RoundingMode.HALF_EVEN));
                            }
                            // Adiciona saldo da necessidade do item
                            analise.setSaldoNecessidade(new NecessidadeDAO().getSaldoEmProducao(analise.getMateriaPrima().getCodItem()));
                            if (analise.getSaldoNecessidade().scale() > qtdCasasDec) {
                                analise.setSaldoNecessidade(analise.getSaldoNecessidade().setScale(qtdCasasDec, RoundingMode.HALF_EVEN));
                            }
                            // Calcula o saldo total
                            analise.setSaldoTotal(
                                    analise.getSaldoEstoque().subtract(analise.getSaldoNecessidade())
                                            .subtract(analise.getQtdNecessaria())
                            );
                            if (analise.getSaldoTotal().scale() > qtdCasasDec) {
                                analise.setSaldoTotal(analise.getSaldoTotal().setScale(qtdCasasDec, RoundingMode.HALF_EVEN));
                            }
                            analise.setOrcamento(orcamento);
                            // Adiciona análise ao List principal.
                            itensAnalise.add(analise);
                        }
                    } else {
                        alertas += "Não encontrado matéria-prima na estrutura do item " 
                                + itemOrc.getItem().getProduto() + ".\n";
                    }
                }
            }
        } else {
            // Retorna erro.
            throw new NegocioException("Orçamento não possui itens ou não está mais em aberto!");
        }
        return itensAnalise;
        
    }
    
    /**
     * @param pedido
     * @return Matérias-Prima por pedido. 
     * @throws java.lang.ClassNotFoundException 
     * @throws java.io.IOException 
     * @throws java.sql.SQLException 
     * @throws br.com.alberflex.model.exception.NegocioException 
     */
    public List<AnaliseMateriaPrima> listarMatPrimaPorPedido(Pedido pedido) 
            throws ClassNotFoundException, IOException, SQLException, NegocioException {
        
        this.alertas = "";
        // Cria o List principal.
        List<AnaliseMateriaPrima> itensAnalise = new LinkedList<>();
        // Lista os itens do pedido.
        List<PedidoItem> itensPedido = new PedidoItemDAO().listarPorPedido(pedido);
        if (itensPedido.size() > 0) {
            for (int i = 0; i < itensPedido.size(); i++) {
                i = executarPorItemPedido(itensPedido, i, pedido, itensAnalise);
            }
        } else {
            // Retorna erro.
            throw new NegocioException("Pedido não possui itens!");
        }
        return itensAnalise;
        
    }
    
    public List<AnaliseMateriaPrima> listarMatPrimaPedidosPorPeriodo(Date dataInicial, Date dataFinal) 
            throws ClassNotFoundException, IOException, SQLException, NegocioException {
        
        this.alertas = "";
        // Cria o List principal.
        List<AnaliseMateriaPrima> itensAnalise = new LinkedList<>();
        // Lista os itens do pedido.
        List<PedidoItem> itensPedido = new PedidoItemDAO().listarPorPeriodo(dataInicial, dataFinal, true);
        if (itensPedido.size() > 0) {
            for (int i = 0; i < itensPedido.size(); i++) {
                pedido = itensPedido.get(i).getPedido();
                i = executarPorItemPedido(itensPedido, i, pedido, itensAnalise);
            }
        } else {
            // Retorna erro.
            throw new NegocioException("Não encontrado pedidos com itens para o período selecionado!");
        }
        return itensAnalise;
        
    }

    private int executarPorItemPedido(List<PedidoItem> itensPedido, int i, Pedido pedido1, List<AnaliseMateriaPrima> itensAnalise) 
            throws ClassNotFoundException, IOException, SQLException {
        
        PedidoItem itemPed = itensPedido.get(i);
        int qtdCasasDec = 3;
        // Desconsidera itens já faturados ou cancelados.
        BigDecimal qtdTotal = itemPed.getQtdPecasSolic().subtract(itemPed.getQtdPecasAtend())
                .subtract(itemPed.getQtdPecasCancel());
        if (qtdTotal.compareTo(BigDecimal.ZERO) > 0) {
            // Busca estrutura VDP.
            boolean continua = false;
            List<VdpEstrutGrade> itensEstrutVDP = new VdpEstrutGradeBO().listarEstruturaVDPPorItem(itemPed.getItemProduto());
            if (itensEstrutVDP.size() > 0) {
                // Se for item de Estrutura VDP, percorre todos itens da estrutura VDP.
                for (VdpEstrutGrade vdpEstrut : itensEstrutVDP) {
                    // Cria novo item de pedido com os dados do item componente da estrutura VDP.
                    PedidoItem itemPedVdp = new PedidoItem(
                            itemPed.getEmpresa(),
                            itemPed.getPedido(),
                            itemPed.getNumSequencia()
                    );
                    itemPedVdp.setItemProduto(
                            new ItemProduto(
                                    itemPed.getEmpresa(), vdpEstrut.getItemComponente().getCodItem(),
                                    vdpEstrut.getGradeComponente1(),
                                    vdpEstrut.getGradeComponente2(),
                                    vdpEstrut.getGradeComponente3(),
                                    vdpEstrut.getGradeComponente4(),
                                    vdpEstrut.getGradeComponente5()
                            )
                    );
                    itemPedVdp.setQtdPecasSolic(itemPed.getQtdPecasSolic().multiply(vdpEstrut.getQtdNecessaria()));
                    itemPedVdp.setQtdPecasAtend(itemPed.getQtdPecasAtend().multiply(vdpEstrut.getQtdNecessaria()));
                    itemPedVdp.setQtdPecasCancel(itemPed.getQtdPecasCancel().multiply(vdpEstrut.getQtdNecessaria()));
                    itemPedVdp.setPrzEntrega(itemPed.getPrzEntrega());
                    itensPedido.add(itemPedVdp);
                }
                // Após adicionar os componentes do VDP aos itens do orçamento, remove o item-pai.
                itensPedido.remove(itemPed);
                i--;
            } else {
                // Se item não tem Estrutura VDP, continua.
                continua = true;
            }
            if (continua) {
                // Lista a estrutura do item.
                List<EstrutGrade> itensEstrutura = new EstrutGradeBO()
                        .explodirEstruturaPorQtdProduto(qtdTotal, itemPed.getItemProduto());
                // Percorre o list para identificar os itens que são matéria-prima.
                for (int j = 0; j < itensEstrutura.size(); j++) {
                    EstrutGrade estrutGrade = itensEstrutura.get(j);
                    for (EstrutGrade estrutCompara : itensEstrutura) {
                        if (estrutGrade.getItemCompon().getCodItem().equals(estrutCompara.getItemPai().getCodItem())) {
                            // Se item tiver componente não é matéria-prima, remove da lista.
                            itensEstrutura.remove(estrutGrade);
                            j--;
                            break;
                        }
                    }
                }
                if (itensEstrutura.size() > 0) {
                    // Percorre o List para executar regras da análise em cada item.
                    for (EstrutGrade estrutGrade : itensEstrutura) {
                        AnaliseMateriaPrima analise = new AnaliseMateriaPrima(estrutGrade.getEmpresa(),
                                estrutGrade.getItemCompon());
                        analise.setEstrutGrade(estrutGrade);
                        // Adiciona estoque do item e saldo do estoque.
                        Estoque estoque = new EstoqueBO().buscarEstoque(analise.getMateriaPrima());
                        analise.setEstoque(estoque);
                        analise.setSaldoEstoque(estoque.getQtdLiberada()
                                .subtract(estoque.getQtdImpedida().subtract(estoque.getQtdRejeitada())));
                        if (analise.getSaldoEstoque().scale() > qtdCasasDec) {
                            analise.setSaldoEstoque(analise.getSaldoEstoque().setScale(qtdCasasDec, RoundingMode.HALF_EVEN));
                        }
                        // Adiciona Qtd. Necessária do item
                        analise.setQtdNecessaria(estrutGrade.getQtdNecessaria());
                        if (analise.getQtdNecessaria().scale() > qtdCasasDec) {
                            analise.setQtdNecessaria(analise.getQtdNecessaria().setScale(qtdCasasDec, RoundingMode.HALF_EVEN));
                        }
                        // Adiciona saldo da necessidade do item
                        analise.setSaldoNecessidade(new NecessidadeDAO().getSaldoEmProducao(analise.getMateriaPrima().getCodItem()));
                        if (analise.getSaldoNecessidade().scale() > qtdCasasDec) {
                            analise.setSaldoNecessidade(analise.getSaldoNecessidade().setScale(qtdCasasDec, RoundingMode.HALF_EVEN));
                        }
                        // Calcula o saldo total
                        if (this.isPedidoMrpProcessado(pedido1)) {
                            // Se pedido já está na demanda do MRP, não tira a qtd. necessária do saldo.
                            analise.setSaldoTotal(
                                    analise.getSaldoEstoque().subtract(analise.getSaldoNecessidade())
                            );
                        } else {
                            // Se pedido não está na demanda do MRP, tira a qtd. necessária do saldo.
                            analise.setSaldoTotal(
                                    analise.getSaldoEstoque().subtract(analise.getSaldoNecessidade())
                                            .subtract(analise.getQtdNecessaria())
                            );
                        }
                        if (analise.getSaldoTotal().scale() > qtdCasasDec) {
                            analise.setSaldoTotal(analise.getSaldoTotal().setScale(qtdCasasDec, RoundingMode.HALF_EVEN));
                        }
                        
                        analise.setPedido(pedido1);
                        
                        // Adiciona análise ao List principal.
                        itensAnalise.add(analise);
                    }
                } else {
                    alertas += "Não encontrado matéria-prima na estrutura do item "
                            + itemPed.getItemProduto().getProduto() + ".\n";
                }
            }
        }
        return i;
        
    }
    
    public boolean isPedidoMrpProcessado(Pedido pedido) throws ClassNotFoundException, IOException, SQLException {
        return (new MrpDemGradeBO().listarDemandasPorPedido(pedido).size() > 0);
    }
    
    public void adicionarDescricaoMatPrima(Item materiaPrima) 
            throws ClassNotFoundException, IOException, SQLException {
        new ItemBO().adicionarDescricao(materiaPrima);
    }

    public Orcamento getOrcamento() {
        return orcamento;
    }

    public void setOrcamento(Orcamento orcamento) {
        this.orcamento = orcamento;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public TiposAnalise getTipo() {
        return tipo;
    }

    public void setTipo(TiposAnalise tipo) {
        this.tipo = tipo;
    }

    public String getAlertas() {
        return alertas;
    }

    public void setAlertas(String alertas) {
        this.alertas = alertas;
    }

    public Date getDataInicial() {
        return dataInicial;
    }

    public void setDataInicial(Date dataInicial) {
        this.dataInicial = dataInicial;
    }

    public Date getDataFinal() {
        return dataFinal;
    }

    public void setDataFinal(Date dataFinal) {
        this.dataFinal = dataFinal;
    }
    
}