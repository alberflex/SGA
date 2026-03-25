package API;

import Tabelas.tblParametros;
import Tabelas.tblPedidosItens;
import br.com.alberflex.model.dao.PedidoDAO;
import br.com.alberflex.model.dto.Pedido;
import br.com.alberflex.util.Data;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;

/**
 *
 * @author cmestre
 */
public class thrCarteiraPedidos extends Observable implements Runnable {

    public JLabel lblValCart;
    public JLabel lblValBloq;
    public JLabel lblValLib;
    public JLabel lblValEstEmb;
    public JLabel lblValMovEmb;
    public JLabel lblPctBloq;
    public JLabel lblPctLib;
    public JLabel lblPctEstEmb;
    public JLabel lblPctMovEmb;
    public JLabel lblValSemAtu;
    public JLabel lblPctSemAtu;
    public JLabel lblValSemSeg;
    public JLabel lblPctSemSeg;
    public JLabel lblValSem3;
    public JLabel lblPctSem3;
    public JLabel lblValMesAtu;
    public JLabel lblPctMesAtu;
    public JLabel lblValMesSeg;
    public JLabel lblPctMesSeg;
    public JLabel lblValEstBloq;
    public JLabel lblPctEstBloq;
    public JLabel lblValEstLib;
    public JLabel lblPctEstLib;
    public JLabel lblValEstConf;
    public JLabel lblPctEstConf;
    public JLabel lblValMovBloq;
    public JLabel lblPctMovBloq;
    public JLabel lblValMovLib;
    public JLabel lblPctMovLib;
    public JLabel lblValMovConf;
    public JLabel lblPctMovConf;
    public JLabel lblCrit1;

    private tblPedidosItens pedido = new tblPedidosItens();
    private NumberFormat formato = NumberFormat.getCurrencyInstance();

    // Variáveis do primeiro bloco
    private BigDecimal valCart = new BigDecimal(0);
    private BigDecimal valBloq = new BigDecimal(0);
    private BigDecimal valLib = new BigDecimal(0);
    private BigDecimal valMontE = new BigDecimal(0);
    private BigDecimal valMontM = new BigDecimal(0);

    // Variáveis do segundo bloco
    private BigDecimal valCartTemp = new BigDecimal(0);

    // Variáveis do terceiro bloco
    private BigDecimal valMont = new BigDecimal(0);

    // Instancia os objetos do Pedido
    Pedido ped = new Pedido();
    PedidoDAO pedDAO;
    BigDecimal valMontBloq = new BigDecimal(0);
    private String codEmpresa =  (new sysVariaveis()).getCodEmpresa();

    public thrCarteiraPedidos(Observer obs, JLabel lblValCart, JLabel lblValBloq, JLabel lblValLib, JLabel lblValEstEmb, JLabel lblValMovEmb, JLabel lblPctBloq, JLabel lblPctLib, JLabel lblPctEstEmb, JLabel lblPctMovEmb, JLabel lblValSemAtu, JLabel lblPctSemAtu, JLabel lblValSemSeg, JLabel lblPctSemSeg, JLabel lblValSem3, JLabel lblPctSem3, JLabel lblValMesAtu, JLabel lblPctMesAtu, JLabel lblValMesSeg, JLabel lblPctMesSeg, JLabel lblValEstBloq, JLabel lblPctEstBloq, JLabel lblValEstLib, JLabel lblPctEstLib, JLabel lblValEstConf, JLabel lblPctEstConf, JLabel lblValMovBloq, JLabel lblPctMovBloq, JLabel lblValMovLib, JLabel lblPctMovLib, JLabel lblValMovConf, JLabel lblPctMovConf, JLabel lblCrit1) {
        this.addObserver(obs);
        this.lblValCart = lblValCart;
        this.lblValBloq = lblValBloq;
        this.lblValLib = lblValLib;
        this.lblValEstEmb = lblValEstEmb;
        this.lblValMovEmb = lblValMovEmb;
        this.lblPctBloq = lblPctBloq;
        this.lblPctLib = lblPctLib;
        this.lblPctEstEmb = lblPctEstEmb;
        this.lblPctMovEmb = lblPctMovEmb;
        this.lblValSemAtu = lblValSemAtu;
        this.lblPctSemAtu = lblPctSemAtu;
        this.lblValSemSeg = lblValSemSeg;
        this.lblPctSemSeg = lblPctSemSeg;
        this.lblValSem3 = lblValSem3;
        this.lblPctSem3 = lblPctSem3;
        this.lblValMesAtu = lblValMesAtu;
        this.lblPctMesAtu = lblPctMesAtu;
        this.lblValMesSeg = lblValMesSeg;
        this.lblPctMesSeg = lblPctMesSeg;
        this.lblValEstBloq = lblValEstBloq;
        this.lblPctEstBloq = lblPctEstBloq;
        this.lblValEstLib = lblValEstLib;
        this.lblPctEstLib = lblPctEstLib;
        this.lblValEstConf = lblValEstConf;
        this.lblPctEstConf = lblPctEstConf;
        this.lblValMovBloq = lblValMovBloq;
        this.lblPctMovBloq = lblPctMovBloq;
        this.lblValMovLib = lblValMovLib;
        this.lblPctMovLib = lblPctMovLib;
        this.lblValMovConf = lblValMovConf;
        this.lblPctMovConf = lblPctMovConf;
        this.lblCrit1 = lblCrit1;
    }

