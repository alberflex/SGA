package br.com.alberflex.model.bo;

import br.com.alberflex.model.dto.AnaliseMateriaPrima;
import br.com.alberflex.model.dto.AnaliseMateriaPrimaComprada;
import br.com.alberflex.model.dto.Orcamento;
import br.com.alberflex.model.dto.Pedido;
import br.com.alberflex.model.exception.NegocioException;
import br.com.alberflex.model.thread.ThrProcessamentoAnaliseMateriaPrimaComprada;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Observer;

/**
 * Classe de negócios, referente à classe ...model.dto.AnaliseMateriaPrimaComprada
 * @author Israel Murat Corrêa
 * @since  04/11/2020
 */
public class AnaliseMateriaPrimaCompradaBO extends AnaliseMateriaPrimaBO {

    protected List<AnaliseMateriaPrimaComprada> analiseComprados;
    protected Observer obs;
    
    public AnaliseMateriaPrimaCompradaBO(Observer obs) {
        this.obs = obs;
    }
    
    @Override
    public void analisarPorOrcamento(Orcamento orcamento) {
        // Define o tipo para ser utilizado no processamento.
        tipo = TiposAnalise.POR_ORCAMENTO;
        this.orcamento = orcamento;
        analiseComprados = new LinkedList<>();
        // Inicia thread para executar o processamento.
        ThrProcessamentoAnaliseMateriaPrimaComprada thrProcesso = new ThrProcessamentoAnaliseMateriaPrimaComprada(obs, this);
        new Thread(thrProcesso).start();
    }
    
    @Override
    public void analisarPorPedido(Pedido pedido) {
        // Define o tipo para ser utilizado no processamento.
        tipo = TiposAnalise.POR_PEDIDO;
        this.pedido = pedido;
        analiseComprados = new LinkedList<>();
        // Inicia thread para executar o processamento.
        ThrProcessamentoAnaliseMateriaPrimaComprada thrProcesso = new ThrProcessamentoAnaliseMateriaPrimaComprada(obs, this);
        new Thread(thrProcesso).start();
    }
    
    @Override
    public void analisarPedidosPorPeriodo(Date dataInicial, Date dataFinal) throws NegocioException {
        // Define o tipo para ser utilizado no processamento.
        if (dataFinal.before(dataInicial)) {
            throw new NegocioException("Data Final não pode ser inferior à Data Inicial");
        }
        tipo = TiposAnalise.PEDIDOS_POR_PERIODO;
        this.dataInicial = dataInicial;
        this.dataFinal = dataFinal;
        analiseComprados = new LinkedList<>();
        // Inicia thread para executar o processamento.
        ThrProcessamentoAnaliseMateriaPrimaComprada thrProcesso = new ThrProcessamentoAnaliseMateriaPrimaComprada(obs, this);
        new Thread(thrProcesso).start();
    }

    @Override
    public void agruparItens(List<? extends AnaliseMateriaPrima> itensReceb) throws NegocioException {
        // Converte o tipo do List para o tipo da subclasse.
        List<AnaliseMateriaPrimaComprada> itens = (List<AnaliseMateriaPrimaComprada>)itensReceb;
        // Lista temporária que irá armazenar os itens agrupados.
        List<AnaliseMateriaPrimaComprada> listTemp = new LinkedList<>();
        // Percorre o List principal.
        for (int i = 0; i < itens.size(); i++) {
            AnaliseMateriaPrimaComprada item = itens.get(i);
            boolean encontrado = false;
            for (int j = 0; j < listTemp.size() && !encontrado; j++) {
                AnaliseMateriaPrimaComprada itemTemp = listTemp.get(j);
                // Se item já está no list temporário, soma ao valor da qtd. necessária.
                if (item.getMateriaPrima() != null 
                        && item.getMateriaPrima().getCodItem().equals(itemTemp.getMateriaPrima().getCodItem())) {
                    encontrado = true;
                    itemTemp.setQtdNecessaria(itemTemp.getQtdNecessaria().add(item.getQtdNecessaria()));
                }
            }
            // Se item não está no list temporário, adiciona.
            if (!encontrado) {
                listTemp.add(item);
            }
            // Remove item do list principal.
            itens.remove(item);
            i--;
        }
        if (itens.isEmpty()) {
            // Se List principal vazio, adiciona todo o list temporário, já agrupado.
            itens.addAll(listTemp);
        } else {
            // Se não, retorna erro.
            throw new NegocioException("Erro ao agrupar itens!");
        }
    }

    public List<AnaliseMateriaPrimaComprada> getAnaliseComprados() {
        return analiseComprados;
    }

    public void setAnaliseComprados(List<AnaliseMateriaPrimaComprada> analiseComprados) {
        this.analiseComprados = analiseComprados;
    }
    
}
