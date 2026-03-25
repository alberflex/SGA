/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * API para gerenciar transferências Drag And Drop
 * @author icorrea
 * @since 13/01/2019
 * @version 1.0
 * @source https://www.devmedia.com.br/drag-and-drop-aplicacoes-swing-em-java-parte-02/14824 - by Francisco Voccio Netto
 */
/*public class APIGerenciadorDeTransferencia implements Transferable {

    public static final DataFlavor localStringFlavor = DataFlavor.stringFlavor;
    public static final DataFlavor[] flavors = { APIGerenciadorDeTransferencia.localStringFlavor };
    private static final List flavorList = Arrays.asList(flavors);
    //private Botao botao;
    private DataFlavor nossaOpcao;
    
    public APIGerenciadorDeTransferencia() {
        definirOpcaoDnD();
    }
    
    private void definirOpcaoDnD() {
        try {
          nossaOpcao = new DataFlavor(DataFlavor.javaJVMLocalObjectMimeType
              + ";class=br.javamagazine.telas.util.PainelContainer");
        }
        catch (ClassNotFoundException ex) {
          //tratar
        }
    }
    
    

    public APIGerenciadorDeTransferencia(Botao botao) {
        this();
        this.botao = botao;
    }

    @Override
    public DataFlavor[] getTransferDataFlavors() {
        return flavors;
    }

    @Override
    public boolean isDataFlavorSupported(DataFlavor flavor) {
        return (flavorList.contains(flavor));
    }

    @Override
    public Object getTransferData(DataFlavor flavor) throws UnsupportedFlavorException, IOException {
        if (flavor.equals(nossaOpcao)) {
            return this.botao;
        } else {
            throw new UnsupportedFlavorException(flavor);
        }
    }
    
    public DataFlavor obterNossaOpcao() {
        return nossaOpcao;
    }
    
}*/
