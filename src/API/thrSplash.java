/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author tsutilo
 */
public class thrSplash extends Observable implements Runnable {

    public thrSplash(Observer obs) {
        this.addObserver(obs);
    }

    public void run() {
        setChanged();
        notifyObservers(0);
        for (int i = 0; i <= 100; i++) {
            setChanged();
            notifyObservers(i);
            try {
                Thread.sleep(50);
            } catch (InterruptedException ex) {
                Logger.getLogger(thrSplash.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
