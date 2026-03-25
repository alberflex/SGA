/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sga12;

import API.sysVariaveis;
import Screen.Principal;
import Screen.scrLogon;
import br.com.alberflex.model.dto.ParametrosSga;
import br.com.alberflex.model.dto.Pedido;
import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UnsupportedLookAndFeelException;

/**
 *
 * @author ddalalibera
 */
public class Main {

    /**
     * Creates a new instance of Main.
     */
    public Main() throws ClassNotFoundException, InstantiationException, IllegalAccessException, UnsupportedLookAndFeelException {
        Thread splash = new Thread(new Splash());
        splash.start();

        try {
            ParametrosSga paramSGA = new ParametrosSga();
            sysVariaveis.setPrazoPedidoNormal(paramSGA.getPrzEntregaMinimo());
            sysVariaveis.setPrazoPedidoEspecial(paramSGA.getPrzEntregaMinimoEsp());
        } catch (Exception e) {
            e.printStackTrace();
        }
        while (splash.getState() != Thread.State.TERMINATED) {
        }

        splash = null;

        scrLogon logon = new scrLogon();
        logon.setVisible(true);

        while (sysVariaveis.getUser() == null) {
            try {
                Thread.sleep(1000 * 1);
            } catch (InterruptedException ex) {
                Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        while (sysVariaveis.getUserGrant("OK") == 0) {
        }

        // Configurações de Custos
        try {
            File file = new File("Custos.properties");
            Properties props = new Properties();
            FileInputStream fis = new FileInputStream(file);
            props.load(fis);
            fis.close();

            sysVariaveis.setMarkupCompradosPecas(Float.parseFloat(props.getProperty("CompradosPC")));
            sysVariaveis.setMarkupCompradosOutros(Float.parseFloat(props.getProperty("CompradosOT")));
        } catch (Exception ex) {
            System.out.println("Não foi possível ler parâmetros de custos.");
        }

        // Configurações SGA Properties - vbignardi 15/09/2020.
        try {
            File file = new File("sga.properties");
            Properties propsSGA = new Properties();
            FileInputStream fis = new FileInputStream(file);
            propsSGA.load(fis);
            fis.close();

            // Define caminho do file server. - vbignardi 16/09/2020.
            sysVariaveis.setFileServer(propsSGA.getProperty("SGAFileServer"));
                
            // Representantes direto fábrica - vbignardi 16/09/2020.
            String[] represFabrica = propsSGA.getProperty("Repres_Fabrica").split(",");
            List lstRepresFabrica = new LinkedList();
            for (String representantes : represFabrica) {
                lstRepresFabrica.add(representantes);
            }
            sysVariaveis.setRepresFabrica(lstRepresFabrica);

        } catch (Exception e) {
            System.out.println("Não foi possivel ler os parâmtros de sga.properties.");
        }

        if (sysVariaveis.getUser() != null) {
            Principal principal = new Principal();
            principal.setVisible(true);
        }
        logon.dispose();
    }

    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, UnsupportedLookAndFeelException {
        Main start = new Main();
    }
}
