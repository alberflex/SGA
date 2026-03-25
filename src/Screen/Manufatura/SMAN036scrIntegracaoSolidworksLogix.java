/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Screen.Manufatura;

import API.APIComponentes;
import API.APISMAN036ModeloTabelaComponente;
import API.EstrutGrade;
import API.sysVariaveis;
import Screen.Vendas.SVEN002scrAssistenciaTecnica;
import br.com.alberflex.model.dao.EngenhariaDeProdutoDAO;
import br.com.alberflex.model.dao.EstrutGradeDAO;
import br.com.alberflex.model.dao.ItemDAO;
import br.com.alberflex.model.dto.EngenhariaProduto;
import br.com.alberflex.util.TabelaOrdenada;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JDesktopPane;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumnModel;
import org.apache.batik.dom.util.HashTable;

/**
 *
 * @author fveloso
 */
public class SMAN036scrIntegracaoSolidworksLogix extends javax.swing.JInternalFrame {

    APISMAN036ModeloTabelaComponente dtm = new APISMAN036ModeloTabelaComponente();
    APISMAN036ModeloTabelaComponente dtmLogix = new APISMAN036ModeloTabelaComponente();
    List<APIComponentes> listaComponentes = new LinkedList<APIComponentes>();
    List<APIComponentes> listaCompLogix = new LinkedList<APIComponentes>();
    HashTable itemPai = new HashTable();
    HashTable itemPaiLogix = new HashTable();
    private String codItem;
    private String grade1;
    private String grade2;
    private String grade3;
    private String grade4;
    private String grade5;
    private List<EngenhariaProduto> codGrade1 = new LinkedList<EngenhariaProduto>();
    private List<EngenhariaProduto> codGrade2 = new LinkedList<EngenhariaProduto>();
    private List<EngenhariaProduto> codGrade3 = new LinkedList<EngenhariaProduto>();
    private List<EngenhariaProduto> codGrade4 = new LinkedList<EngenhariaProduto>();
    private List<EngenhariaProduto> codGrade5 = new LinkedList<EngenhariaProduto>();
    public String[] campo;

