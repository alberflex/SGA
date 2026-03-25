/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/*
 * SVEN026scrCadItemImagem.java
 *
 * Created on 22/05/2012, 15:51:41
 */
package Screen.Vendas;

import API.sysVariaveis;
import br.com.alberflex.model.dao.cadItemImagemDAO;
import br.com.alberflex.model.dto.cadItemImagem;
import br.com.alberflex.util.Crypt;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPReply;

/**
 *
 * @author ddalalibera
 */
public class SVEN026scrCadItemImagem extends javax.swing.JInternalFrame {

    private DefaultTableModel mdlTblGrade1;
    private DefaultTableModel mdlTblGrade2;
    private DefaultTableModel mdlTblGrade3;
    private DefaultTableModel mdlTblGrade4;
    private DefaultTableModel mdlTblGrade5;
    private TableColumnModel colunaModelo;
    private String file;
    JFileChooser fileChooser = new JFileChooser();
    FileNameExtensionFilter filterImagem = new FileNameExtensionFilter("Imagens", "jpg", "jpeg", "bmp", "png");
    private cadItemImagemDAO dao = new cadItemImagemDAO();
    private List<String> addTbl;
    private List<String> lstConsultar;
    private List<cadItemImagem> lstArquivo;
    private int posicao = 0;
    private char operacao;
    private File src;
    private boolean consultaTds = false;
    Properties props = new Properties();
    Crypt crypt = new Crypt();

