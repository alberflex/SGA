package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbControleIntegracaoDAO;
import br.com.alberflex.model.dao.AlbGravaTabelaPrecoDAO;
import br.com.alberflex.model.dto.AlbGravaTabelaPrecoDTO;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;

public class SFOR010scrGravarTabelaPreco extends javax.swing.JInternalFrame {

    AlbGravaTabelaPrecoDAO dao = new AlbGravaTabelaPrecoDAO();

    public SFOR010scrGravarTabelaPreco() {
        initComponents();
        CorNaLinha();
    }

    public void CorNaLinha() {
        tbAPI.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                Object ck0 = table.getValueAt(row, 0).toString().trim();
                if (ck0.equals("#Formula")) {
                    c1 = new Color(255, 153, 153); //verde claro[255,153,153
                }
                Object ck1 = table.getValueAt(row, 1).toString().trim();
                if (ck1.equals("#Formula")) {
                    c1 = new Color(255, 153, 153); //verde claro[255,153,153
                }
                Object ck2 = table.getValueAt(row, 2).toString().trim();
                if (ck2.equals("#Formula")) {
                    c1 = new Color(255, 153, 153); //verde claro[255,153,153
                }
                Object ck3 = table.getValueAt(row, 3).toString().trim();
                if (ck3.equals("#Formula")) {
                    c1 = new Color(255, 153, 153); //verde claro[255,153,153
                }
                Object ck4 = table.getValueAt(row, 4).toString().trim();
                if (ck4.equals("#Formula")) {
                    c1 = new Color(255, 153, 153); //verde claro[255,153,153
                }
                Object ck5 = table.getValueAt(row, 5).toString().trim();
                if (ck5.equals("#Formula")) {
                    c1 = new Color(255, 153, 153); //verde claro[255,153,153
                }
                Object ck6 = table.getValueAt(row, 6).toString().trim();
                if (ck6.equals("#Formula")) {
                    c1 = new Color(255, 153, 153); //verde claro[255,153,153
                }
                Object ck7 = table.getValueAt(row, 7).toString().trim();
                if (ck7.equals("#Formula")) {
                    c1 = new Color(255, 153, 153); //verde claro[255,153,153
                }
                Object ck8 = table.getValueAt(row, 8).toString().trim();
                if (ck8.equals("#Formula")) {
                    c1 = new Color(255, 153, 153); //verde claro[255,153,153
                }

                if (isSelected) {
                    c1 = new Color(72, 118, 255);
                    c2 = Color.WHITE;
                }
                label.setForeground(c2); //COR DA FONTE
                label.setBackground(c1); //COR ATRAZ DA FONTE
                return label;
            }
        });
    }

    public void bloquear() {
        btnBusca.setEnabled(false);
        btnExportar.setEnabled(false);
        btnImportar.setEnabled(false);
        btnDeletar.setEnabled(false);
        btnInserir.setEnabled(false);
        btnIndice.setEnabled(false);
        btnDuplicar.setEnabled(false);
    }

    public void desBloquear() {
        btnBusca.setEnabled(true);
        btnExportar.setEnabled(true);
        btnImportar.setEnabled(true);
        btnDeletar.setEnabled(true);
        btnInserir.setEnabled(true);
        btnIndice.setEnabled(true);
        btnDuplicar.setEnabled(true);
    }

    public void atulizarTabela() {
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    bloquear();
                    qtdLinhas.setText("0");
                    DefaultTableModel model = (DefaultTableModel) tbAPI.getModel();
                    while (model.getRowCount() > 0) {
                        model.removeRow(0);
                    }
                    List<AlbGravaTabelaPrecoDTO> ListaFOR = new LinkedList<AlbGravaTabelaPrecoDTO>();
                    ListaFOR = dao.Busca(maxLinha.getText(), codItem.getText(), grade1.getText(), grade2.getText(), grade3.getText(), grade4.getText(), grade5.getText(), moeda.getText(), valor.getText(), tabela.getText());
                    for (int i = 0; i < ListaFOR.size(); i++) {
                        model.addRow(new Object[]{
                            ListaFOR.get(i).getCod_item().trim(),
                            ListaFOR.get(i).getCod_grade_1().trim(),
                            ListaFOR.get(i).getCod_grade_2().trim(),
                            ListaFOR.get(i).getCod_grade_3().trim(),
                            ListaFOR.get(i).getCod_grade_4().trim(),
                            ListaFOR.get(i).getCod_grade_5().trim(),
                            ListaFOR.get(i).getCod_moeda().trim(),
                            ListaFOR.get(i).getValor().trim(),
                            ListaFOR.get(i).getTabela().trim(),
                            ""
                        });
                        qtdLinhas.setText(Integer.toString(i + 1));
                        //tbAPI.setRowSelectionInterval(i, i);
                    }
                    desBloquear();
                } catch (Exception ex) {
                    System.out.println("tred " + ex);
                }
            }
        });
        t1.start();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbAPI = new javax.swing.JTable();
        btnInserir = new javax.swing.JButton();
        btnExportar = new javax.swing.JButton();
        btnImportar = new javax.swing.JButton();
        btnIndice = new javax.swing.JButton();
        btnDuplicar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        codItem = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        grade1 = new javax.swing.JTextField();
        grade2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        grade3 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        grade4 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        grade5 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        moeda = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        valor = new javax.swing.JTextField();
        tabela = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        btnBusca = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        maxLinha = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        qtdLinhas = new javax.swing.JTextField();
        btnDeletar = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Consulta Orçamento Força de Vendas");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbAPI.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cod item", "Grade 1", "Grade 2", "Grade 3", "Grade 4", "Grade 5", "Moeda", "Valor", "Tabela", "Mensagem:"
            }
        ));
        tbAPI.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbAPI.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(tbAPI);
        if (tbAPI.getColumnModel().getColumnCount() > 0) {
            tbAPI.getColumnModel().getColumn(0).setMinWidth(120);
            tbAPI.getColumnModel().getColumn(0).setMaxWidth(120);
            tbAPI.getColumnModel().getColumn(1).setMinWidth(80);
            tbAPI.getColumnModel().getColumn(1).setMaxWidth(80);
            tbAPI.getColumnModel().getColumn(2).setMinWidth(80);
            tbAPI.getColumnModel().getColumn(2).setMaxWidth(80);
            tbAPI.getColumnModel().getColumn(3).setMinWidth(80);
            tbAPI.getColumnModel().getColumn(3).setMaxWidth(80);
            tbAPI.getColumnModel().getColumn(4).setMinWidth(80);
            tbAPI.getColumnModel().getColumn(4).setMaxWidth(80);
            tbAPI.getColumnModel().getColumn(5).setMinWidth(80);
            tbAPI.getColumnModel().getColumn(5).setMaxWidth(80);
            tbAPI.getColumnModel().getColumn(6).setMinWidth(60);
            tbAPI.getColumnModel().getColumn(6).setMaxWidth(60);
            tbAPI.getColumnModel().getColumn(7).setMinWidth(80);
            tbAPI.getColumnModel().getColumn(7).setMaxWidth(80);
            tbAPI.getColumnModel().getColumn(8).setMinWidth(80);
            tbAPI.getColumnModel().getColumn(8).setMaxWidth(80);
            tbAPI.getColumnModel().getColumn(9).setMinWidth(170);
            tbAPI.getColumnModel().getColumn(9).setMaxWidth(170);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 920, 440);

        btnInserir.setBackground(new java.awt.Color(255, 255, 255));
        btnInserir.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnInserir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnInserir.setText("Gravar");
        btnInserir.setToolTipText("Consultar Datas Solicitadas");
        btnInserir.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnInserir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserirActionPerformed(evt);
            }
        });
        jPanel2.add(btnInserir);
        btnInserir.setBounds(350, 450, 160, 30);

        btnExportar.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar.setText("Exportar");
        btnExportar.setToolTipText("Exportar");
        btnExportar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel2.add(btnExportar);
        btnExportar.setBounds(10, 450, 160, 30);

        btnImportar.setBackground(new java.awt.Color(255, 255, 255));
        btnImportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnImportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnImportar.setText("Importar");
        btnImportar.setToolTipText("Exportar");
        btnImportar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnImportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImportarActionPerformed(evt);
            }
        });
        jPanel2.add(btnImportar);
        btnImportar.setBounds(180, 450, 160, 30);

        btnIndice.setBackground(new java.awt.Color(255, 255, 255));
        btnIndice.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnIndice.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4576_32x32.png"))); // NOI18N
        btnIndice.setText("Aplicar Porc.");
        btnIndice.setToolTipText("Consultar Datas Solicitadas");
        btnIndice.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnIndice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIndiceActionPerformed(evt);
            }
        });
        jPanel2.add(btnIndice);
        btnIndice.setBounds(750, 450, 180, 30);

        btnDuplicar.setBackground(new java.awt.Color(255, 255, 255));
        btnDuplicar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnDuplicar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2987_32x32.png"))); // NOI18N
        btnDuplicar.setText("Duplicar Tabela");
        btnDuplicar.setToolTipText("Consultar Datas Solicitadas");
        btnDuplicar.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnDuplicar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDuplicarActionPerformed(evt);
            }
        });
        jPanel2.add(btnDuplicar);
        btnDuplicar.setBounds(550, 450, 180, 30);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 70, 940, 490);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Item");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(20, 10, 100, 17);

        codItem.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        codItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                codItemActionPerformed(evt);
            }
        });
        codItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                codItemKeyPressed(evt);
            }
        });
        jPanel3.add(codItem);
        codItem.setBounds(10, 30, 120, 30);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Grade 1");
        jPanel3.add(jLabel3);
        jLabel3.setBounds(140, 10, 70, 17);

        grade1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        grade1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grade1ActionPerformed(evt);
            }
        });
        grade1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                grade1KeyPressed(evt);
            }
        });
        jPanel3.add(grade1);
        grade1.setBounds(130, 30, 80, 30);

        grade2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        grade2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grade2ActionPerformed(evt);
            }
        });
        grade2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                grade2KeyPressed(evt);
            }
        });
        jPanel3.add(grade2);
        grade2.setBounds(210, 30, 80, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Grade 2");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(220, 10, 70, 17);

        grade3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        grade3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grade3ActionPerformed(evt);
            }
        });
        grade3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                grade3KeyPressed(evt);
            }
        });
        jPanel3.add(grade3);
        grade3.setBounds(290, 30, 80, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("Grade 3");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(300, 10, 70, 17);

        grade4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        grade4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grade4ActionPerformed(evt);
            }
        });
        grade4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                grade4KeyPressed(evt);
            }
        });
        jPanel3.add(grade4);
        grade4.setBounds(370, 30, 80, 30);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("Grade 4");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(380, 10, 70, 17);

        grade5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        grade5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                grade5ActionPerformed(evt);
            }
        });
        grade5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                grade5KeyPressed(evt);
            }
        });
        jPanel3.add(grade5);
        grade5.setBounds(450, 30, 80, 30);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Grade 5");
        jPanel3.add(jLabel8);
        jLabel8.setBounds(460, 10, 70, 17);

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Moeda");
        jPanel3.add(jLabel9);
        jLabel9.setBounds(540, 10, 50, 17);

        moeda.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        moeda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                moedaActionPerformed(evt);
            }
        });
        moeda.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                moedaKeyPressed(evt);
            }
        });
        jPanel3.add(moeda);
        moeda.setBounds(530, 30, 60, 30);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Valor");
        jPanel3.add(jLabel10);
        jLabel10.setBounds(600, 10, 70, 17);

        valor.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        valor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                valorActionPerformed(evt);
            }
        });
        valor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                valorKeyPressed(evt);
            }
        });
        jPanel3.add(valor);
        valor.setBounds(590, 30, 80, 30);

        tabela.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        tabela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tabelaActionPerformed(evt);
            }
        });
        tabela.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tabelaKeyPressed(evt);
            }
        });
        jPanel3.add(tabela);
        tabela.setBounds(670, 30, 80, 30);

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText("Tabela");
        jPanel3.add(jLabel11);
        jLabel11.setBounds(680, 10, 50, 17);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setToolTipText("Consultar Datas Solicitadas");
        btnBusca.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca);
        btnBusca.setBounds(760, 20, 65, 40);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel6.setText("Máximo:");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(830, 20, 60, 20);

        maxLinha.setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        maxLinha.setText("30000");
        maxLinha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                maxLinhaActionPerformed(evt);
            }
        });
        maxLinha.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                maxLinhaKeyPressed(evt);
            }
        });
        jPanel3.add(maxLinha);
        maxLinha.setBounds(890, 20, 40, 20);

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jLabel12.setText("Linhas:");
        jPanel3.add(jLabel12);
        jLabel12.setBounds(830, 40, 60, 20);

        qtdLinhas.setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        qtdLinhas.setText("0");
        qtdLinhas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                qtdLinhasActionPerformed(evt);
            }
        });
        qtdLinhas.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                qtdLinhasKeyPressed(evt);
            }
        });
        jPanel3.add(qtdLinhas);
        qtdLinhas.setBounds(890, 40, 40, 20);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 940, 70);

        btnDeletar.setBackground(new java.awt.Color(255, 255, 255));
        btnDeletar.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnDeletar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnDeletar.setText("Deletar");
        btnDeletar.setToolTipText("Consultar Datas Solicitadas");
        btnDeletar.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnDeletar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletarActionPerformed(evt);
            }
        });
        getContentPane().add(btnDeletar);
        btnDeletar.setBounds(960, 10, 140, 30);

        setBounds(0, 0, 956, 588);
    }// </editor-fold>//GEN-END:initComponents

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try {
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx = file.showSaveDialog(null);
            if (xx == 1) {
                System.out.println("ARQUIVO NAO SELECIONADO");
            } else {
                DefaultTableModel model = (DefaultTableModel) tbAPI.getModel();
                File arquivo = file.getSelectedFile();
                System.out.println(arquivo.getPath());

                // local do arquivo
                String filename = arquivo.getPath() + ".xls";
                HSSFWorkbook workbook = new HSSFWorkbook();
                HSSFSheet sheet = workbook.createSheet("Lista");
                // criando as linhas
                HSSFRow rowhead = sheet.createRow((short) 0);
                //QUANTIDADE DE COLUNAS DA TABELA
                int QuantidadeDeColunas = 8;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                    rowhead.createCell(i).setCellValue(tbAPI.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < tbAPI.getRowCount(); i++) {
                    HSSFRow row = sheet.createRow((short) i + 1);
                    for (int p = 0; p < QuantidadeDeColunas + 1; p++) {
                        row.createCell(p).setCellValue(model.getValueAt(i, p).toString().trim());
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

    private void codItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_codItemKeyPressed
//        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
//            atulizarTabela();
//        }
    }//GEN-LAST:event_codItemKeyPressed

    private void btnBuscaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaActionPerformed
        atulizarTabela();
    }//GEN-LAST:event_btnBuscaActionPerformed

    private void codItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_codItemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_codItemActionPerformed

    private void maxLinhaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_maxLinhaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_maxLinhaActionPerformed

    private void maxLinhaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_maxLinhaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_maxLinhaKeyPressed

    private void btnDeletarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeletarActionPerformed
        int input = JOptionPane.showConfirmDialog(null, "Deseja Deletar TODOS os registro na tabela?");
        if (input == 0) { // 0=yes, 1=no, 2=cancel
            Thread t1 = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        bloquear();
                        for (int i = 0; i < tbAPI.getRowCount(); i++) {
                            tbAPI.setValueAt(dao.Deleta(
                                    tbAPI.getValueAt(i, 0).toString(),
                                    tbAPI.getValueAt(i, 1).toString(),
                                    tbAPI.getValueAt(i, 2).toString(),
                                    tbAPI.getValueAt(i, 3).toString(),
                                    tbAPI.getValueAt(i, 4).toString(),
                                    tbAPI.getValueAt(i, 5).toString(),
                                    tbAPI.getValueAt(i, 6).toString(),
                                    tbAPI.getValueAt(i, 7).toString(),
                                    tbAPI.getValueAt(i, 8).toString()
                            ), i, 9);
                        }
                        desBloquear();
                    } catch (Exception ex) {
                        System.out.println("tred " + ex);
                    }
                }
            });
            t1.start();
        }
    }//GEN-LAST:event_btnDeletarActionPerformed

    private void btnInserirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserirActionPerformed

        int input = JOptionPane.showConfirmDialog(null, "Deseja Inserir TODOS os registro na tabela?");
        if (input == 0) { // 0=yes, 1=no, 2=cancel
            Thread t1 = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        bloquear();
                        for (int i = 0; i < tbAPI.getRowCount(); i++) {
                            tbAPI.setValueAt(dao.Insert(
                                    tbAPI.getValueAt(i, 0).toString(),
                                    tbAPI.getValueAt(i, 1).toString(),
                                    tbAPI.getValueAt(i, 2).toString(),
                                    tbAPI.getValueAt(i, 3).toString(),
                                    tbAPI.getValueAt(i, 4).toString(),
                                    tbAPI.getValueAt(i, 5).toString(),
                                    tbAPI.getValueAt(i, 6).toString(),
                                    tbAPI.getValueAt(i, 7).toString(),
                                    tbAPI.getValueAt(i, 8).toString()
                            ), i, 9);
                        }
                        desBloquear();
                    } catch (Exception ex) {
                        System.out.println("tred " + ex);
                    }
                }
            });
            t1.start();
        }


    }//GEN-LAST:event_btnInserirActionPerformed

    private void grade1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grade1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade1ActionPerformed

    private void grade1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_grade1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade1KeyPressed

    private void grade2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grade2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade2ActionPerformed

    private void grade2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_grade2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade2KeyPressed

    private void grade3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grade3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade3ActionPerformed

    private void grade3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_grade3KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade3KeyPressed

    private void grade4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grade4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade4ActionPerformed

    private void grade4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_grade4KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade4KeyPressed

    private void grade5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_grade5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade5ActionPerformed

    private void grade5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_grade5KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_grade5KeyPressed

    private void moedaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_moedaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_moedaActionPerformed

    private void moedaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_moedaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_moedaKeyPressed

    private void valorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_valorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_valorActionPerformed

    private void valorKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_valorKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_valorKeyPressed

    private void tabelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tabelaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tabelaActionPerformed

    private void tabelaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_tabelaKeyPressed

    private void btnImportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImportarActionPerformed
        try {
            JFileChooser arquivo = new JFileChooser();
            FileNameExtensionFilter filtroXLS = new FileNameExtensionFilter("xls", "xls");
            arquivo.addChoosableFileFilter(filtroXLS);
            arquivo.setAcceptAllFileFilterUsed(false);
            if (arquivo.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                carregarPlanilha(arquivo.getSelectedFile().getAbsolutePath());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        repaint();
    }//GEN-LAST:event_btnImportarActionPerformed

    private void carregarPlanilha(String arquivo) throws IOException {
        DefaultTableModel model = (DefaultTableModel) tbAPI.getModel();
        while (model.getRowCount() > 0) {
            model.removeRow(0);
        }
        FileInputStream inputStream = new FileInputStream(new File(arquivo));
        HSSFWorkbook workbook = new HSSFWorkbook(inputStream);
        Sheet firstSheet = workbook.getSheet("Lista");
        Iterator<Row> iterator = firstSheet.iterator();
        int linha = 1;
        String erro = "";
        while (iterator.hasNext()) {
            Row row = iterator.next();
            if (linha > 1) {
                try {
                    //=====.getCellType();======
                    //CELL_TYPE_NUMERIC = 0;
                    //CELL_TYPE_STRING = 1;
                    //CELL_TYPE_FORMULA = 2;
                    //CELL_TYPE_BLANK = 3;
                    //CELL_TYPE_BOOLEAN = 4;
                    //CELL_TYPE_ERROR = 5;
                    String conteudo = "";

                    Object[] tabela = new String[9];
                    for (int i = 0; i < 9; i++) {
                        if (row.getCell(i) == null) {
                            conteudo = "";
                        } else {
                            if (row.getCell(i).getCellType() == 0) {
                                // coluna0 = Double.toString(row.getCell(0).getNumericCellValue());
                                //BigDecimal ied = new BigDecimal(row.getCell(6).getNumericCellValue()).setScale(2, RoundingMode.HALF_EVEN);
                                Double d = row.getCell(i).getNumericCellValue();
                                conteudo = Double.toString(d);
                            }
                            if (row.getCell(i).getCellType() == 1) {
                                conteudo = row.getCell(i).getStringCellValue().trim();
                            }
                            if (row.getCell(i).getCellType() == 2) {
                                //conteudo = row.getCell(i).getCellFormula().trim();
                                conteudo = "#Formula";
                            }
                            if (row.getCell(i).getCellType() == 3) {
                                conteudo = "";
                            }
                        }
                        tabela[i] = conteudo;
                    }
                    model.addRow(tabela);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                    erro = erro + e.getMessage() + "\n";
                }
            }
            linha++;
        }
        inputStream.close();
        qtdLinhas.setText(Integer.toString(linha - 2));
        if (erro.equals("")) {
        } else {
            JOptionPane.showMessageDialog(this, erro);
        }
    }


    private void qtdLinhasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_qtdLinhasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_qtdLinhasActionPerformed

    private void qtdLinhasKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_qtdLinhasKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_qtdLinhasKeyPressed

    private void btnIndiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIndiceActionPerformed
        SFOR001scrAcrescimoDescontoTabelaPreco scr = new SFOR001scrAcrescimoDescontoTabelaPreco();
        scr.requestFocus();
        scr.toFront();
        scr.setLocation(330, 230);
        getParent().add(scr);
        scr.setVisible(true);
    }//GEN-LAST:event_btnIndiceActionPerformed

    private void btnDuplicarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDuplicarActionPerformed
        SFOR001scrDuplicarTabela scr = new SFOR001scrDuplicarTabela();
        scr.requestFocus();
        scr.toFront();
        scr.setLocation(330, 230);
        getParent().add(scr);
        scr.setVisible(true);
    }//GEN-LAST:event_btnDuplicarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnDeletar;
    private javax.swing.JButton btnDuplicar;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnImportar;
    private javax.swing.JButton btnIndice;
    private javax.swing.JButton btnInserir;
    private javax.swing.JTextField codItem;
    private javax.swing.JTextField grade1;
    private javax.swing.JTextField grade2;
    private javax.swing.JTextField grade3;
    private javax.swing.JTextField grade4;
    private javax.swing.JTextField grade5;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField maxLinha;
    private javax.swing.JTextField moeda;
    private javax.swing.JTextField qtdLinhas;
    private javax.swing.JTextField tabela;
    private javax.swing.JTable tbAPI;
    private javax.swing.JTextField valor;
    // End of variables declaration//GEN-END:variables
}