    /**
     * Creates new form SMAN0036scrIntegracaoSolidworksLogix
     */
    public SMAN036scrIntegracaoSolidworksLogix() {
        initComponents();
        new TabelaOrdenada(tblCompLogix);
        new TabelaOrdenada(tblComponentes);

        // Tabela SolidWorks
        dtm.setRowCount(0);
        dtm.setColumnIdentifiers(new String[]{"",
                    "Componente",
                    "Cor",
                    "Qtd.",
                    "Descrição",
                    "Grd.1",
                    "Grd.2",
                    "Grd.3",
                    "Grd.4",
                    "Grd.5"
                });
        tblComponentes.setModel(dtm);
        TableColumnModel tcm = tblComponentes.getColumnModel();
        tcm.getColumn(0).setMinWidth(23);
        tcm.getColumn(0).setPreferredWidth(23);

        tcm.getColumn(1).setMinWidth(100);
        tcm.getColumn(1).setPreferredWidth(100);

        tcm.getColumn(2).setMinWidth(50);
        tcm.getColumn(2).setPreferredWidth(50);

        tcm.getColumn(3).setMinWidth(50);
        tcm.getColumn(3).setPreferredWidth(50);

        tcm.getColumn(4).setMinWidth(300);
        tcm.getColumn(4).setPreferredWidth(300);

        tblComponentes.setColumnModel(tcm);

        //****************************************************
        //Tabela Logix
        dtmLogix.setRowCount(0);
        dtmLogix.setColumnIdentifiers(new String[]{"",
                    "Componente",
                    "Cor",
                    "Qtd.",
                    "Descrição",
                    "Grd.1",
                    "Grd.2",
                    "Grd.3",
                    "Grd.4",
                    "Grd.5"
                });
        tblCompLogix.setModel(dtmLogix);
        TableColumnModel tcmLogix = tblCompLogix.getColumnModel();
        tcmLogix.getColumn(0).setMinWidth(23);
        tcmLogix.getColumn(0).setPreferredWidth(23);

        tcmLogix.getColumn(1).setMinWidth(100);
        tcmLogix.getColumn(1).setPreferredWidth(100);

        tcmLogix.getColumn(2).setMinWidth(50);
        tcmLogix.getColumn(2).setPreferredWidth(50);

        tcmLogix.getColumn(3).setMinWidth(50);
        tcmLogix.getColumn(3).setPreferredWidth(50);

        tcmLogix.getColumn(4).setMinWidth(300);
        tcmLogix.getColumn(4).setPreferredWidth(300);

        tblCompLogix.setColumnModel(tcmLogix);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtArquivo = new javax.swing.JTextField();
        btnBuscarArquivo = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        pnlNavLogix = new javax.swing.JPanel();
        pnlNavegador = new javax.swing.JPanel();
        pnlSolidWorks = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblComponentes =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    if (vColIndex == 0) {
                        c = (JLabel) tblComponentes.getValueAt(rowIndex, 0);
                    }
                    if (isCellSelected(rowIndex, vColIndex)) {
                        c.setBackground(new Color(35, 85, 135));
                        c.setForeground(new Color(200, 220, 240));
                    } else {
                        c.setBackground(Color.white);
                        c.setForeground(null);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }

            public void setValueAt(Object aValue, int row, int column) {
                if (row == 2) {
                    APIComponentes tmp = listaComponentes.get(row);
                    tmp.setAcabamento((String) aValue);
                    listaComponentes.remove(row);
                    listaComponentes.set(row, tmp);
                }
                super.setValueAt(aValue, row, column);
                repaint();
            }
        }
        ;
        pnlNavegador2 = new javax.swing.JPanel();
        pnlNavegador3 = new javax.swing.JPanel();
        txtCodItem = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        pnlLogix = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblCompLogix =         new javax.swing.JTable() {
            public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
                Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
                try {
                    if (vColIndex == 0) {
                        c = (JLabel) tblCompLogix.getValueAt(rowIndex, 0);
                    }
                    if (isCellSelected(rowIndex, vColIndex)) {
                        c.setBackground(new Color(35, 85, 135));
                        c.setForeground(new Color(200, 220, 240));
                    } else {
                        c.setBackground(Color.white);
                        c.setForeground(null);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return c;
            }

            public void setValueAt(Object aValue, int row, int column) {
                if (row == 2) {
                    APIComponentes tmp = listaCompLogix.get(row);
                    tmp.setAcabamento((String) aValue);
                    listaCompLogix.remove(row);
                    listaCompLogix.set(row, tmp);
                }
                super.setValueAt(aValue, row, column);
                repaint();
            }
        }
        ;
        jLabel3 = new javax.swing.JLabel();
        btnLocalizar = new javax.swing.JButton();
        cbxGrade1 = new javax.swing.JComboBox();
        cbxGrade2 = new javax.swing.JComboBox();
        cbxGrade3 = new javax.swing.JComboBox();
        cbxGrade4 = new javax.swing.JComboBox();
        cbxGrade5 = new javax.swing.JComboBox();

        setClosable(true);
        setTitle("Integração - SolidWorks X LOGIX");
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel1.setText("Item:");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(20, 50, 60, 14);

        txtArquivo.setEditable(false);
        txtArquivo.setBackground(new java.awt.Color(255, 255, 255));
        txtArquivo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel1.add(txtArquivo);
        txtArquivo.setBounds(70, 20, 720, 20);

        btnBuscarArquivo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnBuscarArquivo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBuscarArquivo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarArquivoActionPerformed(evt);
            }
        });
        jPanel1.add(btnBuscarArquivo);
        btnBuscarArquivo.setBounds(795, 19, 22, 22);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel2.setText("Arquivo:");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(20, 23, 60, 14);

        pnlNavLogix.setAutoscrolls(true);
        pnlNavLogix.setLayout(new javax.swing.BoxLayout(pnlNavLogix, javax.swing.BoxLayout.LINE_AXIS));
        jPanel1.add(pnlNavLogix);
        pnlNavLogix.setBounds(70, 250, 740, 30);

        pnlNavegador.setAutoscrolls(true);
        pnlNavegador.setLayout(new javax.swing.BoxLayout(pnlNavegador, javax.swing.BoxLayout.LINE_AXIS));
        jPanel1.add(pnlNavegador);
        pnlNavegador.setBounds(20, 80, 790, 30);

        pnlSolidWorks.setBackground(new java.awt.Color(255, 255, 255));
        pnlSolidWorks.setLayout(new java.awt.BorderLayout());

        tblComponentes.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblComponentes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "", "Componente", "Cor", "Qtd.", "Descrição", "Grade1", "Grade2", "Grade3", "Grade4", "Grade5"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, true, false, false, true, true, true, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblComponentes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblComponentesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblComponentes);

        pnlSolidWorks.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        pnlNavegador2.setAutoscrolls(true);
        pnlNavegador2.setLayout(new javax.swing.BoxLayout(pnlNavegador2, javax.swing.BoxLayout.LINE_AXIS));

        pnlNavegador3.setAutoscrolls(true);
        pnlNavegador3.setLayout(new javax.swing.BoxLayout(pnlNavegador3, javax.swing.BoxLayout.LINE_AXIS));
        pnlNavegador2.add(pnlNavegador3);

        pnlSolidWorks.add(pnlNavegador2, java.awt.BorderLayout.PAGE_END);

        jPanel1.add(pnlSolidWorks);
        pnlSolidWorks.setBounds(20, 110, 790, 140);

        txtCodItem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel1.add(txtCodItem);
        txtCodItem.setBounds(70, 50, 140, 20);

        jButton1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_refresh.gif"))); // NOI18N
        jButton1.setToolTipText("<html><body bgcolor=\"#FFFFF0\">Clique neste botão para atualizar/carregar informações.<br /><b><u>Você perderá todas as atualizações não salvas.</u></b></body></html>");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(795, 50, 22, 22);

        pnlLogix.setBackground(new java.awt.Color(255, 255, 255));
        pnlLogix.setLayout(new java.awt.BorderLayout());

        tblCompLogix.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tblCompLogix.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "", "Componente", "Cor", "Qtd.", "Descrição", "Grade1", "Grade2", "Grade3", "Grade4", "Grade5"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, true, false, false, true, true, true, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblCompLogix.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCompLogixMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblCompLogix);

        pnlLogix.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jPanel1.add(pnlLogix);
        pnlLogix.setBounds(20, 280, 790, 140);

        jLabel3.setText("Logix");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(20, 260, 50, 14);

        btnLocalizar.setBackground(new java.awt.Color(255, 255, 255));
        btnLocalizar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnLocalizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnLocalizar.setContentAreaFilled(false);
        btnLocalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLocalizarActionPerformed(evt);
            }
        });
        btnLocalizar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnLocalizarKeyPressed(evt);
            }
        });
        jPanel1.add(btnLocalizar);
        btnLocalizar.setBounds(210, 50, 25, 25);

        cbxGrade1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel1.add(cbxGrade1);
        cbxGrade1.setBounds(240, 50, 75, 20);

        cbxGrade2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel1.add(cbxGrade2);
        cbxGrade2.setBounds(320, 50, 75, 20);

        cbxGrade3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel1.add(cbxGrade3);
        cbxGrade3.setBounds(400, 50, 75, 20);

        cbxGrade4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel1.add(cbxGrade4);
        cbxGrade4.setBounds(480, 50, 75, 20);

        cbxGrade5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel1.add(cbxGrade5);
        cbxGrade5.setBounds(560, 50, 75, 20);

        getContentPane().add(jPanel1);

        setBounds(10, 10, 844, 461);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarArquivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarArquivoActionPerformed
        JFileChooser fc = new JFileChooser("C:\\");
        fc.setDialogType(JFileChooser.OPEN_DIALOG);
        fc.setFileFilter(new FileNameExtensionFilter("Arquivos SolidWorks (*.csv)", "csv"));
        int selecao = fc.showOpenDialog(this.getParent());

        if (selecao == JFileChooser.APPROVE_OPTION) {
            txtArquivo.setText(fc.getSelectedFile().getAbsolutePath());
        }

    }//GEN-LAST:event_btnBuscarArquivoActionPerformed

    private void processar(String linha) {
        campo = linha.split(",");
        if (campo.length > 4) {
            String nivel = campo[0];
            String qtd = campo[1];
            String descricao = campo[2];
            for ( int i = 3; i < campo.length-1; i++) {
                descricao = descricao + ", " + campo[i];
            }
            String codigo = campo[campo.length-1];
            campo = new String[]{nivel, qtd, descricao, codigo};
        }

        if (campo.length == 4) {
            listaComponentes.add(new APIComponentes(getCodItemPai(campo[0]), null, null, null, null, null, campo[3].trim(), " ", new BigDecimal(campo[1]), campo[2]));
            itemPai.put(campo[0], campo[3]);
        } else {
            SMAN036s01CorrecaoDeImportacao scrTmp = new SMAN036s01CorrecaoDeImportacao(linha, campo);
            scrTmp.setVisible(true);
            ((JDesktopPane) getParent()).add(scrTmp);
            scrTmp.toFront();
        }
    }

    private void processarLogix() {
        try {
            List<br.com.alberflex.model.dto.EstrutGrade> listaGrade = new LinkedList<br.com.alberflex.model.dto.EstrutGrade>();
            listaGrade = (new EstrutGradeDAO()).getEstruturaCompleta(txtCodItem.getText(),
                    cbxGrade1.getItemCount() == 0 ? " " : cbxGrade1.getSelectedItem().toString(),
                    cbxGrade2.getItemCount() == 0 ? " " : cbxGrade2.getSelectedItem().toString(),
                    cbxGrade3.getItemCount() == 0 ? " " : cbxGrade3.getSelectedItem().toString(),
                    cbxGrade4.getItemCount() == 0 ? " " : cbxGrade4.getSelectedItem().toString(),
                    cbxGrade5.getItemCount() == 0 ? " " : cbxGrade5.getSelectedItem().toString(),
                    sysVariaveis.getCodEmpresa());

            for (int i = 0; i < listaGrade.size(); i++) {
                int tam = listaGrade.get(i).getItemCompon().getCodItem().trim().length();
                String cod = listaGrade.get(i).getItemCompon().getCodItem().trim().substring(0, tam - 3);
                String cor = listaGrade.get(i).getItemCompon().getCodItem().trim().substring(tam - 2, tam);

                listaCompLogix.add(new APIComponentes(
                        listaGrade.get(i).getItemPai().getCodItem(),
                        listaGrade.get(i).getCodGrade1(),
                        listaGrade.get(i).getCodGrade2(),
                        listaGrade.get(i).getCodGrade3(),
                        listaGrade.get(i).getCodGrade4(),
                        listaGrade.get(i).getCodGrade5(),
                        cod,
                        cor,
                        listaGrade.get(i).getQtdNecessaria(),
                        (new ItemDAO()).getItem(sysVariaveis.getCodEmpresa(), listaGrade.get(i).getItemCompon().getCodItem().trim()).getDenItem().trim()));
                itemPaiLogix.put(listaGrade.get(i).getItemPai().getCodItem(), listaGrade.get(i).getItemCompon().getCodItem().trim());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String getCodItemPai(String nivelCompon) {
        String chave = "";
        if (!nivelCompon.contains(".")) {
            return txtCodItem.getText();
        }

        for (int i = nivelCompon.length() - 1; i >= 0 && chave.equals(""); i--) {
            if (nivelCompon.substring(i, i + 1).equals(".")) {
                chave = nivelCompon.substring(0, i);
            }
        }

        return (String) itemPai.get(chave);
    }

    private void carregarTabela(String itemPai) {
        //Limpar Tabela
        while (dtm.getRowCount() > 0) {
            dtm.removeRow(dtm.getRowCount() - 1);
        }

        for (int i = 0; i < listaComponentes.size(); i++) {
            if (listaComponentes.get(i).getCodItemPai().equals(itemPai)
                    || itemPai.equals("TODOS")) {
                dtm.addRow(listaComponentes.get(i));
            }
        }

        tblComponentes.repaint();
    }

    private void carregarTabelaLogix(String itemPai) {
        //Limpar Tabela
        while (dtmLogix.getRowCount() > 0) {
            dtmLogix.removeRow(dtmLogix.getRowCount() - 1);
        }

        for (int i = 0; i < listaCompLogix.size(); i++) {

            if (listaCompLogix.get(i).getCodItemPai().equals(itemPai)
                    || itemPai.equals("TODOS")) {
                dtmLogix.addRow(listaCompLogix.get(i));
            }
        }


        tblCompLogix.repaint();
    }

    private void adicionarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Verdana", Font.PLAIN, 10));
        botao.setName(String.valueOf(pnlNavegador.getComponentCount()));
        botao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                carregarTabela(((JButton) evt.getSource()).getText());
                int qtdComponentes = ((JPanel) ((JButton) evt.getSource()).getParent()).getComponentCount();
                for (int i = qtdComponentes - 1;
                        i > Integer.parseInt(((JButton) evt.getSource()).getName());
                        i--) {
                    ((JPanel) ((JButton) evt.getSource()).getParent()).remove(i);
                }
                pnlNavegador.revalidate();
                pnlNavegador.repaint();
            }
        });


        pnlNavegador.add(botao);
        pnlNavegador.revalidate();
        pnlNavegador.repaint();
    }

    private void adicionarBotaoLogix(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Verdana", Font.PLAIN, 10));
        botao.setName(String.valueOf(pnlNavLogix.getComponentCount()));
        botao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                carregarTabelaLogix(((JButton) evt.getSource()).getText());
                int qtdComponentes = ((JPanel) ((JButton) evt.getSource()).getParent()).getComponentCount();
                for (int i = qtdComponentes - 1;
                        i > Integer.parseInt(((JButton) evt.getSource()).getName());
                        i--) {
                    ((JPanel) ((JButton) evt.getSource()).getParent()).remove(i);
                }
                pnlNavLogix.revalidate();
                pnlNavLogix.repaint();
            }
        });


        pnlNavLogix.add(botao);
        pnlNavLogix.revalidate();
        pnlNavLogix.repaint();
    }

    private void LerArquivo() {
        //Limpar Lista de Componentes SolidWorks
        listaComponentes.clear();

        //Limpar lista de Itens PAI SolidWorks
        itemPai.clear();

        //Limpa painel de navegação - SolidWorks
        pnlNavegador.removeAll();

        // Carregando Componentes SolidWorks
        File arq = new File(txtArquivo.getText());

        if (!arq.exists()) {
            JOptionPane.showMessageDialog(null, "Arquivo não existe.", "Erro", JOptionPane.ERROR_MESSAGE);
        } else {
            if (!arq.canRead()) {
                JOptionPane.showMessageDialog(null, "Não foi possível ler o arquivo.", "Erro", JOptionPane.ERROR_MESSAGE);
            } else {
                try {
                    BufferedReader br = new BufferedReader(new FileReader(arq));

                    while (br.ready()) {
                        processar(br.readLine());
                    }

                    br.close();

                } catch (FileNotFoundException ex) {
                    Logger.getLogger(SMAN036scrIntegracaoSolidworksLogix.class
                            .getName()).log(Level.SEVERE, null, ex);
                } catch (IOException exIO) {
                    exIO.printStackTrace();
                }
            }
        }

    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // Campos Obrigatórios
        if ( txtCodItem.getText().trim().length() >= 2 && txtArquivo.getText().trim().length() > 2) {
        //Limpar Lista de Componentes SolidWorks
        listaComponentes.clear();

        //Limpar lista de Itens PAI SolidWorks
        itemPai.clear();

        //Limpa painel de navegação - SolidWorks
        pnlNavegador.removeAll();

        LerArquivo();
        adicionarBotao(txtCodItem.getText());
        carregarTabela(txtCodItem.getText());

        // Carregando Componentes LOGIX
        pnlNavLogix.removeAll();
        itemPaiLogix.clear();
        listaCompLogix.clear();
        processarLogix();
        adicionarBotaoLogix(txtCodItem.getText());
        carregarTabelaLogix(txtCodItem.getText());

        repaint();
        } else {
            JOptionPane.showMessageDialog(null, "Favor preencher os campos: ARQUIVO e ITEM", "ERRO", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void tblComponentesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblComponentesMouseClicked
        // TODO add your handling code here:
        if (tblComponentes.getSelectedColumnCount() == 1) {
            if (tblComponentes.getSelectedColumn() == 1) {
                String item = (String) dtm.getCodItemCompon(tblComponentes.getSelectedRow());
                carregarTabela(item);
                adicionarBotao(item);
            }
        }
    }//GEN-LAST:event_tblComponentesMouseClicked

    private void tblCompLogixMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCompLogixMouseClicked
        if (tblCompLogix.getSelectedColumnCount() == 1) {
            if (tblCompLogix.getSelectedColumn() == 1) {
                String item = (String) dtmLogix.getCodItemComponComAcabamento(tblCompLogix.getSelectedRow());
                carregarTabelaLogix(item);
                adicionarBotaoLogix(item);
            }
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_tblCompLogixMouseClicked

    private void btnLocalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLocalizarActionPerformed
        cbxGrade1.removeAllItems();
        cbxGrade2.removeAllItems();
        cbxGrade3.removeAllItems();
        cbxGrade4.removeAllItems();
        cbxGrade5.removeAllItems();
        txtCodItem.setText(txtCodItem.getText().toUpperCase());
        try {
            EngenhariaDeProdutoDAO engDAO = new EngenhariaDeProdutoDAO();

            List<EngenhariaProduto> lista = new LinkedList<EngenhariaProduto>();

            lista = engDAO.buscaItemCompleto(txtCodItem.getText().toUpperCase(), sysVariaveis.getCodEmpresa());

            for (EngenhariaProduto engenhariaProduto : lista) {
                EngenhariaProduto dto = engenhariaProduto;
                codItem = dto.getCodItem().toString();
                grade1 = dto.getNumGrade1().toString();
                grade2 = dto.getNumGrade2().toString();
                grade3 = dto.getNumGrade3().toString();
                grade4 = dto.getNumGrade4().toString();
                grade5 = dto.getNumGrade5().toString();
            }

            codGrade1 = engDAO.buscarGrades(codItem, grade1);
            for (EngenhariaProduto engenhariaProduto : codGrade1) {
                EngenhariaProduto tes = engenhariaProduto;
                cbxGrade1.addItem(tes.getTipGrade().toString());
            }

            codGrade2 = engDAO.buscarGrades(codItem, grade2);
            for (EngenhariaProduto engenhariaProduto : codGrade2) {
                EngenhariaProduto tes = engenhariaProduto;
                cbxGrade2.addItem(tes.getTipGrade().toString());
            }

            codGrade3 = engDAO.buscarGrades(codItem, grade3);
            for (EngenhariaProduto engenhariaProduto : codGrade3) {
                EngenhariaProduto tes = engenhariaProduto;
                cbxGrade3.addItem(tes.getTipGrade().toString());
            }

            codGrade4 = engDAO.buscarGrades(codItem, grade4);
            for (EngenhariaProduto engenhariaProduto : codGrade4) {
                EngenhariaProduto tes = engenhariaProduto;
                cbxGrade4.addItem(tes.getTipGrade().toString());
            }

            codGrade5 = engDAO.buscarGrades(codItem, grade5);
            for (EngenhariaProduto engenhariaProduto : codGrade5) {
                EngenhariaProduto tes = engenhariaProduto;
                cbxGrade5.addItem(tes.getTipGrade().toString());
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }//GEN-LAST:event_btnLocalizarActionPerformed

    private void btnLocalizarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnLocalizarKeyPressed
        if (evt.getKeyCode() == 10) {
            btnLocalizar.doClick();
        }
    }//GEN-LAST:event_btnLocalizarKeyPressed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarArquivo;
    private javax.swing.JButton btnLocalizar;
    private javax.swing.JComboBox cbxGrade1;
    private javax.swing.JComboBox cbxGrade2;
    private javax.swing.JComboBox cbxGrade3;
    private javax.swing.JComboBox cbxGrade4;
    private javax.swing.JComboBox cbxGrade5;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel pnlLogix;
    private javax.swing.JPanel pnlNavLogix;
    private javax.swing.JPanel pnlNavegador;
    private javax.swing.JPanel pnlNavegador2;
    private javax.swing.JPanel pnlNavegador3;
    private javax.swing.JPanel pnlSolidWorks;
    private javax.swing.JTable tblCompLogix;
    private javax.swing.JTable tblComponentes;
    private javax.swing.JTextField txtArquivo;
    private javax.swing.JTextField txtCodItem;
    // End of variables declaration//GEN-END:variables
}
