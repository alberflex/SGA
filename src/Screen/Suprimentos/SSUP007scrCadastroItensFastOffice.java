package Screen.Suprimentos;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AlbEstoqueFoDAO;
import br.com.alberflex.model.dao.AlbEstoqueFoFisicoDAO;
import br.com.alberflex.model.dao.AlbEstoqueFoKardexDAO;
import br.com.alberflex.model.dao.ItemDAO;
import br.com.alberflex.model.dto.AlbEstoqueFo;
import br.com.alberflex.model.dto.AlbEstoqueFoFisico;
import br.com.alberflex.model.dto.AlbEstoqueFoKardex;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.util.Data;
import java.awt.Cursor;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;

import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;


/*
 * NewJInternalFrame.java
 *
 * Created on 14 de Outubro de 2008, 16:41
 */
/**
 *
 * @author  cmestre
 */
public class SSUP007scrCadastroItensFastOffice extends javax.swing.JInternalFrame {

    DefaultTableModel dtm;
    TableColumnModel colunaModelo;
    DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    /** Creates new form NewJInternalFrame */
    public SSUP007scrCadastroItensFastOffice() {
        initComponents();
        dtm = (DefaultTableModel) tblFO.getModel();
    }

    // Configurando a tabela da tela
    public void iniciaTabela() {

        colunaModelo = tblFO.getColumnModel();
        centro.setHorizontalAlignment(SwingConstants.CENTER);

        for (int m = 0; m <= 5; m++) {
            int coluna = m;
            switch (coluna) {
                case 0:
                    colunaModelo.getColumn(coluna).setMaxWidth(140);
                    colunaModelo.getColumn(coluna).setCellRenderer(centro);
                    break;
                case 1:
                    colunaModelo.getColumn(coluna).setMaxWidth(80);
                    colunaModelo.getColumn(coluna).setCellRenderer(centro);
                    break;
                case 2:
                    colunaModelo.getColumn(coluna).setMaxWidth(80);
                    colunaModelo.getColumn(coluna).setCellRenderer(centro);
                    break;
                case 3:
                    colunaModelo.getColumn(coluna).setMaxWidth(80);
                    colunaModelo.getColumn(coluna).setCellRenderer(centro);
                    break;
                case 4:
                    colunaModelo.getColumn(coluna).setMaxWidth(80);
                    colunaModelo.getColumn(coluna).setCellRenderer(centro);
                    break;
                case 5:
                    colunaModelo.getColumn(coluna).setMaxWidth(80);
                    colunaModelo.getColumn(coluna).setCellRenderer(centro);
                    break;
            }
        }

    }

