/*
 * scrApontamentoProdução
 *
 * Nesta tela sera verificado se o Item esta inativo.
 * Também podera ser incluido item inatico e alterar algum existente.
 */
package Screen.Manufatura;

import API.sysVariaveis;
import br.com.alberflex.model.dao.ItensInativoDAO;
import br.com.alberflex.model.dto.ItensInativo;
import br.com.alberflex.util.Data;
import java.awt.Color;
import java.awt.Cursor;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import javax.swing.JOptionPane;

/**
 *
 * @author tsutilo
 */
public class SMAN023scrItensInativo extends javax.swing.JInternalFrame {

    DefaultTableModel dtm;
    TableColumnModel modeloDaColuna;
    DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
    DefaultTableCellRenderer esquerdo = new DefaultTableCellRenderer();
    private List textoImpressao = new ArrayList();
    private List itens = new ArrayList();
    private int resposta;
    private boolean ok = false;
    private String formatar = "dd/MM/yyyy";
    private Data datInativo = new Data();
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    public SMAN023scrItensInativo() {
        initComponents();
        dtm = (DefaultTableModel) tabelaItensInativo.getModel();
        atualizar(codEmpresa);
        btnCancelar.setEnabled(false);
        btnConfirma.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnAlterar.setEnabled(false);
        camposDesabilita();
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

    // Função para preencher os campos com radiobuton no Painel dos Itens Inativos
    private void Atualizar(String codEmpresa, String codItem) {
        try {

            ItensInativo dto = new ItensInativo();
            ItensInativoDAO dao = new ItensInativoDAO();

            // Define largura das colunas
            modeloDaColuna = tabelaItensInativo.getColumnModel();
            modeloDaColuna.getColumn(0).setMaxWidth(100);
            modeloDaColuna.getColumn(1).setMaxWidth(65);
            modeloDaColuna.getColumn(2).setMaxWidth(65);
            modeloDaColuna.getColumn(3).setMaxWidth(65);
            modeloDaColuna.getColumn(4).setMaxWidth(65);
            modeloDaColuna.getColumn(5).setMaxWidth(65);
            modeloDaColuna.getColumn(6).setMaxWidth(100);

            centro.setHorizontalAlignment(SwingConstants.CENTER);
            esquerdo.setHorizontalAlignment(SwingConstants.LEFT);
            tabelaItensInativo.getColumnModel().getColumn(0).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(1).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(2).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(3).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(4).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(5).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(6).setCellRenderer(centro);
            tabelaItensInativo.getTableHeader().setBackground(new Color(208, 224, 246));
            tabelaItensInativo.setBackground(Color.white);

            List<ItensInativo> itensInativo = new ArrayList<ItensInativo>();

            itensInativo = dao.getRecuperar(codEmpresa,codItem);

            for (int i = 0; i < itensInativo.size(); i++) {
                dto = itensInativo.get(i);

                dtm.addRow(new Object[]{dto.getCod_item().trim(), dto.getCod_grade_1().trim(), dto.getCod_grade_2().trim(), dto.getCod_grade_3().trim(), dto.getCod_grade_4().trim(), dto.getCod_grade_5().trim(), datInativo.toString((Date) dto.getDat_inativo(), formatar)});
            }

            txbCodItem.requestFocus();

        } catch (Exception e) {
        }
    }
    
    private void atualizar(String codEmpresa) {
        try {

            ItensInativo dto = new ItensInativo();
            ItensInativoDAO dao = new ItensInativoDAO();

            // Define largura das colunas
            modeloDaColuna = tabelaItensInativo.getColumnModel();
            modeloDaColuna.getColumn(0).setMaxWidth(100);
            modeloDaColuna.getColumn(1).setMaxWidth(65);
            modeloDaColuna.getColumn(2).setMaxWidth(65);
            modeloDaColuna.getColumn(3).setMaxWidth(65);
            modeloDaColuna.getColumn(4).setMaxWidth(65);
            modeloDaColuna.getColumn(5).setMaxWidth(65);
            modeloDaColuna.getColumn(6).setMaxWidth(100);

            centro.setHorizontalAlignment(SwingConstants.CENTER);
            esquerdo.setHorizontalAlignment(SwingConstants.LEFT);
            tabelaItensInativo.getColumnModel().getColumn(0).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(1).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(2).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(3).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(4).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(5).setCellRenderer(centro);
            tabelaItensInativo.getColumnModel().getColumn(6).setCellRenderer(centro);
            tabelaItensInativo.getTableHeader().setBackground(new Color(208, 224, 246));
            tabelaItensInativo.setBackground(Color.white);

            List<ItensInativo> itensInativo = new ArrayList<ItensInativo>();

            itensInativo = dao.getRecuperar(codEmpresa);

            for (int i = 0; i < itensInativo.size(); i++) {
                dto = itensInativo.get(i);

                dtm.addRow(new Object[]{dto.getCod_item().trim(), dto.getCod_grade_1().trim(), dto.getCod_grade_2().trim(), dto.getCod_grade_3().trim(), dto.getCod_grade_4().trim(), dto.getCod_grade_5().trim(), datInativo.toString((Date) dto.getDat_inativo(), formatar)});
            }

            txbCodItem.requestFocus();

        } catch (Exception e) {
        }
    }

    // Função para desabilitar campos de texto.
    private void camposDesabilita() {

        txbCodItem.setEnabled(false);
        txbGrade1.setEnabled(false);
        txbGrade2.setEnabled(false);
        txbGrade3.setEnabled(false);
        txbGrade4.setEnabled(false);
        txbGrade5.setEnabled(false);
        tfDatInativo.setEnabled(false);

    }

    // Função para desabilitar campos de texto.
    private void camposHabilita() {

        txbCodItem.setEnabled(true);
        txbGrade1.setEnabled(true);
        txbGrade2.setEnabled(true);
        txbGrade3.setEnabled(true);
        txbGrade4.setEnabled(true);
        txbGrade5.setEnabled(true);
        tfDatInativo.setEnabled(true);

    }

    // Função para desabilitar o botao.
    private void botaoDesabilita() {

        btnInserir.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnAlterar.setEnabled(false);
        btnLimpar.setEnabled(false);
        btnConsultar.setEnabled(false);
        btnItensAutorizado.setEnabled(false);

    }

    // Função para desabilitar o botao.
    private void botaoHabilita() {

        btnInserir.setEnabled(true);
        btnExcluir.setEnabled(true);
        btnAlterar.setEnabled(true);
        btnLimpar.setEnabled(true);
        btnConsultar.setEnabled(true);
        btnItensAutorizado.setEnabled(true);

    }

    // Função para limpaos campos de texto
    private void limparCampos() {

        txbCodItem.setText("");
        txbGrade1.setText("");
        txbGrade2.setText("");
        txbGrade3.setText("");
        txbGrade4.setText("");
        txbGrade5.setText("");
        tfDatInativo.setValue("");
        txbCodItem.requestFocus();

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

    // Função para inserção do itens na tabela
    private void inserirItens() {
        try {
            String codItem = txbCodItem.getText().toUpperCase();
            String grade1 = txbGrade1.getText().toUpperCase();
            String grade2 = txbGrade2.getText().toUpperCase();
            String grade3 = txbGrade3.getText().toUpperCase();
            String grade4 = txbGrade4.getText().toUpperCase();
            String grade5 = txbGrade5.getText().toUpperCase();
            String datinativo = tfDatInativo.getText();

            //Verificar se as caixas de textos estão vazias
            if (codItem.equals("")) {
                codItem = " ";
            } else {
                codItem = txbCodItem.getText().toUpperCase();
            }

            if (grade1.equals("")) {
                grade1 = " ";
            } else {
                grade1 = txbGrade1.getText().toUpperCase();
            }

            if (grade2.equals("")) {
                grade2 = " ";
            } else {
                grade2 = txbGrade2.getText().toUpperCase();
            }

            if (grade3.equals("")) {
                grade3 = " ";
            } else {
                grade3 = txbGrade3.getText().toUpperCase();
            }

            if (grade4.equals("")) {
                grade4 = " ";
            } else {
                grade4 = txbGrade4.getText().toUpperCase();
            }

            if (grade5.equals("")) {
                grade5 = " ";
            } else {
                grade5 = txbGrade5.getText().toUpperCase();
            }

            if (datinativo.equals("  /  /    ")) {
                datinativo = "  /  /    ";
            } else {
                datinativo = tfDatInativo.getText();
            }

            //Formata os campos da tabela como esta no banco de dados
            codItem = formataCampo(codItem, 15);
            grade1 = formataCampo(grade1, 15);
            grade2 = formataCampo(grade2, 15);
            grade3 = formataCampo(grade3, 15);
            grade4 = formataCampo(grade4, 15);
            grade5 = formataCampo(grade5, 15);

            ItensInativo dto = new ItensInativo();
            ItensInativoDAO dao = new ItensInativoDAO();
            if (dao.isVerificarItem(codItem, grade1, grade2, grade3, grade4, grade5, codEmpresa)) {
                JOptionPane.showMessageDialog(null, "Ja possuem itens inativo com este codigo favor verificar!");
            } else {
                dao.setInserirItem(codItem, grade1, grade2, grade3, grade4, grade5, datInativo.toSQLDate(tfDatInativo.getText(), formatar), codEmpresa);
            }
            btnLimpar.setEnabled(true);
            btnItensAutorizado.setEnabled(true);
            btnInserir.setEnabled(true);
            btnAlterar.setEnabled(false);
            btnExcluir.setEnabled(false);
            limparCampos();
            camposHabilita();
            dtm.setRowCount(0);
            atualizar(codEmpresa);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Função para atualizar do itens na tabela
    private void alterarItens() {
        try {

            if (tfDatInativo.getText().equals("  /  /    ")) {
                tfDatInativo.setText("  /  /    ");
            } else {
                tfDatInativo.getText();
            }

            ItensInativo dto = new ItensInativo();
            ItensInativoDAO dao = new ItensInativoDAO();

            if (dao.isVerificarItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), codEmpresa)) {
                dao.setAtualizaItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), datInativo.toSQLDate(tfDatInativo.getText(), formatar), codEmpresa);
            } else {
                JOptionPane.showMessageDialog(null, "Não possue itens inativo com este codigo favor verificar!");
            }

            btnInserir.setEnabled(true);
            btnLimpar.setEnabled(true);
            btnItensAutorizado.setEnabled(true);
            btnAlterar.setEnabled(false);
            limparCampos();
            camposHabilita();
            dtm.setRowCount(0);
            atualizar(codEmpresa);

        } catch (Exception e) {
        }

    }