    /** Creates new form SVEN026scrCadItemImagem */
    public SVEN026scrCadItemImagem() {
        initComponents();
        txtCaminhoArquivo.setEditable(false);
        formatarEnableCheckBox(null, false);
        formatarTabelas();
        fileChooser.setFileFilter(filterImagem);

        setMenu(9, false);
        setMenu(2, true);
        setCampos(false);

        try {
            FileInputStream fis = null;
            File fileInicial = new File("tomcat.properties");
            props = new Properties();
            fis = new FileInputStream(fileInicial);
            props.load(fis);
            props.getProperty("url");
            props.getProperty("user");
            crypt.decrypt(props.getProperty("pass"));
            fis.close();
            //FileInputStream fis = new FileInputStream("tomcat.properties");
            //properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setCampos(boolean val) {
        jTextField1.setEnabled(val);
        txtCaminhoArquivo.setEnabled(val);
        jButton1.setEnabled(val);

        tblGrade1.setEnabled(val);
        tblGrade2.setEnabled(val);
        tblGrade3.setEnabled(val);
        tblGrade4.setEnabled(val);
        tblGrade5.setEnabled(val);

        cbxGrade1.setEnabled(val);
        cbxGrade2.setEnabled(val);
        cbxGrade3.setEnabled(val);
        cbxGrade4.setEnabled(val);
        cbxGrade5.setEnabled(val);
    }

    public void setOperacao(char opr) {
        setMenu(9, false);
        setMenu(4, true);
        this.operacao = opr;
    }

    public void setMenu(int grupo, boolean set) {
        switch (grupo) {
            case 1:
                btnAnterior.setEnabled(set);
                btnProximo.setEnabled(set);
                btnPrimeiro.setEnabled(set);
                btnUltimo.setEnabled(set);
                break;
            case 2:
                btnConsultar1.setEnabled(set);
                btnIncluir1.setEnabled(set);
                break;
            case 3:
                btnExcluir1.setEnabled(set);
                btnAlterar.setEnabled(set);
                break;
            case 4:
                btnConfirmar.setEnabled(set);
                btnCancelar.setEnabled(set);
                break;
            default:
                btnAnterior.setEnabled(set);
                btnProximo.setEnabled(set);
                btnPrimeiro.setEnabled(set);
                btnUltimo.setEnabled(set);
                btnConsultar1.setEnabled(set);
                btnIncluir1.setEnabled(set);
                btnExcluir1.setEnabled(set);
                btnAlterar.setEnabled(set);
                btnConfirmar.setEnabled(set);
                btnCancelar.setEnabled(set);
                break;
        }
    }

    public void limparCampos() {
        mdlTblGrade1.setRowCount(0);
        mdlTblGrade2.setRowCount(0);
        mdlTblGrade3.setRowCount(0);
        mdlTblGrade4.setRowCount(0);
        mdlTblGrade5.setRowCount(0);

        jTextField1.setText("");
        jTextField1.requestFocus();
        txtCaminhoArquivo.setText("");
        txtDescricao.setText("");
        formatarEnableCheckBox(" ", false);
    }

    public void formatarEnableCheckBox(String item, boolean filtrar) {

        if (filtrar) {
            List<Boolean> utilizaGrade = dao.utilizaGrades(item);
            cbxGrade1.setEnabled(utilizaGrade.get(0));
            cbxGrade2.setEnabled(utilizaGrade.get(1));
            cbxGrade3.setEnabled(utilizaGrade.get(2));
            cbxGrade4.setEnabled(utilizaGrade.get(3));
            cbxGrade5.setEnabled(utilizaGrade.get(4));
            utilizaGrade.clear();
        } else {
            cbxGrade1.setEnabled(filtrar);
            cbxGrade2.setEnabled(filtrar);
            cbxGrade3.setEnabled(filtrar);
            cbxGrade4.setEnabled(filtrar);
            cbxGrade5.setEnabled(filtrar);

            cbxGrade1.setSelected(false);
            cbxGrade2.setSelected(false);
            cbxGrade3.setSelected(false);
            cbxGrade4.setSelected(false);
            cbxGrade5.setSelected(false);
        }
    }

    public void formatarTabelas() {
        mdlTblGrade1 = (DefaultTableModel) tblGrade1.getModel();
        mdlTblGrade2 = (DefaultTableModel) tblGrade2.getModel();
        mdlTblGrade3 = (DefaultTableModel) tblGrade3.getModel();
        mdlTblGrade4 = (DefaultTableModel) tblGrade4.getModel();
        mdlTblGrade5 = (DefaultTableModel) tblGrade5.getModel();

        colunaModelo = tblGrade1.getColumnModel();
        colunaModelo.getColumn(0).setPreferredWidth(20);
        colunaModelo = tblGrade2.getColumnModel();
        colunaModelo.getColumn(0).setPreferredWidth(20);
        colunaModelo = tblGrade3.getColumnModel();
        colunaModelo.getColumn(0).setPreferredWidth(20);
        colunaModelo = tblGrade4.getColumnModel();
        colunaModelo.getColumn(0).setPreferredWidth(20);
        colunaModelo = tblGrade5.getColumnModel();
        colunaModelo.getColumn(0).setPreferredWidth(20);
    }

    public void descricaoItem(String item) {
        txtDescricao.setText(dao.descItem(item));
    }

    public void tblTdsGrades(String item, boolean consulta) {
        tblGrade1(item, consulta);
        tblGrade2(item, consulta);
        tblGrade3(item, consulta);
        tblGrade4(item, consulta);
        tblGrade5(item, consulta);
    }

    public boolean consulta(int numGrade, String item, boolean consulta) {
        if (consultaTds) {
            lstArquivo = dao.lstArquivoItem("");
        } else {
            lstArquivo = dao.lstArquivoItem(item);
        }
        if (lstArquivo.size() > 0) {
            jTextField1.setText(lstArquivo.get(posicao).getCodItem());
            descricaoItem(jTextField1.getText());
            txtCaminhoArquivo.setText(lstArquivo.get(posicao).getArquivo());
            lstConsultar = dao.codGradesConsulta(numGrade, lstArquivo.get(posicao).getCodItem(), lstArquivo.get(posicao).getArquivo());
        } else {
            txtCaminhoArquivo.setText("ITEM SEM IMAGEM CADASTRADA!");
            consulta = false;
        }
        return consulta;
    }

    public void tblGrade1(String item, boolean consulta) {
        if (consulta) {
            consulta = consulta(1, item, consulta);
        }
        mdlTblGrade1.setRowCount(0);
        addTbl = dao.codGrades(1, jTextField1.getText());
        for (int i = 0; i < addTbl.size(); i++) {
            if (consulta) {
                mdlTblGrade1.addRow(new Object[]{lstConsultar.contains(addTbl.get(i)), addTbl.get(i)});
            } else {
                mdlTblGrade1.addRow(new Object[]{false, addTbl.get(i)});
            }
        }
        addTbl.clear();
        if (consulta) {
            lstConsultar.clear();
        }
    }

    public void tblGrade2(String item, boolean consulta) {
        if (consulta) {
            consulta = consulta(2, item, consulta);
        }
        mdlTblGrade2.setRowCount(0);
        addTbl = dao.codGrades(2, jTextField1.getText());
        for (int i = 0; i < addTbl.size(); i++) {
            if (consulta) {
                mdlTblGrade2.addRow(new Object[]{lstConsultar.contains(addTbl.get(i)), addTbl.get(i)});
            } else {
                mdlTblGrade2.addRow(new Object[]{false, addTbl.get(i)});
            }
        }
        addTbl.clear();
        if (consulta) {
            lstConsultar.clear();
        }
    }

    public void tblGrade3(String item, boolean consulta) {
        if (consulta) {
            consulta = consulta(3, item, consulta);
        }
        mdlTblGrade3.setRowCount(0);
        addTbl = dao.codGrades(3, jTextField1.getText());
        for (int i = 0; i < addTbl.size(); i++) {
            if (consulta) {
                mdlTblGrade3.addRow(new Object[]{lstConsultar.contains(addTbl.get(i)), addTbl.get(i)});
            } else {
                mdlTblGrade3.addRow(new Object[]{false, addTbl.get(i)});
            }
        }
        addTbl.clear();
        if (consulta) {
            lstConsultar.clear();
        }
    }

    public void tblGrade4(String item, boolean consulta) {
        if (consulta) {
            consulta = consulta(4, item, consulta);
        }
        mdlTblGrade4.setRowCount(0);
        addTbl = dao.codGrades(4, jTextField1.getText());
        for (int i = 0; i < addTbl.size(); i++) {
            if (consulta) {
                mdlTblGrade4.addRow(new Object[]{lstConsultar.contains(addTbl.get(i)), addTbl.get(i)});
            } else {
                mdlTblGrade4.addRow(new Object[]{false, addTbl.get(i)});
            }
        }
        addTbl.clear();
        if (consulta) {
            lstConsultar.clear();
        }
    }

    public void tblGrade5(String item, boolean consulta) {
        if (consulta) {
            consulta = consulta(5, item, consulta);
        }
        mdlTblGrade5.setRowCount(0);
        addTbl = dao.codGrades(5, jTextField1.getText());
        for (int i = 0; i < addTbl.size(); i++) {
            if (consulta) {
                mdlTblGrade5.addRow(new Object[]{lstConsultar.contains(addTbl.get(i)), addTbl.get(i)});
            } else {
                mdlTblGrade5.addRow(new Object[]{false, addTbl.get(i)});
            }
        }
        addTbl.clear();
        if (consulta) {
            lstConsultar.clear();
        }
    }

    public void copy(String src) {

        String nomeArquivo = null;
        FTPClient ftp = new FTPClient();
        try {
            ftp.connect(props.getProperty("url"));
            //verifica se conectou com sucesso!
            if (FTPReply.isPositiveCompletion(ftp.getReplyCode())) {
                ftp.login(props.getProperty("user"), crypt.decrypt(props.getProperty("pass")));
            } else {
                //erro ao se conectar
                ftp.disconnect();
                System.exit(1);
            }
            //abre um stream com o arquivo a ser enviado
            InputStream is = new FileInputStream(src);
            //pega apenas o nome do arquivo
            int idx = src.lastIndexOf(File.separator);
            if (idx < 0) {
                idx = 0;
            } else {
                idx++;
            }
            nomeArquivo = src.substring(idx, src.length());

            ftp.setFileType(FTPClient.BINARY_FILE_TYPE);

            if (sysVariaveis.getSID().equals("tst")) {
                ftp.changeWorkingDirectory("/webapps/fvteste/upload/orcamento/imagens/");
            } else {
                ftp.changeWorkingDirectory("/webapps/fvalberflex/upload/orcamento/imagens/");
            }

            ftp.storeFile(nomeArquivo, is);
            ftp.disconnect();
        } catch (Exception e) {
            System.exit(1);
        }
    }

    public void delete() {
        String nomeArquivo = txtCaminhoArquivo.getText();
        FTPClient ftp = new FTPClient();
        try {
            ftp.connect(props.getProperty("url"));
            //verifica se conectou com sucesso!
            if (FTPReply.isPositiveCompletion(ftp.getReplyCode())) {
                ftp.login(props.getProperty("user"), crypt.decrypt(props.getProperty("pass")));
            } else {
                //erro ao se conectar
                ftp.disconnect();
                System.exit(1);
            }
            if (sysVariaveis.getSID().equals("tst")) {
                ftp.deleteFile("/webapps/fvteste/upload/orcamento/imagens/" + nomeArquivo);
            } else {
                ftp.deleteFile("/webapps/fvalberflex/upload/orcamento/imagens/" + nomeArquivo);
            }

            ftp.disconnect();
        } catch (Exception e) {
            System.exit(1);
        }
    }

    public List<String> verificaGrade1() {
        List<String> toReturn = new ArrayList<String>();
        if (cbxGrade1.isSelected()) {
            for (int i = 0; i < tblGrade1.getRowCount(); i++) {
                if ((Boolean) tblGrade1.getValueAt(i, 0)) {
                    toReturn.add((String) tblGrade1.getValueAt(i, 1));
                }
            }
            if (toReturn.size() == 0) {
                toReturn.add(" ");
            }
        } else {
            toReturn.add(" ");
        }
        return toReturn;
    }

    public List<String> verificaGrade2() {
        List<String> toReturn = new ArrayList<String>();
        if (cbxGrade2.isSelected()) {
            for (int i = 0; i < tblGrade2.getRowCount(); i++) {
                if ((Boolean) tblGrade2.getValueAt(i, 0)) {
                    toReturn.add((String) tblGrade2.getValueAt(i, 1));
                }
            }
            if (toReturn.size() == 0) {
                toReturn.add(" ");
            }
        } else {
            toReturn.add(" ");
        }
        return toReturn;
    }

    public List<String> verificaGrade3() {
        List<String> toReturn = new ArrayList<String>();
        if (cbxGrade3.isSelected()) {
            for (int i = 0; i < tblGrade3.getRowCount(); i++) {
                if ((Boolean) tblGrade3.getValueAt(i, 0)) {
                    toReturn.add((String) tblGrade3.getValueAt(i, 1));
                }
            }
            if (toReturn.size() == 0) {
                toReturn.add(" ");
            }
        } else {
            toReturn.add(" ");
        }
        return toReturn;
    }

    public List<String> verificaGrade4() {
        List<String> toReturn = new ArrayList<String>();
        if (cbxGrade4.isSelected()) {
            for (int i = 0; i < tblGrade4.getRowCount(); i++) {
                if ((Boolean) tblGrade4.getValueAt(i, 0)) {
                    toReturn.add((String) tblGrade4.getValueAt(i, 1));
                }
            }
            if (toReturn.size() == 0) {
                toReturn.add(" ");
            }
        } else {
            toReturn.add(" ");
        }
        return toReturn;
    }

    public List<String> verificaGrade5() {
        List<String> toReturn = new ArrayList<String>();
        if (cbxGrade5.isSelected()) {
            for (int i = 0; i < tblGrade5.getRowCount(); i++) {
                if ((Boolean) tblGrade5.getValueAt(i, 0)) {
                    toReturn.add((String) tblGrade5.getValueAt(i, 1));
                }
            }
            if (toReturn.size() == 0) {
                toReturn.add(" ");
            }
        } else {
            toReturn.add(" ");
        }
        return toReturn;
    }

    public boolean gravar(String item, boolean copiar) {
        boolean toReturn = false;
        List<String> lstGrade1;
        List<String> lstGrade2;
        List<String> lstGrade3;
        List<String> lstGrade4;
        List<String> lstGrade5;

        lstGrade1 = verificaGrade1();
        lstGrade2 = verificaGrade2();
        lstGrade3 = verificaGrade3();
        lstGrade4 = verificaGrade4();
        lstGrade5 = verificaGrade5();

        for (int i = 0; i < lstGrade1.size(); i++) {
            for (int j = 0; j < lstGrade2.size(); j++) {
                for (int k = 0; k < lstGrade3.size(); k++) {
                    for (int l = 0; l < lstGrade4.size(); l++) {
                        for (int m = 0; m < lstGrade5.size(); m++) {
                            int idx = txtCaminhoArquivo.getText().lastIndexOf(File.separator);
                            if (idx < 0) {
                                idx = 0;
                            } else {
                                idx++;
                            }
                            String nomeArquivo = txtCaminhoArquivo.getText().substring(idx, txtCaminhoArquivo.getText().length());
                            toReturn = dao.gravarImg(item, lstGrade1.get(i), lstGrade2.get(j), lstGrade3.get(k), lstGrade4.get(l), lstGrade5.get(m), nomeArquivo);
                        }
                    }
                }
            }
        }

        if (copiar) {
            copy(txtCaminhoArquivo.getText());
        }
        return toReturn;
    }

    public void consulta(boolean tds) {
        consultaTds = tds;
        tblGrade1(jTextField1.getText(), true);
        tblGrade2(jTextField1.getText(), true);
        tblGrade3(jTextField1.getText(), true);
        tblGrade4(jTextField1.getText(), true);
        tblGrade5(jTextField1.getText(), true);

        cbxGrade1.setSelected(true);
        cbxGrade2.setSelected(true);
        cbxGrade3.setSelected(true);
        cbxGrade4.setSelected(true);
        cbxGrade5.setSelected(true);
        formatarEnableCheckBox(jTextField1.getText(), true);
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        txtDescricao = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtCaminhoArquivo = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        btnPrimeiro = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        btnConsultar1 = new javax.swing.JButton();
        btnIncluir1 = new javax.swing.JButton();
        btnAlterar = new javax.swing.JButton();
        btnExcluir1 = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblGrade5 = new javax.swing.JTable();
        cbxGrade5 = new javax.swing.JCheckBox();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblGrade4 = new javax.swing.JTable();
        cbxGrade4 = new javax.swing.JCheckBox();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblGrade3 = new javax.swing.JTable();
        cbxGrade3 = new javax.swing.JCheckBox();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblGrade2 = new javax.swing.JTable();
        cbxGrade2 = new javax.swing.JCheckBox();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGrade1 = new javax.swing.JTable();
        cbxGrade1 = new javax.swing.JCheckBox();

        setClosable(true);
        setTitle("Cadastro de imagem do Item");
        setMinimumSize(new java.awt.Dimension(725, 508));
        setPreferredSize(new java.awt.Dimension(725, 508));
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 9));
        jLabel1.setText("Item:");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(30, 10, 30, 25);

