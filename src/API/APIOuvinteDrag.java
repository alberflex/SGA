/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import java.awt.datatransfer.Transferable;
import java.awt.dnd.DragGestureEvent;
import java.awt.dnd.DragGestureListener;
import java.awt.dnd.DragSource;
import java.awt.dnd.InvalidDnDOperationException;
import java.awt.dnd.*;

/**
 * API para gerenciar transferências Drag And Drop
 * @author icorrea
 * @since 13/01/2019
 * @version 1.0
 * @source https://www.devmedia.com.br/drag-and-drop-aplicacoes-swing-em-java-parte-03/14825 - by Francisco Voccio Netto
 */
/*public class APIOuvinteDrag implements DragGestureListener  {

    private static final long serialVersionUID = 2348726570484800827L;
    //private Botao botaoDrag;
    
    public APIOuvinteDrag(Botao botao) {
        this.botaoDrag = botao;
    }
    
    @Override
    public void dragGestureRecognized(DragGestureEvent e) {
        if ((e.getDragAction() & botaoDrag.obterAcaoDrag()) == 0) { return; }
        if (botaoDrag instanceof ComponenteDragImpl) {
            Transferable transferable = new APIGerenciadorDeTransferencia(this.botaoDrag);
            try {
                e.startDrag(DragSource.DefaultCopyNoDrop, transferable, this.botaoDrag.obterDSListener());
            } catch (InvalidDnDOperationException idoe) {
                //Tratar
            }
        }
    }
    
}*/