    // Função para Excluiro item da tabela.
    private void excluirItens() {

        try {

            ItensInativo dto = new ItensInativo();
            ItensInativoDAO dao = new ItensInativoDAO();

            if (dao.isVerificarItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), codEmpresa)) {
                dao.setExcluirItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), codEmpresa);
            } else {
                JOptionPane.showMessageDialog(null, "Não possue itens inativo com este codigo favor verificar!");
            }

        } catch (Exception e) {
            e.printStackTrace();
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

        jScrollBar1 = new javax.swing.JScrollBar();
        pnlBuscar = new javax.swing.JPanel();
        btnItensAutorizado = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnInserir = new javax.swing.JButton();
        btnAlterar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnConfirma = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnConsultar = new javax.swing.JButton();
        pnlDadosGrade = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaItensInativo = new javax.swing.JTable();
        pnlVerificar = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txbCodItem = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        javax.swing.text.MaskFormatter maskData = null;
        try {
            maskData = new javax.swing.text.MaskFormatter("##/##/####");
            maskData.setPlaceholderCharacter(' ');
        } catch (java.text.ParseException exc) {}
        tfDatInativo = new javax.swing.JFormattedTextField(maskData);
        txbGrade1 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txbGrade2 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txbGrade3 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txbGrade4 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txbGrade5 = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setResizable(true);
        setTitle("SMAN023 - Itens Inativo");
        setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        pnlBuscar.setBackground(new java.awt.Color(208, 224, 246));
        pnlBuscar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnlBuscar.setLayout(null);

        btnItensAutorizado.setBackground(new java.awt.Color(255, 255, 255));
        btnItensAutorizado.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnItensAutorizado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4022_32x32.png"))); // NOI18N
        btnItensAutorizado.setToolTipText("Ver Itens Autorizados");
        btnItensAutorizado.setContentAreaFilled(false);
        btnItensAutorizado.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnItensAutorizado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnItensAutorizadoActionPerformed(evt);
            }
        });
        pnlBuscar.add(btnItensAutorizado);
        btnItensAutorizado.setBounds(188, 8, 35, 35);

        btnLimpar.setBackground(new java.awt.Color(255, 255, 255));
        btnLimpar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        btnLimpar.setToolTipText("Limpar");
        btnLimpar.setContentAreaFilled(false);
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });
        pnlBuscar.add(btnLimpar);
        btnLimpar.setBounds(8, 8, 35, 35);

        btnInserir.setBackground(new java.awt.Color(255, 255, 255));
        btnInserir.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnInserir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnInserir.setToolTipText("Inserir");
        btnInserir.setContentAreaFilled(false);
        btnInserir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInserirActionPerformed(evt);
            }
        });
        btnInserir.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnInserirKeyPressed(evt);
            }
        });
        pnlBuscar.add(btnInserir);
        btnInserir.setBounds(53, 8, 35, 35);

        btnAlterar.setBackground(new java.awt.Color(255, 255, 255));
        btnAlterar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAlterar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnAlterar.setToolTipText("Alterar");
        btnAlterar.setContentAreaFilled(false);
        btnAlterar.setMaximumSize(new java.awt.Dimension(81, 23));
        btnAlterar.setMinimumSize(new java.awt.Dimension(81, 23));
        btnAlterar.setPreferredSize(new java.awt.Dimension(81, 23));
        btnAlterar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAlterarActionPerformed(evt);
            }
        });
        btnAlterar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnAlterarKeyPressed(evt);
            }
        });
        pnlBuscar.add(btnAlterar);
        btnAlterar.setBounds(143, 8, 35, 35);

        btnExcluir.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExcluir.setToolTipText("Excluir");
        btnExcluir.setContentAreaFilled(false);
        btnExcluir.setMaximumSize(new java.awt.Dimension(81, 23));
        btnExcluir.setMinimumSize(new java.awt.Dimension(81, 23));
        btnExcluir.setPreferredSize(new java.awt.Dimension(81, 23));
        btnExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExcluirActionPerformed(evt);
            }
        });
        btnExcluir.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnExcluirKeyPressed(evt);
            }
        });
        pnlBuscar.add(btnExcluir);
        btnExcluir.setBounds(98, 8, 35, 35);

        btnConfirma.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirma.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnConfirma.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirma.setToolTipText("Confirmar");
        btnConfirma.setContentAreaFilled(false);
        btnConfirma.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnConfirma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConfirmaActionPerformed(evt);
            }
        });
        btnConfirma.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnConfirmaKeyPressed(evt);
            }
        });
        pnlBuscar.add(btnConfirma);
        btnConfirma.setBounds(470, 8, 35, 35);

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setToolTipText("Cancelar");
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.setMaximumSize(new java.awt.Dimension(81, 23));
        btnCancelar.setMinimumSize(new java.awt.Dimension(81, 23));
        btnCancelar.setPreferredSize(new java.awt.Dimension(81, 23));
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
        pnlBuscar.add(btnCancelar);
        btnCancelar.setBounds(430, 8, 35, 35);

        btnConsultar.setBackground(new java.awt.Color(255, 255, 255));
        btnConsultar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnConsultar.setContentAreaFilled(false);
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        pnlBuscar.add(btnConsultar);
        btnConsultar.setBounds(235, 8, 35, 35);

        pnlDadosGrade.setBackground(new java.awt.Color(208, 224, 246));
        pnlDadosGrade.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.setLayout(null);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setAutoscrolls(true);
        jScrollPane1.setOpaque(false);
        jScrollPane1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jScrollPane1MouseClicked(evt);
            }
        });

        tabelaItensInativo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tabelaItensInativo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo Item", "Grade_1", "Grade_2", "Grade_3", "Grade_4", "Grade_5", "Data Inativo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelaItensInativo.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tabelaItensInativo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelaItensInativoMouseClicked(evt);
            }
        });
        tabelaItensInativo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tabelaItensInativoKeyPressed(evt);
            }
        });
        jScrollPane1.setViewportView(tabelaItensInativo);

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(5, 5, 500, 210);

        pnlDadosGrade.add(jPanel2);
        jPanel2.setBounds(0, 0, 510, 220);

        pnlVerificar.setBackground(new java.awt.Color(208, 224, 246));
        pnlVerificar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnlVerificar.setLayout(null);

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel6.setText("Código do  Item");
        pnlVerificar.add(jLabel6);
        jLabel6.setBounds(10, 10, 100, 10);

        txbCodItem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txbCodItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txbCodItemKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txbCodItemKeyTyped(evt);
            }
        });
        pnlVerificar.add(txbCodItem);
        txbCodItem.setBounds(10, 23, 100, 20);

        jLabel9.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel9.setText("Dat. Inativação:");
        pnlVerificar.add(jLabel9);
        jLabel9.setBounds(130, 10, 90, 10);

        tfDatInativo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tfDatInativo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfDatInativoKeyPressed(evt);
            }
        });
        pnlVerificar.add(tfDatInativo);
        tfDatInativo.setBounds(130, 23, 90, 20);

        txbGrade1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txbGrade1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txbGrade1KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txbGrade1KeyTyped(evt);
            }
        });
        pnlVerificar.add(txbGrade1);
        txbGrade1.setBounds(10, 63, 70, 20);

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel7.setText("Grade 01:");
        pnlVerificar.add(jLabel7);
        jLabel7.setBounds(10, 50, 62, 10);

        txbGrade2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txbGrade2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txbGrade2KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txbGrade2KeyTyped(evt);
            }
        });
        pnlVerificar.add(txbGrade2);
        txbGrade2.setBounds(100, 63, 70, 20);

        jLabel8.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel8.setText("Grade 02");
        pnlVerificar.add(jLabel8);
        jLabel8.setBounds(100, 50, 56, 10);

        txbGrade3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txbGrade3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txbGrade3KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txbGrade3KeyTyped(evt);
            }
        });
        pnlVerificar.add(txbGrade3);
        txbGrade3.setBounds(190, 63, 70, 20);

        jLabel10.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel10.setText("Grade 03:");
        pnlVerificar.add(jLabel10);
        jLabel10.setBounds(190, 50, 56, 10);

        txbGrade4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txbGrade4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txbGrade4KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txbGrade4KeyTyped(evt);
            }
        });
        pnlVerificar.add(txbGrade4);
        txbGrade4.setBounds(280, 63, 70, 20);

        jLabel11.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel11.setText("Grade 04:");
        pnlVerificar.add(jLabel11);
        jLabel11.setBounds(280, 50, 56, 10);

        jLabel12.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel12.setText("Grade 05:");
        pnlVerificar.add(jLabel12);
        jLabel12.setBounds(370, 50, 56, 10);

        txbGrade5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txbGrade5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txbGrade5KeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txbGrade5KeyTyped(evt);
            }
        });
        pnlVerificar.add(txbGrade5);
        txbGrade5.setBounds(370, 63, 70, 20);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(pnlVerificar, javax.swing.GroupLayout.DEFAULT_SIZE, 511, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlDadosGrade, javax.swing.GroupLayout.DEFAULT_SIZE, 511, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, 511, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlVerificar, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlDadosGrade, javax.swing.GroupLayout.DEFAULT_SIZE, 253, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txbCodItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbCodItemKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            tfDatInativo.requestFocus();
            txbCodItem.setText(txbCodItem.getText().toUpperCase());
        }

}//GEN-LAST:event_txbCodItemKeyPressed

    private void btnAlterarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnAlterarKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            resposta = 2;
            ok = true;
            camposDesabilita();
            botaoDesabilita();
            tfDatInativo.setEnabled(true);
            tfDatInativo.requestFocus(true);
            tfDatInativo.setValue("");
            btnCancelar.setEnabled(true);
            btnConfirma.setEnabled(true);
            btnLimpar.setEnabled(true);
        }
}//GEN-LAST:event_btnAlterarKeyPressed

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed

        resposta = 2;
        ok = true;
        camposDesabilita();
        botaoDesabilita();
        tfDatInativo.setEnabled(true);
        tfDatInativo.requestFocus(true);
        tfDatInativo.setValue("");
        btnCancelar.setEnabled(true);
        btnConfirma.setEnabled(true);
        btnLimpar.setEnabled(true);

}//GEN-LAST:event_btnAlterarActionPerformed

    private void btnItensAutorizadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnItensAutorizadoActionPerformed

        SMAN024scrItensAutorizado itensAutorizado = new SMAN024scrItensAutorizado();
        itensAutorizado.setVisible(true);
        getParent().add(itensAutorizado);
        itensAutorizado.toFront();
        dispose();

}//GEN-LAST:event_btnItensAutorizadoActionPerformed

    private void txbCodItemKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbCodItemKeyTyped
}//GEN-LAST:event_txbCodItemKeyTyped

    private void btnInserirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserirActionPerformed

        resposta = 0;
        botaoDesabilita();
        camposHabilita();
        txbCodItem.requestFocus();
        btnCancelar.setEnabled(true);
        btnConfirma.setEnabled(true);
        btnLimpar.setEnabled(true);

}//GEN-LAST:event_btnInserirActionPerformed

    private void txbGrade1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade1KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbGrade2.requestFocus();
            txbGrade1.setText(txbGrade1.getText().toUpperCase());
        }

}//GEN-LAST:event_txbGrade1KeyPressed

    private void txbGrade1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade1KeyTyped
        // TODO add your handling code here:
}//GEN-LAST:event_txbGrade1KeyTyped

    private void txbGrade2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade2KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbGrade3.requestFocus();
            txbGrade2.setText(txbGrade2.getText().toUpperCase());
        }

}//GEN-LAST:event_txbGrade2KeyPressed

    private void txbGrade2KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade2KeyTyped
        // TODO add your handling code here:
}//GEN-LAST:event_txbGrade2KeyTyped

    private void txbGrade3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade3KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbGrade4.requestFocus();
            txbGrade3.setText(txbGrade3.getText().toUpperCase());
        }

}//GEN-LAST:event_txbGrade3KeyPressed

    private void txbGrade3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade3KeyTyped
        // TODO add your handling code here:
}//GEN-LAST:event_txbGrade3KeyTyped

    private void txbGrade4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade4KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbGrade5.requestFocus();
            txbGrade4.setText(txbGrade4.getText().toUpperCase());
        }

}//GEN-LAST:event_txbGrade4KeyPressed

    private void txbGrade4KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade4KeyTyped
        // TODO add your handling code here:
}//GEN-LAST:event_txbGrade4KeyTyped

    private void txbGrade5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade5KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            btnConfirma.requestFocus();
            txbGrade5.setText(txbGrade5.getText().toUpperCase());
            botaoDesabilita();
        }

}//GEN-LAST:event_txbGrade5KeyPressed

    private void txbGrade5KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade5KeyTyped
        // TODO add your handling code here:
}//GEN-LAST:event_txbGrade5KeyTyped

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed

        limparCampos();
        camposDesabilita();
        botaoHabilita();
        btnAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnCancelar.setEnabled(false);
        btnConfirma.setEnabled(false);

}//GEN-LAST:event_btnLimparActionPerformed

    private void jScrollPane1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jScrollPane1MouseClicked
    }//GEN-LAST:event_jScrollPane1MouseClicked

    private void tfDatInativoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfDatInativoKeyPressed

        if (ok) {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                if (tfDatInativo.getText().equals("")) {
                    JOptionPane.showMessageDialog(null, "Por favor digite a data da Data da Inativação do item!");
                    tfDatInativo.requestFocus();
                    ok = true;
                } else {
                    if (resposta == 2) {
                        btnLimpar.setEnabled(false);
                        btnItensAutorizado.setEnabled(false);
                        btnConfirma.requestFocus(true);
                        ok = false;
                    }
                }
            }
        } else {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                txbGrade1.requestFocus();
            }
        }
    }//GEN-LAST:event_tfDatInativoKeyPressed

    private void tabelaItensInativoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelaItensInativoMouseClicked

        try {

            txbCodItem.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 0).toString().trim());
            txbGrade1.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 1).toString().trim());
            txbGrade2.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 2).toString().trim());
            txbGrade3.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 3).toString().trim());
            txbGrade4.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 4).toString().trim());
            txbGrade5.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 5).toString().trim());
            tfDatInativo.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 6).toString().trim());

            camposDesabilita();

            btnAlterar.setEnabled(true);
            btnExcluir.setEnabled(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
}//GEN-LAST:event_tabelaItensInativoMouseClicked

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed

        resposta = 1;
        botaoDesabilita();
        btnConfirma.requestFocus();
        btnCancelar.setEnabled(true);
        btnConfirma.setEnabled(true);
        btnLimpar.setEnabled(true);
        camposDesabilita();

    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnExcluirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnExcluirKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {

            resposta = 1;
            botaoDesabilita();
            btnConfirma.requestFocus();
            btnCancelar.setEnabled(true);
            btnConfirma.setEnabled(true);
            btnLimpar.setEnabled(true);
            camposDesabilita();
        }


    }//GEN-LAST:event_btnExcluirKeyPressed

    private void btnInserirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnInserirKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            resposta = 0;
            botaoDesabilita();
            camposHabilita();
            txbCodItem.requestFocus();
            btnCancelar.setEnabled(true);
            btnConfirma.setEnabled(true);
            btnLimpar.setEnabled(true);
        }

    }//GEN-LAST:event_btnInserirKeyPressed

    private void btnConfirmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmaActionPerformed

        switch (resposta) {
            case 0:
                cursorProcessando();
                inserirItens();
                botaoHabilita();
                btnCancelar.setEnabled(false);
                btnConfirma.setEnabled(false);
                btnExcluir.setEnabled(false);
                btnAlterar.setEnabled(false);
                limparCampos();
                camposDesabilita();
                dtm.setRowCount(0);
                atualizar(codEmpresa);
                cursorNormal();
                break;
            case 1:
                cursorProcessando();
                excluirItens();
                botaoHabilita();
                btnCancelar.setEnabled(false);
                btnConfirma.setEnabled(false);
                btnExcluir.setEnabled(false);
                btnAlterar.setEnabled(false);
                limparCampos();
                camposDesabilita();
                dtm.setRowCount(0);
                atualizar(codEmpresa);
                cursorNormal();
                break;
            case 2:
                cursorProcessando();
                alterarItens();
                botaoHabilita();
                camposDesabilita();
                btnCancelar.setEnabled(false);
                btnConfirma.setEnabled(false);
                btnExcluir.setEnabled(false);
                btnAlterar.setEnabled(false);
                limparCampos();
                dtm.setRowCount(0);
                atualizar(codEmpresa);
                cursorNormal();
                break;
                
            case 3:
                cursorProcessando();
                botaoHabilita();
                camposDesabilita();
                btnCancelar.setEnabled(false);
                btnConfirma.setEnabled(false);
                btnExcluir.setEnabled(false);
                btnAlterar.setEnabled(false);
                dtm.setRowCount(0);
                Atualizar(codEmpresa,txbCodItem.getText().trim().toUpperCase());
                cursorNormal();
                break;
        }
    }//GEN-LAST:event_btnConfirmaActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        cursorProcessando();
        camposDesabilita();
        botaoHabilita();
        limparCampos();
        btnExcluir.setEnabled(false);
        btnAlterar.setEnabled(false);
        btnConfirma.setEnabled(false);
        btnCancelar.setEnabled(false);
        dtm.setRowCount(0);
        atualizar(codEmpresa);
        cursorNormal();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnCancelarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCancelarKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCancelarKeyPressed

    private void btnConfirmaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnConfirmaKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {

            switch (resposta) {
                case 0:
                    cursorProcessando();
                    inserirItens();
                    botaoHabilita();
                    btnCancelar.setEnabled(false);
                    btnConfirma.setEnabled(false);
                    btnExcluir.setEnabled(false);
                    btnAlterar.setEnabled(false);
                    limparCampos();
                    camposDesabilita();
                    dtm.setRowCount(0);
                    atualizar(codEmpresa);
                    cursorNormal();
                    break;
                case 1:
                    cursorProcessando();
                    excluirItens();
                    botaoHabilita();
                    btnCancelar.setEnabled(false);
                    btnConfirma.setEnabled(false);
                    btnExcluir.setEnabled(false);
                    btnAlterar.setEnabled(false);
                    limparCampos();
                    camposDesabilita();
                    dtm.setRowCount(0);
                    atualizar(codEmpresa);
                    cursorNormal();
                    break;
                case 2:
                    cursorProcessando();
                    alterarItens();
                    botaoHabilita();
                    camposDesabilita();
                    btnCancelar.setEnabled(false);
                    btnConfirma.setEnabled(false);
                    btnExcluir.setEnabled(false);
                    btnAlterar.setEnabled(false);
                    cursorNormal();
                    break;
                    
                case 3:
                    cursorProcessando();
                    
                    cursorNormal();
                    break;
            }
        }
    }//GEN-LAST:event_btnConfirmaKeyPressed

    private void tabelaItensInativoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaItensInativoKeyPressed

        try {

            txbCodItem.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 0).toString().trim());
            txbGrade1.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 1).toString().trim());
            txbGrade2.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 2).toString().trim());
            txbGrade3.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 3).toString().trim());
            txbGrade4.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 4).toString().trim());
            txbGrade5.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 5).toString().trim());
            tfDatInativo.setText((String) tabelaItensInativo.getValueAt(tabelaItensInativo.getSelectedRow(), 6).toString().trim());

            camposDesabilita();

            btnAlterar.setEnabled(true);
            btnExcluir.setEnabled(true);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }//GEN-LAST:event_tabelaItensInativoKeyPressed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        
        resposta = 3;
        camposDesabilita();
        botaoDesabilita();
        limparCampos();
        
        txbCodItem.setEnabled(true);
        btnCancelar.setEnabled(true);
        btnConfirma.setEnabled(true);
        btnLimpar.setEnabled(true);
        
    }//GEN-LAST:event_btnConsultarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirma;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnInserir;
    private javax.swing.JButton btnItensAutorizado;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollBar jScrollBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlBuscar;
    private javax.swing.JPanel pnlDadosGrade;
    private javax.swing.JPanel pnlVerificar;
    private javax.swing.JTable tabelaItensInativo;
    private javax.swing.JFormattedTextField tfDatInativo;
    private javax.swing.JTextField txbCodItem;
    private javax.swing.JTextField txbGrade1;
    private javax.swing.JTextField txbGrade2;
    private javax.swing.JTextField txbGrade3;
    private javax.swing.JTextField txbGrade4;
    private javax.swing.JTextField txbGrade5;
    // End of variables declaration//GEN-END:variables
}
