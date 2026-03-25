package Screen.Manufatura;

import API.sysVariaveis;
import br.com.alberflex.model.thread.thrDemandaPorItem;
import br.com.alberflex.model.dao.DemandaDAO;
import br.com.alberflex.model.dto.Demanda;
import br.com.alberflex.util.Data;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.KeyboardFocusManager;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

/**
 *
 * @author  Tsutilo
 */
public class SMAN025srcDemandaPorItem extends javax.swing.JInternalFrame {

    DefaultTableModel dtm;
    TableColumnModel modeloColuna;
    DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
    DefaultTableCellRenderer esquerdo = new DefaultTableCellRenderer();
    private String formatar = "dd/MM/yyyy";
    private Data datInicial = new Data();
    private Data datFinal = new Data();
    private Data data = new Data();
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();
    private DefaultMutableTreeNode dmtGrupos;
    private DefaultMutableTreeNode dmtRelatorios;
    private DefaultTreeModel dmt;

    /** Creates new form NewJInternalFrame */
    public SMAN025srcDemandaPorItem() {
        initComponents();
        dtm = (DefaultTableModel) jtbDemanda.getModel();
        jtbDemanda.getTableHeader().setBackground(new Color(208, 224, 246));
        jtbDemanda.setBackground(Color.white);
        dtm.setRowCount(0);
        desBotControle();
        desCampDados();
        SwingUtilities.invokeLater(new Runnable() {

            public void run() {
                btnGerar.requestFocusInWindow();
            }
        });

        txbCodItem.addKeyListener(new java.awt.event.KeyAdapter() {

            public void keyPressed(java.awt.event.KeyEvent evt) {
                txbCodItemKeyPressed(evt);
            }
        });

        tfDataInicial.addKeyListener(new java.awt.event.KeyAdapter() {

            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfDataInicialKeyPressed(evt);
            }
        });

