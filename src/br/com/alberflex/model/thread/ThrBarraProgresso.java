/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.thread;

import java.util.Observable;
import java.util.Observer;
import javax.swing.JProgressBar;

/**
 *
 * @author icorrea
 */
public class ThrBarraProgresso extends Observable implements Runnable {

    //private JProgressBar jpbProgresso;
    private int percInt;

    /*public ThrBarraProgresso(Observer obs, JProgressBar jpbProgresso) {
        addObserver(obs);
        this.jpbProgresso = jpbProgresso;
        this.inicializar();
    }*/
    public ThrBarraProgresso(Observer obs) {
        addObserver(obs);
        this.inicializar();
    }
    
    @Override
    public void run() {
        
        this.atualizaBarra();
        
    }
    
    private void atualizaBarra(){
        
        /*do {
            notifyObservers(this.percInt);
            setChanged(); 
        } while (this.percInt < 100); */
        /*while (this.percInt < 100) {
            //jpbProgresso.setValue(this.percInt);
            //jpbProgresso.repaint();
            //notifyObservers(jpbProgresso);
            notifyObservers(this.percInt);
            setChanged();
        }*/
        
        
    }
    
    private void inicializar() {
        this.percInt = 0;
        //jpbProgresso.setValue(0);
        //jpbProgresso.repaint();
    }

    public void setPercInt(int percInt) {
        this.percInt = percInt;
    }
    
}
