package br.com.alberflex.model.thread;

import br.com.alberflex.model.dao.SolAtividadesControleDAO;
import br.com.alberflex.model.dto.SolAtividadesControle;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ThrCarregarListaAtividades extends Observable implements Runnable {

    private int tipoLista;
    private List<String> usuarios;
    private List<SolAtividadesControle> listAtividades;
    private final int intervalo = 10; //segundos
    private volatile boolean running;
    private boolean ativo;
    private Date data;

    public ThrCarregarListaAtividades(Observer obs, List<String> usuarios, int tipoLista, Date data) {
        addObserver(obs);
        this.tipoLista = tipoLista;
        this.usuarios = usuarios;
        this.data = data;
        this.ativo = false;
    }

    public boolean isAtivo() {
        return ativo;
    }
    
    public void setRunning(boolean running) {
        this.running = running;
    }

    public void setTipoLista(int tipoLista) {
        this.tipoLista = tipoLista;
    }

    public void setUsuarios(List<String> usuarios) {
        this.usuarios = usuarios;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public void shutdown() {
        running = false;
    }

    @Override
    public synchronized void run() {
        notifyObservers(0);
        setChanged();
        ativo = true;
        running = true;
        while (running) {
            
            listAtividades = new LinkedList<SolAtividadesControle>();
            listAtividades = (new SolAtividadesControleDAO()).getAtividadesDia(usuarios, tipoLista, data);

            notifyObservers(listAtividades);
            setChanged();
            try {
                for (int i = 1; i <= intervalo && running; i++) {
                    Thread.sleep(1000);
                }
            } catch (InterruptedException ex) {
            }
        }
        ativo = false;
    }
}
