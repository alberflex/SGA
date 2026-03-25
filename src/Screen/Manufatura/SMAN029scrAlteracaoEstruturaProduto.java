package Screen.Manufatura;

import API.sysVariaveis;
import br.com.alberflex.model.thread.ThrAlteracaoEstruturaProduto;
import br.com.alberflex.model.dao.EstrutGradeDAO;
import br.com.alberflex.model.dto.EstrutGrade;
import java.awt.Color;
import java.awt.Font;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Observable;
import java.util.Observer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author tsutilo
 */
public class SMAN029scrAlteracaoEstruturaProduto extends javax.swing.JInternalFrame implements Observer {

    //private String recebe;
    private Date datAtualiza = null;
    SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
    private String msgErros = "";
    
    /**
     * Creates new form NewJInternalFrame
     */
    public SMAN029scrAlteracaoEstruturaProduto() {
        initComponents();
        jpbProces.setVisible(false);
    }

    @Override
    public void update(Observable o, Object arg) {
        
        // Implementado barra de progresso - icorrea - #49542 - 11/10/2019
        if (arg instanceof Integer) {
            jpbProces.setValue((Integer)arg);
            jpbProces.repaint();
            if (jpbProces.getValue() == 100) {
                jpbProces.setVisible(false);
            }
        }
        
    }

    public void limpaCampos() {
        txtCodItemAntigo.setText("");
        txtCodItemNovo.setText("");
        txtDatasubstituicao.setText("");
        txtCodItemFinal.setText("");
        txtCodGrade1.setText("");
        txtCodGrade2.setText("");
        txtCodGrade3.setText("");
        txtCodGrade4.setText("");
        txtCodGrade5.setText("");
    }

    public void updatePainel() {
        pnlItemCompleto.repaint();
        pnlItemCompleto.updateUI();
        pnlItemCompleto.revalidate();
    }

    private String formataCampo(String c, int t) {

        String r;
        r = c;

        for (int i = c.length(); i < t; i++) {
            r += " ";
        }
        return r;

    }

