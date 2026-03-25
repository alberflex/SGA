package br.com.alberflex.util;

import API.sysVariaveis;
import br.com.alberflex.dba.DataBase;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class PrintReportJR extends Thread {

    /*
    Tipo determina como o relatório será impresso
    Por exemplo, o relatório de assistência técnica tem um tratamento
     especial referente aos aparâmetros.
    */
    private String tipo;

    private String relatorio;    
    private String codigo;
    private Connection con;
    private DataBase db;

    public PrintReportJR() {
        
    }
    
    public PrintReportJR(String rel, String tipo, String codigo) throws ClassNotFoundException, IOException {

        this.relatorio = rel;
        this.tipo = tipo;
        this.codigo = codigo;
        try {
            this.db = new DataBase();
            this.con = db.getOracleConnection("prd5");
        } catch (SQLException ex) {
            Logger.getLogger(PrintReportJR.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public void run() {

        try {

            //JasperReport jreport = (JasperReport) JRLoader.loadObject((String)this.ctrlRelat.get(lclCodRelat));
            //JasperDesign jdesign = JRXmlLoader.load((String)this.ctrlRelat.get(lclCodRelat));

            JasperReport jreport = JasperCompileManager.compileReport(this.relatorio.replace(".jasper", ".jrxml"));

            // Recupera os parâmetros do relatório para o usuário preencher
            String valor;
            Map param = new HashMap();
            JRParameter[] jparam = jreport.getParameters();
            int x = 0;

            if (this.tipo.equals("")) {

                while (x < jparam.length) {
                    if (jparam[x].isSystemDefined() == false && jparam[x].isForPrompting() == true) {
                        valor = JOptionPane.showInputDialog(jparam[x].getDescription());
                        param.put(jparam[x].getName(), valor);
                    }
                    x++;
                }

            } else if(this.tipo.equals("scrAssistenciaTecnica")) {

                boolean primeiro = true;
                boolean segundo = true;

                while (x < jparam.length) {
                    if (jparam[x].isSystemDefined() == false && jparam[x].isForPrompting() == true) {
                        if (primeiro) {
                            param.put(jparam[x].getName(), sysVariaveis.getCodEmpresa());
                            primeiro = false;
                        } else if (segundo) {
                            param.put(jparam[x].getName(), this.codigo);
                            segundo = false;
                        } else {    
                            param.put(jparam[x].getName(), "0");
                        }
                    }
                    x++;
                }

            }

            JasperPrint jprint = JasperFillManager.fillReport(jreport, param, this.con);
            JasperViewer.viewReport(jprint, false);

        } catch (JRException e) {
            e.printStackTrace();
        }

    }
    
    public void print(String rel, String tipo, String codigo) {
        try {
            (new PrintReportJR(rel, tipo, codigo)).start();
        } catch ( Exception exp ) { 
            exp.printStackTrace(); 
        }
    }
    
}