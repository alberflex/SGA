/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen;

import API.sysVariaveis;
import br.com.alberflex.model.dao.ParametrosSgaDAO;
import br.com.alberflex.model.dto.ParametrosSga;

/**
 *
 * @author fveloso
 */
public class Atualizacao extends Thread {

    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    public Atualizacao() {
    }

    @Override
    public void run() {
        try {
            ParametrosSga paramSGA = new ParametrosSga();
            ParametrosSgaDAO paramSGADao = new ParametrosSgaDAO();
            paramSGA = paramSGADao.getParametros(codEmpresa);

            // mantem o sistema operando enquanto não estiver em manutenção
            while ( paramSGA.getManutencao().trim().equals("N") ) {
                Thread.sleep(1000 * 60 * 1);
                paramSGA = paramSGADao.getParametros(codEmpresa);
            }
            System.exit(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
