/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import java.awt.Component;
import java.awt.Desktop;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Gerenciamento de relatórios
 * @author Israel Murat Corrêa
 * @version 1.0
 * @since  01/03/2019
 */
public class Arquivo implements Runnable {
    
    private String nomeArquivo;
    private String caminho;
    private String nomeCompleto;
    private String formato;
    private boolean processando;
    private Component popUp;
    
    public Arquivo(){
    }

    public Arquivo(String nomeArquivo, String caminho, String formato) {
        this.nomeArquivo = nomeArquivo;
        this.caminho = caminho;
        this.formato = formato;
    }
    
    @Override
    public void run() {
        
        if (this.processando) {
            // Exibe pop-up
            popUp.setVisible(true);
        } else {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                Logger.getLogger(Arquivo.class.getName()).log(Level.SEVERE, null, ex);
            }
            popUp.setVisible(false);
        }
    }
    
    /**
     * Gera arquivo de acordo com os parâmetros informados.
     * @param byteArrayInputStream 
     * @throws FileNotFoundException 
     */
    public void gerarArquivo(ByteArrayInputStream byteArrayInputStream) throws FileNotFoundException {
        
        try {
            
            //Use the Java I/O libraries to write the exported content to the file system.
            byte byteArray[] = new byte[byteArrayInputStream.available()];
            
            int versaoArquivo = 1;
            boolean Erro;
            do{
                Erro = false;
                
                // Cria arquivo
                File file;
                if (versaoArquivo == 1) {
                    file = new File(this.caminho + this.nomeArquivo + this.formato);
                } else {
                    file = new File(this.caminho + this.nomeArquivo + "_v" + versaoArquivo + this.formato);
                }
                
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(byteArrayInputStream.available());
                    int x = byteArrayInputStream.read(byteArray, 0, byteArrayInputStream.available());
                    byteArrayOutputStream.write(byteArray, 0, x);
                    byteArrayOutputStream.writeTo(fileOutputStream);

                    //Fecha streams.
                    byteArrayInputStream.close();
                    byteArrayOutputStream.close();
                    fileOutputStream.close();

                } catch (java.io.FileNotFoundException e) {
                    // Se arquivo estiver aberto em outro processo, tenta gerar com novo nome.
                    Erro = true;
                    versaoArquivo++;
                }
            
            } while (Erro);
        
        } catch (Exception exp) {
            exp.printStackTrace();
        }
        
    }
    
    /**
     * Abre arquivo com o programa padrão instalado.
     */
    public void abrirArquivo() {
        
        File file = new File(this.nomeCompleto);
        
        try {
            // Abre o arquivo
            Desktop desktop = Desktop.getDesktop();  
            desktop.open(file);
        } catch (Exception exp) {
            exp.printStackTrace();
        }
        
    }
    
    public JFileChooser selecionarArquivos(Component componPai, boolean multiArquivos, String formatos[]) {
        // Abre janela na tela para selecionar o arquivo.
        
        JFileChooser fc = new JFileChooser();
        fc.setDialogType(JFileChooser.OPEN_DIALOG);  
        if (formatos.length == 0) {
            fc.setAcceptAllFileFilterUsed(true);
        } else {
            fc.setAcceptAllFileFilterUsed(false);
        }
        for (String formato : formatos) {
            switch (formato.toLowerCase()) {
                case "pdf":
                    fc.addChoosableFileFilter(new FileNameExtensionFilter("Arquivos PDF (*.pdf)", "pdf"));
                    break;
                case "jpg":
                    fc.addChoosableFileFilter(new FileNameExtensionFilter("Arquivos JPG (*.jpg)", "jpg"));
                    break;    
                default:
                    break;
            }
        }
        fc.setMultiSelectionEnabled(multiArquivos);
        
        int selecao = fc.showOpenDialog(componPai);
        if (selecao != JFileChooser.APPROVE_OPTION) {
            fc = null;
        }
        
        return fc;
        
    }
    
    public boolean copiarArquivo(String urlOrigem, String urlDestino) {
        
        boolean copiado;
        
        FileChannel sourceChannel;
        FileChannel destinationChannel;

        try {
            
            sourceChannel = new FileInputStream(urlOrigem).getChannel();
            destinationChannel = new FileOutputStream(urlDestino).getChannel();
            sourceChannel.transferTo(0, sourceChannel.size(),
                    destinationChannel);
            if (sourceChannel.isOpen())
                sourceChannel.close();
            if (destinationChannel != null && destinationChannel.isOpen())
                destinationChannel.close();
            copiado = true;
            
        } catch (FileNotFoundException ex) {
            copiado = false;
            Logger.getLogger(Arquivo.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            copiado = false;
            Logger.getLogger(Arquivo.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return copiado;
        
    }
    
    public boolean excluirArquivo(String url) {
        
        boolean excluido;
        
        try {
            File file = new File(url);
            excluido = file.delete();
        } catch (Exception e) {
            excluido = false;
            System.out.println(e.getCause());
        }
        
        return excluido;
        
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public String getCaminho() {
        return caminho;
    }

    public void setCaminho(String caminho) {
        this.caminho = caminho;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public void setProcessando(boolean processando) {
        this.processando = processando;
    }

    public void setPopUp(Component popUp) {
        this.popUp = popUp;
    }
    
}