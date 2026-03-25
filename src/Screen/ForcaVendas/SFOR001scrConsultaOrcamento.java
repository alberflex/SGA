package Screen.ForcaVendas;

import br.com.alberflex.model.dao.AlbConsultaForcaVendasDAO;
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
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class SFOR001scrConsultaOrcamento extends javax.swing.JInternalFrame {

    SFOR001scrConsultaOrcamento FRO001orc;

    public SFOR001scrConsultaOrcamento() {
        initComponents();
        FRO001orc = this;
        txOrcamento.grabFocus();
    }

    public void CorNaLinha() {
        tbOrcamento.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                Color c1 = table.getBackground();
                Color c2 = Color.BLACK;  //COR DA FONTE
                Object ck = table.getValueAt(row, 4).toString().trim();
//                if (ck.equals("OK")){ 
//                    c1 = new Color(154,255,154); //verde claro
//                    //c2 = new Color(0,110,0);
//                }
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

    public void atulizarTabela() {
        bloqueioBotao(false);
        cursorProcessando();
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();
                DefaultTableModel model = (DefaultTableModel) tbOrcamento.getModel();
                while (model.getRowCount() > 0) {
                    model.removeRow(0);
                }
                List<AlbConsultaOrçamentoForcaVendaDTO> list = new LinkedList<AlbConsultaOrçamentoForcaVendaDTO>();
                list = dao.BuscaOrcamento(txOrcamento.getText(),
                        txListaPreco.getText(),
                        txCodPG.getText(),
                        txCodNat.getText(),
                        txCodRep.getText(),
                        (spValidado.getValue().toString().equals("SIM") ? "S" : (spValidado.getValue().toString().equals("NAO") ? "N" : "")),
                        txNomeUsuario.getText(),
                        txNomeCliente.getText(),
                        dataIni.getText().replace("/", "."),
                        dataFim.getText().replace("/", ".")
                );
                for (int i = 0; i < list.size(); i++) {
                    model.addRow(new Object[]{
                        list.get(i).getCod_empresa(),
                        list.get(i).getNum_pedido(),
                        list.get(i).getNom_cliente(),
                        list.get(i).getNom_usuario(),
                        list.get(i).getCod_nat_oper(),
                        list.get(i).getDat_emis_repres(),
                        list.get(i).getCod_repres(),
                        list.get(i).getIes_finalidade(),
                        list.get(i).getNum_list_preco(),
                        list.get(i).getCod_cnd_pgto(),
                        list.get(i).getIes_frete(),
                        list.get(i).getDat_prazo_entrega(),
                        list.get(i).getIes_sit_pedido(),
                        list.get(i).getDat_digitacao(),
                        list.get(i).getIde_status(),
                        list.get(i).getCod_vendedor(),
                        list.get(i).getCod_repres_adic(),
                        list.get(i).getIes_validado()
                    });
                }
                cursorNormal();
                bloqueioBotao(true);
            }
        });
        t2.start();

    }

    public void bloqueioBotao(boolean bloquear) {
        if (bloquear) {
            txOrcamento.setEnabled(true);
            txListaPreco.setEnabled(true);
            txNomeCliente.setEnabled(true);
            txNomeUsuario.setEnabled(true);
            txCodNat.setEnabled(true);
            txCodPG.setEnabled(true);
            spValidado.setEnabled(true);
            txCodRep.setEnabled(true);
            dataIni.setEnabled(true);
            dataFim.setEnabled(true);
            btnBusca.setEnabled(true);
            btnAbrirItem.setEnabled(true);
            btnExportar.setEnabled(true);
            btnCorrigirPreco.setEnabled(true);
            btnAlterarRepre.setEnabled(true);
            btnAlterarRepre1.setEnabled(true);
            // tbOrcamento.setEnabled(true);
        } else {
            txOrcamento.setEnabled(false);
            txListaPreco.setEnabled(false);
            txNomeCliente.setEnabled(false);
            txNomeUsuario.setEnabled(false);
            txCodNat.setEnabled(false);
            txCodPG.setEnabled(false);
            spValidado.setEnabled(false);
            txCodRep.setEnabled(false);
            dataIni.setEnabled(false);
            dataFim.setEnabled(false);
            btnBusca.setEnabled(false);
            btnAbrirItem.setEnabled(false);
            btnExportar.setEnabled(false);
            btnCorrigirPreco.setEnabled(false);
            btnAlterarRepre.setEnabled(false);
            btnAlterarRepre1.setEnabled(false);
            //tbOrcamento.setEnabled(false);
        }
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

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbOrcamento = new javax.swing.JTable();
        btnAlterarRepre = new javax.swing.JButton();
        btnCorrigirPreco = new javax.swing.JButton();
        btnAlterarRepre1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        btnBusca = new javax.swing.JButton();
        txOrcamento = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnAbrirItem = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txNomeCliente = new javax.swing.JTextField();
        txNomeUsuario = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txListaPreco = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txCodPG = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txCodNat = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txCodRep = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        btnExportar = new javax.swing.JButton();
        spValidado = new javax.swing.JSpinner();
        dataFim = new javax.swing.JFormattedTextField();
        dataIni = new javax.swing.JFormattedTextField();
        btnConfirmar = new javax.swing.JButton();
        btnCancela = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnAdicionar = new javax.swing.JButton();
        btnObs = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SFOR001 - Consulta Orçamento Força de Vendas");
        getContentPane().setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setLayout(null);

        tbOrcamento.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        tbOrcamento.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Empresa", "Orçamento", "Nome Cliente", "Nome Usuario", "Cod. Nat.", "Data Emissão", "Cod. Repr.", "Finalidade", "Lista Pre.", "C. Pagto", "Frete", "Data entrega", "Sit Ped.", "Data Dig.", "Status", "Cod Vend.", "Repr ad.", "Validado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbOrcamento.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        tbOrcamento.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tbOrcamento.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbOrcamentoMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbOrcamento);
        if (tbOrcamento.getColumnModel().getColumnCount() > 0) {
            tbOrcamento.getColumnModel().getColumn(0).setPreferredWidth(60);
            tbOrcamento.getColumnModel().getColumn(1).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(2).setPreferredWidth(250);
            tbOrcamento.getColumnModel().getColumn(3).setPreferredWidth(250);
            tbOrcamento.getColumnModel().getColumn(4).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(5).setPreferredWidth(100);
            tbOrcamento.getColumnModel().getColumn(6).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(7).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(8).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(9).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(10).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(11).setPreferredWidth(100);
            tbOrcamento.getColumnModel().getColumn(12).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(13).setPreferredWidth(100);
            tbOrcamento.getColumnModel().getColumn(14).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(15).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(16).setPreferredWidth(70);
            tbOrcamento.getColumnModel().getColumn(17).setPreferredWidth(70);
        }

        jPanel2.add(jScrollPane2);
        jScrollPane2.setBounds(10, 10, 920, 440);

        btnAlterarRepre.setBackground(new java.awt.Color(255, 255, 255));
        btnAlterarRepre.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnAlterarRepre.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_user.gif"))); // NOI18N
        btnAlterarRepre.setText("Alterar Orçamento");
        btnAlterarRepre.setToolTipText("Consultar Datas Solicitadas");
        btnAlterarRepre.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAlterarRepre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarRepreActionPerformed(evt);
            }
        });
        jPanel2.add(btnAlterarRepre);
        btnAlterarRepre.setBounds(180, 450, 180, 30);

        btnCorrigirPreco.setBackground(new java.awt.Color(255, 255, 255));
        btnCorrigirPreco.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnCorrigirPreco.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_tick.gif"))); // NOI18N
        btnCorrigirPreco.setText("Corrigir preços");
        btnCorrigirPreco.setToolTipText("Consultar Datas Solicitadas");
        btnCorrigirPreco.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnCorrigirPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCorrigirPrecoActionPerformed(evt);
            }
        });
        jPanel2.add(btnCorrigirPreco);
        btnCorrigirPreco.setBounds(10, 450, 160, 30);

        btnAlterarRepre1.setBackground(new java.awt.Color(255, 255, 255));
        btnAlterarRepre1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnAlterarRepre1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_wand.gif"))); // NOI18N
        btnAlterarRepre1.setText("Validar Orçamento");
        btnAlterarRepre1.setToolTipText("Consultar Datas Solicitadas");
        btnAlterarRepre1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAlterarRepre1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarRepre1ActionPerformed(evt);
            }
        });
        jPanel2.add(btnAlterarRepre1);
        btnAlterarRepre1.setBounds(370, 450, 180, 30);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 120, 940, 490);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel3.setLayout(null);

        btnBusca.setBackground(new java.awt.Color(255, 255, 255));
        btnBusca.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnBusca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnBusca.setText("Filtro");
        btnBusca.setToolTipText("Consultar Datas Solicitadas");
        btnBusca.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        btnBusca.setNextFocusableComponent(btnLimpar);
        btnBusca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaActionPerformed(evt);
            }
        });
        jPanel3.add(btnBusca);
        btnBusca.setBounds(700, 20, 150, 40);

        txOrcamento.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txOrcamento.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txOrcamentoKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txOrcamentoKeyTyped(evt);
            }
        });
        jPanel3.add(txOrcamento);
        txOrcamento.setBounds(20, 30, 120, 30);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setText("Orçamento");
        jPanel3.add(jLabel1);
        jLabel1.setBounds(30, 10, 90, 17);

        btnAbrirItem.setBackground(new java.awt.Color(255, 255, 255));
        btnAbrirItem.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        btnAbrirItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2987_32x32.png"))); // NOI18N
        btnAbrirItem.setText("Abrir Itens");
        btnAbrirItem.setToolTipText("Consultar Datas Solicitadas");
        btnAbrirItem.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnAbrirItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbrirItemActionPerformed(evt);
            }
        });
        jPanel3.add(btnAbrirItem);
        btnAbrirItem.setBounds(700, 70, 150, 40);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Nome Cliente");
        jPanel3.add(jLabel2);
        jLabel2.setBounds(160, 10, 110, 17);

        txNomeCliente.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txNomeCliente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txNomeClienteKeyPressed(evt);
            }
        });
        jPanel3.add(txNomeCliente);
        txNomeCliente.setBounds(150, 30, 230, 30);

        txNomeUsuario.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txNomeUsuario.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txNomeUsuarioKeyPressed(evt);
            }
        });
        jPanel3.add(txNomeUsuario);
        txNomeUsuario.setBounds(150, 80, 230, 30);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Nome Usuario");
        jPanel3.add(jLabel3);
        jLabel3.setBounds(160, 60, 110, 17);

        txListaPreco.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txListaPreco.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txListaPrecoKeyPressed(evt);
            }
        });
        jPanel3.add(txListaPreco);
        txListaPreco.setBounds(20, 80, 120, 30);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Lista Preço");
        jPanel3.add(jLabel4);
        jLabel4.setBounds(30, 60, 90, 17);

        txCodPG.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txCodPG.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txCodPGKeyPressed(evt);
            }
        });
        jPanel3.add(txCodPG);
        txCodPG.setBounds(390, 80, 80, 30);

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel5.setText("C. Pagto");
        jPanel3.add(jLabel5);
        jLabel5.setBounds(400, 60, 60, 17);

        txCodNat.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txCodNat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txCodNatKeyPressed(evt);
            }
        });
        jPanel3.add(txCodNat);
        txCodNat.setBounds(390, 30, 80, 30);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel6.setText("Cod. Nat.");
        jPanel3.add(jLabel6);
        jLabel6.setBounds(400, 10, 90, 17);

        txCodRep.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txCodRep.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txCodRepKeyPressed(evt);
            }
        });
        jPanel3.add(txCodRep);
        txCodRep.setBounds(480, 80, 80, 30);

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel7.setText("C. Repre");
        jPanel3.add(jLabel7);
        jLabel7.setBounds(490, 60, 60, 17);

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("Validado");
        jPanel3.add(jLabel8);
        jLabel8.setBounds(490, 10, 60, 17);

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel9.setText("Dt. Dig Ini.");
        jPanel3.add(jLabel9);
        jLabel9.setBounds(580, 10, 90, 17);

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Dt. Dig Fin.");
        jPanel3.add(jLabel10);
        jLabel10.setBounds(580, 60, 90, 17);

        btnExportar.setBackground(new java.awt.Color(255, 255, 255));
        btnExportar.setFont(new java.awt.Font("Verdana", 1, 12)); // NOI18N
        btnExportar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/excel_img.png"))); // NOI18N
        btnExportar.setToolTipText("Exportar");
        btnExportar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnExportar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarActionPerformed(evt);
            }
        });
        jPanel3.add(btnExportar);
        btnExportar.setBounds(860, 20, 60, 41);

        spValidado.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        spValidado.setModel(new javax.swing.SpinnerListModel(new String[] {"S/N", "SIM", "NAO"}));
        jPanel3.add(spValidado);
        spValidado.setBounds(480, 30, 80, 30);

        try {
            dataFim.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        dataFim.setText("01/01/2030");
        dataFim.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jPanel3.add(dataFim);
        dataFim.setBounds(570, 80, 120, 30);

        try {
            dataIni.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("##/##/####")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }
        dataIni.setText("01/01/2022   ");
        dataIni.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jPanel3.add(dataIni);
        dataIni.setBounds(570, 30, 120, 30);

        getContentPane().add(jPanel3);
        jPanel3.setBounds(0, 0, 940, 120);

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
        btnConfirmar.setBounds(960, 150, 40, 40);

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
        btnCancela.setBounds(960, 190, 40, 40);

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
        btnLimpar.setBounds(960, 10, 40, 40);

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
        btnAdicionar.setBounds(960, 100, 40, 40);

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
        btnObs.setBounds(960, 60, 40, 40);

        setBounds(0, 0, 956, 639);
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

    private void tbOrcamentoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbOrcamentoMouseClicked
        if (evt.getClickCount() == 2) {
            if (tbOrcamento.getSelectedRow() == -1) {
                JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
            } else {
                bloqueioBotao(false);
                cursorProcessando();
                Thread t1 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        SFOR001scrConsultaItem scr = new SFOR001scrConsultaItem(
                                tbOrcamento.getValueAt(tbOrcamento.getSelectedRow(), 1).toString().trim() //ORÇAMENTO                               
                                ,
                                 FRO001orc);
                        scr.requestFocus();
                        scr.toFront();
                        scr.setLocation(120, 40);
                        getParent().add(scr);
                        scr.setVisible(true);
                    }
                });
                t1.start();
            }
        }
    }//GEN-LAST:event_tbOrcamentoMouseClicked

    private void btnAbrirItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirItemActionPerformed
        if (tbOrcamento.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
        } else {
            bloqueioBotao(false);
            cursorProcessando();
            Thread t1 = new Thread(new Runnable() {
                @Override
                public void run() {
                    SFOR001scrConsultaItem scr = new SFOR001scrConsultaItem(tbOrcamento.getValueAt(tbOrcamento.getSelectedRow(), 1).toString().trim(), FRO001orc);
                    scr.requestFocus();
                    scr.toFront();
                    scr.setLocation(120, 40);
                    getParent().add(scr);
                    scr.setVisible(true);
                }
            });
            t1.start();
        }
    }//GEN-LAST:event_btnAbrirItemActionPerformed

    private void btnExportarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarActionPerformed
        try {
            JFileChooser file = new JFileChooser("C:");
            file.setFileSelectionMode(JFileChooser.FILES_ONLY);
            int xx = file.showSaveDialog(null);
            if (xx == 1) {
                System.out.println("ARQUIVO NAO SELECIONADO");
            } else {
                DefaultTableModel model = (DefaultTableModel) tbOrcamento.getModel();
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
                int QuantidadeDeColunas = 17;
                //"CABEÇALHO"
                for (int i = 0; i < QuantidadeDeColunas + 1; i++) {
                    rowhead.createCell(i).setCellValue(tbOrcamento.getColumnName(i));
                }
                //"DADOS DA PLANILHA"
                for (int i = 0; i < tbOrcamento.getRowCount(); i++) {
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

    private void txOrcamentoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txOrcamentoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txOrcamentoKeyPressed

    private void txOrcamentoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txOrcamentoKeyTyped
        char c = evt.getKeyChar();
        //APENAS NUMEROS
        if (Character.isLetter(c)) {//&& c == '.'
            evt.consume();
        }

        //LIMITAR QUANTIDADE DE CARACTER (colocar 1 numero a menos do que voce quer) 3 = 2
        if (txOrcamento.getText().length() <= 5) {
        } else {
            evt.setKeyChar((char) evt.VK_CLEAR);
        }
    }//GEN-LAST:event_txOrcamentoKeyTyped

    private void txListaPrecoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txListaPrecoKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txListaPrecoKeyPressed

    private void txNomeClienteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txNomeClienteKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txNomeClienteKeyPressed

    private void txNomeUsuarioKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txNomeUsuarioKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txNomeUsuarioKeyPressed

    private void txCodNatKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodNatKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txCodNatKeyPressed

    private void txCodPGKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodPGKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txCodPGKeyPressed

    private void txCodRepKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txCodRepKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            atulizarTabela();
        }
    }//GEN-LAST:event_txCodRepKeyPressed

    private void btnAlterarRepreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarRepreActionPerformed
        if (tbOrcamento.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
        } else {
            bloqueioBotao(false);
            SFOR001scrAlterarRepre scr = new SFOR001scrAlterarRepre(tbOrcamento.getValueAt(tbOrcamento.getSelectedRow(), 1).toString().trim(), FRO001orc);
            scr.requestFocus();
            scr.toFront();
            scr.setLocation(130, 230);
            getParent().add(scr);
            scr.setVisible(true);
        }
    }//GEN-LAST:event_btnAlterarRepreActionPerformed

    private void btnCorrigirPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCorrigirPrecoActionPerformed
        if (tbOrcamento.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
        } else {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Realmente Corrigir os preços do orçamento " + tbOrcamento.getValueAt(tbOrcamento.getSelectedRow(), 1).toString() + " ?");
            if (input == 0) { // 0=yes, 1=no, 2=cancel
                bloqueioBotao(false);
                cursorProcessando();
                AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();
                Thread t1 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        //EXECUTAR PROCEDURES
                        dao.CorrigePrecoTabela(Integer.parseInt(tbOrcamento.getValueAt(tbOrcamento.getSelectedRow(), 1).toString()));
                        bloqueioBotao(true);
                        cursorNormal();
                        JOptionPane.showMessageDialog(null, "Preço Corrigido.");
                    }
                });
                t1.start();
            }
        }
    }//GEN-LAST:event_btnCorrigirPrecoActionPerformed

    private void btnAlterarRepre1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarRepre1ActionPerformed
        if (tbOrcamento.getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(this, "Selecione Uma Linha da Tabela");
        } else {
            int input = JOptionPane.showConfirmDialog(null, "Deseja Realmente Validar o Orçamento " + tbOrcamento.getValueAt(tbOrcamento.getSelectedRow(), 1).toString() + " ?");
            if (input == 0) { // 0=yes, 1=no, 2=cancel
                bloqueioBotao(false);
                cursorProcessando();
                AlbConsultaForcaVendasDAO dao = new AlbConsultaForcaVendasDAO();
                Thread t1 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        //EXECUTAR PROCEDURES
                        dao.ValidarOcamento(Integer.parseInt(tbOrcamento.getValueAt(tbOrcamento.getSelectedRow(), 1).toString()));
                        bloqueioBotao(true);
                        cursorNormal();
                        JOptionPane.showMessageDialog(null, "Orçamento Validado.");
                    }
                });
                t1.start();
                atulizarTabela();
            }
        }
    }//GEN-LAST:event_btnAlterarRepre1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrirItem;
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnAlterarRepre;
    private javax.swing.JButton btnAlterarRepre1;
    private javax.swing.JButton btnBusca;
    private javax.swing.JButton btnCancela;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnCorrigirPreco;
    private javax.swing.JButton btnExportar;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnObs;
    private javax.swing.JFormattedTextField dataFim;
    private javax.swing.JFormattedTextField dataIni;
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
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSpinner spValidado;
    private javax.swing.JTable tbOrcamento;
    private javax.swing.JTextField txCodNat;
    private javax.swing.JTextField txCodPG;
    private javax.swing.JTextField txCodRep;
    private javax.swing.JTextField txListaPreco;
    private javax.swing.JTextField txNomeCliente;
    private javax.swing.JTextField txNomeUsuario;
    private javax.swing.JTextField txOrcamento;
    // End of variables declaration//GEN-END:variables
}
