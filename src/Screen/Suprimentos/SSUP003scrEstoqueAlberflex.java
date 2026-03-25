package Screen.Suprimentos;

import API.sysVariaveis;
import Screen.Manufatura.SMAN022scrOrdemProdutos;
import br.com.alberflex.model.dao.EstoqueDAO;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Estoque;
import br.com.alberflex.model.dto.Item;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Font;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import br.com.alberflex.util.Negrito;

/**
 *
 * @author  cmestre
 */
public class SSUP003scrEstoqueAlberflex extends javax.swing.JInternalFrame {

    private int controle;
    private boolean retorno;
    DefaultTableModel dtm;
    TableColumnModel colunaModelo;
    DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();


    /** Creates new form NewJInternalFrame */
    public SSUP003scrEstoqueAlberflex() throws ClassNotFoundException, IOException {
        initComponents();
        dtm = (DefaultTableModel) tblEstoque.getModel();
        tblEstoque.getTableHeader().setBackground(new Color(208, 224, 246));
        tblEstoque.setBackground(Color.white);
        limpaCampos();
        listagem(codEmpresa);
    }

    // Este metodo busca todos os dados da tabela alb_estoque_fabrica para
    // atualizar a tabela.
    public void listagem(String codEmpresa) throws ClassNotFoundException, IOException {

        try {
            Estoque dto = new Estoque();
            EstoqueDAO dao = new EstoqueDAO();

            colunaModelo = tblEstoque.getColumnModel();
            centro.setHorizontalAlignment(SwingConstants.CENTER);

            iniciaTabela();

            List<Estoque> listEstoque = new ArrayList<Estoque>();

            listEstoque = dao.listadeRegistros(codEmpresa);

            for (int i = 0; i < listEstoque.size(); i++) {
                dto = listEstoque.get(i);
                int saldo = dto.getQtdTotal() - dto.getQtdRetira();
                dtm.addRow(new Object[]{dto.getItem().getCodItem().trim(), dto.getCodGrade1().trim(), dto.getCodGrade2().trim(),
                            dto.getCodGrade3().trim(), dto.getCodGrade4().trim(), dto.getCodGrade5().trim(),
                            saldo});
            }

        } catch (SQLException ex) {
            Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    // Configurando a tabela da tela
    public void iniciaTabela() {

        colunaModelo = tblEstoque.getColumnModel();
        centro.setHorizontalAlignment(SwingConstants.CENTER);

        for (int m = 0; m <= 6; m++) {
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
                case 6:
                    colunaModelo.getColumn(coluna).setMaxWidth(80);
                    colunaModelo.getColumn(coluna).setCellRenderer(centro);
                    break;
            }
        }

    }

    // Este metodo busca apenas um unico dadoda tabela alb_estoque_fabrica para
    // atualizar a tabela.
    public void itemUnico(String codEmpresa) throws ClassNotFoundException, IOException {

        try {
            Estoque dto = new Estoque();
            EstoqueDAO dao = new EstoqueDAO();

            iniciaTabela();

            List<Estoque> unicoEstoque = new ArrayList<Estoque>();

            unicoEstoque = dao.registroUnico(formataCampo(txtCodItem.getText().toUpperCase(), 15),
                    formataCampo(txtGrade1.getText().toUpperCase(), 15),
                    formataCampo(txtGrade2.getText().toUpperCase(), 15),
                    formataCampo(txtGrade3.getText().toUpperCase(), 15),
                    formataCampo(txtGrade4.getText().toUpperCase(), 15),
                    formataCampo(txtGrade5.getText().toUpperCase(), 15),
                    codEmpresa);

            for (int i = 0; i < unicoEstoque.size(); i++) {
                dto = unicoEstoque.get(i);
                int saldo = dto.getQtdTotal() - dto.getQtdRetira();

                // para alterar a cor de fundo e outras coisa de uma determinada tabela.
                for (int m = 0; m <= 6; m++) {
                    tblEstoque.getColumnModel().getColumn(m).setCellRenderer(
                            new Negrito() {

                                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                        boolean hasFocus, int row, int column) {

                                    Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                                    c.setFont(new Font("Verdana", Font.BOLD, 10));
                                    setHorizontalAlignment(SwingConstants.CENTER);
                                    setForeground(Color.blue);
                                    return c;
                                }
                            });
                }
                dtm.addRow(new Object[]{dto.getItem().getCodItem().trim(), dto.getCodGrade1().trim(), dto.getCodGrade2().trim(),
                            dto.getCodGrade3().trim(), dto.getCodGrade4().trim(), dto.getCodGrade5().trim(),
                            saldo});
            }
        } catch (SQLException ex) {
            Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    // Este metodo insere um item da tabela alb_estoque_fabrica .
    public void inserir(String codEmpresa) {
        try {

            //Verificar se as caixas de textos estão vazias
            if (txtCodItem.getText().equals("")) {
                txtCodItem.setText("");
            } else {
                txtCodItem.getText().toUpperCase();
            }

            if (txtGrade1.getText().equals("")) {
                txtGrade1.setText("");
            } else {
                txtGrade1.getText().toUpperCase();
            }

            if (txtGrade2.getText().equals("")) {
                txtGrade2.setText("");
            } else {
                txtGrade2.getText().toUpperCase();
            }

            if (txtGrade3.getText().equals("")) {
                txtGrade3.setText("");
            } else {
                txtGrade3.getText().toUpperCase();
            }

            if (txtGrade4.getText().equals("")) {
                txtGrade4.setText("");
            } else {
                txtGrade4.getText().toUpperCase();
            }

            if (txtGrade5.getText().equals("")) {
                txtGrade5.setText("");
            } else {
                txtGrade5.getText().toUpperCase();
            }

            Estoque dto = new Estoque();
            EstoqueDAO dao = new EstoqueDAO();

            if (dao.consultarRegistro(formataCampo(txtCodItem.getText().toUpperCase(), 15), formataCampo(txtGrade1.getText().toUpperCase(), 15),
                    formataCampo(txtGrade2.getText().toUpperCase(), 15),
                    formataCampo(txtGrade3.getText().toUpperCase(), 15),
                    formataCampo(txtGrade4.getText().toUpperCase(), 15),
                    formataCampo(txtGrade5.getText().toUpperCase(), 15),
                    codEmpresa)) {

                JOptionPane.showMessageDialog(null, "Ja existe item cadastrado com este codigo \n  favor verificar!");

            } else {

                dto.setItem(new Item(new Empresa(codEmpresa),formataCampo(txtCodItem.getText().toUpperCase(), 15)));
                dto.setCodGrade1(formataCampo(txtGrade1.getText().toUpperCase(), 15));
                dto.setCodGrade2(formataCampo(txtGrade2.getText().toUpperCase(), 15));
                dto.setCodGrade3(formataCampo(txtGrade3.getText().toUpperCase(), 15));
                dto.setCodGrade4(formataCampo(txtGrade4.getText().toUpperCase(), 15));
                dto.setCodGrade5(formataCampo(txtGrade5.getText().toUpperCase(), 15));
                dto.setQtdTotal(Integer.parseInt(txtQtde.getText()));

                dao.inserirRegitro(dto);

                JOptionPane.showMessageDialog(null, "O item cadastrado foi Incluido com Sucesso!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    // Este metodo exclui um item da tabela alb_estoque_fabrica.
    public void excluir(String codEmpresa) throws ClassNotFoundException, IOException {
        try {
            Estoque dto = new Estoque();
            EstoqueDAO dao = new EstoqueDAO();

            if (dao.consultarRegistro(formataCampo(txtCodItem.getText().toUpperCase(), 15),
                    formataCampo(txtGrade1.getText().toUpperCase(), 15),
                    formataCampo(txtGrade2.getText().toUpperCase(), 15),
                    formataCampo(txtGrade3.getText().toUpperCase(), 15),
                    formataCampo(txtGrade4.getText().toUpperCase(), 15),
                    formataCampo(txtGrade5.getText().toUpperCase(), 15),
                    codEmpresa)) {

                dao.excluirRegistro(formataCampo(txtCodItem.getText().toUpperCase(), 15),
                        formataCampo(txtGrade1.getText().toUpperCase(), 15),
                        formataCampo(txtGrade2.getText().toUpperCase(), 15),
                        formataCampo(txtGrade3.getText().toUpperCase(), 15),
                        formataCampo(txtGrade4.getText().toUpperCase(), 15),
                        formataCampo(txtGrade5.getText().toUpperCase(), 15),
                        codEmpresa);

                JOptionPane.showMessageDialog(null, "O item cadastrado foi excluido com Sucesso!");

            } else {

                JOptionPane.showMessageDialog(null, "Não existe item cadastrado com este codigo e grade  \n  favor verificar!");

            }

        } catch (SQLException ex) {
            Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Este metodo consulta um item da tabela alb_estoque_fabrica.
    public void consultar(String codEmpresa) throws ClassNotFoundException, IOException {
        try {

            Estoque dto = new Estoque();
            EstoqueDAO dao = new EstoqueDAO();

            if (dao.consultarRegistro(formataCampo(txtCodItem.getText().toUpperCase(), 15),
                    formataCampo(txtGrade1.getText().toUpperCase(), 15),
                    formataCampo(txtGrade2.getText().toUpperCase(), 15),
                    formataCampo(txtGrade3.getText().toUpperCase(), 15),
                    formataCampo(txtGrade4.getText().toUpperCase(), 15),
                    formataCampo(txtGrade5.getText().toUpperCase(), 15),
                    codEmpresa)) {

                dtm.setRowCount(0);
                itemUnico(codEmpresa);
                retorno = true;

                JOptionPane.showMessageDialog(null, "O item cadastrado foi localizado com Sucesso!");

            } else {

                JOptionPane.showMessageDialog(null, "Não existe item cadastrado com este \n código e grade favor verificar!");
                habBoatao();
                limpaCampos();
                bloqueiaCampos();
                retorno = false;
            }

        } catch (SQLException ex) {
            Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    // Este metodo alterar um item da tabela alb_estoque_fabrica.
    public void alterar(String codEmpresa) throws ClassNotFoundException, IOException {
        try {
            Estoque dto = new Estoque();
            EstoqueDAO dao = new EstoqueDAO();

            int saldo = Integer.parseInt(String.valueOf(tblEstoque.getValueAt(0, 6)));
            int total = saldo + Integer.parseInt(txtQtde.getText());

            dao.alterarRegistro(total,
                    formataCampo(txtCodItem.getText().toUpperCase(), 15),
                    formataCampo(txtGrade1.getText().toUpperCase(), 15),
                    formataCampo(txtGrade2.getText().toUpperCase(), 15),
                    formataCampo(txtGrade3.getText().toUpperCase(), 15),
                    formataCampo(txtGrade4.getText().toUpperCase(), 15),
                    formataCampo(txtGrade5.getText().toUpperCase(), 15),
                    codEmpresa);


            JOptionPane.showMessageDialog(null, "O item cadastrado foi Alterado com sucesso!");

        } catch (SQLException ex) {
            Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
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

    //Deshabilita os botões no momento da escolha da operação
    public void deshabBoatao() {
        btnInserir.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnConsultar.setEnabled(false);
        btnOrdemProducao.setEnabled(true);
        btnCancelar.setEnabled(true);
        btnConfirmar.setEnabled(true);
    }

    //Habilita os botões no momento da confirmação ou cancelamento da operação
    public void habBoatao() {
        btnInserir.setEnabled(true);
        btnExcluir.setEnabled(true);
        btnAlterar.setEnabled(false);
        btnConsultar.setEnabled(true);
        btnOrdemProducao.setEnabled(true);
        btnCancelar.setEnabled(false);
        btnConfirmar.setEnabled(false);
    }

    // Limpa os campos da tela
    public void limpaCampos() {
        txtCodItem.setText("");
        txtGrade1.setText("");
        txtGrade2.setText("");
        txtGrade3.setText("");
        txtGrade4.setText("");
        txtGrade5.setText("");
        txtQtde.setText("");
    }

    // Libera os campos para digitação.
    public void liberaCampos() {
        txtCodItem.setEnabled(true);
        txtGrade1.setEnabled(true);
        txtGrade2.setEnabled(true);
        txtGrade3.setEnabled(true);
        txtGrade4.setEnabled(true);
        txtGrade5.setEnabled(true);
        txtQtde.setEnabled(true);
    }

    // Bloqueia o campos para digitação
    public void bloqueiaCampos() {
        txtCodItem.setEnabled(false);
        txtGrade1.setEnabled(false);
        txtGrade2.setEnabled(false);
        txtGrade3.setEnabled(false);
        txtGrade4.setEnabled(false);
        txtGrade5.setEnabled(false);
        txtQtde.setEnabled(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDados = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCodItem = new javax.swing.JTextField();
        txtGrade1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtGrade2 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtGrade3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtGrade4 = new javax.swing.JTextField();
        txtGrade5 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtQtde = new javax.swing.JTextField();
        pnlControle = new javax.swing.JPanel();
        btnInserir = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnAlterar = new javax.swing.JButton();
        btnOrdemProducao = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        btnConsultar = new javax.swing.JButton();
        pnlDadosEstoque = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEstoque = new javax.swing.JTable();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setTitle("SSUP003 - Estoque Alberflex");

        pnlDados.setBackground(new java.awt.Color(208, 224, 246));
        pnlDados.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        pnlDados.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 0, 9));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Código  Item");
        pnlDados.add(jLabel1);
        jLabel1.setBounds(8, 8, 120, 10);

        txtCodItem.setEnabled(false);
        txtCodItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCodItemKeyPressed(evt);
            }
        });
        pnlDados.add(txtCodItem);
        txtCodItem.setBounds(8, 20, 120, 20);

        txtGrade1.setEnabled(false);
        txtGrade1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade1KeyPressed(evt);
            }
        });
        pnlDados.add(txtGrade1);
        txtGrade1.setBounds(135, 20, 80, 20);

        jLabel2.setFont(new java.awt.Font("Verdana", 0, 9));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Grade 1");
        pnlDados.add(jLabel2);
        jLabel2.setBounds(135, 8, 80, 10);

        txtGrade2.setEnabled(false);
        txtGrade2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade2KeyPressed(evt);
            }
        });
        pnlDados.add(txtGrade2);
        txtGrade2.setBounds(220, 20, 80, 20);

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 9));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Grade 2");
        pnlDados.add(jLabel3);
        jLabel3.setBounds(220, 8, 80, 10);

        txtGrade3.setEnabled(false);
        txtGrade3.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade3KeyPressed(evt);
            }
        });
        pnlDados.add(txtGrade3);
        txtGrade3.setBounds(305, 20, 80, 20);

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 9));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Grade 3");
        pnlDados.add(jLabel4);
        jLabel4.setBounds(305, 8, 80, 10);

        jLabel5.setFont(new java.awt.Font("Verdana", 0, 9));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Grade 4");
        pnlDados.add(jLabel5);
        jLabel5.setBounds(390, 8, 80, 10);

        txtGrade4.setEnabled(false);
        txtGrade4.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade4KeyPressed(evt);
            }
        });
        pnlDados.add(txtGrade4);
        txtGrade4.setBounds(390, 20, 80, 20);

        txtGrade5.setEnabled(false);
        txtGrade5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtGrade5KeyPressed(evt);
            }
        });
        pnlDados.add(txtGrade5);
        txtGrade5.setBounds(475, 20, 80, 20);

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 9));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Grade 5");
        pnlDados.add(jLabel6);
        jLabel6.setBounds(475, 8, 80, 10);

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 9));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Qtde");
        pnlDados.add(jLabel7);
        jLabel7.setBounds(565, 8, 50, 11);

        txtQtde.setFont(new java.awt.Font("Verdana", 0, 10));
        txtQtde.setEnabled(false);
        txtQtde.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtQtdeKeyPressed(evt);
            }
        });
        pnlDados.add(txtQtde);
        txtQtde.setBounds(565, 20, 50, 20);

        pnlControle.setBackground(new java.awt.Color(208, 224, 246));
        pnlControle.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        pnlControle.setLayout(null);

        btnInserir.setBackground(new java.awt.Color(255, 255, 255));
        btnInserir.setFont(new java.awt.Font("Verdana", 0, 10));
        btnInserir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnInserir.setToolTipText("Inserir");
        btnInserir.setContentAreaFilled(false);
        btnInserir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnInserirMouseClicked(evt);
            }
        });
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
        pnlControle.add(btnInserir);
        btnInserir.setBounds(5, 3, 40, 40);

        btnExcluir.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir.setFont(new java.awt.Font("Verdana", 0, 10));
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExcluir.setToolTipText("Excluir");
        btnExcluir.setContentAreaFilled(false);
        btnExcluir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnExcluirMouseClicked(evt);
            }
        });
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
        pnlControle.add(btnExcluir);
        btnExcluir.setBounds(50, 3, 40, 40);

        btnAlterar.setBackground(new java.awt.Color(255, 255, 255));
        btnAlterar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnAlterar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnAlterar.setToolTipText("Alterar");
        btnAlterar.setContentAreaFilled(false);
        btnAlterar.setEnabled(false);
        btnAlterar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnAlterarMouseClicked(evt);
            }
        });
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
        pnlControle.add(btnAlterar);
        btnAlterar.setBounds(95, 3, 40, 40);

        btnOrdemProducao.setBackground(new java.awt.Color(255, 255, 255));
        btnOrdemProducao.setFont(new java.awt.Font("Verdana", 0, 10));
        btnOrdemProducao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4022_32x32.png"))); // NOI18N
        btnOrdemProducao.setToolTipText("Voltar Ordem Producao");
        btnOrdemProducao.setContentAreaFilled(false);
        btnOrdemProducao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdemProducaoActionPerformed(evt);
            }
        });
        btnOrdemProducao.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnOrdemProducaoKeyPressed(evt);
            }
        });
        pnlControle.add(btnOrdemProducao);
        btnOrdemProducao.setBounds(185, 3, 40, 40);

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setToolTipText("Cancelar");
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.setEnabled(false);
        btnCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnCancelarMouseClicked(evt);
            }
        });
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
        pnlControle.add(btnCancelar);
        btnCancelar.setBounds(535, 3, 40, 40);

        btnConfirmar.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirmar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnConfirmar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirmar.setToolTipText("Confirmar");
        btnConfirmar.setContentAreaFilled(false);
        btnConfirmar.setEnabled(false);
        btnConfirmar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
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
        pnlControle.add(btnConfirmar);
        btnConfirmar.setBounds(580, 3, 40, 40);

        btnConsultar.setBackground(new java.awt.Color(255, 255, 255));
        btnConsultar.setFont(new java.awt.Font("Verdana", 0, 10));
        btnConsultar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1408_32x32.png"))); // NOI18N
        btnConsultar.setToolTipText("Consultar");
        btnConsultar.setContentAreaFilled(false);
        btnConsultar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnConsultarMouseClicked(evt);
            }
        });
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        btnConsultar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btnConsultarKeyPressed(evt);
            }
        });
        pnlControle.add(btnConsultar);
        btnConsultar.setBounds(140, 3, 40, 40);

        pnlDadosEstoque.setBackground(new java.awt.Color(208, 224, 246));
        pnlDadosEstoque.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        pnlDadosEstoque.setLayout(null);

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        tblEstoque.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cód. Item", "Grade1", "Grade2", "Grade3", "Grade4", "Grade5", "Saldo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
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
        tblEstoque.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblEstoqueMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblEstoque);

        pnlDadosEstoque.add(jScrollPane1);
        jScrollPane1.setBounds(5, 5, 618, 190);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlControle, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 628, Short.MAX_VALUE)
                    .addComponent(pnlDadosEstoque, javax.swing.GroupLayout.DEFAULT_SIZE, 628, Short.MAX_VALUE)
                    .addComponent(pnlDados, javax.swing.GroupLayout.DEFAULT_SIZE, 628, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlDados, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlControle, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlDadosEstoque, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnOrdemProducaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdemProducaoActionPerformed
        try {
            SMAN022scrOrdemProdutos scr = new SMAN022scrOrdemProdutos();
            scr.setVisible(true);
            getParent().add(scr);
            scr.toFront();
            dispose();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnOrdemProducaoActionPerformed

    private void btnOrdemProducaoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnOrdemProducaoKeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_RIGHT) {
            btnCancelar.requestFocus();
        } else if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_LEFT) {
            btnConsultar.requestFocus();
        } else {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                try {
                    cursorProcessando();
                    SMAN022scrOrdemProdutos scr = new SMAN022scrOrdemProdutos();
                    scr.setVisible(true);
                    getParent().add(scr);
                    scr.toFront();
                    cursorNormal();
                    dispose();
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }

    }//GEN-LAST:event_btnOrdemProducaoKeyPressed

    private void btnInserirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnInserirKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_RIGHT) {
            btnExcluir.requestFocus();
        } else if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_LEFT) {
            btnConfirmar.requestFocus();
        } else {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                cursorProcessando();
                controle = 0;
                liberaCampos();
                deshabBoatao();
                cursorNormal();
            }
        }
    }//GEN-LAST:event_btnInserirKeyPressed

    private void btnExcluirKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnExcluirKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_RIGHT) {
            btnAlterar.requestFocus();
        } else if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_LEFT) {
            btnInserir.requestFocus();
        } else {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                cursorProcessando();
                deshabBoatao();
                controle = 1;
                liberaCampos();
                txtCodItem.requestFocus();
                cursorNormal();
            }
        }
    }//GEN-LAST:event_btnExcluirKeyPressed

    private void btnAlterarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnAlterarKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_RIGHT) {
            btnConsultar.requestFocus();
        } else if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_LEFT) {
            btnExcluir.requestFocus();
        } else {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                cursorProcessando();
                deshabBoatao();
                btnAlterar.setEnabled(false);
                controle = 2;
                txtQtde.setEnabled(true);
                txtQtde.requestFocus();
                cursorNormal();
            }
        }
    }//GEN-LAST:event_btnAlterarKeyPressed

    private void btnCancelarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnCancelarKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_RIGHT) {
            btnConfirmar.requestFocus();
        } else if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_LEFT) {
            btnOrdemProducao.requestFocus();
        } else {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                cursorProcessando();
                if (controle == 3) {
                    try {
                        habBoatao();
                        limpaCampos();
                        bloqueiaCampos();
                        dtm.setRowCount(0);
                        listagem(codEmpresa);
                    } catch (ClassNotFoundException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (IOException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    }
                } else {
                    habBoatao();
                    limpaCampos();
                    bloqueiaCampos();
                }
                cursorNormal();
            }
        }

    }//GEN-LAST:event_btnCancelarKeyPressed

    private void txtCodItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCodItemKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade1.requestFocus();
            txtCodItem.setText(txtCodItem.getText().toUpperCase());
            txtCodItem.setEnabled(false);
        }
    }//GEN-LAST:event_txtCodItemKeyPressed

    private void txtGrade1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade1KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade2.requestFocus();
            txtGrade1.setText(txtGrade1.getText().toUpperCase());
            txtGrade1.setEnabled(false);
        }
    }//GEN-LAST:event_txtGrade1KeyPressed

    private void txtGrade2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade2KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade3.requestFocus();
            txtGrade2.setText(txtGrade2.getText().toUpperCase());
            txtGrade2.setEnabled(false);
        }
    }//GEN-LAST:event_txtGrade2KeyPressed

    private void txtGrade3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade3KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade4.requestFocus();
            txtGrade3.setText(txtGrade3.getText().toUpperCase());
            txtGrade3.setEnabled(false);
        }
    }//GEN-LAST:event_txtGrade3KeyPressed

    private void txtGrade4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade4KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtGrade5.requestFocus();
            txtGrade4.setText(txtGrade4.getText().toUpperCase());
            txtGrade4.setEnabled(false);
        }

    }//GEN-LAST:event_txtGrade4KeyPressed

    private void txtGrade5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtGrade5KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txtQtde.requestFocus();
            txtGrade5.setText(txtGrade5.getText().toUpperCase());
            txtGrade5.setEnabled(false);
        }
    }//GEN-LAST:event_txtGrade5KeyPressed

    private void btnInserirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInserirMouseClicked

        deshabBoatao();
        controle = 0;
        liberaCampos();
        txtCodItem.requestFocus();

    }//GEN-LAST:event_btnInserirMouseClicked

    private void btnInserirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserirActionPerformed

        deshabBoatao();
        controle = 0;
        liberaCampos();
        txtCodItem.requestFocus();

    }//GEN-LAST:event_btnInserirActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed

        JOptionPane.showMessageDialog(null, "Selecione o campo na grade abaixo que vc deseja excluir!");
        deshabBoatao();
        controle = 1;
        //liberaCampos();
        //txtCodItem.requestFocus();
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnExcluirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnExcluirMouseClicked

        deshabBoatao();
        controle = 1;
        liberaCampos();
        txtCodItem.requestFocus();

    }//GEN-LAST:event_btnExcluirMouseClicked

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed

        deshabBoatao();
        controle = 3;
        txtCodItem.requestFocus();
        liberaCampos();
        txtQtde.setEnabled(false);
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnConsultarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnConsultarKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            deshabBoatao();
            controle = 3;
            txtCodItem.requestFocus();
            liberaCampos();
            txtQtde.setEnabled(false);
        }
    }//GEN-LAST:event_btnConsultarKeyPressed

    private void btnConsultarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnConsultarMouseClicked

        deshabBoatao();
        controle = 3;
        txtCodItem.requestFocus();
        liberaCampos();
        txtQtde.setEnabled(false);

    }//GEN-LAST:event_btnConsultarMouseClicked

    private void btnAlterarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarActionPerformed

        deshabBoatao();
        btnAlterar.setEnabled(false);
        controle = 2;
        txtQtde.setEnabled(true);
        txtQtde.requestFocus();

    }//GEN-LAST:event_btnAlterarActionPerformed

    private void btnAlterarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAlterarMouseClicked
    }//GEN-LAST:event_btnAlterarMouseClicked

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        if (controle == 3) {
            try {
                habBoatao();
                limpaCampos();
                bloqueiaCampos();
                dtm.setRowCount(0);
                listagem(codEmpresa);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            habBoatao();
            limpaCampos();
            bloqueiaCampos();
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCancelarMouseClicked
        if (controle == 3) {
            try {
                habBoatao();
                limpaCampos();
                bloqueiaCampos();
                dtm.setRowCount(0);
                listagem(codEmpresa);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
            } catch (IOException ex) {
                Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            habBoatao();
            limpaCampos();
            bloqueiaCampos();
        }
    }//GEN-LAST:event_btnCancelarMouseClicked

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        switch (controle) {
            case 0:
                try {
                    cursorProcessando();
                    inserir(codEmpresa);
                    habBoatao();
                    dtm.setRowCount(0);
                    listagem(codEmpresa);
                    limpaCampos();
                    btnCancelar.setEnabled(false);
                    btnConfirmar.setEnabled(false);
                    cursorNormal();
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                }
                break;
            case 1:
                try {
                    cursorProcessando();
                    excluir(codEmpresa);
                    habBoatao();
                    dtm.setRowCount(0);
                    listagem(codEmpresa);
                    limpaCampos();
                    btnCancelar.setEnabled(false);
                    btnConfirmar.setEnabled(false);
                    cursorNormal();
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                }
                break;
            case 2:
                try {
                    cursorProcessando();
                    alterar(codEmpresa);
                    habBoatao();
                    dtm.setRowCount(0);
                    listagem(codEmpresa);
                    cursorNormal();
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                }
                break;
            case 3:
                try {
                    cursorProcessando();
                    consultar(codEmpresa);
                    btnConfirmar.setEnabled(false);
                    //retorno=true ? btnAlterar.setEnabled(true) : btnAlterar.setEnabled(false);
                    if (retorno) {
                        btnAlterar.setEnabled(true);
                    } else {
                        btnAlterar.setEnabled(false);
                    }
                    cursorNormal();
                } catch (ClassNotFoundException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                } catch (IOException ex) {
                    Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                }
                break;
        }

    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnConfirmarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnConfirmarKeyPressed
        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            switch (controle) {
                case 0:
                    try {
                        cursorProcessando();
                        inserir(codEmpresa);
                        habBoatao();
                        dtm.setRowCount(0);
                        listagem(codEmpresa);
                        limpaCampos();
                        btnCancelar.setEnabled(false);
                        btnConfirmar.setEnabled(false);
                        cursorNormal();
                    } catch (ClassNotFoundException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (IOException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    break;
                case 1:
                    try {
                        cursorProcessando();
                        excluir(codEmpresa);
                        habBoatao();
                        dtm.setRowCount(0);
                        listagem(codEmpresa);
                        limpaCampos();
                        btnCancelar.setEnabled(false);
                        btnConfirmar.setEnabled(false);
                        cursorNormal();
                    } catch (ClassNotFoundException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (IOException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    break;
                case 2:
                    try {
                        cursorProcessando();
                        alterar(codEmpresa);
                        habBoatao();
                        dtm.setRowCount(0);
                        listagem(codEmpresa);
                        cursorNormal();
                    } catch (ClassNotFoundException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (IOException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    break;
                case 3:
                    try {
                        cursorProcessando();
                        consultar(codEmpresa);
                        btnAlterar.setEnabled(true);
                        btnConfirmar.setEnabled(false);
                        cursorNormal();
                    } catch (ClassNotFoundException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    } catch (IOException ex) {
                        Logger.getLogger(SSUP003scrEstoqueAlberflex.class.getName()).log(Level.SEVERE, null, ex);
                    }
                    break;
            }
        }
    }//GEN-LAST:event_btnConfirmarKeyPressed

    private void txtQtdeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtQtdeKeyPressed

        if (controle == 3) {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                btnConfirmar.requestFocus();
                txtQtde.setText(txtQtde.getText().toUpperCase());
                txtQtde.setEnabled(false);
            }
        } else {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                btnConfirmar.requestFocus();
                txtQtde.setText(txtQtde.getText().toUpperCase());
                txtQtde.setEnabled(false);
            }
        }
    }//GEN-LAST:event_txtQtdeKeyPressed

    private void tblEstoqueMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblEstoqueMouseClicked

        switch (controle) {
            case 1:
                txtCodItem.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 0)));
                txtGrade1.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 1)));
                txtGrade2.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 2)));
                txtGrade3.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 3)));
                txtGrade4.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 4)));
                txtGrade5.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 5)));
                txtQtde.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 6)));
                break;
            case 2:
                txtCodItem.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 0)));
                txtGrade1.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 1)));
                txtGrade2.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 2)));
                txtGrade3.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 3)));
                txtGrade4.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 4)));
                txtGrade5.setText(String.valueOf(tblEstoque.getValueAt(tblEstoque.getSelectedRow(), 5)));
                break;

        }

    }//GEN-LAST:event_tblEstoqueMouseClicked
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnInserir;
    private javax.swing.JButton btnOrdemProducao;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pnlControle;
    private javax.swing.JPanel pnlDados;
    private javax.swing.JPanel pnlDadosEstoque;
    private javax.swing.JTable tblEstoque;
    private javax.swing.JTextField txtCodItem;
    private javax.swing.JTextField txtGrade1;
    private javax.swing.JTextField txtGrade2;
    private javax.swing.JTextField txtGrade3;
    private javax.swing.JTextField txtGrade4;
    private javax.swing.JTextField txtGrade5;
    private javax.swing.JTextField txtQtde;
    // End of variables declaration//GEN-END:variables
}
