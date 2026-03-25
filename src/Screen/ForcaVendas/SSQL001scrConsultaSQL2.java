package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
import br.com.alberflex.model.dao.AlbSQLConsulta;
import br.com.alberflex.model.dto.AlbConsultaOrçamentoForcaVendaDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class SSQL001scrConsultaSQL2 extends javax.swing.JInternalFrame {

    String sql = "";
    AlbSQLConsulta dao = new AlbSQLConsulta();
    List<String> CamposSelecionados = new LinkedList<String>();
    List<String> Where = new LinkedList<String>();
    int indexColuna = 0;

    public SSQL001scrConsultaSQL2() {
        initComponents();
        RemoverNomes();
        txValor.grabFocus();
        DefaultTableModel tabelaTabela = (DefaultTableModel) tbTabela.getModel();
        while (tabelaTabela.getRowCount() > 0) {
            tabelaTabela.removeRow(0);
        }
        tabelaTabela.addRow(new Object[]{false, "alb_ordem_servico_ferramenta"});
        tabelaTabela.addRow(new Object[]{false, "alb_api_controle_integracao"});

    }

    public void RemoverNomes() {
        //REMOVER TODOS OS NOMES DAS COLUNAS
        for (int i = 0; i < 40; i++) {
            tbDados.getColumnModel().getColumn(i).setHeaderValue(" ");
        }
    }

    public void OrganizarColunas() {
        for (int i = 0; i < tbColunas.getRowCount(); i++) {
            TableColumn tableColumn = tbDados.getColumnModel().getColumn(i);
            tableColumn.setMinWidth( (tbColunas.getValueAt(i, 1).toString().length() * 3)*5);
            tableColumn.setMaxWidth( (tbColunas.getValueAt(i, 1).toString().length() * 3)*5 );
            tableColumn.setResizable(true);
        }
    }

    public void esconderColunasJTable(JTable tabela, int coluna) {
        TableColumn tableColumn = tabela.getColumnModel().getColumn(coluna);
        tableColumn.setMinWidth(10);
        tableColumn.setMaxWidth(10);
        tableColumn.setResizable(false);
    }

    public void aparecerColunasJTable(JTable tabela, int coluna) {
        TableColumn tableColumn = tabela.getColumnModel().getColumn(coluna);
        tableColumn.setMinWidth(150);
        tableColumn.setMaxWidth(150);
        tableColumn.setResizable(true);
    }

    public void PopularColunas(String tabela) {
        DefaultTableModel tabelaColuna = (DefaultTableModel) tbColunas.getModel();
        DefaultTableModel tabelaDados = (DefaultTableModel) tbDados.getModel();
        DefaultTableModel tabelaWhere = (DefaultTableModel) tbWhere.getModel();

        while (tabelaColuna.getRowCount() > 0) {
            tabelaColuna.removeRow(0);
        }
        while (tabelaDados.getRowCount() > 0) {
            tabelaDados.removeRow(0);
        }
        while (tabelaWhere.getRowCount() > 0) {
            tabelaWhere.removeRow(0);
        }
        RemoverNomes();
        List<String> Colunas = new LinkedList<String>();
        Colunas = dao.BuscaColunas(tabela);
        cxCampos.removeAllItems();
        for (int i = 0; i < Colunas.size(); i++) {
            cxCampos.addItem(Colunas.get(i).toString());
            tabelaColuna.addRow(new Object[]{
                true,
                Colunas.get(i).toString()
            });
        }

    }

    public void atulizarTabela() {
        if (txTabela.getText().equals("")) {
        } else {
            //escondertodascolunas();
            //AparecerTodasAsColunas();
//            cursorProcessando();
//            Thread t2 = new Thread(new Runnable() {
//                @Override
//                public void run() {
            DefaultTableModel tabelaDados = (DefaultTableModel) tbDados.getModel();
            DefaultTableModel tabelaColunas = (DefaultTableModel) tbColunas.getModel();
            while (tabelaDados.getRowCount() > 0) {
                tabelaDados.removeRow(0);
            }

            CamposSelecionados.clear();
            indexColuna = 0;
            RemoverNomes();
            //COLOCAR OS NOMES DAS COLUNAS
            for (int i = 0; i < tbColunas.getRowCount(); i++) {
                if (tbColunas.getValueAt(i, 0) == null || tbColunas.getValueAt(i, 0).equals(false)) {
                } else {
                    CamposSelecionados.add(tbColunas.getValueAt(i, 1).toString());
                    tbDados.getColumnModel().getColumn(indexColuna).setHeaderValue(tbColunas.getValueAt(i, 1).toString());
                    //aparecerColunasJTable(tbDados, indexColuna);
                    indexColuna = indexColuna + 1;
                }
            }
            tbDados.getTableHeader().resizeAndRepaint();

            Where.clear();
            int indexColunaWhere = 0;
            for (int i = 0; i < tbWhere.getRowCount(); i++) {
                if (tbWhere.getValueAt(i, 0) == null || tbWhere.getValueAt(i, 0).equals(false)) {
                } else {
                    Where.add(tbWhere.getValueAt(i, 1).toString());
                }
            }

            List<SqlDTO> row = new LinkedList<SqlDTO>();
            sql = " SELECT " + CamposSelecionados.toString().replace("[", "").replace("]", "") + " \n"
                    + " FROM " + txTabela.getText().toUpperCase() + " \n "
                    + " WHERE 1=1 " + Where.toString().replace("[", "").replace("]", "").replace(",", "").replace("@", ",")
                    + " AND ROWNUM <= " + txRow.getText() + "";

            row = dao.BuscaDados(txTabela.getText(), CamposSelecionados, Where, txRow.getText());
            lbTotal.setText("TOTAL DE REGISTRO: " + (row.size()));
            for (int i = 0; i < row.size(); i++) {
                tabelaDados.addRow(new Object[]{
                    row.get(i).getCampo1(),
                    row.get(i).getCampo2(),
                    row.get(i).getCampo3(),
                    row.get(i).getCampo4(),
                    row.get(i).getCampo5(),
                    row.get(i).getCampo6(),
                    row.get(i).getCampo7(),
                    row.get(i).getCampo8(),
                    row.get(i).getCampo9(),
                    row.get(i).getCampo10(),
                    row.get(i).getCampo11(),
                    row.get(i).getCampo12(),
                    row.get(i).getCampo13(),
                    row.get(i).getCampo14(),
                    row.get(i).getCampo15(),
                    row.get(i).getCampo16(),
                    row.get(i).getCampo17(),
                    row.get(i).getCampo18(),
                    row.get(i).getCampo19(),
                    row.get(i).getCampo20(),
                    row.get(i).getCampo21(),
                    row.get(i).getCampo22(),
                    row.get(i).getCampo23(),
                    row.get(i).getCampo24(),
                    row.get(i).getCampo25(),
                    row.get(i).getCampo26(),
                    row.get(i).getCampo27(),
                    row.get(i).getCampo28(),
                    row.get(i).getCampo29(),
                    row.get(i).getCampo30(),
                    row.get(i).getCampo31(),
                    row.get(i).getCampo32(),
                    row.get(i).getCampo33(),
                    row.get(i).getCampo34(),
                    row.get(i).getCampo35(),
                    row.get(i).getCampo36(),
                    row.get(i).getCampo37(),
                    row.get(i).getCampo38(),
                    row.get(i).getCampo39(),
                    row.get(i).getCampo40()

                });
            }
            // cursorNormal();
            //EsconderAsColunas();
//                }
//            });
//            t2.start();
            OrganizarColunas();
        }
    }

    public void cursorProcessando() {
        Cursor cursor = new Cursor(Cursor.WAIT_CURSOR);
        setCursor(cursor);
    }

    public void cursorNormal() {
        Cursor cursor = new Cursor(Cursor.DEFAULT_CURSOR);
        setCursor(cursor);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        btnBusca = new javax.swing.JButton();
        txValor = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbDados = new javax.swing.JTable();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbColunas = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        cxCampos = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cxTipo1 = new javax.swing.JComboBox<>();
        jScrollPane4 = new javax.swing.JScrollPane();
        tbWhere = new javax.swing.JTable();
        btnBusca1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        btnExportar = new javax.swing.JButton();
        txTabela = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        lbTotal = new javax.swing.JLabel();
        ckTrunc = new javax.swing.JCheckBox();
        ckCount = new javax.swing.JCheckBox();
        ckNvlTexto = new javax.swing.JCheckBox();
        txRow = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        ckNvlNumero = new javax.swing.JCheckBox();
        jLabel7 = new javax.swing.JLabel();
        ckSelecionarColunas = new javax.swing.JCheckBox();
        ckSelecionarFiltro = new javax.swing.JCheckBox();
        btnConfirmar = new javax.swing.JButton();
        btnCancela = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnAdicionar = new javax.swing.JButton();
        btnObs = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        dataIni = new javax.swing.JFormattedTextField();
        jLabel10 = new javax.swing.JLabel();
        dataFim = new javax.swing.JFormattedTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbTabela = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SQL Consulta");
        getContentPane().setLayout(null);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setToolTipText("Consultar Datas Solicitadas");
        btnBusca.setNextFocusableComponent(btnLimpar);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca);
        btnBusca.setBounds(1000, 70, 40, 40);

        txValor.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txValor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txValorKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txValorKeyTyped(evt);
            }
        });
        jPanel3.add(txValor);
        txValor.setBounds(340, 40, 200, 30);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setText("Campos:");
        jPanel3.add(jLabel1);
        jLabel1.setBounds(20, 20, 70, 20);

        tbDados.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        tbDados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6", "Title 7", "Title 8", "Title 9", "Title 10", "Title 11", "Title 12", "Title 13", "Title 14", "Title 15", "Title 16", "Title 17", "Title 18", "Title 19", "Title 20", "Title 21", "Title 22", "Title 23", "Title 24", "Title 25", "Title 26", "Title 27", "Title 28", "Title 29", "Title 30", "Title 31", "Title 32", "Title 33", "Title 34", "Title 35", "Title 36", "Title 37", "Title 38", "Title 39", "Title 40"
            }
        ));
        tbDados.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbDados.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tbDados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbDadosMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbDados);

        jPanel3.add(jScrollPane2);
        jScrollPane2.setBounds(10, 80, 780, 430);

        tbColunas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Colunas da Tabela"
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
        tbColunas.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(tbColunas);
        if (tbColunas.getColumnModel().getColumnCount() > 0) {
            tbColunas.getColumnModel().getColumn(0).setMinWidth(30);
            tbColunas.getColumnModel().getColumn(0).setMaxWidth(30);
            tbColunas.getColumnModel().getColumn(1).setMinWidth(200);
            tbColunas.getColumnModel().getColumn(1).setMaxWidth(200);
        }

        jPanel3.add(jScrollPane1);
        jScrollPane1.setBounds(800, 130, 240, 200);

        jButton1.setText("sql");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1);
        jButton1.setBounds(800, 510, 45, 23);

        cxCampos.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        cxCampos.setToolTipText("");
        cxCampos.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cxCamposItemStateChanged(evt);
            }
        });
        cxCampos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cxCamposActionPerformed(evt);
            }
        });
        jPanel3.add(cxCampos);
        cxCampos.setBounds(10, 40, 190, 30);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Tipo:");
        jPanel3.add(jLabel3);
        jLabel3.setBounds(220, 20, 50, 20);

        cxTipo1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        cxTipo1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "IGUAL", "DIFERENTE", "CONTEM", "VARIOS", "VAZIO", "NAO VAZIO" }));
        cxTipo1.setToolTipText("");
        cxTipo1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cxTipo1ItemStateChanged(evt);
            }
        });
        cxTipo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cxTipo1ActionPerformed(evt);
            }
        });
        jPanel3.add(cxTipo1);
        cxTipo1.setBounds(210, 40, 120, 30);

        tbWhere.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Filtro"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane4.setViewportView(tbWhere);
        if (tbWhere.getColumnModel().getColumnCount() > 0) {
            tbWhere.getColumnModel().getColumn(0).setMinWidth(30);
            tbWhere.getColumnModel().getColumn(0).setMaxWidth(30);
            tbWhere.getColumnModel().getColumn(1).setMinWidth(600);
            tbWhere.getColumnModel().getColumn(1).setMaxWidth(600);
        }

        jPanel3.add(jScrollPane4);
        jScrollPane4.setBounds(800, 350, 240, 160);

        btnBusca1.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/add_32x32.png"))); // NOI18N
        btnBusca1.setToolTipText("Consultar Datas Solicitadas");
        btnBusca1.setNextFocusableComponent(btnLimpar);
        btnBusca1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBusca1ActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca1);
        btnBusca1.setBounds(550, 30, 40, 40);

        jButton2.setText("Exluir Linha");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton2);
        jButton2.setBounds(920, 510, 120, 23);

        btnExportar.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar.setToolTipText("Exportar");
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel3.add(btnExportar);
        btnExportar.setBounds(1000, 10, 40, 41);

        txTabela.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txTabela.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txTabelaCaretUpdate(evt);
            }
        });
        txTabela.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txTabelaKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txTabelaKeyTyped(evt);
            }
        });
        jPanel3.add(txTabela);
        txTabela.setBounds(800, 80, 190, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Valor:");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(350, 20, 41, 20);

        lbTotal.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        lbTotal.setText("TOTAL DE REGISTRO: 0");
        jPanel3.add(lbTotal);
        lbTotal.setBounds(120, 510, 180, 20);

        ckTrunc.setText("TRUNC");
        ckTrunc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ckTruncActionPerformed(evt);
            }
        });
        jPanel3.add(ckTrunc);
        ckTrunc.setBounds(610, 50, 81, 20);

        ckCount.setText("COUNT");
        jPanel3.add(ckCount);
        ckCount.setBounds(610, 20, 81, 20);

        ckNvlTexto.setText("NVL TEXTO");
        jPanel3.add(ckNvlTexto);
        ckNvlTexto.setBounds(700, 50, 100, 20);

        txRow.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        txRow.setText("5000");
        txRow.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txRowCaretUpdate(evt);
            }
        });
        txRow.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txRowKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txRowKeyTyped(evt);
            }
        });
        jPanel3.add(txRow);
        txRow.setBounds(50, 510, 60, 19);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Tabela:");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(800, 50, 50, 30);

        ckNvlNumero.setText("NVL NUMERO");
        jPanel3.add(ckNvlNumero);
        ckNvlNumero.setBounds(700, 20, 100, 20);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 10)); // NOI18N
        jLabel7.setText("Linha:");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(10, 510, 40, 20);

        ckSelecionarColunas.setText("Selecionar todos");
        ckSelecionarColunas.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                ckSelecionarColunasStateChanged(evt);
            }
        });
        ckSelecionarColunas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ckSelecionarColunasActionPerformed(evt);
            }
        });
        jPanel3.add(ckSelecionarColunas);
        ckSelecionarColunas.setBounds(800, 110, 130, 20);

        ckSelecionarFiltro.setText("Selecionar todos");
        ckSelecionarFiltro.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                ckSelecionarFiltroStateChanged(evt);
            }
        });
        ckSelecionarFiltro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ckSelecionarFiltroActionPerformed(evt);
            }
        });
        jPanel3.add(ckSelecionarFiltro);
        ckSelecionarFiltro.setBounds(800, 330, 130, 20);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 1050, 540);

        btnConfirmar.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setToolTipText("Confirmar Nova Data");
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        getContentPane().add(btnConfirmar);
        btnConfirmar.setBounds(1060, 180, 40, 40);

        btnCancela.setBackground(new java.awt.Color(255, 255, 255));
        btnCancela.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancela.setToolTipText("Confirmar Nova Data");
        btnCancela.setContentAreaFilled(false);
        btnCancela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelaActionPerformed(evt);
            }
        });
        getContentPane().add(btnCancela);
        btnCancela.setBounds(1060, 230, 40, 40);

        btnLimpar.setBackground(new java.awt.Color(255, 255, 255));
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnLimpar.setToolTipText("Limpar");
        btnLimpar.setContentAreaFilled(false);
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });
        getContentPane().add(btnLimpar);
        btnLimpar.setBounds(1070, 320, 40, 40);

        btnAdicionar.setBackground(new java.awt.Color(255, 255, 255));
        btnAdicionar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnAdicionar.setToolTipText("Adicionar");
        btnAdicionar.setContentAreaFilled(false);
        btnAdicionar.setNextFocusableComponent(btnLimpar);
        btnAdicionar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdicionarActionPerformed(evt);
            }
        });
        getContentPane().add(btnAdicionar);
        btnAdicionar.setBounds(1060, 130, 40, 40);

        btnObs.setBackground(new java.awt.Color(255, 255, 255));
        btnObs.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7663_32x32.png"))); // NOI18N
        btnObs.setToolTipText("Consultar Datas Solicitadas");
        btnObs.setContentAreaFilled(false);
        btnObs.setNextFocusableComponent(btnLimpar);
        btnObs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnObsActionPerformed(evt);
            }
        });
        getContentPane().add(btnObs);
        btnObs.setBounds(1070, 360, 40, 40);

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Dt. Dig Ini.");
        getContentPane().add(jLabel9);
        jLabel9.setBounds(1070, 10, 90, 17);

        try {
            dataIni.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        dataIni.setText("01/01/2022   ");
        dataIni.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(dataIni);
        dataIni.setBounds(1060, 30, 120, 30);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Dt. Dig Fin.");
        getContentPane().add(jLabel10);
        jLabel10.setBounds(1070, 60, 90, 17);

        try {
            dataFim.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        dataFim.setText("01/01/2030");
        dataFim.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(dataFim);
        dataFim.setBounds(1060, 80, 120, 30);

        tbTabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "", "Tabela"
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
        tbTabela.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tbTabela.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                tbTabelaMouseDragged(evt);
            }
        });
        tbTabela.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbTabelaMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tbTabela);
        if (tbTabela.getColumnModel().getColumnCount() > 0) {
            tbTabela.getColumnModel().getColumn(0).setMinWidth(30);
            tbTabela.getColumnModel().getColumn(0).setMaxWidth(30);
            tbTabela.getColumnModel().getColumn(1).setMinWidth(200);
            tbTabela.getColumnModel().getColumn(1).setMaxWidth(200);
        }

        getContentPane().add(jScrollPane3);
        jScrollPane3.setBounds(1070, 410, 240, 140);

        setBounds(0, 0, 1065, 569);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelaActionPerformed

    }//GEN-LAST:event_btnCancelaActionPerformed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed

    }//GEN-LAST:event_btnLimparActionPerformed

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarActionPerformed

    }//GEN-LAST:event_btnAdicionarActionPerformed

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_btnBuscaActionPerformed

    private void btnObsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnObsActionPerformed

    }//GEN-LAST:event_btnObsActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void tbDadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbDadosMouseClicked

    }//GEN-LAST:event_tbDadosMouseClicked

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try {
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx = file.showSaveDialog(null);
            if (xx == 1) {
                System.out.println("ARQUIVO NAO SELECIONADO");
            } else {
                DefaultTableModel model = (DefaultTableModel) tbDados.getModel();
                File arquivo = file.getSelectedFile();
                System.out.println(arquivo.getPath());

                //LOCAL DO ARQUIVO
                String filename = arquivo.getPath() + ".xls";
                HSSFWorkbook workbook = new HSSFWorkbook();
                //NOME DA ABA DO EXCEL
                HSSFSheet sheet = workbook.createSheet("SFOR001 - Orçamento");
                // criando as linhas
                HSSFRow rowhead = sheet.createRow((short) 0);
                //QUANTIDADE DE COLUNAS DA TABELA
                int QuantidadeDeColunas = 39;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                    rowhead.createCell(i).setCellValue(tbDados.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < tbDados.getRowCount(); i++) {
                    HSSFRow row = sheet.createRow((short) i + 1);
                    for (int p = 0; p < QuantidadeDeColunas + 1; p++) {
                        row.createCell(p).setCellValue(model.getValueAt(i, p).toString());
                    }
                }
                FileOutputStream fileOut = new FileOutputStream(filename);
                workbook.write(fileOut);
                fileOut.close();
                JOptionPane.showMessageDialog(this, "Seu arquivo excel foi gerado!");
            }
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }//GEN-LAST:event_btnExportarActionPerformed

    private void txValorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txValorKeyPressed

    }//GEN-LAST:event_txValorKeyPressed

    private void txValorKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txValorKeyTyped

    }//GEN-LAST:event_txValorKeyTyped

    private void tbTabelaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTabelaMouseClicked

        if (tbTabela.getSelectedRow() == -1) {
        } else {
            txTabela.setText(tbTabela.getValueAt(tbTabela.getSelectedRow(), 1).toString());
            //PopularColunas(tbTabela.getValueAt(tbTabela.getSelectedRow(), 1).toString());
        }
    }//GEN-LAST:event_tbTabelaMouseClicked

    private void tbTabelaMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbTabelaMouseDragged
        if (tbTabela.getSelectedRow() == -1) {
        } else {
            txTabela.setText(tbTabela.getValueAt(tbTabela.getSelectedRow(), 1).toString());
            //PopularColunas(tbTabela.getValueAt(tbTabela.getSelectedRow(), 1).toString());
        }
    }//GEN-LAST:event_tbTabelaMouseDragged

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        JOptionPane.showMessageDialog(null, sql);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void cxCamposItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cxCamposItemStateChanged

    }//GEN-LAST:event_cxCamposItemStateChanged

    private void cxCamposActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cxCamposActionPerformed
        //       JOptionPane.showMessageDialog(this, ComboTransportadora1.getSelectedItem());
    }//GEN-LAST:event_cxCamposActionPerformed

    private void cxTipo1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cxTipo1ItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_cxTipo1ItemStateChanged

    private void cxTipo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cxTipo1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cxTipo1ActionPerformed

    private void btnBusca1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBusca1ActionPerformed
        DefaultTableModel tabelaWhere = (DefaultTableModel) tbWhere.getModel();

        String filtro = "";
        String campo = "";
        campo = cxCampos.getSelectedItem().toString();
        if (ckTrunc.isSelected()) {
            campo = "TRUNC(" + cxCampos.getSelectedItem().toString() + ")";
        }
        if (ckCount.isSelected()) {
            campo = "COUNT(" + cxCampos.getSelectedItem().toString() + ")";
        }
        if (ckNvlTexto.isSelected()) {
            campo = "NVL(" + cxCampos.getSelectedItem().toString() + ",' ')";
        }
        if (ckNvlNumero.isSelected()) {
            campo = "NVL(" + cxCampos.getSelectedItem().toString() + ",0)";
        }

        if (cxTipo1.getSelectedItem().equals("IGUAL")) {
            filtro = " AND " + campo + " = " + txValor.getText();
        }
        if (cxTipo1.getSelectedItem().equals("DIFERENTE")) {
            filtro = " AND " + campo + " <> " + txValor.getText();
        }
        if (cxTipo1.getSelectedItem().equals("CONTEM")) {
            filtro = " AND " + campo + " LIKE " + " '%" + txValor.getText() + "%' ";
        }
        if (cxTipo1.getSelectedItem().equals("VARIOS")) {
            filtro = " AND " + campo + " IN( " + txValor.getText() + ") ";
        }
        if (cxTipo1.getSelectedItem().equals("VAZIO")) {
            filtro = " AND " + campo + " IS NULL " + txValor.getText() + " ";
        }
        if (cxTipo1.getSelectedItem().equals("NAO VAZIO")) {
            filtro = " AND " + campo + " IS NOT NULL" + txValor.getText() + " ";
        }

        tabelaWhere.addRow(new Object[]{true, filtro});
        atulizarTabela();
    }//GEN-LAST:event_btnBusca1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (tbWhere.getSelectedRow() == -1) {
        } else {
            DefaultTableModel tabelaWhere = (DefaultTableModel) tbWhere.getModel();
            tabelaWhere.removeRow(tbWhere.getSelectedRow());
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void txTabelaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTabelaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txTabelaKeyPressed

    private void txTabelaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txTabelaKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_txTabelaKeyTyped

    private void txTabelaCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txTabelaCaretUpdate
        lbTotal.setText("TOTAL DE REGISTRO: 0");
        if (txTabela.getText().equals("")) {
        } else {
            PopularColunas(txTabela.getText());
        }
    }//GEN-LAST:event_txTabelaCaretUpdate

    private void ckTruncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ckTruncActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ckTruncActionPerformed

    private void txRowCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txRowCaretUpdate
        // TODO add your handling code here:
    }//GEN-LAST:event_txRowCaretUpdate

    private void txRowKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRowKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_txRowKeyPressed

    private void txRowKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txRowKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS
        if (Character.isLetter(c)) {//&& c == '.'
            evt.consume();
        }
    }//GEN-LAST:event_txRowKeyTyped

    private void ckSelecionarColunasStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_ckSelecionarColunasStateChanged

    }//GEN-LAST:event_ckSelecionarColunasStateChanged

    private void ckSelecionarColunasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ckSelecionarColunasActionPerformed
        boolean valor = false;
        if (ckSelecionarColunas.getText().equals("Selecionar todos")) {
            ckSelecionarColunas.setText("Desmarcar todos");
            valor = true;
        } else {
            ckSelecionarColunas.setText("Selecionar todos");
            valor = false;
        }

        for (int i = 0; i < tbColunas.getRowCount(); i++) {
            tbColunas.setValueAt(valor, i, 0);
        }
    }//GEN-LAST:event_ckSelecionarColunasActionPerformed

    private void ckSelecionarFiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ckSelecionarFiltroActionPerformed
        boolean valor = false;
        if (ckSelecionarFiltro.getText().equals("Selecionar todos")) {
            ckSelecionarFiltro.setText("Desmarcar todos");
            valor = true;
        } else {
            ckSelecionarFiltro.setText("Selecionar todos");
            valor = false;
        }

        for (int i = 0; i < tbWhere.getRowCount(); i++) {
            tbWhere.setValueAt(valor, i, 0);
        }
    }//GEN-LAST:event_ckSelecionarFiltroActionPerformed

    private void ckSelecionarFiltroStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_ckSelecionarFiltroStateChanged

    }//GEN-LAST:event_ckSelecionarFiltroStateChanged

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnBusca1;
    private javax.swing.JButton btnCancela;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnObs;
    private javax.swing.JCheckBox ckCount;
    private javax.swing.JCheckBox ckNvlNumero;
    private javax.swing.JCheckBox ckNvlTexto;
    private javax.swing.JCheckBox ckSelecionarColunas;
    private javax.swing.JCheckBox ckSelecionarFiltro;
    private javax.swing.JCheckBox ckTrunc;
    public static javax.swing.JComboBox<String> cxCampos;
    public static javax.swing.JComboBox<String> cxTipo1;
    private javax.swing.JFormattedTextField dataFim;
    private javax.swing.JFormattedTextField dataIni;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lbTotal;
    private javax.swing.JTable tbColunas;
    private javax.swing.JTable tbDados;
    private javax.swing.JTable tbTabela;
    private javax.swing.JTable tbWhere;
    private javax.swing.JTextField txRow;
    private javax.swing.JTextField txTabela;
    private javax.swing.JTextField txValor;
    // End of variables declaration//GEN-END:variables
}
