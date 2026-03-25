/*
 * scrApontamentoProdução
 *
 * Nesta tela sera verificado se o Item esta inativo.
 * Também podera ser incluido item inatico e alterar algum existente.
 */
package Screen.Manufatura;

import API.sysVariaveis;
import br.com.alberflex.model.dao.ItensAutorizadoDAO;
import br.com.alberflex.model.dao.ItensInativoDAO;
import br.com.alberflex.model.dto.ItensAutorizado;
import br.com.alberflex.model.dto.ItensInativo;
import br.com.alberflex.util.Data;
import java.awt.Color;
import java.awt.Cursor;
import java.sql.Date;
import java.util.ArrayList;
import java.util.LinkedList;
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
public class SMAN024scrItensAutorizado extends javax.swing.JInternalFrame {

    List<ItensAutorizado> listaCliente = new LinkedList<ItensAutorizado>();
    DefaultTableModel dtm;
    TableColumnModel modeloDaColuna;
    DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
    DefaultTableCellRenderer esquerdo = new DefaultTableCellRenderer();
    //private List textoImpressao = new ArrayList();
    //private List itens = new ArrayList();
    private int resposta;
    private boolean ok = false;
    private String formatar = "dd/MM/yyyy";
    private Data datValidade = new Data();
    private String codEmpresa = (new sysVariaveis()).getCodEmpresa();