        jTextField1.setFont(new java.awt.Font("Verdana", 0, 10));
        jTextField1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                jTextField1FocusLost(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jTextField1KeyPressed(evt);
            }
        });
        jPanel2.add(jTextField1);
        jTextField1.setBounds(60, 10, 110, 25);

        txtDescricao.setFont(new java.awt.Font("Verdana", 0, 9));
        jPanel2.add(txtDescricao);
        txtDescricao.setBounds(190, 10, 480, 25);

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 9));
        jLabel3.setText("Arquivo:");
        jPanel2.add(jLabel3);
        jLabel3.setBounds(10, 40, 50, 25);

        txtCaminhoArquivo.setFont(new java.awt.Font("Verdana", 0, 10));
        jPanel2.add(txtCaminhoArquivo);
        txtCaminhoArquivo.setBounds(60, 40, 350, 25);

        jButton1.setText("...");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1);
        jButton1.setBounds(420, 40, 30, 23);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(10, 70, 690, 70);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        btnPrimeiro.setBackground(new java.awt.Color(255, 255, 255));
        btnPrimeiro.setFont(new java.awt.Font("Verdana", 0, 10));
        btnPrimeiro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7848_32x32.png"))); // NOI18N
        btnPrimeiro.setToolTipText("Primeiro");
        btnPrimeiro.setContentAreaFilled(false);
        btnPrimeiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrimeiroActionPerformed(evt);
            }
        });
        jPanel3.add(btnPrimeiro);
        btnPrimeiro.setBounds(140, 5, 40, 40);

        btnAnterior.setBackground(new java.awt.Color(255, 255, 255));
        btnAnterior.setFont(new java.awt.Font("Verdana", 0, 10));
        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7856_32x32.png"))); // NOI18N
        btnAnterior.setToolTipText("Anterior");
        btnAnterior.setContentAreaFilled(false);
        btnAnterior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnteriorActionPerformed(evt);
            }
        });
        jPanel3.add(btnAnterior);
        btnAnterior.setBounds(180, 5, 40, 40);

        btnProximo.setBackground(new java.awt.Color(255, 255, 255));
        btnProximo.setFont(new java.awt.Font("Verdana", 0, 10));
        btnProximo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7854_32x32.png"))); // NOI18N
        btnProximo.setToolTipText("Próximo");
        btnProximo.setContentAreaFilled(false);
        btnProximo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProximoActionPerformed(evt);
            }
        });
        jPanel3.add(btnProximo);
        btnProximo.setBounds(220, 5, 40, 40);

        btnUltimo.setBackground(new java.awt.Color(255, 255, 255));
        btnUltimo.setFont(new java.awt.Font("Verdana", 0, 10));
        btnUltimo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7850_32x32.png"))); // NOI18N
        btnUltimo.setToolTipText("Último");
        btnUltimo.setContentAreaFilled(false);
        btnUltimo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUltimoActionPerformed(evt);
            }
        });
        jPanel3.add(btnUltimo);
        btnUltimo.setBounds(260, 5, 40, 40);

        btnConsultar1.setBackground(new java.awt.Color(255, 255, 255));
        btnConsultar1.setFont(new java.awt.Font("Verdana", 0, 10));
        btnConsultar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnConsultar1.setToolTipText("Consultar");
        btnConsultar1.setContentAreaFilled(false);
        btnConsultar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultar1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnConsultar1);
        btnConsultar1.setBounds(310, 5, 40, 40);

        btnIncluir1.setBackground(new java.awt.Color(255, 255, 255));
        btnIncluir1.setFont(new java.awt.Font("Verdana", 0, 10));
        btnIncluir1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnIncluir1.setToolTipText("Incluir");
        btnIncluir1.setContentAreaFilled(false);
        btnIncluir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIncluir1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnIncluir1);
        btnIncluir1.setBounds(350, 5, 40, 40);

        btnAlterar.setBackground(new java.awt.Color(255, 255, 255));
        btnAlterar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnAlterar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnAlterar.setToolTipText("Alterar");
        btnAlterar.setContentAreaFilled(false);
        btnAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarActionPerformed(evt);
            }
        });
        jPanel3.add(btnAlterar);
        btnAlterar.setBounds(390, 5, 40, 40);

        btnExcluir1.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir1.setFont(new java.awt.Font("Verdana", 0, 10));
        btnExcluir1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExcluir1.setToolTipText("Excluir");
        btnExcluir1.setContentAreaFilled(false);
        btnExcluir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluir1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnExcluir1);
        btnExcluir1.setBounds(430, 5, 40, 40);

        btnConfirmar.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setToolTipText("Confirmar");
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        jPanel3.add(btnConfirmar);
        btnConfirmar.setBounds(480, 5, 40, 40);

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setToolTipText("Cancelar");
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel3.add(btnCancelar);
        btnCancelar.setBounds(520, 5, 40, 40);

        jPanel1.add(jPanel3);
        jPanel3.setBounds(10, 10, 690, 50);

        jPanel4.setBackground(new java.awt.Color(208, 224, 246));
        jPanel4.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel4.setLayout(null);

        tblGrade5.setFont(new java.awt.Font("Verdana", 0, 10));
        tblGrade5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Grade5"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tblGrade5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGrade5MouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(tblGrade5);

        jPanel4.add(jScrollPane5);
        jScrollPane5.setBounds(560, 30, 110, 280);

        cbxGrade5.setBackground(new java.awt.Color(208, 224, 246));
        cbxGrade5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxGrade5ActionPerformed(evt);
            }
        });
        jPanel4.add(cbxGrade5);
        cbxGrade5.setBounds(610, 10, 20, 21);

        tblGrade4.setFont(new java.awt.Font("Verdana", 0, 10));
        tblGrade4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Grade4"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tblGrade4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGrade4MouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tblGrade4);

        jPanel4.add(jScrollPane4);
        jScrollPane4.setBounds(430, 30, 110, 280);

        cbxGrade4.setBackground(new java.awt.Color(208, 224, 246));
        cbxGrade4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxGrade4ActionPerformed(evt);
            }
        });
        jPanel4.add(cbxGrade4);
        cbxGrade4.setBounds(480, 10, 20, 21);

        tblGrade3.setFont(new java.awt.Font("Verdana", 0, 10));
        tblGrade3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Grade3"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblGrade3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGrade3MouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblGrade3);

        jPanel4.add(jScrollPane3);
        jScrollPane3.setBounds(290, 30, 120, 280);

        cbxGrade3.setBackground(new java.awt.Color(208, 224, 246));
        cbxGrade3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxGrade3ActionPerformed(evt);
            }
        });
        jPanel4.add(cbxGrade3);
        cbxGrade3.setBounds(340, 10, 20, 21);

        tblGrade2.setFont(new java.awt.Font("Verdana", 0, 10));
        tblGrade2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Grade2"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblGrade2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGrade2MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblGrade2);

        jPanel4.add(jScrollPane2);
        jScrollPane2.setBounds(150, 30, 120, 280);

        cbxGrade2.setBackground(new java.awt.Color(208, 224, 246));
        cbxGrade2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxGrade2ActionPerformed(evt);
            }
        });
        jPanel4.add(cbxGrade2);
        cbxGrade2.setBounds(200, 10, 21, 21);

        tblGrade1.setFont(new java.awt.Font("Verdana", 0, 10));
        tblGrade1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Grade1"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblGrade1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGrade1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblGrade1);

        jPanel4.add(jScrollPane1);
        jScrollPane1.setBounds(10, 30, 120, 280);

        cbxGrade1.setBackground(new java.awt.Color(208, 224, 246));
        cbxGrade1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxGrade1ActionPerformed(evt);
            }
        });
        jPanel4.add(cbxGrade1);
        cbxGrade1.setBounds(60, 10, 20, 21);

        jPanel1.add(jPanel4);
        jPanel4.setBounds(10, 150, 690, 320);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 710, 480);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbxGrade1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxGrade1ActionPerformed
        if (cbxGrade1.isSelected()) {
            tblGrade1(jTextField1.getText(), false);
        } else {
            mdlTblGrade1.setRowCount(0);
        }
    }//GEN-LAST:event_cbxGrade1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (fileChooser.showOpenDialog(null) != JFileChooser.CANCEL_OPTION) {
            file = fileChooser.getSelectedFile().getPath();
            txtCaminhoArquivo.setText(file);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jTextField1FocusLost
        jTextField1.setText(jTextField1.getText().trim().toUpperCase());
        descricaoItem(jTextField1.getText());
        formatarEnableCheckBox(jTextField1.getText(), true);
    }//GEN-LAST:event_jTextField1FocusLost
    private void cbxGrade2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxGrade2ActionPerformed
        if (cbxGrade2.isSelected()) {
            tblGrade2(jTextField1.getText(), false);
        } else {
            mdlTblGrade2.setRowCount(0);
        }
    }//GEN-LAST:event_cbxGrade2ActionPerformed

    private void cbxGrade3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxGrade3ActionPerformed
        if (cbxGrade3.isSelected()) {
            tblGrade3(jTextField1.getText(), false);
        } else {
            mdlTblGrade3.setRowCount(0);
        }
    }//GEN-LAST:event_cbxGrade3ActionPerformed

    private void cbxGrade4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxGrade4ActionPerformed
        if (cbxGrade4.isSelected()) {
            tblGrade4(jTextField1.getText(), false);
        } else {
            mdlTblGrade4.setRowCount(0);
        }
    }//GEN-LAST:event_cbxGrade4ActionPerformed

    private void cbxGrade5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxGrade5ActionPerformed
        if (cbxGrade5.isSelected()) {
            tblGrade5(jTextField1.getText(), false);
        } else {
            mdlTblGrade5.setRowCount(0);
        }
    }//GEN-LAST:event_cbxGrade5ActionPerformed

    private void tblGrade1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGrade1MouseClicked
        if (tblGrade1.getSelectedColumn() == 1) {
            tblGrade1.setValueAt(!((Boolean) tblGrade1.getValueAt(tblGrade1.getSelectedRow(), 0)), tblGrade1.getSelectedRow(), 0);
        }
    }//GEN-LAST:event_tblGrade1MouseClicked
    private void tblGrade2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGrade2MouseClicked
        if (tblGrade2.getSelectedColumn() == 1) {
            tblGrade2.setValueAt(!((Boolean) tblGrade2.getValueAt(tblGrade2.getSelectedRow(), 0)), tblGrade2.getSelectedRow(), 0);
        }
    }//GEN-LAST:event_tblGrade2MouseClicked
    private void tblGrade3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGrade3MouseClicked
        if (tblGrade3.getSelectedColumn() == 1) {
            tblGrade3.setValueAt(!((Boolean) tblGrade3.getValueAt(tblGrade3.getSelectedRow(), 0)), tblGrade3.getSelectedRow(), 0);
        }
    }//GEN-LAST:event_tblGrade3MouseClicked
    private void tblGrade4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGrade4MouseClicked
        if (tblGrade4.getSelectedColumn() == 1) {
            tblGrade4.setValueAt(!((Boolean) tblGrade4.getValueAt(tblGrade4.getSelectedRow(), 0)), tblGrade4.getSelectedRow(), 0);
        }
    }//GEN-LAST:event_tblGrade4MouseClicked
    private void tblGrade5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGrade5MouseClicked
        if (tblGrade5.getSelectedColumn() == 1) {
            tblGrade5.setValueAt(!((Boolean) tblGrade5.getValueAt(tblGrade5.getSelectedRow(), 0)), tblGrade5.getSelectedRow(), 0);
        }
    }//GEN-LAST:event_tblGrade5MouseClicked

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        if (lstArquivo.size() > 0) {
            posicao = 0;
            tblTdsGrades(jTextField1.getText(), true);
        }
}//GEN-LAST:event_btnPrimeiroActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        if (lstArquivo.size() > 0) {
            if (posicao - 1 >= 0) {
                posicao--;
                tblTdsGrades(jTextField1.getText(), true);
            }
        }
}//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        if (lstArquivo.size() > 0) {
            if (posicao + 1 < lstArquivo.size()) {
                posicao++;
                tblTdsGrades(jTextField1.getText(), true);
            }
        }
}//GEN-LAST:event_btnProximoActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        if (lstArquivo.size() > 0) {
            posicao = lstArquivo.size() - 1;
            tblTdsGrades(jTextField1.getText(), true);
        }
}//GEN-LAST:event_btnUltimoActionPerformed

    private void btnConsultar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultar1ActionPerformed
        setCampos(true);
        limparCampos();
        setOperacao('C');
}//GEN-LAST:event_btnConsultar1ActionPerformed

    private void btnIncluir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncluir1ActionPerformed
        setCampos(true);
        limparCampos();
        setOperacao('I');
}//GEN-LAST:event_btnIncluir1ActionPerformed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed
        setCampos(true);
        setOperacao('A');
}//GEN-LAST:event_btnAlterarActionPerformed

    private void btnExcluir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluir1ActionPerformed
        setOperacao('E');
}//GEN-LAST:event_btnExcluir1ActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        setMenu(9, false);
        setMenu(2, true);
        switch (operacao) {
            case 'C':
                setMenu(9, true);
                setMenu(4, false);
                posicao = 0;
                if (jTextField1.getText().equals("")) {
                    consulta(true);
                } else {
                    consulta(false);
                }
                break;

            case 'I':
                if (gravar(jTextField1.getText(), true)) {
                    JOptionPane.showMessageDialog(null, "Imagem cadastrada com sucesso");
                } else {
                    JOptionPane.showMessageDialog(null, "Ocorreu um erro ao cadastrar a imagem para o item: " + jTextField1.getText());
                }
                break;

            case 'E':
                if (dao.deleteImagemItem(jTextField1.getText(), txtCaminhoArquivo.getText())) {
                    delete();
                    JOptionPane.showMessageDialog(null, "Imagem excluida com sucesso");
                } else {
                    JOptionPane.showMessageDialog(null, "Ocorreu um erro ao excluir a imagem para o item: " + jTextField1.getText());
                }
                limparCampos();
                break;

            case 'A':
                src = new File(txtCaminhoArquivo.getText());
                if (src.exists()) {
                    if (dao.deleteImagemItem(jTextField1.getText(), txtCaminhoArquivo.getText())) {
                        delete();
                        if (gravar(jTextField1.getText(), true)) {
                            JOptionPane.showMessageDialog(null, "Imagem alterada com sucesso");
                        } else {
                            JOptionPane.showMessageDialog(null, "Ocorreu um erro ao alterar a imagem para o item: " + jTextField1.getText());
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Ocorreu um erro ao alterar a imagem para o item: " + jTextField1.getText());
                    }
                } else {
                    if (JOptionPane.showConfirmDialog(null, "Arquivo não encontrado em seu computador, deseja manter a mesma imagem?", "Aviso", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        if (dao.deleteImagemItem(jTextField1.getText(), txtCaminhoArquivo.getText())) {
                            if (gravar(jTextField1.getText(), false)) {
                                JOptionPane.showMessageDialog(null, "Imagem alterada com sucesso");
                            } else {
                                JOptionPane.showMessageDialog(null, "Ocorreu um erro ao alterar a imagem para o item: " + jTextField1.getText());
                            }
                        } else {
                            JOptionPane.showMessageDialog(null, "Ocorreu um erro ao alterar a imagem para o item: " + jTextField1.getText());
                        }
                    } else {
                        setMenu(9, true);
                        setMenu(4, false);
                    }
                }
                break;
        }
        setCampos(false);
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        setMenu(9, false);
        setMenu(2, true);
        limparCampos();
        setCampos(false);
}//GEN-LAST:event_btnCancelarActionPerformed

    private void jTextField1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            jTextField1.setText(jTextField1.getText().trim().toUpperCase());
            descricaoItem(jTextField1.getText());
            formatarEnableCheckBox(jTextField1.getText(), true);
            btnConfirmar.doClick();
        }
    }//GEN-LAST:event_jTextField1KeyPressed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterar;
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnConsultar1;
    private javax.swing.JButton btnExcluir1;
    private javax.swing.JButton btnIncluir1;
    private javax.swing.JButton btnPrimeiro;
    private javax.swing.JButton btnProximo;
    private javax.swing.JButton btnUltimo;
    private javax.swing.JCheckBox cbxGrade1;
    private javax.swing.JCheckBox cbxGrade2;
    private javax.swing.JCheckBox cbxGrade3;
    private javax.swing.JCheckBox cbxGrade4;
    private javax.swing.JCheckBox cbxGrade5;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable tblGrade1;
    private javax.swing.JTable tblGrade2;
    private javax.swing.JTable tblGrade3;
    private javax.swing.JTable tblGrade4;
    private javax.swing.JTable tblGrade5;
    private javax.swing.JTextField txtCaminhoArquivo;
    private javax.swing.JLabel txtDescricao;
    // End of variables declaration//GEN-END:variables
}
