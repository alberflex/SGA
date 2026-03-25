package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.DescontoRevendaDAO;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.DescontoRevenda;
import br.com.alberflex.model.dto.Orcamento;
import br.com.alberflex.model.dto.Pedido;
import br.com.alberflex.model.dto.PedidoBatch;
import br.com.alberflex.util.TipoJOptionPane;
import java.sql.SQLException;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 * @author Israel Murat Corrêa
 * @since  27/10/2020
 * Classe de negócio, referente à classe ...model.dto.DescontoRevenda
 */
public class DescontoRevendaBO extends Observable implements Runnable {
    
    protected Boolean continuarProcesso;
    protected DescontoRevenda descRev;

    public DescontoRevendaBO(Observer obs) {
        addObserver(obs);
        setChanged();
    }
    
    @Override
    public void run() {
        // inicia thread para pausar processo enquanto aguarda confirmação na tela
        while (continuarProcesso == null) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Logger.getLogger(DescontoRevendaBO.class.getName()).log(Level.SEVERE, null, ex);
                notifyObservers(ex);
                setChanged();
            }
        }
        if (continuarProcesso) {
            this.processar();
        }
    }
    
    public void salvar(DescontoRevenda descRev) throws Exception {
        
        this.descRev = descRev;
        continuarProcesso = null;
        String msg = "";
        // Verifica se tem pedidos do cliente em aberto
        List<Pedido> pedidos = new PedidoBO().listarRevendasPorCliente(this.descRev.getCliente());
        if (!pedidos.isEmpty()) {
            for (Pedido ped : pedidos) {
                msg += "Número Pedido Online: " + ped.getNumPedido() + "\n";
            }
        } else {
            // Verifica se tem pedidos do cliente em batch
            List<PedidoBatch> pedidosBatch = new PedidoBatchBO().listarRevendasPorCliente(this.descRev.getCliente());
            if (!pedidosBatch.isEmpty()) {
                for (PedidoBatch pedBatch : pedidosBatch) {
                    msg += "Número Pedido em Batch: " + pedBatch.getNumPedido() + "\n";
                }
            } else {
                // Verifica se tem orçamentos do cliente em aberto
                List<Orcamento> orcamentos = new GestaoOrcamento().getRevendasEmAbertoPorCliente(this.descRev.getCliente());
                if (!orcamentos.isEmpty()) {
                    for (Orcamento orc : orcamentos) {
                        msg += "Número orçamento: " + orc.getNumOrcamento() + "\n";
                    }
                } else {
                    // Caso não tenha nada em aberto, define o processamento automático.
                    continuarProcesso = Boolean.TRUE;
                }
            }
        }
        
        // Se tiver pedidos em aberto exibe na tela e aguarda confirmação para continuar o processo.
        new Thread(this).start();
        if (!msg.trim().isEmpty()) {
            notifyObservers("ATENÇÃO: Cliente possui pedido(s) / orçamento(s) de revenda em aberto:\n" + msg);
            setChanged();
        }
        
    }
    
    private void processar() {
        // Se não houver erro no processamento da thread, continua.
        try {
            DescontoRevendaDAO daoDescRev = new DescontoRevendaDAO();
            DescontoRevenda descRevOld = this.consultarPorCliente(descRev.getCliente());//daoDescRev.buscarDescontoAtualCliente(descRev.getCliente());
            if (descRevOld != null) {
                // Se tiver registro anterior, desabilita versão.
                daoDescRev.desabilitarVersaoAtual(descRevOld, false);
            }
            // Insere novo registro e commita.
            daoDescRev.inserir(descRev, true);
            // Informa controller do sucesso da operação.
            notifyObservers(new TipoJOptionPane("Cadastro efetuado com sucesso!", JOptionPane.INFORMATION_MESSAGE));
            setChanged();
        } catch (SQLException ex) {
            Logger.getLogger(DescontoRevendaBO.class.getName()).log(Level.SEVERE, null, ex);
            notifyObservers(ex);
            setChanged();
        } catch (Exception ex) {
            Logger.getLogger(DescontoRevendaBO.class.getName()).log(Level.SEVERE, null, ex);
            notifyObservers(ex);
            setChanged();
        }
    }
    
    public DescontoRevenda consultarPorCliente(Cliente cliente) throws SQLException, Exception {
        return new DescontoRevendaDAO().buscarDescontoAtualCliente(cliente);
    }
    
    public boolean validarCliente(Cliente cliente) throws Exception {
        // Se encontrado, retorna true.
        return (new ClienteBO().buscarClienteAtivo(cliente) != null);
    }

    public void setContinuarProcesso(Boolean continuarProcesso) {
        this.continuarProcesso = continuarProcesso;
    }
    
}
