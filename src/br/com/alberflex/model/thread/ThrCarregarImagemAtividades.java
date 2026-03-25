/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.thread;

import API.sysVariaveis;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.channels.FileChannel;
import java.util.Date;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import jcifs.smb.SmbException;
import jcifs.smb.SmbFile;
import jcifs.smb.SmbFilenameFilter;
import util.Data;

/**
 *
 * @author fveloso
 */
public class ThrCarregarImagemAtividades extends Observable implements Runnable {

    private final int intervalo = 3; //segundos
    private volatile boolean running;
    private boolean ativo;
    private String usuario;
    private boolean todos;
    private Date data;
    private int numeroVideo;
    private boolean play;

    public ThrCarregarImagemAtividades(Observer obs) {
        this.usuario = usuario;
        addObserver(obs);
        this.ativo = false;
        this.todos = todos;
        this.data = data;
        this.numeroVideo = numeroVideo;
        this.play = play;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public boolean isTodos() {
        return todos;
    }

    public void setTodos(boolean todos) {
        this.todos = todos;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public int getNumeroVideo() {
        return numeroVideo;
    }

    public void setNumeroVideo(int numeroVideo) {
        this.numeroVideo = numeroVideo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public boolean isPlay() {
        return play;
    }

    public void setPlay(boolean play) {
        this.play = play;
    }

    public void setRunning(boolean running) {
        this.running = running;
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
        try {
            if (!todos) {
                executarOnLine();
            } else {
                executarTodos();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            ativo = false;
        }
    }

    private synchronized void executarOnLine() throws InterruptedException {
        while (running) {
            Data data = new Data();

            //long dataHora = data.getLong();
            //String dataBusca = data.getData(dataHora, "yyyyMMdd");

            notifyObservers(1);
            setChanged();

            //windows
            String arq = "\\\\" + sysVariaveis.getFileServer() + "\\monitor\\" + usuario + "\\" + data.getData(data.getLong(), "yyyyMMdd");
                File diretorio = new File(arq);

                System.out.println("Diretorio exists ? " + diretorio.exists());
                if (diretorio.exists()) {
                    //File arquivos[] = diretorio.listFiles(new Filtro(dataBusca));
                    File arquivos[] = diretorio.listFiles(new Filtro());
                    System.out.println("arquivos.length > 0 ? " + (arquivos.length > 0));
                    if (arquivos.length > 0) {
                        ImageIcon icon = new ImageIcon(arquivos[arquivos.length - 1].getAbsolutePath());
                        notifyObservers(icon);
                        setChanged();
                    } else {
                        notifyObservers(-1);
                        setChanged();
                    }
                    for (int i = 1; i <= intervalo && running; i++) {
                        Thread.sleep(1000);
                    }
                } else {
                    notifyObservers(-1);
                    setChanged();
                }
            /*} else {
                //MAC
                //arq = "smb://ALBERFLEXCORP;fseabra@" + sysVariaveis.FILE_SERVER + "/monitor/" + usuario + "/" + data.getData(data.getLong(), "yyyyMMdd");
                SmbFile file;
                try {
                    file = new SmbFile("smb://" + sysVariaveis.FILE_SERVER + "/monitor/" + usuario + "/" + data.getData(data.getLong(), "yyyyMMdd"));
                    System.out.println("Diretorio exists ? " + file.exists());
                    if (file.exists()) {
                        //File arquivos[] = diretorio.listFiles(new Filtro(dataBusca));
                        //File arquivos[] = file.listFiles(new Filtro());
                        SmbFile arquivos[] = file.listFiles(new SmbFiltro());
                        System.out.println("arquivos.length > 0 ? " + (arquivos.length > 0));
                        if (arquivos.length > 0) {
                            System.out.println("PATH: "+arquivos[arquivos.length - 1].getPath());
                            System.out.println("CANONICAL PATH: "+arquivos[arquivos.length - 1].getCanonicalPath());
                            System.out.println("UNC PATH: "+arquivos[arquivos.length - 1].getUncPath());
                            System.out.println("SHARE: "+arquivos[arquivos.length - 1].getShare());
                            System.out.println("SERVER: "+arquivos[arquivos.length - 1].getServer());
                            
                            //ImageIcon icon = new ImageIcon(arquivos[arquivos.length - 1].getAbsolutePath());
                            //notifyObservers(icon);
                            
                            setChanged();
                        } else {
                            notifyObservers(-1);
                            setChanged();
                        }
                        for (int i = 1; i <= intervalo && running; i++) {
                            Thread.sleep(1000);
                        }
                    } else {
                        notifyObservers(-1);
                        setChanged();
                    }
                } catch (Exception ex) {
                    Logger.getLogger(ThrCarregarImagemAtividades.class.getName()).log(Level.SEVERE, null, ex);
                }
            }*/
            // mac 
            // ref: http://support.apple.com/kb/HT1568?viewlocale=pt_BR
            //smb://DOMAIN;User@ServerName/ShareName 

        }
    }

    private synchronized void executarTodos() throws InterruptedException {
        while (running) {
            Data data = new Data();
            String dataBusca = data.getData(this.data.getTime(), "yyyyMMdd");

            String arq = "\\\\" + sysVariaveis.getFileServer() + "\\monitor\\" + usuario + "\\" + dataBusca;
            File diretorio = new File(arq);

            if (diretorio.exists()) {
                File arquivos[] = diretorio.listFiles(new Filtro());

                if (arquivos.length > 0) {
                    ImageIcon icon = new ImageIcon(arquivos[0].getAbsolutePath());
                    do {
                        int i = arquivos.length - 1 < numeroVideo ? arquivos.length - 1 : numeroVideo;
                        notifyObservers(i);
                        setChanged();
                        icon = new ImageIcon(arquivos[i].getAbsolutePath());
                        notifyObservers(icon);
                        setChanged();
                        if (play) {
                            if (arquivos.length - 1 == numeroVideo) {
                                notifyObservers(-2);
                                setChanged();
                                running = false;
                            } else {
                                numeroVideo++;
                                Thread.sleep(300);
                            }
                        } else {
                            running = false;
                        }
                    } while (running && play);
                } else {
                    notifyObservers(-1);
                    setChanged();
                }
            } else {
                notifyObservers(-1);
                setChanged();
            }
        }
    }
    
    public static void copy(File origem, File destino, boolean overwrite) throws IOException{ 
        Date date = new Date();
       if (destino.exists() && !overwrite){ 
          System.err.println(destino.getName()+" já existe, ignorando..."); 
          return; 
       } 
       FileInputStream fisOrigem = new FileInputStream(origem); 
       FileOutputStream fisDestino = new FileOutputStream(destino); 
       FileChannel fcOrigem = fisOrigem.getChannel();   
       FileChannel fcDestino = fisDestino.getChannel();   
       fcOrigem.transferTo(0, fcOrigem.size(), fcDestino);   
       fisOrigem.close();   
       fisDestino.close(); 
       Long time = new Date().getTime() - date.getTime();
       System.out.println("Saiu copy"+time);
    }
    
}

class Filtro implements FilenameFilter {

    public Filtro() {
    }

    @Override
    public boolean accept(File dir, String name) {
        return name.contains("png");

    }
}

class SmbFiltro implements SmbFilenameFilter {

    public SmbFiltro() {
    }

    @Override
    public boolean accept(SmbFile sf, String name) throws SmbException {
        return name.contains("png");
    }
}
