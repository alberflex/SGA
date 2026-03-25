package Screen.SegurancaTrabalho;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AlbControleAcessoDAO;
import br.com.alberflex.model.dto.AlbControleAcessoDTO;
import com.itextpdf.text.Chunk;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Color;
import java.awt.Component;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

/* @author gustavo.maia */
public class RCBM002srcListagemAcesso extends javax.swing.JFrame {

    private RCBM001srcFormularioAcesso formularioAcesso;
    private RCBM002srcListagemAcesso listagemAcessoInstancia;

    String[] colunas = {
        "Identificador",
        "Data Entrada",
        "Hora Entrada",
        "Data Saída",
        "Hora Saída",
        "Nome Visitante",
        "CPF",
        "Empresa",
        "Número cartão",
        "Placa",
        "Destino",
        "Nome Responsável",};

    DefaultTableModel modeloTabela = new DefaultTableModel(colunas, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public RCBM002srcListagemAcesso() throws ParseException {
        initComponents();
        setLocationRelativeTo(null);

        try {
            listagemAcessoInstancia = this;
            setFormularioAcesso(new RCBM001srcFormularioAcesso(null, false, listagemAcessoInstancia));
            tblControleAcesso.setModel(modeloTabela);
            trocaCoresTabela();
            atualizarTabelaAoIniciar();
            verificaPrivilegios();
            selecionaDataHoje();
        } catch (IOException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        }
        editarInformacoesRecebimento();
    }

    private void selecionaDataHoje() {
        LocalDate localDate1 = LocalDate.now();
        Date date = Date.from(localDate1.atStartOfDay(ZoneId.systemDefault()).toInstant());
        fmtTxtDataEntrada.setDate(date);
    }

    private void trocaCoresTabela() {
        tblControleAcesso.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                Object cellValue = table.getValueAt(row, 3);
                String dataSaida = (cellValue == null) ? "" : cellValue.toString();
                if (dataSaida.isEmpty()) {
                    c.setForeground(new Color(139, 0, 0));
                } else {
                    c.setForeground(new Color(0, 100, 0));
                }
                return c;
            }
        });
    }

    private void verificaPrivilegios() {
        if (sysVariaveis.getUserGrant("RCBM001") < 4) {
            btnDeletarRecebimento.setEnabled(false);
            btnGerarExcel.setEnabled(false);
        }
    }

    public JTable getTblControleAcesso() {
        return tblControleAcesso;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblControleAcesso = new javax.swing.JTable();
        lblNomeVisitante = new javax.swing.JLabel();
        lblDataEntrada = new javax.swing.JLabel();
        txtNomeVisitante = new javax.swing.JTextField();
        btnDeletarRecebimento = new javax.swing.JButton();
        btnGerarTermoDeAcesso = new javax.swing.JButton();
        btnListarAcessos = new javax.swing.JButton();
        btnBuscarControleAcesso = new javax.swing.JButton();
        chbxFiltroVisitantesPresentes = new javax.swing.JCheckBox();
        btnGerarExcel = new javax.swing.JButton();
        fmtTxtDataEntrada = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Listagem de acesso");

        tblControleAcesso.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        tblControleAcesso.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Identificador", "Data Entrada", "Hora Entrada", "Data Saída", "Hora Saída", "Nome Visitante", "CPF", "Empresa", "Número cartão", "Placa", "Destino", "Nome Responsável"
            }
        ));
        jScrollPane1.setViewportView(tblControleAcesso);

        lblNomeVisitante.setText("Nome do visitante:");

        lblDataEntrada.setText("Data de entrada:");

        btnDeletarRecebimento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnDeletarRecebimento.setText("Deletar acesso");
        btnDeletarRecebimento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletarRecebimentoActionPerformed(evt);
            }
        });

        btnGerarTermoDeAcesso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/folder_new.gif"))); // NOI18N
        btnGerarTermoDeAcesso.setText("Gerar termo de acesso");
        btnGerarTermoDeAcesso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGerarTermoDeAcessoActionPerformed(evt);
            }
        });

        btnListarAcessos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_refresh.gif"))); // NOI18N
        btnListarAcessos.setText("Listar todos os controle de acesso");
        btnListarAcessos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarAcessosActionPerformed(evt);
            }
        });

        btnBuscarControleAcesso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBuscarControleAcesso.setText("Buscar controle de acesso");
        btnBuscarControleAcesso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarControleAcessoActionPerformed(evt);
            }
        });

        chbxFiltroVisitantesPresentes.setText("Listar visitantes presentes na Alberflex.");

        btnGerarExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_up.gif"))); // NOI18N
        btnGerarExcel.setText("Gerar arquivo Excel dos registros.");
        btnGerarExcel.setToolTipText("Dowload do Excel");
        btnGerarExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGerarExcelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNomeVisitante)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtNomeVisitante, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(208, 208, 208)
                        .addComponent(btnBuscarControleAcesso, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(47, 47, 47)
                        .addComponent(btnDeletarRecebimento, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblDataEntrada)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(fmtTxtDataEntrada, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGap(208, 208, 208)
                                    .addComponent(btnGerarTermoDeAcesso, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(chbxFiltroVisitantesPresentes, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(47, 47, 47)
                                    .addComponent(btnListarAcessos, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnGerarExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 996, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblNomeVisitante)
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(txtNomeVisitante, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnBuscarControleAcesso, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeletarRecebimento, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(lblDataEntrada)
                .addGap(7, 7, 7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnGerarTermoDeAcesso, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                    .addComponent(btnListarAcessos, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                    .addComponent(fmtTxtDataEntrada, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(chbxFiltroVisitantesPresentes, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGerarExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarControleAcessoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarControleAcessoActionPerformed
        try {
            boolean checkVisitantesPresentes = false;
            checkVisitantesPresentes = chbxFiltroVisitantesPresentes.isSelected();
            AlbControleAcessoDAO objRecebimentoDAO = new AlbControleAcessoDAO();
            LinkedList<AlbControleAcessoDTO> listaRecebimentos = objRecebimentoDAO.filtrarAcesso(txtNomeVisitante.getText(), new SimpleDateFormat("dd/MM/yyyy").format(fmtTxtDataEntrada.getDate()), checkVisitantesPresentes);

            if (listaRecebimentos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Controle de acesso não encontrado por filtro.", "Erro", JOptionPane.ERROR_MESSAGE);

            } else {
                limparTabela();
                for (AlbControleAcessoDTO recebimento : listaRecebimentos) {
                    Object[] linha = new Object[]{
                        recebimento.getIdentificador(),
                        recebimento.getDataEntrada(),
                        recebimento.getHoraEntrada(),
                        recebimento.getDataSaida(),
                        recebimento.getHoraSaida(),
                        recebimento.getNomeVisitante(),
                        recebimento.getCPF(),
                        recebimento.getEmpresa(),
                        recebimento.getNumeroCartao(),
                        recebimento.getPlaca(),
                        recebimento.getDestino(),
                        recebimento.getNomeResponsavel()
                    };
                    modeloTabela.addRow(linha);
                }
            }

            txtNomeVisitante.setText("");
            selecionaDataHoje();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao tentar deletar o recebimento: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (IOException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnBuscarControleAcessoActionPerformed

    private void btnDeletarRecebimentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeletarRecebimentoActionPerformed
        try {

            int linha = tblControleAcesso.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Nenhuma linha selecionada.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Object identificador = tblControleAcesso.getValueAt(linha, 0);

            AlbControleAcessoDAO objRecebimentoDAO = new AlbControleAcessoDAO();
            try {
                boolean recebimentoDeletado = objRecebimentoDAO.deletarAcesso((int) identificador);
                if (recebimentoDeletado) {
                    JOptionPane.showMessageDialog(this, "Recebimento deletado com sucesso.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Recebimento não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Erro ao tentar deletar o recebimento: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            } catch (IOException ex) {
                Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
            }

            selecionaDataHoje();
            chbxFiltroVisitantesPresentes.setSelected(false);
            limparTabela();
            atualizarTabelaAoIniciar();
        } catch (IOException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnDeletarRecebimentoActionPerformed

    private void btnListarAcessosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarAcessosActionPerformed
        try {
            AlbControleAcessoDAO objRecebimentoDAO = new AlbControleAcessoDAO();
            LinkedList<AlbControleAcessoDTO> listaRecebimentos = objRecebimentoDAO.listarTodosAcessos();

            limparTabela();
            for (AlbControleAcessoDTO recebimento : listaRecebimentos) {
                Object[] linha = new Object[]{
                    recebimento.getIdentificador(),
                    recebimento.getDataEntrada(),
                    recebimento.getHoraEntrada(),
                    recebimento.getDataSaida(),
                    recebimento.getHoraSaida(),
                    recebimento.getNomeVisitante(),
                    recebimento.getCPF(),
                    recebimento.getEmpresa(),
                    recebimento.getNumeroCartao(),
                    recebimento.getPlaca(),
                    recebimento.getDestino(),
                    recebimento.getNomeResponsavel()
                };
                modeloTabela.addRow(linha);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro ao tentar deletar o recebimento: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (IOException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnListarAcessosActionPerformed

    private boolean buscaTermoExistente(String caminhoDiretorio, String cpfExistente) {
        boolean existeTermo = false;

        File diretorio = new File(caminhoDiretorio);
        if (diretorio.exists() && diretorio.isDirectory()) {
            File[] arquivos = diretorio.listFiles();
            if (arquivos != null) {
                for (File arquivo : arquivos) {
                    if (arquivo.isFile()) {
                        String nomeArquivo = arquivo.getName();
                        if (nomeArquivo.contains(cpfExistente)) {
                            JOptionPane.showMessageDialog(this, "Termo de responsabilidade já foi criado. Essa ação não é possível novamente.", "Erro ao criar o mesmo termo", JOptionPane.ERROR_MESSAGE);
                            existeTermo = true;
                        }
                    }
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Diretório inválido.");
        }
        return existeTermo;
    }

    private void btnGerarTermoDeAcessoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarTermoDeAcessoActionPerformed
        String caminhoPDF = "G:\\Controle de acesso - Portaria\\Termo de responsabilidade - Controle de acesso\\";
        int linhaSelecionada = tblControleAcesso.getSelectedRow();
        String CPF = tblControleAcesso.getValueAt(linhaSelecionada, 6).toString();
        if (buscaTermoExistente(caminhoPDF, CPF)) {
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja mesmo criar um termo de acesso para essa linha?",
                "Deseja mesmo realizar essa ação?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (resposta == JOptionPane.YES_OPTION) {

            Document documento = new Document();

            try {
                String nomeArquivo = "";
                if (linhaSelecionada == -1) {
                    JOptionPane.showMessageDialog(this, "Nenhuma linha foi selecionada para gerar o termo de acesso.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                LocalTime agora = LocalTime.now();
                DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm");
                String horarioAtual = agora.format(formatador);

                LocalDate hoje = LocalDate.now();
                DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd-MM-yyyy"); // Usando "-" para nomes de arquivos
                String dataAtual = hoje.format(formatadorData);

                String nomeVisitante = tblControleAcesso.getValueAt(linhaSelecionada, 5).toString();

                nomeArquivo = CPF + "_" + nomeVisitante + "_" + dataAtual + "_" + horarioAtual.replace(":", "-") + ".pdf";
                caminhoPDF += nomeArquivo;

                String caminhoImagem = "G:\\Controle de acesso - Portaria\\logo_alberflex-1.png";
                Image imagem = Image.getInstance(caminhoImagem);
                imagem.scaleToFit(300, 300);
                imagem.setAlignment(Image.ALIGN_CENTER);

                PdfWriter.getInstance(documento, new FileOutputStream(caminhoPDF));

                documento.open();
                documento.add(imagem);

                String texto = "Declaro que eu, " + nomeVisitante
                        + ", de CPF " + CPF;

                texto += " estou ciente para os devidos fins e efeitos, que responsabilizo-me integralmente "
                        + "pela adequada utilização dos dados pessoais a que tiver acesso, "
                        + "estando ciente de que posso vir a ser responsabilizado civil, criminal e administrativamente pelos danos morais ou materiais "
                        + "decorrentes da utilização, reprodução ou divulgação indevida dos dados, conforme os deveres, requisitos e responsabilidades "
                        + "decorrentes da Lei n. 13.709, de 14 de Agosto de 2018, "
                        + "Lei Geral de Proteção de Dados Pessoais - LGPD, sobre as formas de coleta, tratamento e compartilhamento de dados.";

                Paragraph paragrafo1 = new Paragraph(texto);
                paragrafo1.setAlignment(Element.ALIGN_JUSTIFIED);
                documento.add(paragrafo1);

                documento.add(new Chunk(" ", FontFactory.getFont(FontFactory.HELVETICA, 15)));

                Paragraph paragrafo2 = new Paragraph("Declaro conhecimento sobre as medidas de segurança, técnicas e administrativas, aptas a proteger os dados pessoais de acessos "
                        + "não autorizados e de situações acidentais ou ilícitas de destruição, perda, alteração, comunicação ou qualquer forma de tratamento inadequado ou ilícito;"
                        + "e de que a responsabilidade de qualquer pessoa que intervenha em uma das fases abrangidas pelo fluxo dos dados pessoais subsiste mesmo após o término do tratamento.");
                paragrafo2.setAlignment(Element.ALIGN_JUSTIFIED);
                documento.add(paragrafo2);

                documento.add(new Chunk(" ", FontFactory.getFont(FontFactory.HELVETICA, 15)));

                Paragraph paragrafo3 = new Paragraph(
                        "Por fim, declaro estar ciente e autorizo o armazenamento de minhas informações pessoais, visuais e telemáticas "
                        + "durante o período em que estiver nos domínios da empresa Alberflex Indústria de Móveis LTDA, CNPJ 60.656.774/0001-05. "
                        + "Entendo que esses dados serão utilizados exclusivamente para finalidades relacionadas às minhas atividades na empresa, "
                        + "em conformidade com as normas de privacidade e proteção de dados vigentes."
                );
                paragrafo3.setAlignment(Element.ALIGN_JUSTIFIED);
                documento.add(paragrafo3);

                documento.add(new Chunk(" ", FontFactory.getFont(FontFactory.HELVETICA, 20)));

                Paragraph linhaAssinatura = new Paragraph("_________________________________________________");
                linhaAssinatura.setAlignment(Element.ALIGN_CENTER);
                documento.add(linhaAssinatura);

                Paragraph assinaturaTitulo = new Paragraph("Assinatura do responsável.", FontFactory.getFont(FontFactory.HELVETICA, 12));
                assinaturaTitulo.setAlignment(Element.ALIGN_CENTER);
                documento.add(assinaturaTitulo);

                LocalDate diaDeHoje = LocalDate.now();
                DateTimeFormatter formataDataPorBarra = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                String dataAtualFormatado = diaDeHoje.format(formataDataPorBarra);

                Paragraph dataAcesso = new Paragraph("Data de assinatura: " + dataAtualFormatado, FontFactory.getFont(FontFactory.HELVETICA, 12));
                dataAcesso.setAlignment(Element.ALIGN_CENTER);
                documento.add(dataAcesso);

                JOptionPane.showMessageDialog(this, "O termo de acesso foi criado no caminho: " + caminhoPDF, "Termo de acesso criado.", JOptionPane.INFORMATION_MESSAGE);

                int abrirPDF = JOptionPane.showConfirmDialog(this,
                        "O termo de acesso foi criado com sucesso. Deseja abrir o termo de acesso agora?",
                        "Abrir PDF",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE);

                if (abrirPDF == JOptionPane.YES_OPTION) {
                    try {
                        Desktop.getDesktop().open(new File(caminhoPDF));
                    } catch (IOException e) {
                        JOptionPane.showMessageDialog(this, "Não foi possível abrir o PDF.", "Erro", JOptionPane.ERROR_MESSAGE);
                        e.printStackTrace();
                    }
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (DocumentException e) {
                e.printStackTrace();
            } catch (IOException ex) {
                Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
            } finally {
                documento.close();
            }
        } else {
            tblControleAcesso.clearSelection();
            return;
        }
    }//GEN-LAST:event_btnGerarTermoDeAcessoActionPerformed

    private void btnGerarExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarExcelActionPerformed
        try {
            AlbControleAcessoDAO objDao = new AlbControleAcessoDAO();
            LinkedList<AlbControleAcessoDTO> listaDados = objDao.listarTodosAcessos();

            if (listaDados.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Não há dados para exportar.");
                return;
            }

            LocalDate dataHoje = LocalDate.now();

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
            String dataFormatada = dataHoje.format(formatter);

            String nomeArquivo = "planilhaControleAcesso_".concat(dataFormatada);
            String filename = "G:/Controle de acesso - Portaria/Planilha de acesso/" + nomeArquivo + ".xls";

            HSSFWorkbook workbook = new HSSFWorkbook();
            HSSFSheet sheet = workbook.createSheet("Planilha_Controle_Acesso");

            HSSFRow rowHead = sheet.createRow(0);
            String[] colunas = {"Identificador", "DataEntrada", "HoraEntrada", "DataSaida",
                "HoraSaida", "NomeVisitante", "CPF", "Empresa",
                "Placa do veículo", "MotivoVisita", "NomeResponsável", "CaminhoImagemVisitante",
                "TipoPlaca", "NumeroCartão", "RG", "NomePorteiroEntrada", "NomePorteiroSaida"};
            for (int i = 0; i < colunas.length; i++) {
                rowHead.createCell(i).setCellValue(colunas[i]);
            }

            int rowIndex = 1;
            for (AlbControleAcessoDTO objeto : listaDados) {
                HSSFRow row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(objeto.getIdentificador());
                row.createCell(1).setCellValue(objeto.getDataEntrada());
                row.createCell(2).setCellValue(objeto.getHoraEntrada());
                row.createCell(3).setCellValue(objeto.getDataSaida());

                String nomeVisitante = objeto.getNomeVisitante() != null ? objeto.getNomeVisitante() : "N/A";
                row.createCell(4).setCellValue(nomeVisitante);

                row.createCell(5).setCellValue(objeto.getCPF());
                row.createCell(6).setCellValue(objeto.getEmpresa());
                row.createCell(7).setCellValue(objeto.getPlaca());

                row.createCell(8).setCellValue(objeto.getDestino());
                row.createCell(9).setCellValue(objeto.getNomeResponsavel());
                row.createCell(10).setCellValue(objeto.getCaminhoImagemVisitante());
                row.createCell(11).setCellValue(objeto.getTipoPlaca());

                row.createCell(12).setCellValue(objeto.getNumeroCartao());
                row.createCell(13).setCellValue(objeto.getRg());
                row.createCell(14).setCellValue(objeto.getNomePorteiroEntrada());
                row.createCell(15).setCellValue(objeto.getNomePorteiroSaida());
            }

            try (FileOutputStream fileOut = new FileOutputStream(filename)) {
                workbook.write(fileOut);
            }

            JOptionPane.showMessageDialog(null, "Seu arquivo Excel foi gerado com sucesso!", "Arquivo gerado com sucesso.", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Ocorreu um erro ao gerar o arquivo: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnGerarExcelActionPerformed

    public RCBM002srcListagemAcesso getListagemAcessoInstancia() {
        return listagemAcessoInstancia;
    }

    public RCBM001srcFormularioAcesso getFormularioAcesso() {
        return formularioAcesso;
    }

    public void setFormularioAcesso(RCBM001srcFormularioAcesso formularioAcesso) {
        this.formularioAcesso = formularioAcesso;
    }

    private void setMascara(JFormattedTextField fmtTxt, String mascara) {
        try {
            fmtTxt.setValue(null);
            MaskFormatter maskFormatter = new MaskFormatter(mascara);
            maskFormatter.setPlaceholderCharacter('_');
            fmtTxt.setFormatterFactory(new DefaultFormatterFactory(maskFormatter));
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public void centralizarNaTela(JFrame frame) {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        Dimension frameSize = frame.getPreferredSize();

        int x = (screenSize.width - frameSize.width) / 2;
        int y = (screenSize.height - frameSize.height) / 2;

        frame.setLocation(x, y);
    }

    private void editarInformacoesRecebimento() {
        tblControleAcesso.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    realizarEdicao();
                }
            }
        });

        tblControleAcesso.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent evt) {
                if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
                    realizarEdicao();
                    evt.consume();
                }
            }
        });
    }

    private void realizarEdicao() {
        int linhaSelecionada = tblControleAcesso.getSelectedRow();

        if (linhaSelecionada != -1) {
            int identificador = (int) modeloTabela.getValueAt(linhaSelecionada, 0);
            AlbControleAcessoDAO objDAO = new AlbControleAcessoDAO();
            AlbControleAcessoDTO objControleAcesso = null;

            try {
                objControleAcesso = objDAO.filtarAcessoPeloID(identificador);
            } catch (IOException ex) {
                Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(RCBM002srcListagemAcesso.class.getName()).log(Level.SEVERE, null, ex);
            }

            RCBM001srcFormularioAcesso instanciaFormulario = RCBM001srcFormularioAcesso.getInstancia(objControleAcesso, true, getListagemAcessoInstancia());
            if (instanciaFormulario == null) {
                instanciaFormulario = new RCBM001srcFormularioAcesso(objControleAcesso, true, getListagemAcessoInstancia());
                centralizarNaTela(instanciaFormulario);
                instanciaFormulario.setVisible(true);
            } else {
                instanciaFormulario.setVisible(true);
                centralizarNaTela(instanciaFormulario);
                instanciaFormulario.toFront();
            }
        } else {
            JOptionPane.showMessageDialog(RCBM002srcListagemAcesso.this, "Selecione pelo menos uma linha da tabela para editar.", "Aviso. Selecione pelo menos uma linha da tabela.", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void limparTabela() {
        modeloTabela.setRowCount(0);
    }

    public void atualizarTabelaAoSubmitarOFormulario() throws IOException, ClassNotFoundException {
        try {
            AlbControleAcessoDAO objRecebimentoDAO = new AlbControleAcessoDAO();
            LinkedList<AlbControleAcessoDTO> listaRecebimentos = null;

            listaRecebimentos = objRecebimentoDAO.listarTodosAcessos();

            for (AlbControleAcessoDTO recebimento : listaRecebimentos) {
                Object[] linha = new Object[]{
                    recebimento.getIdentificador(),
                    recebimento.getDataEntrada(),
                    recebimento.getHoraEntrada(),
                    recebimento.getDataSaida(),
                    recebimento.getHoraSaida(),
                    recebimento.getNomeVisitante(),
                    recebimento.getCPF(),
                    recebimento.getEmpresa(),
                    recebimento.getNumeroCartao(),
                    recebimento.getPlaca(),
                    recebimento.getDestino(),
                    recebimento.getNomeResponsavel()
                };
                modeloTabela.addRow(linha);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao atualizar a tabela: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void atualizarTabelaAoIniciar() throws IOException, ClassNotFoundException {
        try {
            AlbControleAcessoDAO objRecebimentoDAO = new AlbControleAcessoDAO();
            LinkedList<AlbControleAcessoDTO> listaRecebimentos = objRecebimentoDAO.listarTodosAcessos();

            for (AlbControleAcessoDTO recebimento : listaRecebimentos) {
                Object[] linha = new Object[]{
                    recebimento.getIdentificador(),
                    recebimento.getDataEntrada(),
                    recebimento.getHoraEntrada(),
                    recebimento.getDataSaida(),
                    recebimento.getHoraSaida(),
                    recebimento.getNomeVisitante(),
                    recebimento.getCPF(),
                    recebimento.getEmpresa(),
                    recebimento.getNumeroCartao(),
                    recebimento.getPlaca(),
                    recebimento.getDestino(),
                    recebimento.getNomeResponsavel(),};
                modeloTabela.addRow(linha);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao atualizar a tabela: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarControleAcesso;
    private javax.swing.JButton btnDeletarRecebimento;
    private javax.swing.JButton btnGerarExcel;
    private javax.swing.JButton btnGerarTermoDeAcesso;
    private javax.swing.JButton btnListarAcessos;
    private javax.swing.JCheckBox chbxFiltroVisitantesPresentes;
    private com.toedter.calendar.JDateChooser fmtTxtDataEntrada;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDataEntrada;
    private javax.swing.JLabel lblNomeVisitante;
    private javax.swing.JTable tblControleAcesso;
    private javax.swing.JTextField txtNomeVisitante;
    // End of variables declaration//GEN-END:variables
}