    public void atualizaPainel(String codItem, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {
        //###
        EstrutGrade dto = new EstrutGrade();
        EstrutGradeDAO egDAO = new EstrutGradeDAO();

        List<EstrutGrade> listItem = new LinkedList<EstrutGrade>();

        listItem = egDAO.getItem(codItem, codEmpresa);

        if (!(listItem.isEmpty())) {
            JCheckBox[] rbtcomponentes = new JCheckBox[listItem.size()];
            String grade  = "";
            String texto = "";
            String receber = "";

            for (int i = 0; i < listItem.size(); i++) {
                dto = listItem.get(i);

                 grade = dto.getCodGrade1().toUpperCase().trim() + " "
                        + dto.getCodGrade2().toUpperCase().trim() + " "
                        + dto.getCodGrade3().toUpperCase().trim() + " "
                        + dto.getCodGrade4().toUpperCase().trim() + " "
                        + dto.getCodGrade5().toUpperCase().trim();

                 texto = " " + dto.getItemPai().getCodItem() + " - "
                        + grade + " - "
                        + dto.getDenItem();

                 receber = dto.getItemPai().getCodItem() + "*"
                        + dto.getCodGrade1().toUpperCase().trim() + "*"
                        + dto.getCodGrade2().toUpperCase().trim() + "*"
                        + dto.getCodGrade3().toUpperCase().trim() + "*"
                        + dto.getCodGrade4().toUpperCase().trim() + "*"
                        + dto.getCodGrade5().toUpperCase().trim() + "*"
                        + dto.getDatValidadeIni() + "*"
                        + dto.getDatValidadeFim() + "*"
                        + dto.getEmpresa().getCodEmpresa() + "*"
                        + dto.getItemCompon().getCodItem() + "*"
                        + dto.getCodGradeComp1() + "*"
                        + dto.getCodGradeComp2() + "*"
                        + dto.getCodGradeComp3() + "*"
                        + dto.getCodGradeComp4() + "*"
                        + dto.getCodGradeComp5() + "*"
                        + dto.getQtdNecessaria() + "*"
                        + dto.getPctRefug() + "*"
                        + dto.getTmpRessupSobr() + "*"
                        + dto.getCodCentCusto() + "*"
                        + dto.getCodCompCusto() + "*"
                        + dto.getNumSequencia() + "*"
                        + dto.getParametros() + "*"
                        + dto.getCodPosicao() + "*"
                        + dto.getTexto();


                rbtcomponentes[i] = new JCheckBox();
                rbtcomponentes[i].setFont(new Font("Courier New", 0, 12));
                rbtcomponentes[i].setBackground(Color.white);
                rbtcomponentes[i].setForeground(new Color(43, 124, 251));
                rbtcomponentes[i].setText(texto);
                rbtcomponentes[i].setName(receber);

                rbtcomponentes[i].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                rbtcomponentes[i].setMargin(new java.awt.Insets(0, 0, 0, 0));
                rbtcomponentes[i].setMaximumSize(new java.awt.Dimension(1100, 20));
                rbtcomponentes[i].setMinimumSize(new java.awt.Dimension(30, 20));
                rbtcomponentes[i].setPreferredSize(new java.awt.Dimension(30, 20));
                pnlItemCompleto.add(rbtcomponentes[i]);
            }
            updatePainel();
            btnAtualiza.setEnabled(false);
            btnLimpar.setEnabled(true);
        } else {
            JOptionPane.showMessageDialog(null, "Não foi localizado nenhum Item!");
        }
    }

    public void atualizaPainel(String codItem, String codItemFinal, String codEmpresa) throws ClassNotFoundException, IOException, SQLException {
        EstrutGrade dto = new EstrutGrade();
        EstrutGradeDAO egDAO = new EstrutGradeDAO();

        List<EstrutGrade> listItem = new LinkedList<EstrutGrade>();

        listItem = egDAO.getItem(codItem, codItemFinal, codEmpresa);

        if (!(listItem.isEmpty())) {
            JCheckBox[] rbtcomponentes = new JCheckBox[listItem.size()];
            for (int i = 0; i < listItem.size(); i++) {
                dto = listItem.get(i);

                String grade = dto.getCodGrade1().toUpperCase().trim() + " "
                        + dto.getCodGrade2().toUpperCase().trim() + " "
                        + dto.getCodGrade3().toUpperCase().trim() + " "
                        + dto.getCodGrade4().toUpperCase().trim() + " "
                        + dto.getCodGrade5().toUpperCase().trim();

                String texto = " " + dto.getItemPai().getCodItem() + " - "
                        + grade + " - "
                        + dto.getDenItem();

                String receber = dto.getItemPai().getCodItem() + "*"
                        + dto.getCodGrade1().toUpperCase().trim() + "*"
                        + dto.getCodGrade2().toUpperCase().trim() + "*"
                        + dto.getCodGrade3().toUpperCase().trim() + "*"
                        + dto.getCodGrade4().toUpperCase().trim() + "*"
                        + dto.getCodGrade5().toUpperCase().trim() + "*"
                        + dto.getDatValidadeIni() + "*"
                        + dto.getDatValidadeFim() + "*"
                        + dto.getEmpresa().getCodEmpresa() + "*"
                        + dto.getItemCompon().getCodItem() + "*"
                        + dto.getCodGradeComp1() + "*"
                        + dto.getCodGradeComp2() + "*"
                        + dto.getCodGradeComp3() + "*"
                        + dto.getCodGradeComp4() + "*"
                        + dto.getCodGradeComp5() + "*"
                        + dto.getQtdNecessaria() + "*"
                        + dto.getPctRefug() + "*"
                        + dto.getTmpRessupSobr() + "*"
                        + dto.getCodCentCusto() + "*"
                        + dto.getCodCompCusto() + "*"
                        + dto.getNumSequencia() + "*"
                        + dto.getParametros() + "*"
                        + dto.getCodPosicao() + "*"
                        + dto.getTexto();

                rbtcomponentes[i] = new JCheckBox();
                rbtcomponentes[i].setFont(new Font("Courier New", 0, 12));
                rbtcomponentes[i].setBackground(Color.white);
                rbtcomponentes[i].setForeground(new Color(43, 124, 251));
                rbtcomponentes[i].setText(texto);
                rbtcomponentes[i].setName(receber);

                rbtcomponentes[i].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                rbtcomponentes[i].setMargin(new java.awt.Insets(0, 0, 0, 0));
                rbtcomponentes[i].setMaximumSize(new java.awt.Dimension(1100, 20));
                rbtcomponentes[i].setMinimumSize(new java.awt.Dimension(30, 20));
                rbtcomponentes[i].setPreferredSize(new java.awt.Dimension(30, 20));
                pnlItemCompleto.add(rbtcomponentes[i]);
            }
            updatePainel();
            btnAtualiza.setEnabled(false);
            btnLimpar.setEnabled(true);
        } else {
            JOptionPane.showMessageDialog(null, "Não foi localizado nenhum Item!");
        }
    }

    public void atualizaPainel(String codItem, String codItemFinal, String grade1, String grade2,
            String grade3, String grade4, String grade5, String codEmpresa)
            throws ClassNotFoundException, IOException, SQLException {
        EstrutGrade dto = new EstrutGrade();
        EstrutGradeDAO egDAO = new EstrutGradeDAO();

        List<EstrutGrade> listItem = new LinkedList<EstrutGrade>();

        listItem = egDAO.getItem(codItem, codItemFinal, grade1, grade2, grade3,
                grade4, grade5, codEmpresa);

        if (!(listItem.isEmpty())) {
            JCheckBox[] rbtcomponentes = new JCheckBox[listItem.size()];
            for (int i = 0; i < listItem.size(); i++) {
                dto = listItem.get(i);


                String grade = dto.getCodGrade1().toUpperCase().trim() + " "
                        + dto.getCodGrade2().toUpperCase().trim() + " "
                        + dto.getCodGrade3().toUpperCase().trim() + " "
                        + dto.getCodGrade4().toUpperCase().trim() + " "
                        + dto.getCodGrade5().toUpperCase().trim();

                String texto = " " + dto.getItemPai().getCodItem() + " - "
                        + grade + " - "
                        + dto.getDenItem();

                String receber = dto.getItemPai().getCodItem() + "*"
                        + dto.getCodGrade1().toUpperCase().trim() + "*"
                        + dto.getCodGrade2().toUpperCase().trim() + "*"
                        + dto.getCodGrade3().toUpperCase().trim() + "*"
                        + dto.getCodGrade4().toUpperCase().trim() + "*"
                        + dto.getCodGrade5().toUpperCase().trim() + "*"
                        + dto.getDatValidadeIni() + "*"
                        + dto.getDatValidadeFim() + "*"
                        + dto.getEmpresa().getCodEmpresa() + "*"
                        + dto.getItemCompon().getCodItem() + "*"
                        + dto.getCodGradeComp1() + "*"
                        + dto.getCodGradeComp2() + "*"
                        + dto.getCodGradeComp3() + "*"
                        + dto.getCodGradeComp4() + "*"
                        + dto.getCodGradeComp5() + "*"
                        + dto.getQtdNecessaria() + "*"
                        + dto.getPctRefug() + "*"
                        + dto.getTmpRessupSobr() + "*"
                        + dto.getCodCentCusto() + "*"
                        + dto.getCodCompCusto() + "*"
                        + dto.getNumSequencia() + "*"
                        + dto.getParametros() + "*"
                        + dto.getCodPosicao() + "*"
                        + dto.getTexto();

                rbtcomponentes[i] = new JCheckBox();
                rbtcomponentes[i].setFont(new Font("Courier New", 0, 12));
                rbtcomponentes[i].setBackground(Color.white);
                rbtcomponentes[i].setForeground(new Color(43, 124, 251));
                rbtcomponentes[i].setText(texto);
                rbtcomponentes[i].setName(receber);

                rbtcomponentes[i].setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
                rbtcomponentes[i].setMargin(new java.awt.Insets(0, 0, 0, 0));
                rbtcomponentes[i].setMaximumSize(new java.awt.Dimension(1100, 20));
                rbtcomponentes[i].setMinimumSize(new java.awt.Dimension(30, 20));
                rbtcomponentes[i].setPreferredSize(new java.awt.Dimension(30, 20));
                pnlItemCompleto.add(rbtcomponentes[i]);
            }
            updatePainel();
            btnAtualiza.setEnabled(false);
            btnLimpar.setEnabled(true);
        } else {
            JOptionPane.showMessageDialog(null, "Não foi localizado nenhum Item!");
        }
    }

    public boolean validarCampos() {
        boolean toReturn = true;
        EstrutGradeDAO dao = new EstrutGradeDAO();

        txtCodItemAntigo.setText(txtCodItemAntigo.getText().toUpperCase().trim());
        if (!dao.validarItem(txtCodItemAntigo.getText().toUpperCase().trim()) && !txtCodItemAntigo.getText().toUpperCase().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Item " + txtCodItemAntigo.getText().toUpperCase().trim() + " não cadastrado!");
            txtCodItemAntigo.setText("");
            txtCodItemAntigo.requestFocus();
            toReturn = false;
        }

        txtCodItemNovo.setText(txtCodItemNovo.getText().toUpperCase().trim());
        if (!dao.validarItem(txtCodItemNovo.getText().toUpperCase().trim()) && !txtCodItemNovo.getText().toUpperCase().trim().equals("")) {
            JOptionPane.showMessageDialog(null, "Item " + txtCodItemNovo.getText().toUpperCase().trim() + " não cadastrado!");
            txtCodItemNovo.setText("");
            txtCodItemNovo.requestFocus();
            toReturn = false;
        }

        //if (!txtDatasubstituicao.getText().equals("")) {
        SimpleDateFormat sf = new SimpleDateFormat("dd/MM/YYYY");
        try {
            java.util.Date dat = (java.util.Date) sf.parse(txtDatasubstituicao.getText());
            //System.out.println("teste " + dat);
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(null, "Favor informar uma data válida!");
            //Logger.getLogger(SMAN029scrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
            toReturn = false;
        }
        //}
        
        // Limpa mensagem de erros
        this.msgErros = "";
        
        return toReturn;
    }

    /* Alterado método - #49542
    public boolean alteraItem(String codEmpresa) throws ClassNotFoundException, SQLException, IOException, ParseException {
        boolean ok = false;
        boolean painel = false;
        boolean listagem = true;
        EstrutGrade dto = new EstrutGrade();
        EstrutGradeDAO dao = new EstrutGradeDAO();
        AlbEstrutGradeLog estgralogdto = new AlbEstrutGradeLog();
        AlbEstrutGradeLogDAO estgralogdao = new AlbEstrutGradeLogDAO();
        AuditItem audititem = new AuditItem();
        AuditItemDAO auditItemDAO = new AuditItemDAO();

        //if (listagem) {
        for (int i = 0; i < pnlItemCompleto.getComponentCount(); i++) {
            if (pnlItemCompleto.getComponent(i) instanceof JCheckBox) {
                if (((JCheckBox) pnlItemCompleto.getComponent(i)).isSelected()) {
                    painel = true;
                }
            }
        }
        //}

        if (painel) {
            //cria uma tabela do que foi alterado com os registros dos dados alterados
            for (int i = 0; i < pnlItemCompleto.getComponentCount(); i++) {
                if (pnlItemCompleto.getComponent(i) instanceof JCheckBox) {
                    if (((JCheckBox) pnlItemCompleto.getComponent(i)).isSelected()) {
                        //validar se existe na estrutura
                        recebe = (new String(((JCheckBox) pnlItemCompleto.getComponent(i)).getName())).toString();
                        String[] campoTela = recebe.split("\\*");
                        if (!dao.validarExisteItemNovoEstrutura(codEmpresa, formataCampo(campoTela[0].toString(), 15),
                                formataCampo(campoTela[1].toString(), 15), formataCampo(campoTela[2].toString(), 15),
                                formataCampo(campoTela[3].toString(), 15), formataCampo(campoTela[4].toString(), 15),
                                formataCampo(campoTela[5].toString(), 15), txtCodItemNovo.getText())) {
                            /*recebe = (new String(((JCheckBox) pnlItemCompleto.getComponent(i)).getName())).toString();
                             String[] campoTela = recebe.split("\\*");*/

    /*                        Date datFinal = null;
                            Date datInicial = null;
                            String codCompCusto = "";
                            if (!(campoTela[7].toString() == null ? "null" == null : campoTela[7].toString().equals("null"))) {
                                datFinal = Date.valueOf(campoTela[7]);
                            }
                            if (!(campoTela[6].toString() == null ? "null" == null : campoTela[6].toString().equals("null"))) {
                                datInicial = Date.valueOf(campoTela[6]);
                            }
                            if (campoTela[19].toString().trim().equals("null")) {
                                codCompCusto = "";
                            } else {
                                codCompCusto = campoTela[19].toString().trim();
                            }

                            estgralogdao.insereLogEstrutGrade(txtCodItemAntigo.getText(),
                                    txtCodItemNovo.getText(), campoTela[0].toString(),
                                    campoTela[1].toString(), campoTela[2].toString(),
                                    campoTela[3].toString(), campoTela[4].toString(),
                                    campoTela[5].toString(),
                                    datInicial,
                                    (new Data()).getDateSQL(txtDatasubstituicao.getText(), "dd/MM/yyyy"),
                                    datFinal, null, sysVariaveis.getUser(), codEmpresa);

                            String texto = "MODIFICADO O ITEM " + txtCodItemAntigo.getText().trim() + " PARA " + txtCodItemNovo.getText().trim() + " DO COD_ITEM_PAI IGUAL À " + campoTela[0].toString() + ".";
                            String numPrograma = "SMAN029";
                            Date datCadastro = auditItemDAO.getDatCadastro(txtCodItemAntigo.getText(), codEmpresa);
                            Date datAtualizCad = auditItemDAO.getDatAtualizCad(txtCodItemAntigo.getText(), codEmpresa);
                            int revisao = auditItemDAO.getNumRevisao(txtCodItemAntigo.getText(), codEmpresa);
                            String horaProces = new java.text.SimpleDateFormat("hh:mm:ss").format(new java.util.Date());

                            auditItemDAO.insereLog(codEmpresa, txtCodItemAntigo.getText(), texto, numPrograma,
                                    datCadastro, datAtualizCad, revisao, horaProces, sysVariaveis.getUser());


                            if (dao.bloquearItemAntigo(codEmpresa, formataCampo(campoTela[0].toString(), 15),
                                    formataCampo(campoTela[1].toString(), 15), formataCampo(campoTela[2].toString(), 15),
                                    formataCampo(campoTela[3].toString(), 15), formataCampo(campoTela[4].toString(), 15),
                                    formataCampo(campoTela[5].toString(), 15), 
                                    txtCodItemAntigo.getText(),(new Data()).getDateSQL(txtDatasubstituicao.getText(), "dd/MM/yyyy"))) {

                                ok = dao.atualizaItem(campoTela[8].toString(),
                                        formataCampo(campoTela[0].toString(), 15),
                                        formataCampo(campoTela[1].toString(), 15),
                                        formataCampo(campoTela[2].toString(), 15),
                                        formataCampo(campoTela[3].toString(), 15),
                                        formataCampo(campoTela[4].toString(), 15),
                                        formataCampo(campoTela[5].toString(), 15),
                                        formataCampo(txtCodItemNovo.getText().trim(), 15),
                                        formataCampo(campoTela[10].toString(), 15),
                                        formataCampo(campoTela[11].toString(), 15),
                                        formataCampo(campoTela[12].toString(), 15),
                                        formataCampo(campoTela[13].toString(), 15),
                                        formataCampo(campoTela[14].toString(), 15),
                                        Double.parseDouble(campoTela[15].toString()),
                                        Double.parseDouble(campoTela[16].toString()),
                                        (new Data()).getDateSQL(txtDatasubstituicao.getText(), "dd/MM/yyyy"),
                                        null,
                                        Integer.parseInt(campoTela[17].toString()),
                                        Integer.parseInt(campoTela[18].toString()),
                                        codCompCusto.trim(),
                                        Integer.parseInt(campoTela[20].toString()),
                                        campoTela[21].toString().trim(),
                                        //Integer.parseInt(campoTela[22].toString()), #48607 - icorrea - 04/06/2019 - Retirado parâmetro
                                        campoTela[23].trim());

                            } else {
                                this.msgErros += " - Erro ao bloquear item antigo - " + campoTela[0].toString() + "\n";
                            }
                        }
                    }
                }
            }
        }/* else {

         List<EstrutGrade> listTodosItens = new LinkedList<EstrutGrade>();

         listTodosItens = dao.getBuscarItem(codEmpresa, txtCodItemAntigo.getText());

         for (EstrutGrade estrutGrade : listTodosItens) {
         EstrutGrade eg = estrutGrade;

         estgralogdao.insereLogEstrutGrade(txtCodItemAntigo.getText(),
         txtCodItemNovo.getText(), eg.getCod_item_pai(), eg.getCod_grade_1(),
         eg.getCod_grade_2(), eg.getCod_grade_3(), eg.getCod_grade_4(),
         eg.getCod_grade_5(), eg.getDat_validade_ini(),
         (new Data()).getDateSQL(txtDatasubstituicao.getText(), "dd/MM/yyyy"),
         eg.getDat_validade_fim(), null, sysVariaveis.getUser(), codEmpresa);

         String texto = "MODIFICADO O ITEM " + txtCodItemAntigo.getText().trim() + " PARA " + txtCodItemNovo.getText().trim() + " DO COD_ITEM_PAI IGUAL À " + eg.getCod_item_pai() + ".";
         String numPrograma = "SMAN029";
         Date datCadastro = auditItemDAO.getDatCadastro(txtCodItemAntigo.getText(), codEmpresa);
         Date datAtualizCad = auditItemDAO.getDatAtualizCad(txtCodItemAntigo.getText(), codEmpresa);
         int revisao = auditItemDAO.getNumRevisao(txtCodItemAntigo.getText(), codEmpresa);
         String horaProces = new java.text.SimpleDateFormat("hh:mm:ss").format(new java.util.Date());

         auditItemDAO.insereLog("01", txtCodItemAntigo.getText(), texto, numPrograma,
         datCadastro, datAtualizCad, revisao, horaProces, sysVariaveis.getUser());

         if (dao.bloquearItemAntigo("01",
         formataCampo(eg.getCod_item_pai().trim(), 15),
         formataCampo(eg.getCod_grade_1().trim(), 15),
         formataCampo(eg.getCod_grade_2().trim(), 15),
         formataCampo(eg.getCod_grade_3().trim(), 15),
         formataCampo(eg.getCod_grade_4().trim(), 15),
         formataCampo(eg.getCod_grade_5().trim(), 15),
         formataCampo(txtCodItemAntigo.getText().trim(), 15))) {

         String codCompCusto = "";
         if ("null".equals(eg.getCod_comp_custo())) {
         codCompCusto = "";
         } else {
         codCompCusto = eg.getCod_comp_custo();
         }

         ok = dao.atualizaItem(eg.getCod_empresa().toString(),
         formataCampo(eg.getCod_item_pai().trim(), 15),
         formataCampo(eg.getCod_grade_1().trim(), 15),
         formataCampo(eg.getCod_grade_2().trim().toString(), 15),
         formataCampo(eg.getCod_grade_3().trim().toString(), 15),
         formataCampo(eg.getCod_grade_4().trim().toString(), 15),
         formataCampo(eg.getCod_grade_5().trim().toString(), 15),
         formataCampo(txtCodItemNovo.getText().trim(), 15),
         formataCampo(eg.getCod_grade_comp_1().trim(), 15),
         formataCampo(eg.getCod_grade_comp_2().trim(), 15),
         formataCampo(eg.getCod_grade_comp_3().trim(), 15),
         formataCampo(eg.getCod_grade_comp_4().trim(), 15),
         formataCampo(eg.getCod_grade_comp_5().trim(), 15),
         eg.getQtd_necessaria(),
         eg.getPct_refug(),
         eg.getDat_validade_ini(),
         null,
         eg.getTmp_ressup_sobr(),
         eg.getCod_cent_custo(),
         codCompCusto,
         eg.getNum_sequencia(),
         eg.getParamentro(),
         eg.getCod_posicao(),
         eg.getTexto());
         }
         }
         }*/

    /*    pnlItemCompleto.removeAll();
        limpaCampos();
        updatePainel();
        return ok;
    }*/
    public void alteraItem(String codEmpresa) throws ClassNotFoundException, SQLException, IOException, ParseException {
        
        //// Criado novo método alteraItem, para fazer o processamento utilizando Thread.
        // icorrea - #49542 - 11/10/2019
        
        jpbProces.setValue(0);
        jpbProces.setVisible(true);
        jpbProces.repaint();
        ArrayList<String> listAltera = new ArrayList<>();
        
        for (int i = 0; i < pnlItemCompleto.getComponentCount(); i++) {
            if (pnlItemCompleto.getComponent(i) instanceof JCheckBox) {
                if (((JCheckBox) pnlItemCompleto.getComponent(i)).isSelected()) {
                    String recebe = (new String(((JCheckBox) pnlItemCompleto.getComponent(i)).getName())).toString();
                    listAltera.add(recebe);
                }
            }
        }
        
        updatePainel();
        
        Thread thrProces = new Thread(new ThrAlteracaoEstruturaProduto(this, this, listAltera, 
                txtCodItemAntigo.getText(), txtCodItemNovo.getText(), txtDatasubstituicao.getText()));
        thrProces.start();
        
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDados = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCodItemAntigo = new javax.swing.JTextField();
        txtCodItemNovo = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtDatasubstituicao = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtCodItemFinal = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtCodGrade2 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtCodGrade3 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtCodGrade1 = new javax.swing.JTextField();
        txtCodGrade4 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtCodGrade5 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        pnlControle = new javax.swing.JPanel();
        btnCancelar = new javax.swing.JButton();
        btnOk = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnAtualiza = new javax.swing.JButton();
        btnDesmarcar = new javax.swing.JButton();
        btnSelecionar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlItemCompleto = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jpbProces = new javax.swing.JProgressBar();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.HIDE_ON_CLOSE);
        setTitle("SMAN029 - Alteração da Estrutura do Produto");
        setPreferredSize(new java.awt.Dimension(792, 564));
        getContentPane().setLayout(null);

        pnlDados.setBackground(new java.awt.Color(208, 224, 246));
        pnlDados.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        pnlDados.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel1.setText("Código do Item Antigo:");
        pnlDados.add(jLabel1);
        jLabel1.setBounds(10, 10, 132, 14);

        txtCodItemAntigo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtCodItemAntigo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodItemAntigoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodItemAntigoKeyTyped(evt);
            }
        });
        pnlDados.add(txtCodItemAntigo);
        txtCodItemAntigo.setBounds(10, 30, 161, 22);

        txtCodItemNovo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtCodItemNovo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodItemNovoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodItemNovoKeyTyped(evt);
            }
        });
        pnlDados.add(txtCodItemNovo);
        txtCodItemNovo.setBounds(180, 30, 161, 22);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setText("Código do Item Novo:");
        pnlDados.add(jLabel2);
        jLabel2.setBounds(180, 10, 124, 14);

        txtDatasubstituicao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtDatasubstituicao.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtDatasubstituicaoKeyPressed(evt);
            }
        });
        pnlDados.add(txtDatasubstituicao);
        txtDatasubstituicao.setBounds(350, 30, 120, 22);

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel3.setText("Data da Substituição:");
        pnlDados.add(jLabel3);
        jLabel3.setBounds(350, 10, 124, 14);

        txtCodItemFinal.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtCodItemFinal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodItemFinalKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodItemFinalKeyTyped(evt);
            }
        });
        pnlDados.add(txtCodItemFinal);
        txtCodItemFinal.setBounds(10, 80, 161, 22);

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel4.setText("Código do Item final:");
        pnlDados.add(jLabel4);
        jLabel4.setBounds(10, 60, 160, 14);

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel5.setText("Código da Grade1:");
        pnlDados.add(jLabel5);
        jLabel5.setBounds(180, 60, 106, 14);

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel6.setText("Código da Grade2:");
        pnlDados.add(jLabel6);
        jLabel6.setBounds(300, 60, 106, 14);

        txtCodGrade2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtCodGrade2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodGrade2KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodGrade2KeyTyped(evt);
            }
        });
        pnlDados.add(txtCodGrade2);
        txtCodGrade2.setBounds(300, 80, 110, 22);

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel7.setText("Código da Grade3:");
        pnlDados.add(jLabel7);
        jLabel7.setBounds(420, 60, 106, 14);

        txtCodGrade3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtCodGrade3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodGrade3KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodGrade3KeyTyped(evt);
            }
        });
        pnlDados.add(txtCodGrade3);
        txtCodGrade3.setBounds(420, 80, 110, 22);

        jLabel8.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel8.setText("Código da Grade1:");
        pnlDados.add(jLabel8);
        jLabel8.setBounds(180, 60, 106, 14);

        txtCodGrade1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtCodGrade1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodGrade1KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodGrade1KeyTyped(evt);
            }
        });
        pnlDados.add(txtCodGrade1);
        txtCodGrade1.setBounds(180, 80, 110, 22);

        txtCodGrade4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtCodGrade4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodGrade4KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodGrade4KeyTyped(evt);
            }
        });
        pnlDados.add(txtCodGrade4);
        txtCodGrade4.setBounds(540, 80, 110, 22);

        jLabel9.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel9.setText("Código da Grade4:");
        pnlDados.add(jLabel9);
        jLabel9.setBounds(540, 60, 106, 14);

        txtCodGrade5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txtCodGrade5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodGrade5KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCodGrade5KeyTyped(evt);
            }
        });
        pnlDados.add(txtCodGrade5);
        txtCodGrade5.setBounds(660, 80, 110, 22);

        jLabel10.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel10.setText("Código da Grade5:");
        pnlDados.add(jLabel10);
        jLabel10.setBounds(660, 60, 106, 14);

        getContentPane().add(pnlDados);
        pnlDados.setBounds(0, 0, 780, 120);

        pnlControle.setBackground(new java.awt.Color(208, 224, 246));
        pnlControle.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        pnlControle.setLayout(null);

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setToolTipText("Cancelar");
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.setEnabled(false);
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        pnlControle.add(btnCancelar);
        btnCancelar.setBounds(720, 5, 45, 45);

        btnOk.setBackground(new java.awt.Color(255, 255, 255));
        btnOk.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnOk.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnOk.setToolTipText("OK");
        btnOk.setContentAreaFilled(false);
        btnOk.setEnabled(false);
        btnOk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOkActionPerformed(evt);
            }
        });
        pnlControle.add(btnOk);
        btnOk.setBounds(590, 5, 45, 45);

        btnLimpar.setBackground(new java.awt.Color(255, 255, 255));
        btnLimpar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/817_32x32.png"))); // NOI18N
        btnLimpar.setToolTipText("Limpar");
        btnLimpar.setContentAreaFilled(false);
        btnLimpar.setEnabled(false);
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });
        pnlControle.add(btnLimpar);
        btnLimpar.setBounds(80, 5, 45, 45);

        btnAtualiza.setBackground(new java.awt.Color(255, 255, 255));
        btnAtualiza.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAtualiza.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        btnAtualiza.setToolTipText("Atualizar");
        btnAtualiza.setContentAreaFilled(false);
        btnAtualiza.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtualizaActionPerformed(evt);
            }
        });
        pnlControle.add(btnAtualiza);
        btnAtualiza.setBounds(20, 5, 45, 45);

        btnDesmarcar.setBackground(new java.awt.Color(255, 255, 255));
        btnDesmarcar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnDesmarcar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/desmarcar.gif"))); // NOI18N
        btnDesmarcar.setToolTipText("Desselecionar");
        btnDesmarcar.setContentAreaFilled(false);
        btnDesmarcar.setEnabled(false);
        btnDesmarcar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDesmarcarActionPerformed(evt);
            }
        });
        pnlControle.add(btnDesmarcar);
        btnDesmarcar.setBounds(200, 5, 45, 45);

        btnSelecionar.setBackground(new java.awt.Color(255, 255, 255));
        btnSelecionar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnSelecionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/marcar.gif"))); // NOI18N
        btnSelecionar.setToolTipText("Selecionar todos");
        btnSelecionar.setContentAreaFilled(false);
        btnSelecionar.setEnabled(false);
        btnSelecionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSelecionarActionPerformed(evt);
            }
        });
        pnlControle.add(btnSelecionar);
        btnSelecionar.setBounds(140, 5, 45, 45);

        getContentPane().add(pnlControle);
        pnlControle.setBounds(0, 120, 780, 55);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        pnlItemCompleto.setBackground(new java.awt.Color(255, 255, 255));
        pnlItemCompleto.setLayout(new javax.swing.BoxLayout(pnlItemCompleto, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane1.setViewportView(pnlItemCompleto);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(0, 175, 780, 340);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jpbProces.setStringPainted(true);
        jPanel1.add(jpbProces, new org.netbeans.lib.awtextra.AbsoluteConstraints(1, 2, 780, 16));

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 515, 781, 20);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCodItemFinalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodItemFinalKeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            txtCodItemFinal.setText(txtCodItemAntigo.getText().toUpperCase());
            txtCodGrade1.requestFocus();
        }
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
        }
    }//GEN-LAST:event_txtCodItemFinalKeyPressed

    private void txtCodGrade1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade1KeyTyped
        txtCodGrade1.setText(txtCodGrade1.getText().toUpperCase());
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            txtCodGrade1.setText(txtCodGrade1.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtCodGrade1KeyTyped

    private void txtCodGrade2KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade2KeyTyped
        txtCodGrade2.setText(txtCodGrade2.getText().toUpperCase());
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            txtCodGrade2.setText(txtCodGrade2.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtCodGrade2KeyTyped

    private void txtCodGrade3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade3KeyTyped
        txtCodGrade3.setText(txtCodGrade3.getText().toUpperCase());
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            txtCodGrade3.setText(txtCodGrade3.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtCodGrade3KeyTyped

    private void txtCodGrade4KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade4KeyTyped
        txtCodGrade4.setText(txtCodGrade4.getText().toUpperCase());
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            txtCodGrade4.setText(txtCodGrade4.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtCodGrade4KeyTyped

    private void txtCodGrade5KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade5KeyTyped
        txtCodGrade5.setText(txtCodGrade5.getText().toUpperCase());
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            txtCodGrade5.setText(txtCodGrade5.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtCodGrade5KeyTyped

    private void txtCodItemFinalKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodItemFinalKeyTyped
        txtCodItemFinal.setText(txtCodItemFinal.getText().toUpperCase());
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            txtCodItemFinal.setText(txtCodItemFinal.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtCodItemFinalKeyTyped

    private void txtCodItemNovoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodItemNovoKeyTyped
        //txtCodItemNovo.setText(txtCodItemNovo.getText().toUpperCase());
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            txtCodItemNovo.setText(txtCodItemNovo.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtCodItemNovoKeyTyped

    private void txtCodItemAntigoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodItemAntigoKeyTyped
        //txtCodItemAntigo.setText(txtCodItemAntigo.getText().toUpperCase());
    }//GEN-LAST:event_txtCodItemAntigoKeyTyped

    private void txtCodItemAntigoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodItemAntigoKeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            txtCodItemAntigo.setText(txtCodItemAntigo.getText().toUpperCase());
            txtCodItemNovo.requestFocus();
        }
    }//GEN-LAST:event_txtCodItemAntigoKeyPressed

    private void txtCodItemNovoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodItemNovoKeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            txtCodItemNovo.setText(txtCodItemAntigo.getText().toUpperCase());
            txtDatasubstituicao.requestFocus();
        }
    }//GEN-LAST:event_txtCodItemNovoKeyPressed

    private void txtDatasubstituicaoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDatasubstituicaoKeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            //txtCodItemFinal.setText(txtCodItemAntigo.getText().toUpperCase());
            txtCodItemFinal.requestFocus();
        }
    }//GEN-LAST:event_txtDatasubstituicaoKeyPressed

    private void txtCodGrade1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade1KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            txtCodGrade1.setText(txtCodGrade1.getText().toUpperCase());
            txtCodGrade2.requestFocus();
        }
    }//GEN-LAST:event_txtCodGrade1KeyPressed

    private void txtCodGrade2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade2KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            txtCodGrade2.setText(txtCodGrade2.getText().toUpperCase());
            txtCodGrade3.requestFocus();
        }
    }//GEN-LAST:event_txtCodGrade2KeyPressed

    private void txtCodGrade3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade3KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            txtCodGrade3.setText(txtCodGrade3.getText().toUpperCase());
            txtCodGrade4.requestFocus();
        }
    }//GEN-LAST:event_txtCodGrade3KeyPressed

    private void txtCodGrade4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade4KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            txtCodGrade4.setText(txtCodGrade4.getText().toUpperCase());
            txtCodGrade5.requestFocus();
        }
    }//GEN-LAST:event_txtCodGrade4KeyPressed

    private void txtCodGrade5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodGrade5KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
            txtCodGrade5.setText(txtCodGrade5.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtCodGrade5KeyPressed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed

        pnlItemCompleto.removeAll();
        updatePainel();
        btnAtualiza.setEnabled(true);
        btnCancelar.setEnabled(false);
        btnLimpar.setEnabled(false);
        btnDesmarcar.setEnabled(false);
        btnSelecionar.setEnabled(false);
        btnOk.setEnabled(false);
        limpaCampos();

    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnAtualizaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtualizaActionPerformed
        try {

            if (validarCampos()) {

                if (!("".equals(txtCodGrade1.getText()))
                        || !("".equals(txtCodGrade2.getText()))
                        || !("".equals(txtCodGrade3.getText()))
                        || !("".equals(txtCodGrade4.getText()))
                        || !("".equals(txtCodGrade5.getText()))) {
                    atualizaPainel(txtCodItemAntigo.getText(),
                            "".equals(txtCodItemFinal.getText()) ? txtCodItemFinal.getText().trim().replace("", "%") : txtCodItemFinal.getText().trim().replace("*", "%").trim(),
                            "".equals(txtCodGrade1.getText()) ? txtCodGrade1.getText().trim().replace("", "%") : txtCodGrade1.getText().trim().replace("*", "%").trim(),
                            "".equals(txtCodGrade2.getText()) ? txtCodGrade2.getText().trim().replace("", "%") : txtCodGrade2.getText().trim().replace("*", "%").trim(),
                            "".equals(txtCodGrade3.getText()) ? txtCodGrade3.getText().trim().replace("", "%") : txtCodGrade3.getText().trim().replace("*", "%").trim(),
                            "".equals(txtCodGrade4.getText()) ? txtCodGrade4.getText().trim().replace("", "%") : txtCodGrade4.getText().trim().replace("*", "%").trim(),
                            "".equals(txtCodGrade5.getText()) ? txtCodGrade5.getText().trim().replace("", "%") : txtCodGrade5.getText().trim().replace("*", "%").trim(),
                            codEmpresa);
                } else if (!("".equals(txtCodItemFinal.getText()))) {
                    atualizaPainel(txtCodItemAntigo.getText().trim(), txtCodItemFinal.getText().trim().replace("*", "%").trim(), codEmpresa);
                } else if (!("".equals(txtCodItemAntigo.getText()))) {
                    atualizaPainel(txtCodItemAntigo.getText().trim(), codEmpresa);
                } else {
                    JOptionPane.showMessageDialog(null, "Por favor digite o código do item Antigo");
                }

                btnAtualiza.setEnabled(false);
                btnCancelar.setEnabled(true);
                btnLimpar.setEnabled(true);
                btnDesmarcar.setEnabled(true);
                btnSelecionar.setEnabled(true);
                btnOk.setEnabled(true);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SMAN029scrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SMAN029scrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(SMAN029scrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnAtualizaActionPerformed

    private void btnOkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOkActionPerformed
        try {

            if (validarCampos()) {

                txtCodItemAntigo.setText(txtCodItemAntigo.getText().toUpperCase().trim());
                txtCodItemNovo.setText(txtCodItemNovo.getText().toUpperCase().trim());
                //tabela "ALB_TRAVA_PROCESSO" não existe.
                //TravaProcessamento proc = dao.SelectProcessamento("SMAN029");
                //if (proc.getUsuario() == null) {
                //dao.insertProcessamento("SMAN029");
                if (!("".equals(txtCodItemAntigo.getText()) && "".equals(txtCodItemFinal.getText()))) {
                    
                    /* Alterado para executar por Thread - icorrea - 11/10/2019 - #49542
                    if (alteraItem(codEmpresa)) {
                        if (this.msgErros.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(this, "O Item foi atualizado com exito!");
                        } else {
                            JOptionPane.showMessageDialog(this, "O Item foi atualizado porém houve erro(s)!\n" + this.msgErros);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "O item não foi atualizado!\n" + this.msgErros);
                    }*/
                    this.alteraItem(codEmpresa);
                    
                } else {
                    JOptionPane.showMessageDialog(this, "Por favor verificar os códigos do Itens " + "\r\n" + "Para que seja atualizado a estruturas dos Itens.");
                }
                //dao.deleteProcessamento("SMAN029");
            /*} else {
                 JOptionPane.showMessageDialog(null, "Tela sendo utilizada pelo usuario " + proc.getUsuario() + " o processo de " + proc.getProcesso() + " desde " + new SimpleDateFormat("HH:mm:ss").format(proc.getData()));
                 }*/

                btnAtualiza.setEnabled(true);
                btnCancelar.setEnabled(false);
                btnLimpar.setEnabled(false);
                btnDesmarcar.setEnabled(false);
                btnSelecionar.setEnabled(false);
                btnOk.setEnabled(false);
            }

        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SMAN029scrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(SMAN029scrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SMAN029scrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ParseException ex) {
            Logger.getLogger(SMAN029scrAlteracaoEstruturaProduto.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnOkActionPerformed

    private void btnSelecionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelecionarActionPerformed
        for (int i = 0; i < pnlItemCompleto.getComponentCount(); i++) {
            if (pnlItemCompleto.getComponent(i) instanceof JCheckBox) {
                ((JCheckBox) pnlItemCompleto.getComponent(i)).setSelected(true);
            }
        }
    }//GEN-LAST:event_btnSelecionarActionPerformed

    private void btnDesmarcarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDesmarcarActionPerformed
        for (int i = 0; i < pnlItemCompleto.getComponentCount(); i++) {
            if (pnlItemCompleto.getComponent(i) instanceof JCheckBox) {
                ((JCheckBox) pnlItemCompleto.getComponent(i)).setSelected(false);
            }
        }
    }//GEN-LAST:event_btnDesmarcarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed

        pnlItemCompleto.removeAll();
        limpaCampos();
        updatePainel();
        btnAtualiza.setEnabled(true);
        btnCancelar.setEnabled(false);
        btnLimpar.setEnabled(false);
        btnDesmarcar.setEnabled(false);
        btnSelecionar.setEnabled(false);
        btnOk.setEnabled(false);

    }//GEN-LAST:event_btnCancelarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtualiza;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnDesmarcar;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnOk;
    private javax.swing.JButton btnSelecionar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JProgressBar jpbProces;
    private javax.swing.JPanel pnlControle;
    private javax.swing.JPanel pnlDados;
    private javax.swing.JPanel pnlItemCompleto;
    private javax.swing.JTextField txtCodGrade1;
    private javax.swing.JTextField txtCodGrade2;
    private javax.swing.JTextField txtCodGrade3;
    private javax.swing.JTextField txtCodGrade4;
    private javax.swing.JTextField txtCodGrade5;
    private javax.swing.JTextField txtCodItemAntigo;
    private javax.swing.JTextField txtCodItemFinal;
    private javax.swing.JTextField txtCodItemNovo;
    private javax.swing.JTextField txtDatasubstituicao;
    // End of variables declaration//GEN-END:variables
    
    public void limpaPanel() {
        pnlItemCompleto.removeAll();
    }

}