    public void run() {

        try {
            pedDAO = new PedidoDAO();

            // variáveis do primeiro e segundo bloco
            valCart = pedDAO.getValorCarteira("T", codEmpresa);
            this.notifyObservers(1);
            this.setChanged();
            valBloq = pedDAO.getValorCarteira("B", codEmpresa);
            this.notifyObservers(2);
            this.setChanged();
            valLib = pedDAO.getValorCarteira("N", codEmpresa);
            this.notifyObservers(3);
            this.setChanged();
            valMontE = pedDAO.getValorEmbalados("E", codEmpresa);
            this.notifyObservers(4);
            this.setChanged();
            valMontM = pedDAO.getValorEmbalados("M", codEmpresa);
            this.notifyObservers(5);
            this.setChanged();

            // <!-- Inicio Primeiro bloco -->
            lblValCart.setText(String.valueOf(formato.format(Double.parseDouble(valCart.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblValBloq.setText(String.valueOf(formato.format(Double.parseDouble(valBloq.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblValLib.setText(String.valueOf(formato.format(Double.parseDouble(valLib.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblValEstEmb.setText(String.valueOf(formato.format(Double.parseDouble(valMontE.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblValMovEmb.setText(String.valueOf(formato.format(Double.parseDouble(valMontM.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            this.notifyObservers(6);
            this.setChanged();

            lblPctBloq.setText(valBloq.divide(valCart, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            lblPctLib.setText(valLib.divide(valCart, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            lblPctEstEmb.setText(valMontE.divide(valCart, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            lblPctMovEmb.setText(valMontM.divide(valCart, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(7);
            this.setChanged();
            // <!-- Fim Primeiro bloco -->

            // <!-- Inicio Segundo bloco -->
            Data datHoje = new Data();
            Data datDom = new Data();
            Data datSab = new Data();

            // Recupera semana atual
            datDom.setData(datHoje.getSomaDias(datHoje.getDate(), 1 - datHoje.getDiaSemana()));
            datSab.setData(datHoje.getSomaDias(datHoje.getDate(), 7 - datHoje.getDiaSemana()));
            valCartTemp = pedDAO.getValorCarteira("T", datDom, datSab, codEmpresa);
            valLib = pedDAO.getValorCarteira("N", datDom, datSab, codEmpresa);
            lblValSemAtu.setText(String.valueOf(formato.format(Double.parseDouble(valLib.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            this.notifyObservers(8);
            this.setChanged();

            lblPctSemAtu.setText(valLib.divide(valCartTemp, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(9);
            this.setChanged();

            // Recuperar valores da semana seguinte
            datDom.setData(datDom.getSomaDias(datDom.getDate(), 7));
            datSab.setData(datSab.getSomaDias(datSab.getDate(), 7));
            valCartTemp = pedDAO.getValorCarteira("T", datDom, datSab, codEmpresa);
            valLib = pedDAO.getValorCarteira("N", datDom, datSab, codEmpresa);
            lblValSemSeg.setText(String.valueOf(formato.format(Double.parseDouble(valLib.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctSemSeg.setText(valLib.divide(valCartTemp, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            
            this.notifyObservers(10);
            this.setChanged();

            // Recuperar valores da terceira semana
            datDom.setData(datDom.getSomaDias(datDom.getDate(), 7));
            datSab.setData(datSab.getSomaDias(datSab.getDate(), 7));
            valCartTemp = pedDAO.getValorCarteira("T", datDom, datSab, codEmpresa);
            valLib = pedDAO.getValorCarteira("N", datDom, datSab, codEmpresa);
            lblValSem3.setText(String.valueOf(formato.format(Double.parseDouble(valLib.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctSem3.setText(valLib.divide(valCartTemp, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(11);
            this.setChanged();

            // Recuperar valores do mes atual
            valCartTemp = pedDAO.getValorCarteira("T", datHoje.getMes(1), codEmpresa);
            valLib = pedDAO.getValorCarteira("N", datHoje.getMes(1), codEmpresa);
            lblValMesAtu.setText(String.valueOf(formato.format(Double.parseDouble(valLib.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctMesAtu.setText(valLib.divide(valCartTemp, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(12);
            this.setChanged();

            // Recuperar valores do mes seguinte
            valCartTemp = pedDAO.getValorCarteira("T", datHoje.getMes(1) + 1, codEmpresa);
            valLib = pedDAO.getValorCarteira("N", datHoje.getMes(1) + 1, codEmpresa);
            lblValMesSeg.setText(String.valueOf(formato.format(Double.parseDouble(valLib.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctMesSeg.setText(valLib.divide(valCartTemp, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(13);
            this.setChanged();
            // <!-- Fim Segundo bloco -->

            // <!-- Inicio Terceiro bloco -->
            valMont = pedDAO.getValorEmbaladosRegra("E", "B", codEmpresa);
            lblValEstBloq.setText(String.valueOf(formato.format(Double.parseDouble(valMont.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctEstBloq.setText(valMont.divide(valMontE, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(14);
            this.setChanged();

            valMont = pedDAO.getValorEmbaladosRegra("E", "N", codEmpresa);
            lblValEstLib.setText(String.valueOf(formato.format(Double.parseDouble(valMont.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctEstLib.setText(valMont.divide(valMontE, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(15);
            this.setChanged();

            valMont = pedDAO.getValorEmbaladosRegra("E", "C", codEmpresa);
            lblValEstConf.setText(String.valueOf(formato.format(Double.parseDouble(valMont.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctEstConf.setText(valMont.divide(valMontE, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(16);
            this.setChanged();
            // <!-- Fim Terceiro bloco -->

            // <!-- Inicio Quarto bloco -->
            valMont = pedDAO.getValorEmbaladosRegra("M", "B", codEmpresa);
            lblValMovBloq.setText(String.valueOf(formato.format(Double.parseDouble(valMont.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctMovBloq.setText(valMont.divide(valMontM, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(17);
            this.setChanged();

            valMont = pedDAO.getValorEmbaladosRegra("M", "N", codEmpresa);
            lblValMovLib.setText(String.valueOf(formato.format(Double.parseDouble(valMont.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctMovLib.setText(valMont.divide(valMontM, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(18);
            this.setChanged();

            valMont = pedDAO.getValorEmbaladosRegra("M", "C", codEmpresa);
            lblValMovConf.setText(String.valueOf(formato.format(Double.parseDouble(valMont.setScale(2, BigDecimal.ROUND_HALF_UP).toString()))));
            lblPctMovConf.setText(valMont.divide(valMontM, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + "%");
            this.notifyObservers(19);
            this.setChanged();
            // <!-- Fim Quarto bloco -->

            // Se quantidade de estofados da semana ultrapassar o limite estipulado exibe mensagem de aviso
            tblParametros tblParametros = new tblParametros();
            tblParametros.Buscar();
            this.notifyObservers(20);
            this.setChanged();

            if (pedDAO.getQtdEstofados(datDom, datSab, codEmpresa) > tblParametros.getInt("qtd_lim_estof_semana")) {
                lblCrit1.setText("Entrega de estofados na semana atual: quantidade excedida!");
            } else {
                lblCrit1.setText("Entrega de estofados na semana atual: quantidade normal!");
            }
            this.notifyObservers(new Boolean(true));
            this.setChanged();

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(thrCarteiraPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(thrCarteiraPedidos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            
        }
                
    }

    public NumberFormat getFormato() {
        return formato;
    }

    public void setFormato(NumberFormat formato) {
        this.formato = formato;
    }

    public Pedido getPed() {
        return ped;
    }

    public void setPed(Pedido ped) {
        this.ped = ped;
    }

    public PedidoDAO getPedDAO() {
        return pedDAO;
    }

    public void setPedDAO(PedidoDAO pedDAO) {
        this.pedDAO = pedDAO;
    }

    public tblPedidosItens getPedido() {
        return pedido;
    }

    public void setPedido(tblPedidosItens pedido) {
        this.pedido = pedido;
    }

    public BigDecimal getValBloq() {
        return valBloq;
    }

    public void setValBloq(BigDecimal valBloq) {
        this.valBloq = valBloq;
    }

    public BigDecimal getValCart() {
        return valCart;
    }

    public void setValCart(BigDecimal valCart) {
        this.valCart = valCart;
    }

    public BigDecimal getValCartTemp() {
        return valCartTemp;
    }

    public void setValCartTemp(BigDecimal valCartTemp) {
        this.valCartTemp = valCartTemp;
    }

    public BigDecimal getValLib() {
        return valLib;
    }

    public void setValLib(BigDecimal valLib) {
        this.valLib = valLib;
    }

    public BigDecimal getValMont() {
        return valMont;
    }

    public void setValMont(BigDecimal valMont) {
        this.valMont = valMont;
    }

    public BigDecimal getValMontBloq() {
        return valMontBloq;
    }

    public void setValMontBloq(BigDecimal valMontBloq) {
        this.valMontBloq = valMontBloq;
    }

    public BigDecimal getValMontE() {
        return valMontE;
    }

    public void setValMontE(BigDecimal valMontE) {
        this.valMontE = valMontE;
    }

    public BigDecimal getValMontM() {
        return valMontM;
    }

    public void setValMontM(BigDecimal valMontM) {
        this.valMontM = valMontM;
    }

}