    public SMAN024scrItensAutorizado() {
        initComponents();
        dtm = (DefaultTableModel) tabelaItensAutorizado.getModel();
        tabelaItensAutorizado.getTableHeader().setBackground(new Color(208, 224, 246));
        tabelaItensAutorizado.setBackground(Color.white);
        Atualizar(codEmpresa);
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
    private void Atualizar(String codEmpresa) {

        try {

            ItensAutorizado dto = new ItensAutorizado();
            ItensAutorizadoDAO dao = new ItensAutorizadoDAO();

            // Define largura das colunas
            modeloDaColuna = tabelaItensAutorizado.getColumnModel();
            modeloDaColuna.getColumn(0).setMaxWidth(90);
            modeloDaColuna.getColumn(1).setMaxWidth(50);
            modeloDaColuna.getColumn(2).setMaxWidth(50);
            modeloDaColuna.getColumn(3).setMaxWidth(50);
            modeloDaColuna.getColumn(4).setMaxWidth(50);
            modeloDaColuna.getColumn(5).setMaxWidth(50);
            modeloDaColuna.getColumn(6).setMaxWidth(80);
            modeloDaColuna.getColumn(7).setMaxWidth(200);
            modeloDaColuna.getColumn(8).setMaxWidth(60);
            modeloDaColuna.getColumn(9).setMaxWidth(55);
            modeloDaColuna.getColumn(10).setMaxWidth(1);

            centro.setHorizontalAlignment(SwingConstants.CENTER);
            esquerdo.setHorizontalAlignment(SwingConstants.LEFT);
            tabelaItensAutorizado.getColumnModel().getColumn(0).setCellRenderer(centro);
            tabelaItensAutorizado.getColumnModel().getColumn(1).setCellRenderer(centro);
            tabelaItensAutorizado.getColumnModel().getColumn(2).setCellRenderer(centro);
            tabelaItensAutorizado.getColumnModel().getColumn(3).setCellRenderer(centro);
            tabelaItensAutorizado.getColumnModel().getColumn(4).setCellRenderer(centro);
            tabelaItensAutorizado.getColumnModel().getColumn(5).setCellRenderer(centro);
            tabelaItensAutorizado.getColumnModel().getColumn(6).setCellRenderer(esquerdo);
            tabelaItensAutorizado.getColumnModel().getColumn(7).setCellRenderer(centro);
            tabelaItensAutorizado.getColumnModel().getColumn(8).setCellRenderer(centro);
            tabelaItensAutorizado.getColumnModel().getColumn(9).setCellRenderer(esquerdo);
            tabelaItensAutorizado.getColumnModel().getColumn(10).setCellRenderer(esquerdo);

            List<ItensAutorizado> itensAtorizado = new ArrayList<ItensAutorizado>();

            itensAtorizado = dao.getRecuperar(codEmpresa);

            for (int i = 0; i < itensAtorizado.size(); i++) {
                dto = itensAtorizado.get(i);
                dtm.addRow(new Object[]{dto.getCod_item().trim(), dto.getCod_grade_1().trim(), dto.getCod_grade_2().trim(), dto.getCod_grade_3().trim(), dto.getCod_grade_4().trim(), dto.getCod_grade_5().trim(), datValidade.toString((Date) dto.getDat_validade(), formatar), dto.getNom_cliente().trim(), dto.getQtd_autorizada(), dto.getQtd_utilizada(), dto.getCod_cliente()});
            }

            txbCodItem.requestFocus();

        } catch (Exception e) {
            e.printStackTrace();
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
        cbxCodCliente.setEnabled(false);
        txbCliente.setEnabled(false);
        txbQtdAutorizada.setEnabled(false);
        txbQtdUtilizada.setEnabled(false);
        txbTotal.setEnabled(false);
        tfDatValidade.setEnabled(false);
        btnLocalizar.setEnabled(false);

    }

    // Função para desabilitar o botao.
    private void botaoDesabilita() {

        btnInserir.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnAlterar.setEnabled(false);
        btnLimpar.setEnabled(false);
        btnVoltar.setEnabled(false);

    }

    // Função para desabilitar o botao.
    private void botaoHabilita() {

        btnInserir.setEnabled(true);
        btnExcluir.setEnabled(true);
        btnAlterar.setEnabled(true);
        btnLimpar.setEnabled(true);
        btnVoltar.setEnabled(true);

    }

    // Função para desabilitar campos de texto.
    private void camposHabilita() {

        txbCodItem.setEnabled(true);
        txbGrade1.setEnabled(true);
        txbGrade2.setEnabled(true);
        txbGrade3.setEnabled(true);
        txbGrade4.setEnabled(true);
        txbGrade5.setEnabled(true);
        cbxCodCliente.setEnabled(true);
        txbCliente.setEnabled(true);
        txbQtdAutorizada.setEnabled(true);
        txbQtdUtilizada.setEnabled(true);
        txbTotal.setEnabled(true);
        tfDatValidade.setEnabled(true);
        btnLocalizar.setEnabled(true);

    }

    // Função para limpaos campos de texto
    private void limparCampos() {

        txbCodItem.setText("");
        txbGrade1.setText("");
        txbGrade2.setText("");
        txbGrade3.setText("");
        txbGrade4.setText("");
        txbGrade5.setText("");
        txbCliente.setText("");
        cbxCodCliente.removeAllItems();
        txbQtdAutorizada.setText("");
        txbQtdUtilizada.setText("");
        txbTotal.setText("");
        tfDatValidade.setValue("");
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

            //Verificar se as caixas de textos estão vazias
            if (txbCodItem.getText().equals("")) {
                txbCodItem.setText("");
            } else {
                txbCodItem.getText().toUpperCase();
            }

            if (txbGrade1.getText().equals("")) {
                txbGrade1.setText("");
            } else {
                txbGrade1.getText().toUpperCase();
            }

            if (txbGrade2.getText().equals("")) {
                txbGrade2.setText("");
            } else {
                txbGrade2.getText().toUpperCase();
            }

            if (txbGrade3.getText().equals("")) {
                txbGrade3.setText("");
            } else {
                txbGrade3.getText().toUpperCase();
            }

            if (txbGrade4.getText().equals("")) {
                txbGrade4.setText("");
            } else {
                txbGrade4.getText().toUpperCase();
            }

            if (txbGrade5.getText().equals("")) {
                txbGrade5.setText("");
            } else {
                txbGrade5.getText().toUpperCase();
            }

            if (tfDatValidade.getText().equals("  /  /    ")) {
                tfDatValidade.setValue("");
            } else {
                tfDatValidade.getText();
            }

            if (txbQtdAutorizada.getText().equals("")) {
                txbQtdAutorizada.setText("");
            } else {
                txbQtdAutorizada.getText();
            }

            ItensInativo inativodto = new ItensInativo();
            ItensInativoDAO inativodao = new ItensInativoDAO();
            ItensAutorizado dto = new ItensAutorizado();
            ItensAutorizadoDAO dao = new ItensAutorizadoDAO();

            if (!inativodao.isVerificarItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), codEmpresa)) {
                JOptionPane.showMessageDialog(null, "Não existe nenhum item com este codigo que esteja Inativo favor verificar!");
            }

            if (dao.isVerificarItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), (String) cbxCodCliente.getSelectedItem(), codEmpresa)) {
                JOptionPane.showMessageDialog(null, "Ja possui item Autorizado com este codigo favor verificar!");
            } else {
                dao.setInserirItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), Integer.parseInt(txbQtdAutorizada.getText()), listaCliente.get(cbxCodCliente.getSelectedIndex()).getCod_cliente(), datValidade.toSQLDate(tfDatValidade.getText(), formatar), codEmpresa);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Função para atualizar do itens na tabela
    private void alterarItens() {

        try {

            ItensAutorizado dto = new ItensAutorizado();
            ItensAutorizadoDAO dao = new ItensAutorizadoDAO();

            if (dao.isVerificarItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), (String) cbxCodCliente.getSelectedItem(), codEmpresa)) {
                dao.setAtualizaItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), datValidade.toSQLDate(tfDatValidade.getText(), formatar), Integer.parseInt(txbQtdAutorizada.getText()), Integer.parseInt(txbQtdUtilizada.getText()), (String) cbxCodCliente.getSelectedItem(), codEmpresa);
            } else {
                JOptionPane.showMessageDialog(null, "Favor verificar se foi digitado a Qtde Autorizado e a Data corretamente!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Função para Excluiro item da tabela.
    private void excluirItens() {

        try {

            ItensAutorizado dto = new ItensAutorizado();
            ItensAutorizadoDAO dao = new ItensAutorizadoDAO();

            if (dao.isVerificarItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), (String) cbxCodCliente.getSelectedItem(), codEmpresa)) {
                dao.setExcluirItem(formataCampo(txbCodItem.getText().toUpperCase(), 15), formataCampo(txbGrade1.getText().toUpperCase(), 15), formataCampo(txbGrade2.getText().toUpperCase(), 15), formataCampo(txbGrade3.getText().toUpperCase(), 15), formataCampo(txbGrade4.getText().toUpperCase(), 15), formataCampo(txbGrade5.getText().toUpperCase(), 15), Integer.parseInt(txbQtdAutorizada.getText()), Integer.parseInt(txbQtdUtilizada.getText()), (String) cbxCodCliente.getSelectedItem(), codEmpresa);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpBuscar = new javax.swing.JPanel();
        btnVoltar = new javax.swing.JButton();
        btnLimpar = new javax.swing.JButton();
        btnInserir = new javax.swing.JButton();
        btnAlterar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnConfirma = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelaItensAutorizado = new javax.swing.JTable();
        pnlVerificar = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txbCodItem = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        javax.swing.text.MaskFormatter maskDatValida = null;
        try {
            maskDatValida = new javax.swing.text.MaskFormatter("##/##/####");
            maskDatValida.setPlaceholderCharacter(' ');
        } catch (java.text.ParseException exc) {}
        tfDatValidade = new javax.swing.JFormattedTextField(maskDatValida);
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
        txbTotal = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txbQtdUtilizada = new javax.swing.JTextField();
        txbQtdAutorizada = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txbCliente = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        cbxCodCliente = new javax.swing.JComboBox();
        btnLocalizar = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setClosable(true);
        setResizable(true);
        setTitle("SMAN024 - Itens Autorizados"); // NOI18N
        setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        jpBuscar.setBackground(new java.awt.Color(208, 224, 246));
        jpBuscar.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jpBuscar.setLayout(null);

        btnVoltar.setBackground(new java.awt.Color(255, 255, 255));
        btnVoltar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnVoltar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4022_32x32.png"))); // NOI18N
        btnVoltar.setToolTipText("Voltar Itens Inativo"); // NOI18N
        btnVoltar.setContentAreaFilled(false);
        btnVoltar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVoltarActionPerformed(evt);
            }
        });
        jpBuscar.add(btnVoltar);
        btnVoltar.setBounds(210, 3, 40, 40);

        btnLimpar.setBackground(new java.awt.Color(255, 255, 255));
        btnLimpar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnLimpar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8437_32x32.png"))); // NOI18N
        btnLimpar.setToolTipText("Limpar"); // NOI18N
        btnLimpar.setContentAreaFilled(false);
        btnLimpar.setRequestFocusEnabled(false);
        btnLimpar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimparActionPerformed(evt);
            }
        });
        jpBuscar.add(btnLimpar);
        btnLimpar.setBounds(10, 3, 40, 40);

        btnInserir.setBackground(new java.awt.Color(255, 255, 255));
        btnInserir.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnInserir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1588_32x32.png"))); // NOI18N
        btnInserir.setToolTipText("Inserir"); // NOI18N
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
        jpBuscar.add(btnInserir);
        btnInserir.setBounds(60, 3, 40, 40);

        btnAlterar.setBackground(new java.awt.Color(255, 255, 255));
        btnAlterar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnAlterar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/1957_32x32.png"))); // NOI18N
        btnAlterar.setToolTipText("Alterar"); // NOI18N
        btnAlterar.setContentAreaFilled(false);
        btnAlterar.setInheritsPopupMenu(true);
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
        jpBuscar.add(btnAlterar);
        btnAlterar.setBounds(160, 3, 40, 40);

        btnExcluir.setBackground(new java.awt.Color(255, 255, 255));
        btnExcluir.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnExcluir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/2188_32x32.png"))); // NOI18N
        btnExcluir.setToolTipText("Excluir"); // NOI18N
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
        jpBuscar.add(btnExcluir);
        btnExcluir.setBounds(110, 3, 40, 40);

        btnCancelar.setBackground(new java.awt.Color(255, 255, 255));
        btnCancelar.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7694_32x32.png"))); // NOI18N
        btnCancelar.setToolTipText("Cancelar"); // NOI18N
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jpBuscar.add(btnCancelar);
        btnCancelar.setBounds(565, 3, 40, 40);

        btnConfirma.setBackground(new java.awt.Color(255, 255, 255));
        btnConfirma.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        btnConfirma.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/7881_32x32.png"))); // NOI18N
        btnConfirma.setToolTipText("Confirmar"); // NOI18N
        btnConfirma.setContentAreaFilled(false);
        btnConfirma.setMaximumSize(new java.awt.Dimension(81, 23));
        btnConfirma.setMinimumSize(new java.awt.Dimension(81, 23));
        btnConfirma.setPreferredSize(new java.awt.Dimension(81, 23));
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
        jpBuscar.add(btnConfirma);
        btnConfirma.setBounds(615, 3, 40, 40);

        jPanel1.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(208, 224, 246));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jPanel2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jPanel2.setLayout(null);

        jScrollPane1.setAutoscrolls(true);
        jScrollPane1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jScrollPane1.setOpaque(false);

        tabelaItensAutorizado.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tabelaItensAutorizado.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cod. Item", "Grade1", "Grade2", "Grade3", "Grade4", "Grade5", "Dat. Validade", "Cliente", "Autorizada", " Utilizada", "Cod.Cliente"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabelaItensAutorizado.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tabelaItensAutorizado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelaItensAutorizadoMouseClicked(evt);
            }
        });
        tabelaItensAutorizado.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tabelaItensAutorizadoKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tabelaItensAutorizadoKeyReleased(evt);
            }
        });
        jScrollPane1.setViewportView(tabelaItensAutorizado);

        jPanel2.add(jScrollPane1);
        jScrollPane1.setBounds(5, 5, 650, 220);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 0, 660, 230);

        pnlVerificar.setBackground(new java.awt.Color(208, 224, 246));
        pnlVerificar.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        pnlVerificar.setLayout(null);

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Código do Item"); // NOI18N
        pnlVerificar.add(jLabel6);
        jLabel6.setBounds(10, 10, 100, 10);

        txbCodItem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txbCodItem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txbCodItemKeyPressed(evt);
            }
        });
        pnlVerificar.add(txbCodItem);
        txbCodItem.setBounds(10, 23, 100, 20);

        jLabel9.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Dat. Validade"); // NOI18N
        pnlVerificar.add(jLabel9);
        jLabel9.setBounds(570, 10, 80, 10);

        tfDatValidade.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        tfDatValidade.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfDatValidadeKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tfDatValidadeKeyTyped(evt);
            }
        });
        pnlVerificar.add(tfDatValidade);
        tfDatValidade.setBounds(570, 23, 80, 20);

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
        txbGrade1.setBounds(120, 23, 80, 20);

        jLabel7.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Grade 01:"); // NOI18N
        pnlVerificar.add(jLabel7);
        jLabel7.setBounds(120, 10, 80, 10);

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
        txbGrade2.setBounds(210, 23, 80, 20);

        jLabel8.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Grade 02"); // NOI18N
        pnlVerificar.add(jLabel8);
        jLabel8.setBounds(210, 10, 80, 10);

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
        txbGrade3.setBounds(300, 23, 80, 20);

        jLabel10.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Grade 03:"); // NOI18N
        pnlVerificar.add(jLabel10);
        jLabel10.setBounds(300, 10, 80, 10);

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
        txbGrade4.setBounds(390, 23, 80, 20);

        jLabel11.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Grade 04:"); // NOI18N
        pnlVerificar.add(jLabel11);
        jLabel11.setBounds(390, 10, 80, 10);

        jLabel12.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Grade 05:"); // NOI18N
        pnlVerificar.add(jLabel12);
        jLabel12.setBounds(480, 10, 80, 10);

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
        txbGrade5.setBounds(480, 23, 80, 20);

        txbTotal.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txbTotal.setOpaque(false);
        pnlVerificar.add(txbTotal);
        txbTotal.setBounds(150, 100, 40, 20);

        jLabel13.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("Total"); // NOI18N
        pnlVerificar.add(jLabel13);
        jLabel13.setBounds(140, 90, 50, 10);

        jLabel14.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("Qtd. Util."); // NOI18N
        pnlVerificar.add(jLabel14);
        jLabel14.setBounds(80, 90, 50, 10);

        txbQtdUtilizada.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        txbQtdUtilizada.setOpaque(false);
        pnlVerificar.add(txbQtdUtilizada);
        txbQtdUtilizada.setBounds(80, 100, 50, 20);

        txbQtdAutorizada.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlVerificar.add(txbQtdAutorizada);
        txbQtdAutorizada.setBounds(10, 100, 60, 20);

        jLabel15.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("Qtd. Auto."); // NOI18N
        pnlVerificar.add(jLabel15);
        jLabel15.setBounds(10, 90, 57, 10);

        txbCliente.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        pnlVerificar.add(txbCliente);
        txbCliente.setBounds(10, 63, 190, 20);

        jLabel16.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel16.setText("Cód. Cliente"); // NOI18N
        pnlVerificar.add(jLabel16);
        jLabel16.setBounds(230, 50, 70, 10);

        jLabel17.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel17.setText("Cliente"); // NOI18N
        pnlVerificar.add(jLabel17);
        jLabel17.setBounds(10, 50, 70, 10);

        cbxCodCliente.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        cbxCodCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxCodClienteActionPerformed(evt);
            }
        });
        cbxCodCliente.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cbxCodClienteKeyPressed(evt);
            }
        });
        pnlVerificar.add(cbxCodCliente);
        cbxCodCliente.setBounds(230, 63, 420, 20);

        btnLocalizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnLocalizar.setContentAreaFilled(false);
        btnLocalizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLocalizarActionPerformed(evt);
            }
        });
        pnlVerificar.add(btnLocalizar);
        btnLocalizar.setBounds(200, 65, 20, 20);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlVerificar, javax.swing.GroupLayout.PREFERRED_SIZE, 661, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jpBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlVerificar, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jpBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txbCodItemKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbCodItemKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbCodItem.setText(txbCodItem.getText().toUpperCase());
            txbCodItem.getText().toUpperCase();
            txbGrade1.requestFocus();
        }

}//GEN-LAST:event_txbCodItemKeyPressed

    private void btnAlterarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btnAlterarKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            resposta = 2;
            ok = true;
            camposDesabilita();
            botaoDesabilita();
            tfDatValidade.setEnabled(true);
            tfDatValidade.requestFocus(true);
            tfDatValidade.setValue("");
            txbQtdAutorizada.setEnabled(true);
            txbTotal.setText("");
            txbQtdAutorizada.setText("");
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
        tfDatValidade.setEnabled(true);
        tfDatValidade.requestFocus(true);
        tfDatValidade.setValue("");
        txbQtdAutorizada.setEnabled(true);
        txbTotal.setText("");
        txbQtdAutorizada.setText("");
        btnCancelar.setEnabled(true);
        btnConfirma.setEnabled(true);
        btnLimpar.setEnabled(true);

}//GEN-LAST:event_btnAlterarActionPerformed

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed

        SMAN023scrItensInativo voltar = new SMAN023scrItensInativo();
        voltar.setVisible(true);
        getParent().add(voltar);
        voltar.toFront();
        dispose();

}//GEN-LAST:event_btnVoltarActionPerformed

    private void btnInserirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInserirActionPerformed

        resposta = 0;
        botaoDesabilita();
        limparCampos();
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

    private void txbGrade2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade2KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbGrade3.requestFocus();
            txbGrade2.setText(txbGrade2.getText().toUpperCase());
        }

}//GEN-LAST:event_txbGrade2KeyPressed

    private void txbGrade3KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade3KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbGrade4.requestFocus();
            txbGrade3.setText(txbGrade3.getText().toUpperCase());
        }

}//GEN-LAST:event_txbGrade3KeyPressed

    private void txbGrade4KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade4KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbGrade5.requestFocus();
            txbGrade4.setText(txbGrade4.getText().toUpperCase());
        }

}//GEN-LAST:event_txbGrade4KeyPressed

    private void txbGrade5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade5KeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            tfDatValidade.requestFocus();
            txbGrade5.setText(txbGrade5.getText().toUpperCase());

        }

}//GEN-LAST:event_txbGrade5KeyPressed

    private void btnLimparActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimparActionPerformed

        limparCampos();
        camposDesabilita();
        botaoHabilita();
        btnAlterar.setEnabled(false);
        btnExcluir.setEnabled(false);
        btnCancelar.setEnabled(false);
        btnConfirma.setEnabled(false);

}//GEN-LAST:event_btnLimparActionPerformed

    private void tfDatValidadeKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfDatValidadeKeyPressed

        if (ok) {
            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                if (resposta == 2) {
                    tfDatValidade.setEnabled(false);
                    txbQtdAutorizada.requestFocus(true);
                }
            }
        } else {

            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
                cbxCodCliente.requestFocus();
                tfDatValidade.setEnabled(false);
            }

        }

    }//GEN-LAST:event_tfDatValidadeKeyPressed

    private void tabelaItensAutorizadoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelaItensAutorizadoMouseClicked

        try {
            limparCampos();
            txbCodItem.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 0).toString().trim());
            txbGrade1.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 1).toString().trim());
            txbGrade2.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 2).toString().trim());
            txbGrade3.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 3).toString().trim());
            txbGrade4.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 4).toString().trim());
            txbGrade5.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 5).toString().trim());
            tfDatValidade.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 6).toString().trim());
            cbxCodCliente.addItem((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 10).toString().trim());
            txbCliente.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 7).toString().trim());
            txbQtdAutorizada.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 8).toString().trim());
            txbQtdUtilizada.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 9).toString().trim());
            txbTotal.setText(Integer.toString(Integer.parseInt(txbQtdAutorizada.getText()) - Integer.parseInt(txbQtdUtilizada.getText())));

            camposDesabilita();

            btnAlterar.setEnabled(true);
            btnExcluir.setEnabled(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
}//GEN-LAST:event_tabelaItensAutorizadoMouseClicked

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
            txbCodItem.requestFocus();
            btnCancelar.setEnabled(true);
            btnConfirma.setEnabled(true);
            btnLimpar.setEnabled(true);
            camposHabilita();
        }
    }//GEN-LAST:event_btnInserirKeyPressed

    private void cbxCodClienteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cbxCodClienteKeyPressed

        if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
            txbQtdAutorizada.requestFocus();
            cbxCodCliente.setEnabled(false);
            txbCliente.setEnabled(false);
        }

    }//GEN-LAST:event_cbxCodClienteKeyPressed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed

        camposDesabilita();
        botaoHabilita();
        limparCampos();
        btnExcluir.setEnabled(false);
        btnAlterar.setEnabled(false);
        btnConfirma.setEnabled(false);
        btnCancelar.setEnabled(false);
        dtm.setRowCount(0);
        Atualizar(codEmpresa);

    }//GEN-LAST:event_btnCancelarActionPerformed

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
                listaCliente.clear();
                limparCampos();
                camposDesabilita();
                dtm.setRowCount(0);
                Atualizar(codEmpresa);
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
                Atualizar(codEmpresa);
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
                Atualizar(codEmpresa);
                cursorNormal();
                break;
        }
    }//GEN-LAST:event_btnConfirmaActionPerformed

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
                    Atualizar(codEmpresa);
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
                    Atualizar(codEmpresa);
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
            }
        }

    }//GEN-LAST:event_btnConfirmaKeyPressed

    private void tabelaItensAutorizadoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaItensAutorizadoKeyPressed

        try {

            limparCampos();
            txbCodItem.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 0).toString().trim());
            txbGrade1.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 1).toString().trim());
            txbGrade2.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 2).toString().trim());
            txbGrade3.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 3).toString().trim());
            txbGrade4.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 4).toString().trim());
            txbGrade5.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 5).toString().trim());
            tfDatValidade.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 6).toString().trim());
            cbxCodCliente.addItem((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 10).toString().trim());
            txbCliente.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 7).toString().trim());
            txbQtdAutorizada.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 8).toString().trim());
            txbQtdUtilizada.setText((String) tabelaItensAutorizado.getValueAt(tabelaItensAutorizado.getSelectedRow(), 9).toString().trim());
            txbTotal.setText(Integer.toString(Integer.parseInt(txbQtdAutorizada.getText()) - Integer.parseInt(txbQtdUtilizada.getText())));

            camposDesabilita();

            btnAlterar.setEnabled(true);
            btnExcluir.setEnabled(true);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }//GEN-LAST:event_tabelaItensAutorizadoKeyPressed

    private void btnLocalizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLocalizarActionPerformed
        try {

            ItensAutorizado dto = new ItensAutorizado();
            ItensAutorizadoDAO dao = new ItensAutorizadoDAO();

            List<ItensAutorizado> codCliente = new ArrayList<ItensAutorizado>();

            codCliente = dao.getRecuperarCodCliente("%" + txbCliente.getText().toUpperCase() + "%");

            txbCliente.setText("");
            txbCliente.setText(codCliente.get(1).getNom_cliente().toString());

            listaCliente.clear();
            for (int i = 0; i < codCliente.size(); i++) {
                dto = codCliente.get(i);
                listaCliente.add(dto);
                cbxCodCliente.addItem(dto.getNom_cliente() + " - " + dto.getCod_cliente());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnLocalizarActionPerformed

    private void txbGrade1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade1KeyTyped
        txbCodItem.setText(txbCodItem.getText().toUpperCase());
    }//GEN-LAST:event_txbGrade1KeyTyped

    private void txbGrade2KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade2KeyTyped
        txbGrade1.setText(txbGrade1.getText().toUpperCase());
    }//GEN-LAST:event_txbGrade2KeyTyped

    private void txbGrade3KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade3KeyTyped
        txbGrade2.setText(txbGrade2.getText().toUpperCase());
    }//GEN-LAST:event_txbGrade3KeyTyped

    private void txbGrade4KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade4KeyTyped
        txbGrade3.setText(txbGrade3.getText().toUpperCase());
    }//GEN-LAST:event_txbGrade4KeyTyped

    private void txbGrade5KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txbGrade5KeyTyped
        txbGrade4.setText(txbGrade4.getText().toUpperCase());
    }//GEN-LAST:event_txbGrade5KeyTyped

    private void tfDatValidadeKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfDatValidadeKeyTyped
        txbGrade5.setText(txbGrade5.getText().toUpperCase());
    }//GEN-LAST:event_tfDatValidadeKeyTyped

    private void cbxCodClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxCodClienteActionPerformed
        // TODO add your handling code here:
        if (listaCliente.size() > 0) {
            txbCliente.setText(listaCliente.get(cbxCodCliente.getSelectedIndex()).getNom_cliente());
        }
    }//GEN-LAST:event_cbxCodClienteActionPerformed

    private void tabelaItensAutorizadoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tabelaItensAutorizadoKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tabelaItensAutorizadoKeyReleased
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAlterar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirma;
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnInserir;
    private javax.swing.JButton btnLimpar;
    private javax.swing.JButton btnLocalizar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox cbxCodCliente;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel jpBuscar;
    private javax.swing.JPanel pnlVerificar;
    private javax.swing.JTable tabelaItensAutorizado;
    private javax.swing.JFormattedTextField tfDatValidade;
    private javax.swing.JTextField txbCliente;
    private javax.swing.JTextField txbCodItem;
    private javax.swing.JTextField txbGrade1;
    private javax.swing.JTextField txbGrade2;
    private javax.swing.JTextField txbGrade3;
    private javax.swing.JTextField txbGrade4;
    private javax.swing.JTextField txbGrade5;
    private javax.swing.JTextField txbQtdAutorizada;
    private javax.swing.JTextField txbQtdUtilizada;
    private javax.swing.JTextField txbTotal;
    // End of variables declaration//GEN-END:variables
}