        tfDataFinal.addKeyListener(new java.awt.event.KeyAdapter() {

            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfDataFinalKeyPressed(evt);
            }
        });


    }

    //Altera o curso do mouse para Ampuleta
    public void cursorProcessando() {
        Cursor cursor = new Cursor(Cursor.WAIT_CURSOR);
        setCursor(cursor);
    }

    //Altera o curso do mouse para Seta
    public void cursorNormal() {
        Cursor cursor = new Cursor(Cursor.DEFAULT_CURSOR);
        setCursor(cursor);
    }

    // Desabilita os botões de controle.
    public void desBotControle() {
        btnImportar.setEnabled(false);
        btnCancelar.setEnabled(false);
        btnConfirmar.setEnabled(false);
    }

    public void habBotImportar() {
        btnImportar.setEnabled(true);
        btnCancelar.setEnabled(false);
        btnConfirmar.setEnabled(false);
        btnImportar.requestFocus();
    }

    // Habilita os botões de controle
    private void habBotControle() {
        btnImportar.setEnabled(true);
        btnCancelar.setEnabled(true);
        btnConfirmar.setEnabled(true);
    }

    // Desabilita os campos da tela.
    private void desCampDados() {
        txbCodItem.setEnabled(false);
        tfDataFinal.setEnabled(false);
        tfDataInicial.setEnabled(false);
    }

    //Habilita os campos da tela.
    private void habCampDados() {
        txbCodItem.setEnabled(false);
        tfDataFinal.setEnabled(false);
        tfDataInicial.setEnabled(false);
    }

    // Insere os dados gerado na tela.
    private void preencherTabela(String codEmpresa) throws ClassNotFoundException, IOException {
        try {
            Demanda dto = new Demanda();
            DemandaDAO dao = new DemandaDAO();
            String datAnt = " ";
            int sumTot = 0;

            modeloColuna = jtbDemanda.getColumnModel();
            modeloColuna.getColumn(0).setMaxWidth(120);
            modeloColuna.getColumn(1).setMaxWidth(80);
            modeloColuna.getColumn(2).setMaxWidth(60);
            modeloColuna.getColumn(3).setMaxWidth(90);

            centro.setHorizontalAlignment(SwingConstants.CENTER);
            esquerdo.setHorizontalAlignment(SwingConstants.LEFT);
            jtbDemanda.getColumnModel().getColumn(0).setCellRenderer(centro);
            jtbDemanda.getColumnModel().getColumn(1).setCellRenderer(centro);
            jtbDemanda.getColumnModel().getColumn(2).setCellRenderer(centro);
            jtbDemanda.getColumnModel().getColumn(3).setCellRenderer(centro);

            List<Demanda> demanda = new ArrayList<Demanda>();

            demanda = dao.buscaDemanda(txbCodItem.getText(), datInicial.toSQLDate(tfDataInicial.getText(), formatar), datFinal.toSQLDate(tfDataFinal.getText(), formatar), codEmpresa);

            for (int i = 0; i < demanda.size(); i++) {
                dto = demanda.get(i);
                if (i == 0) {
                    datAnt = data.toString((Date) dto.getData(), formatar).substring(3, 5);
                }
                if ((data.toString((Date) dto.getData(), formatar)).substring(3, 5).equals(datAnt)) {
                    sumTot += dto.getQtd();
                } else {
                    dtm.addRow(new Object[]{"TOTAL DO MES", datAnt, sumTot, "******"});
                    sumTot = 0;
                    datAnt = data.toString((Date) dto.getData(), formatar).substring(3, 5);
                }
                dtm.addRow(new Object[]{dto.getCod_item(), data.toString((Date) dto.getData(), formatar), Integer.toString(dto.getQtd()), Integer.toString(dto.getNum_pedido())});
            }
        } catch (SQLException ex) {
            Logger.getLogger(SMAN025srcDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    //Limpa os campos da tela.
    private void limpaCampos() {
        txbCodItem.setText("");
        tfDataInicial.setValue("");
        tfDataFinal.setValue("");
    }

    // Executar a procedure alb_calc_demanda.
    private void excDemanda(String codEmpresa) throws ClassNotFoundException, IOException {

        try {
            Demanda dto = new Demanda();
            DemandaDAO dao = new DemandaDAO();

            dao.isProcedDemanda(datInicial.toSQLDate(tfDataInicial.getText(), formatar), datFinal.toSQLDate(tfDataFinal.getText(), formatar), txbCodItem.getText(), codEmpresa);

        } catch (SQLException ex) {
            Logger.getLogger(SMAN025srcDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    //Importar o arquivo para xls ou cvs na raiz da maquina.
    private void impDemanda(String codEmpresa) throws ClassNotFoundException {
        try {
            try {
                Demanda dto = new Demanda();
                DemandaDAO dao = new DemandaDAO();

                //filewriter abre o arquivo em modo de gravação
                //FileWriter ar = new FileWriter("C:\\Demanda.csv");
                FileWriter ar = new FileWriter("C:\\Demanda.xls");
                //printwriter escreve o arquivo
                PrintWriter out = new PrintWriter(ar);

                List<Demanda> demanda = new ArrayList<Demanda>();

                demanda = dao.buscaDemanda(txbCodItem.getText(), datInicial.toSQLDate(tfDataInicial.getText(), formatar), datFinal.toSQLDate(tfDataFinal.getText(), formatar), codEmpresa);

                for (int i = 0; i < demanda.size(); i++) {
                    String dem = "";
                    dto = demanda.get(i);

                    // Enviando o codigo do item para a tela.
                    dem += dto.getCod_item();
                    dem += " ; ";

                    // Enviando a data para a tela.
                    dem += data.toString((Date) dto.getData(), formatar);
                    dem += " ; ";

                    // Enviando a qtd para a tela.
                    dem += Integer.toString(dto.getQtd());
                    dem += " ; ";

                    // Enviando o numero do pedido para a tela.
                    dem += Integer.toString(dto.getNum_pedido());
                    dem += " ; ";

                    // Escreve no arquivo
                    out.println(dem);
                }

                //remover residuos do buffer do arquivo
                ar.flush();
                ar.close();

            } catch (SQLException ex) {
                Logger.getLogger(SMAN025srcDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (IOException ex) {
            Logger.getLogger(SMAN025srcDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /** This method is called from within the constructor to
     * initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is
     * always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpnDados = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txbCodItem = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        javax.swing.text.MaskFormatter maskDataInicial = null;
        try {
            maskDataInicial = new javax.swing.text.MaskFormatter("##/##/####");
            maskDataInicial.setPlaceholderCharacter(' ');
        } catch (java.text.ParseException exc) {}
        tfDataInicial = new javax.swing.JFormattedTextField(maskDataInicial);
        javax.swing.text.MaskFormatter maskDataFinal = null;
        try {
            maskDataFinal = new javax.swing.text.MaskFormatter("##/##/####");
            maskDataFinal.setPlaceholderCharacter(' ');
        } catch (java.text.ParseException exc) {}
        tfDataFinal = new javax.swing.JFormattedTextField(maskDataFinal);
        jpnExecucao = new javax.swing.JPanel();
        btnImportar = new javax.swing.JButton();
        btnGerar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtbDemanda = new javax.swing.JTable();
        jProgressBar1 = new javax.swing.JProgressBar();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SMAN025 - Gerar Demanda Por Item "); // NOI18N
        setFont(new java.awt.Font("Verdana", 0, 10));

        jpnDados.setBackground(new java.awt.Color(208, 224, 246));
        jpnDados.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jpnDados.setName(""); // NOI18N
        jpnDados.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Codigo Item"); // NOI18N
        jpnDados.add(jLabel1);
        jLabel1.setBounds(10, 5, 130, 14);

        txbCodItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txbCodItemActionPerformed(evt);
            }
        });
        txbCodItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txbCodItemKeyPressed(evt);
            }
        });
        jpnDados.add(txbCodItem);
        txbCodItem.setBounds(10, 25, 130, 20);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Data Inicial"); // NOI18N
        jpnDados.add(jLabel2);
        jLabel2.setBounds(160, 5, 90, 14);

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Data Final"); // NOI18N
        jpnDados.add(jLabel3);
        jLabel3.setBounds(270, 5, 90, 14);

        tfDataInicial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfDataInicialKeyPressed(evt);
            }
        });
        jpnDados.add(tfDataInicial);
        tfDataInicial.setBounds(160, 25, 90, 20);

        tfDataFinal.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tfDataFinalMouseClicked(evt);
            }
        });
        tfDataFinal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tfDataFinalActionPerformed(evt);
            }
        });
        tfDataFinal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfDataFinalKeyPressed(evt);
            }
        });
        jpnDados.add(tfDataFinal);
        tfDataFinal.setBounds(270, 25, 90, 20);

        jpnExecucao.setBackground(new java.awt.Color(208, 224, 246));
        jpnExecucao.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jpnExecucao.setLayout(null);

        btnImportar.setBackground(new java.awt.Color(255, 255, 255));
        btnImportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/9629_32x32.png"))); // NOI18N
        btnImportar.setToolTipText("Importar Demanda"); // NOI18N
        btnImportar.setContentAreaFilled(false);
        btnImportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImportarActionPerformed(evt);
            }
        });
        btnImportar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnImportarKeyPressed(evt);
            }
        });
        jpnExecucao.add(btnImportar);
        btnImportar.setBounds(60, 10, 40, 40);

        btnGerar.setBackground(new java.awt.Color(255, 255, 255));
        btnGerar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnGerar.setToolTipText("Gerar Demando "); // NOI18N
        btnGerar.setContentAreaFilled(false);
        btnGerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGerarActionPerformed(evt);
            }
        });
        btnGerar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnGerarKeyPressed(evt);
            }
        });
        jpnExecucao.add(btnGerar);
        btnGerar.setBounds(10, 10, 40, 40);

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setToolTipText("Cancelar"); // NOI18N
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        btnCancelar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnCancelarKeyPressed(evt);
            }
        });
        jpnExecucao.add(btnCancelar);
        btnCancelar.setBounds(320, 10, 40, 40);

        btnConfirmar.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setToolTipText("Confirmar"); // NOI18N
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnConfirmar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnConfirmarMouseClicked(evt);
            }
        });
        btnConfirmar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmarActionPerformed(evt);
            }
        });
        btnConfirmar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnConfirmarKeyPressed(evt);
            }
        });
        jpnExecucao.add(btnConfirmar);
        btnConfirmar.setBounds(270, 10, 40, 40);

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel1.setLayout(null);

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));

        jtbDemanda.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código  Item", "Data", "Qtde", "Pedido"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jtbDemanda);

        jPanel1.add(jScrollPane2);
        jScrollPane2.setBounds(0, 0, 370, 200);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jpnDados, javax.swing.GroupLayout.DEFAULT_SIZE, 370, Short.MAX_VALUE)
                    .addComponent(jpnExecucao, javax.swing.GroupLayout.DEFAULT_SIZE, 370, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 370, Short.MAX_VALUE)
                    .addComponent(jProgressBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(jpnDados, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(jpnExecucao, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jProgressBar1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarActionPerformed

        txbCodItem.setEnabled(true);
        tfDataInicial.setEnabled(true);
        tfDataFinal.setEnabled(true);
        txbCodItem.requestFocus();

    }//GEN-LAST:event_btnGerarActionPerformed

    private void tfDataFinalKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfDataFinalKeyPressed

        tfDataFinal.setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, Collections.EMPTY_SET);
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            btnConfirmar.requestFocus();
            tfDataFinal.setEnabled(false);
            btnCancelar.setEnabled(true);
            btnConfirmar.setEnabled(true);
            btnImportar.setEnabled(true);
            btnGerar.setEnabled(false);
        }

    }//GEN-LAST:event_tfDataFinalKeyPressed

    private void txbCodItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txbCodItemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txbCodItemActionPerformed

    private void txbCodItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbCodItemKeyPressed

        txbCodItem.setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, Collections.EMPTY_SET);
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            tfDataInicial.requestFocus();
            txbCodItem.setEnabled(false);
        }
    }//GEN-LAST:event_txbCodItemKeyPressed

    private void tfDataInicialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfDataInicialKeyPressed

        tfDataInicial.setFocusTraversalKeys(KeyboardFocusManager.FORWARD_TRAVERSAL_KEYS, Collections.EMPTY_SET);
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER || evt.getKeyCode() == java.awt.event.KeyEvent.VK_TAB) {
            tfDataFinal.requestFocus();
            tfDataInicial.setEnabled(false);
        }

    }//GEN-LAST:event_tfDataInicialKeyPressed

    private void btnImportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImportarActionPerformed
        try {
            // Aviso antes de processar
            JOptionPane.showMessageDialog(this, "A importação do arquivo pode demorar alguns minutos e não deve ser interrompida!");
            impDemanda(codEmpresa);
            desBotControle();
            btnGerar.setEnabled(true);
            desCampDados();
            limpaCampos();
            dtm.setRowCount(0);
            btnGerar.requestFocus();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SMAN025srcDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnImportarActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        Thread thr = new Thread(new thrDemandaPorItem(getParent(), this, datInicial.toSQLDate(tfDataInicial.getText(), formatar), datFinal.toSQLDate(tfDataFinal.getText(), formatar), txbCodItem.getText(), codEmpresa, dtm, jtbDemanda, centro));
        thr.start();
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed

        desBotControle();
        btnGerar.setEnabled(true);
        limpaCampos();
        desCampDados();
        btnGerar.requestFocus();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnImportarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnImportarKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            desBotControle();
            btnGerar.setEnabled(true);
            desCampDados();
            limpaCampos();
            dtm.setRowCount(0);
            btnGerar.requestFocus();
        }
    }//GEN-LAST:event_btnImportarKeyPressed

    private void btnConfirmarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnConfirmarKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_RIGHT) {
            btnCancelar.requestFocus();
        } else {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                try {
                    // Aviso antes de processar
                    JOptionPane.showMessageDialog(this, "A Execução para a demanda pode demora alguns minutos e não deve ser interrompida!");
                    cursorProcessando();
                    excDemanda(codEmpresa);
                    preencherTabela(codEmpresa);
                    btnCancelar.setEnabled(false);
                    btnConfirmar.setEnabled(false);
                    btnImportar.requestFocus();
                    cursorNormal();
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(SMAN025srcDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(SMAN025srcDemandaPorItem.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }//GEN-LAST:event_btnConfirmarKeyPressed

    private void btnCancelarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCancelarKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_LEFT) {
            btnConfirmar.requestFocus();
        } else {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                desBotControle();
                btnGerar.setEnabled(true);
                limpaCampos();
                desCampDados();
                btnGerar.requestFocus();
            }
        }
    }//GEN-LAST:event_btnCancelarKeyPressed

    private void btnGerarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnGerarKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbCodItem.setEnabled(true);
            tfDataInicial.setEnabled(true);
            tfDataFinal.setEnabled(true);
            txbCodItem.requestFocus();
        }
    }//GEN-LAST:event_btnGerarKeyPressed

    private void btnConfirmarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnConfirmarMouseClicked
    }//GEN-LAST:event_btnConfirmarMouseClicked

    private void tfDataFinalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tfDataFinalActionPerformed
    }//GEN-LAST:event_tfDataFinalActionPerformed

    private void tfDataFinalMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tfDataFinalMouseClicked

        //if(!tfDataFinal.getText().equals("")){
        btnConfirmar.requestFocus();
        btnCancelar.setEnabled(true);
        btnConfirmar.setEnabled(true);
        btnImportar.setEnabled(true);
        btnGerar.setEnabled(false);
        //}
    }//GEN-LAST:event_tfDataFinalMouseClicked
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnGerar;
    private javax.swing.JButton btnImportar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JProgressBar jProgressBar1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel jpnDados;
    private javax.swing.JPanel jpnExecucao;
    private javax.swing.JTable jtbDemanda;
    private javax.swing.JFormattedTextField tfDataFinal;
    private javax.swing.JFormattedTextField tfDataInicial;
    private javax.swing.JTextField txbCodItem;
    // End of variables declaration//GEN-END:variables
}