    //Formata os campos char!!
    private String formataCampo(String c, int t) {
        String r;
        r = c;
        for (int i = c.length(); i < t; i++) {
            r += " ";
        }
        return r;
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

    //Verifica os dados do FO
    public void camposVazios() {

        //Verificar se as caixas de textos estão vazias
        if (!txtCodItem.getText().trim().equals("")) {
            txtCodItem.setText(txtCodItem.getText().toUpperCase());
        }

        if (!txtGrade1.getText().trim().equals("")) {
            txtGrade1.setText(txtGrade1.getText().toUpperCase());
        }

        if (!txtGrade2.getText().trim().equals("")) {
            txtGrade2.setText(txtGrade2.getText().toUpperCase());
        }

        if (!txtGrade3.getText().trim().equals("")) {
            txtGrade3.setText(txtGrade3.getText().toUpperCase());
        }

        if (!txtGrade4.getText().trim().equals("")) {
            txtGrade4.setText(txtGrade4.getText().toUpperCase());
        }

        if (!txtGrade5.getText().trim().equals("")) {
            txtGrade5.setText(txtGrade5.getText().toUpperCase());
        }

    }

    private void limpaCampos() {
        txtCodItem.setText("");
        txtGrade1.setText("");
        txtGrade2.setText("");
        txtGrade3.setText("");
        txtGrade4.setText("");
        txtGrade5.setText("");
    }

    //Buscar os itens do FO
    public void tabelafo() {
        try {
            if (dtm.getRowCount() > 0) {
                dtm.setRowCount(0);
            }
            Item it = new Item();
            ItemDAO itDAO = new ItemDAO();

            colunaModelo = tblFO.getColumnModel();
            centro.setHorizontalAlignment(SwingConstants.CENTER);

            iniciaTabela();
            camposVazios();

            List<Item> listaFO = new LinkedList<Item>();

            it.setEmpresa(new Empresa(codEmpresa));
            it.setCodItem(formataCampo(txtCodItem.getText().toUpperCase(), 15));
            it.setCodGrade1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
            it.setCodGrade2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
            it.setCodGrade3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
            it.setCodGrade4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
            it.setCodGrade5(formataCampo(txtGrade5.getText().toUpperCase(), 15));

            listaFO = itDAO.getFO(sysVariaveis.getCodEmpresa());

            if (!(listaFO.isEmpty())) {

                for (int i = 0; i < listaFO.size(); i++) {
                    Item item = listaFO.get(i);
                    dtm.addRow(new Object[]{item.getCodItem().trim(), item.getCodGrade1().trim(), item.getCodGrade2().trim(),
                                item.getCodGrade3().trim(), item.getCodGrade4().trim(), item.getCodGrade5().trim()});
                }
                limpaCampos();
            } else {
                JOptionPane.showMessageDialog(null, "Não existe FO com este código " + txtCodItem.getText().toUpperCase());
            }

        } catch (Exception ex) {
            Logger.getLogger(SSUP007scrCadastroItensFastOffice.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    //Insere os itens do FO
    public void insereItens() {
        try {

            camposVazios();

            Item it = new Item();
            ItemDAO itDAO = new ItemDAO();

            AlbEstoqueFoFisico estFis = new AlbEstoqueFoFisico();
            AlbEstoqueFoFisicoDAO estFisDAO = new AlbEstoqueFoFisicoDAO();

            AlbEstoqueFo estFo = new AlbEstoqueFo();
            AlbEstoqueFoDAO estFoDAO = new AlbEstoqueFoDAO();

            AlbEstoqueFoKardex estKardex = new AlbEstoqueFoKardex();
            AlbEstoqueFoKardexDAO estKardexDao = new AlbEstoqueFoKardexDAO();

            Data data = new Data();

            it.setEmpresa(new Empresa(codEmpresa));
            it.setCodItem(formataCampo(txtCodItem.getText().toUpperCase(), 15));
            it.setCodGrade1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
            it.setCodGrade2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
            it.setCodGrade3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
            it.setCodGrade4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
            it.setCodGrade5(formataCampo(txtGrade5.getText().toUpperCase(), 15));


            estFis.setCod_empresa(codEmpresa);
            estFis.setCod_item(formataCampo(txtCodItem.getText().toUpperCase(), 15));
            estFis.setCod_grade_1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
            estFis.setCod_grade_2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
            estFis.setCod_grade_3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
            estFis.setCod_grade_4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
            estFis.setCod_grade_5(formataCampo(txtGrade5.getText().toUpperCase(), 15));
            estFis.setQtd(0);

            estFo.setCod_empresa(codEmpresa);
            estFo.setCod_item(formataCampo(txtCodItem.getText().toUpperCase(), 15));
            estFo.setCod_grade_1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
            estFo.setCod_grade_2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
            estFo.setCod_grade_3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
            estFo.setCod_grade_4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
            estFo.setCod_grade_5(formataCampo(txtGrade5.getText().toUpperCase(), 15));
            estFo.setSaldo(0);

            estKardex.setCod_empresa(codEmpresa);
            estKardex.setCod_item(formataCampo(txtCodItem.getText().toUpperCase(), 15));
            estKardex.setCod_grade_1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
            estKardex.setCod_grade_2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
            estKardex.setCod_grade_3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
            estKardex.setCod_grade_4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
            estKardex.setCod_grade_5(formataCampo(txtGrade5.getText().toUpperCase(), 15));
            estKardex.setDat_movto(data.toSQLDate(new Date()));
            estKardex.setNum_pedido(0);
            estKardex.setQtd_ant(0);
            estKardex.setQtd_movto(0);
            estKardex.setTip_movto("I");
            estKardex.setUsuario(sysVariaveis.getUser());

            if (itDAO.getItemFO(it)) {
                if ((itDAO.setFO(it)) && (estFisDAO.insert(estFis)) && (estFoDAO.insert(estFo)) && (estKardexDao.insert(estKardex))) {
                    JOptionPane.showMessageDialog(null, "Item inserido com sucesso!");
                    limpaCampos();
                    tabelafo();
                } else {
                    JOptionPane.showMessageDialog(null, "Item não foi inserido com sucesso!");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Não existe cadastro deste item na engenharia!");
            }
        } catch (Exception ex) {
            Logger.getLogger(SSUP007scrCadastroItensFastOffice.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    //Deleta os itens do FO
    public void deletaItens() {
        try {

            camposVazios();
            
            Item it = new Item();
            ItemDAO itDAO = new ItemDAO();

            AlbEstoqueFoFisico estFis = new AlbEstoqueFoFisico();
            AlbEstoqueFoFisicoDAO estFisDAO = new AlbEstoqueFoFisicoDAO();

            AlbEstoqueFo estFo = new AlbEstoqueFo();
            AlbEstoqueFoDAO estFoDAO = new AlbEstoqueFoDAO();

            AlbEstoqueFoKardex estKardex = new AlbEstoqueFoKardex();
            AlbEstoqueFoKardexDAO estKardexDao = new AlbEstoqueFoKardexDAO();
            
            it.setEmpresa(new Empresa(codEmpresa));
            it.setCodItem(formataCampo(txtCodItem.getText().toUpperCase(), 15));
            it.setCodGrade1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
            it.setCodGrade2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
            it.setCodGrade3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
            it.setCodGrade4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
            it.setCodGrade5(formataCampo(txtGrade5.getText().toUpperCase(), 15));


            estFis.setCod_empresa(codEmpresa);
            estFis.setCod_item(formataCampo(txtCodItem.getText().toUpperCase(), 15));
            estFis.setCod_grade_1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
            estFis.setCod_grade_2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
            estFis.setCod_grade_3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
            estFis.setCod_grade_4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
            estFis.setCod_grade_5(formataCampo(txtGrade5.getText().toUpperCase(), 15));
            


            estFo.setCod_empresa(codEmpresa);
            estFo.setCod_item(formataCampo(txtCodItem.getText().toUpperCase(), 15));
            estFo.setCod_grade_1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
            estFo.setCod_grade_2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
            estFo.setCod_grade_3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
            estFo.setCod_grade_4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
            estFo.setCod_grade_5(formataCampo(txtGrade5.getText().toUpperCase(), 15));
            


            estKardex.setCod_empresa(codEmpresa);
            estKardex.setCod_item(formataCampo(txtCodItem.getText().toUpperCase(), 15));
            estKardex.setCod_grade_1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
            estKardex.setCod_grade_2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
            estKardex.setCod_grade_3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
            estKardex.setCod_grade_4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
            estKardex.setCod_grade_5(formataCampo(txtGrade5.getText().toUpperCase(), 15));
            
            

            if ((itDAO.delFO(it)) && (estFisDAO.delete(estFis)) && (estFoDAO.delete(estFo)) && (estKardexDao.delete(estKardex))) {
                JOptionPane.showMessageDialog(null, "Item deletado com sucesso!");
                limpaCampos();
                tabelafo();
            } else {
                JOptionPane.showMessageDialog(null, "Item não foi deletado com sucesso!");
            }

        } catch (Exception ex) {
            Logger.getLogger(SSUP007scrCadastroItensFastOffice.class.getName()).log(Level.SEVERE, null, ex);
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

        jPanel4 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCodItem = new javax.swing.JTextField();
        txtGrade1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtGrade2 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtGrade3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtGrade4 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtGrade5 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnConsultar = new javax.swing.JButton();
        btnExlcuir = new javax.swing.JButton();
        btnIncluir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblFO = new javax.swing.JTable();

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SUP007 - Cadastro de Itens de Fast Office");
        setFont(new java.awt.Font("Verdana", 0, 10));

        jPanel1.setBackground(new java.awt.Color(208, 224, 246));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Cadastro dos Itens de Fast Office", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 1, 10))); // NOI18N
        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Dados dos Itens", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 1, 10))); // NOI18N
        jPanel2.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel1.setText("Cód. Item.:");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(10, 20, 66, 14);

        txtCodItem.setFont(new java.awt.Font("Verdana", 0, 10));
        txtCodItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodItemKeyPressed(evt);
            }
        });
        jPanel2.add(txtCodItem);
        txtCodItem.setBounds(10, 40, 100, 22);

        txtGrade1.setFont(new java.awt.Font("Verdana", 0, 10));
        txtGrade1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade1KeyPressed(evt);
            }
        });
        jPanel2.add(txtGrade1);
        txtGrade1.setBounds(120, 40, 70, 22);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel2.setText("Grade 1.:");
        jPanel2.add(jLabel2);
        jLabel2.setBounds(123, 20, 60, 14);

        txtGrade2.setFont(new java.awt.Font("Verdana", 0, 10));
        txtGrade2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade2KeyPressed(evt);
            }
        });
        jPanel2.add(txtGrade2);
        txtGrade2.setBounds(200, 40, 70, 22);

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel3.setText("Grade 2.:");
        jPanel2.add(jLabel3);
        jLabel3.setBounds(200, 20, 60, 14);

        txtGrade3.setFont(new java.awt.Font("Verdana", 0, 10));
        txtGrade3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade3KeyPressed(evt);
            }
        });
        jPanel2.add(txtGrade3);
        txtGrade3.setBounds(280, 40, 70, 22);

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel4.setText("Grade 3.:");
        jPanel2.add(jLabel4);
        jLabel4.setBounds(280, 20, 60, 14);

        txtGrade4.setFont(new java.awt.Font("Verdana", 0, 10));
        txtGrade4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade4KeyPressed(evt);
            }
        });
        jPanel2.add(txtGrade4);
        txtGrade4.setBounds(360, 40, 70, 22);

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel5.setText("Grade 4.:");
        jPanel2.add(jLabel5);
        jLabel5.setBounds(360, 20, 60, 14);

        txtGrade5.setFont(new java.awt.Font("Verdana", 0, 10));
        txtGrade5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade5KeyPressed(evt);
            }
        });
        jPanel2.add(txtGrade5);
        txtGrade5.setBounds(440, 40, 70, 22);

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 10));
        jLabel6.setText("Grade 5.:");
        jPanel2.add(jLabel6);
        jLabel6.setBounds(440, 20, 60, 14);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(10, 20, 520, 80);

        jPanel3.setBackground(new java.awt.Color(208, 224, 246));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Controle", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Verdana", 1, 10))); // NOI18N
        jPanel3.setLayout(null);

        btnConsultar.setBackground(new java.awt.Color(255, 255, 255));
        btnConsultar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnConsultar.setToolTipText("Localizar Itens de FO");
        btnConsultar.setContentAreaFilled(false);
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        jPanel3.add(btnConsultar);
        btnConsultar.setBounds(300, 20, 50, 40);

        btnExlcuir.setBackground(new java.awt.Color(255, 255, 255));
        btnExlcuir.setFont(new java.awt.Font("Verdana", 0, 10));
        btnExlcuir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExlcuir.setToolTipText("Excluir Itens de FO");
        btnExlcuir.setContentAreaFilled(false);
        btnExlcuir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExlcuirActionPerformed(evt);
            }
        });
        jPanel3.add(btnExlcuir);
        btnExlcuir.setBounds(240, 20, 50, 40);

        btnIncluir.setBackground(new java.awt.Color(255, 255, 255));
        btnIncluir.setFont(new java.awt.Font("Verdana", 0, 10));
        btnIncluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnIncluir.setToolTipText("Incluir Itens de FO");
        btnIncluir.setContentAreaFilled(false);
        btnIncluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIncluirActionPerformed(evt);
            }
        });
        jPanel3.add(btnIncluir);
        btnIncluir.setBounds(180, 20, 50, 40);

        jPanel1.add(jPanel3);
        jPanel3.setBounds(10, 100, 520, 70);

        tblFO.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Grade1", "Grade2", "Grade3", "Grade4", "Grade5"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblFO.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblFO.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblFOMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblFO);
        tblFO.getColumnModel().getColumn(0).setResizable(false);
        tblFO.getColumnModel().getColumn(1).setResizable(false);
        tblFO.getColumnModel().getColumn(2).setResizable(false);
        tblFO.getColumnModel().getColumn(3).setResizable(false);
        tblFO.getColumnModel().getColumn(4).setResizable(false);
        tblFO.getColumnModel().getColumn(5).setResizable(false);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(10, 180, 520, 210);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 540, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(1, 1, 1)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCodItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodItemKeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade1.requestFocus();
            txtCodItem.setText(txtCodItem.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtCodItemKeyPressed

    private void txtGrade1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade1KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade2.requestFocus();
            txtGrade1.setText(txtGrade1.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtGrade1KeyPressed

    private void txtGrade2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade2KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade3.requestFocus();
            txtGrade2.setText(txtGrade2.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtGrade2KeyPressed

    private void txtGrade3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade3KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade4.requestFocus();
            txtGrade3.setText(txtGrade3.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtGrade3KeyPressed

    private void txtGrade4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade4KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade5.requestFocus();
            txtGrade4.setText(txtGrade4.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtGrade4KeyPressed

    private void txtGrade5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade5KeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            btnIncluir.requestFocus();
            txtGrade5.setText(txtGrade5.getText().toUpperCase());
        }
    }//GEN-LAST:event_txtGrade5KeyPressed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        tabelafo();
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnIncluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncluirActionPerformed

        insereItens();

    }//GEN-LAST:event_btnIncluirActionPerformed

    private void btnExlcuirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExlcuirActionPerformed

        deletaItens();

    }//GEN-LAST:event_btnExlcuirActionPerformed

    private void tblFOMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblFOMouseClicked
        // TODO add your handling code here:
        if (dtm.getRowCount() > 0) {
            txtCodItem.setText((String) dtm.getValueAt(tblFO.getSelectedRow(), 0));
            txtGrade1.setText((String) dtm.getValueAt(tblFO.getSelectedRow(), 1));
            txtGrade2.setText((String) dtm.getValueAt(tblFO.getSelectedRow(), 2));
            txtGrade3.setText((String) dtm.getValueAt(tblFO.getSelectedRow(), 3));
            txtGrade4.setText((String) dtm.getValueAt(tblFO.getSelectedRow(), 4));
            txtGrade5.setText((String) dtm.getValueAt(tblFO.getSelectedRow(), 5));
        }
    }//GEN-LAST:event_tblFOMouseClicked
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnExlcuir;
    private javax.swing.JButton btnIncluir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblFO;
    private javax.swing.JTextField txtCodItem;
    private javax.swing.JTextField txtGrade1;
    private javax.swing.JTextField txtGrade2;
    private javax.swing.JTextField txtGrade3;
    private javax.swing.JTextField txtGrade4;
    private javax.swing.JTextField txtGrade5;
    // End of variables declaration//GEN-END:variables
}
