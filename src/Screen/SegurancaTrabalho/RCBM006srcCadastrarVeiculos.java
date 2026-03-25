package Screen.SegurancaTrabalho;

import br.com.alberflex.model.dao.AlbVeiculoDAO;
import br.com.alberflex.model.dto.AlbVeiculoDTO;
import static java.awt.Component.CENTER_ALIGNMENT;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/* @author gustavo.maia */
public class RCBM006srcCadastrarVeiculos extends javax.swing.JFrame {

    private static RCBM006srcCadastrarVeiculos instancia;
    private String caminhoImagemVeiculo;
    private boolean imagemAnexada;
    private boolean ehEdicao;
    private AlbVeiculoDTO objFormulario;
    private RCBM007srcListagemVeiculosCadastrados tabelaListagem;

    public RCBM006srcCadastrarVeiculos(AlbVeiculoDTO objFormulario, boolean ehEdicao, RCBM007srcListagemVeiculosCadastrados srcTela) {
        initComponents();
        setLocationRelativeTo(null);
        verificaLabelImagemAnexada();
        adicionaMascaraNoInputDePlaca();
        this.objFormulario = objFormulario;
        this.ehEdicao = ehEdicao;
        this.tabelaListagem = srcTela;

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                limpaFormulario();
                limpaVariaveis();
            }
        });

        if (ehEdicao) {
            configuraInputsNaEdicao();
        }
    }

    public RCBM007srcListagemVeiculosCadastrados getTabelaListagem() {
        return tabelaListagem;
    }

    public void setTabelaListagem(RCBM007srcListagemVeiculosCadastrados tabelaListagem) {
        this.tabelaListagem = tabelaListagem;
    }

    public AlbVeiculoDTO getObjFormulario() {
        return objFormulario;
    }

    public void setObjFormulario(AlbVeiculoDTO objFormulario) {
        this.objFormulario = objFormulario;
    }

    public String getCaminhoImagemVeiculo() {
        return caminhoImagemVeiculo;
    }

    public void setCaminhoImagemVeiculo(String caminhoImagemVeiculo) {
        this.caminhoImagemVeiculo = caminhoImagemVeiculo;
    }

    public boolean isImagemAnexada() {
        return imagemAnexada;
    }

    public void setImagemAnexada(boolean imagemAnexada) {
        this.imagemAnexada = imagemAnexada;
    }

    public boolean isEhEdicao() {
        return ehEdicao;
    }

    public void setEhEdicao(boolean ehEdicao) {
        this.ehEdicao = ehEdicao;
    }

    private void limpaVariaveis() {
        objFormulario = null;
        instancia = null;
    }

    private void adicionaMascaraNoInputDePlaca() {
        fmtTxtPlacaVeiculo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (fmtTxtPlacaVeiculo.getText().isEmpty()) {
                    return;
                } else {
                    fmtTxtPlacaVeiculo.setText(formatarPlaca(fmtTxtPlacaVeiculo.getText()));
                }
            }
        });
    }

    private String formatarPlaca(String placa) {
        placa = placa.replaceAll("[^a-zA-Z0-9]", "");

        if (placa.length() != 7) {
            JOptionPane.showMessageDialog(this, "Placa inválida. Tente novamente.", "Forneça uma placa válida.", JOptionPane.ERROR_MESSAGE);
            fmtTxtPlacaVeiculo.setText("");
            return "";
        }

        boolean placaMercosulDetectada = isNovaPlacaMercosul(placa);

        if (placaMercosulDetectada) {

            return placa;
        } else {
            if (!placa.matches("(?i)^[A-Z]{3}[0-9]{4}$")) {
                JOptionPane.showMessageDialog(this, "Placa antiga inválida. Tente novamente.", "Forneça uma placa válida.", JOptionPane.ERROR_MESSAGE);
                fmtTxtPlacaVeiculo.setText("");
                return "";
            }

            return placa.substring(0, 3) + "-" + placa.substring(3);
        }
    }

    private boolean isNovaPlacaMercosul(String placa) {
        boolean placaValida = false;

        if (placa.length() != 7) {
            return placaValida;
        }

        for (int i = 0; i < 3; i++) {
            if (!Character.isLetter(placa.charAt(i))) {
                return placaValida;
            }
        }

        if (!Character.isDigit(placa.charAt(3))) {
            return placaValida;
        }

        if (!Character.isLetter(placa.charAt(4))) {
            return placaValida;
        }

        for (int i = 5; i < 7; i++) {
            if (!Character.isDigit(placa.charAt(i))) {
                return placaValida;
            }
        }

        placaValida = true;
        return placaValida;
    }

    public static RCBM006srcCadastrarVeiculos getInstancia(AlbVeiculoDTO objFormulario, boolean ehEdicao, RCBM007srcListagemVeiculosCadastrados srcTela) {
        if (instancia == null) {
            instancia = new RCBM006srcCadastrarVeiculos(objFormulario, ehEdicao, srcTela);
        } else {
            instancia.toFront();
        }
        return instancia;
    }

    private BufferedImage redimensionaImagem(BufferedImage imagem, int largura, int altura) {
        Image imagemTemp = imagem.getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
        BufferedImage imagemRedimensionada = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = imagemRedimensionada.createGraphics();
        g2d.drawImage(imagemTemp, 0, 0, null);
        g2d.dispose();
        return imagemRedimensionada;
    }

    private void configuraInputsNaEdicao() {
        double kmAtual = getObjFormulario().getKMAtualCadastrado();
        String kmAtualStr = String.valueOf(kmAtual);

        pnlFotoVeiculo.setIcon(null);
        fmtTxtPlacaVeiculo.setText(getObjFormulario().getPlaca());
        txtModeloVeiculo.setText(getObjFormulario().getModelo());
        txtKMAtual.setText(kmAtualStr);
        
        String caminhoDaImagem = getObjFormulario().getCaminhoImagemVeiculo();
        if (caminhoDaImagem != null) {
            pnlFotoVeiculo.setText("");
            setCaminhoImagemVeiculo(caminhoDaImagem);
            setImagemAnexada(true);
            verificaLabelImagemAnexada();

            ImageIcon icon = new ImageIcon(getObjFormulario().getCaminhoImagemVeiculo());
            BufferedImage imagemOriginal = new BufferedImage(
                    icon.getIconWidth(),
                    icon.getIconHeight(),
                    BufferedImage.TYPE_INT_ARGB);
            Graphics g = imagemOriginal.createGraphics();
            icon.paintIcon(null, g, 0, 0);
            g.dispose();

            BufferedImage imagemRedimensionada = redimensionaImagem(imagemOriginal, 244, 155);
            pnlFotoVeiculo.setIcon(new ImageIcon(imagemRedimensionada));
        } else {
            pnlFotoVeiculo.setIcon(null);
            setCaminhoImagemVeiculo(null);
            pnlFotoVeiculo.setText("Cadastro sem imagem.");
            pnlFotoVeiculo.setHorizontalAlignment(JLabel.CENTER);
            pnlFotoVeiculo.setVerticalAlignment(JLabel.CENTER);
            pnlFotoVeiculo.repaint();
            setImagemAnexada(false);
            verificaLabelImagemAnexada();
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlDadosVeiculo = new javax.swing.JPanel();
        lblFotoVeiculo = new javax.swing.JLabel();
        pnlFotoVeiculo = new javax.swing.JLabel();
        btnAnexarImagem = new javax.swing.JButton();
        btnRemoverImagem = new javax.swing.JButton();
        lblPlacaVeiculo = new javax.swing.JLabel();
        fmtTxtPlacaVeiculo = new javax.swing.JFormattedTextField();
        lblKMAtual = new javax.swing.JLabel();
        txtKMAtual = new javax.swing.JTextField();
        lblModeloVeiculo = new javax.swing.JLabel();
        txtModeloVeiculo = new javax.swing.JTextField();
        lblCampoObrigatorioPlaca = new javax.swing.JLabel();
        lblCampoObrigatorioModelo = new javax.swing.JLabel();
        lblCampoObrigatorioKMInicial = new javax.swing.JLabel();
        lblImagemAnexada = new javax.swing.JLabel();
        btnSalvarInformacoes = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de veículos");

        pnlDadosVeiculo.setBorder(javax.swing.BorderFactory.createTitledBorder("Dados do veículo:"));

        lblFotoVeiculo.setText("Foto do veículo:");

        pnlFotoVeiculo.setText("                       Imagem do veículo");
        pnlFotoVeiculo.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnAnexarImagem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_attachment.gif"))); // NOI18N
        btnAnexarImagem.setText("Anexar imagem do veículo");
        btnAnexarImagem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnexarImagemActionPerformed(evt);
            }
        });

        btnRemoverImagem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_stop.gif"))); // NOI18N
        btnRemoverImagem.setText("Remover imagem do veículo");
        btnRemoverImagem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverImagemActionPerformed(evt);
            }
        });

        lblPlacaVeiculo.setText("Placa do veículo:");

        fmtTxtPlacaVeiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fmtTxtPlacaVeiculoActionPerformed(evt);
            }
        });

        lblKMAtual.setText("Kilometragem atual do veículo:");

        lblModeloVeiculo.setText("Modelo do veículo:");

        lblCampoObrigatorioPlaca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioPlaca.setToolTipText("Campo \"Placa\" é obrigatório");

        lblCampoObrigatorioModelo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioModelo.setToolTipText("Campo \"Modelo\" é obrigatório");

        lblCampoObrigatorioKMInicial.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioKMInicial.setToolTipText("Campo \"KM Veículo\" é obrigatório");

        lblImagemAnexada.setText("Já existe imagem anexada.");

        javax.swing.GroupLayout pnlDadosVeiculoLayout = new javax.swing.GroupLayout(pnlDadosVeiculo);
        pnlDadosVeiculo.setLayout(pnlDadosVeiculoLayout);
        pnlDadosVeiculoLayout.setHorizontalGroup(
            pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addComponent(lblPlacaVeiculo)
                        .addGap(520, 520, 520)
                        .addComponent(lblFotoVeiculo))
                    .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                            .addComponent(lblKMAtual)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblCampoObrigatorioKMInicial))
                        .addComponent(txtKMAtual, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                                .addComponent(lblModeloVeiculo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblCampoObrigatorioModelo))
                            .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lblCampoObrigatorioPlaca)
                                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(fmtTxtPlacaVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtModeloVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(49, 49, 49)
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnRemoverImagem, javax.swing.GroupLayout.DEFAULT_SIZE, 236, Short.MAX_VALUE)
                            .addComponent(btnAnexarImagem, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(pnlFotoVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDadosVeiculoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblImagemAnexada)
                .addGap(69, 69, 69))
        );
        pnlDadosVeiculoLayout.setVerticalGroup(
            pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(lblPlacaVeiculo))
                            .addComponent(lblFotoVeiculo)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDadosVeiculoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblCampoObrigatorioPlaca)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlFotoVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                                .addComponent(fmtTxtPlacaVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(41, 41, 41)
                                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblModeloVeiculo)
                                    .addComponent(lblCampoObrigatorioModelo))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtModeloVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                                .addComponent(btnRemoverImagem, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(71, 71, 71)
                                .addComponent(btnAnexarImagem, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblKMAtual)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lblImagemAnexada)
                        .addGap(9, 9, 9)
                        .addComponent(lblCampoObrigatorioKMInicial)
                        .addGap(5, 5, 5)))
                .addComponent(txtKMAtual, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        btnSalvarInformacoes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_accept.gif"))); // NOI18N
        btnSalvarInformacoes.setText("Salvar informações.");
        btnSalvarInformacoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarInformacoesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSalvarInformacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlDadosVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pnlDadosVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(btnSalvarInformacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRemoverImagemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverImagemActionPerformed
        pnlFotoVeiculo.setIcon(null);
        setCaminhoImagemVeiculo(null);
        pnlFotoVeiculo.setText("Cadastro sem imagem.");
        pnlFotoVeiculo.setHorizontalAlignment(JLabel.CENTER);
        pnlFotoVeiculo.setVerticalAlignment(JLabel.CENTER);
        pnlFotoVeiculo.repaint();
        setImagemAnexada(false);
        verificaLabelImagemAnexada();
    }//GEN-LAST:event_btnRemoverImagemActionPerformed

    private void verificaLabelImagemAnexada() {
        if (isImagemAnexada()) {
            lblImagemAnexada.setText("Já existe imagem anexada.");
        } else {
            lblImagemAnexada.setText("Não existe imagem anexada.");
        }
    }

    private void limpaFormulario() {
        fmtTxtPlacaVeiculo.setText("");
        txtModeloVeiculo.setText("");
        txtKMAtual.setText("");
        setCaminhoImagemVeiculo(null);
        pnlFotoVeiculo.setIcon(null);
    }

    private boolean camposObrigatoriosValidados() {
        boolean camposNaoForamPreenchidos = false;

        if (fmtTxtPlacaVeiculo.getText().isEmpty() || txtModeloVeiculo.getText().isEmpty() || txtKMAtual.getText().isEmpty()) {
            camposNaoForamPreenchidos = true;
        }

        return camposNaoForamPreenchidos;
    }

    private void btnSalvarInformacoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarInformacoesActionPerformed
        try {
            AlbVeiculoDAO objDao = new AlbVeiculoDAO();
            boolean operacaoConcluidaComSucesso = false;
            String placaVeiculo = fmtTxtPlacaVeiculo.getText();
            String modelo = txtModeloVeiculo.getText();
            String caminhoImagemVeiculo = getCaminhoImagemVeiculo();
            Double kmAtualDouble = null;
            
            try {
                String kmAtual = txtKMAtual.getText().replace(",", ".");
                kmAtualDouble = Double.parseDouble(kmAtual);
            } catch (NumberFormatException e) {
                System.out.println("Erro ao converter o valor para double.");
            }

            if (camposObrigatoriosValidados()) {
                JOptionPane.showMessageDialog(this, "Os campos placa, modelo e Kilometragem atual são obrigatórios.", "Alerta!", JOptionPane.WARNING_MESSAGE);
            } else {

                if (isEhEdicao()) {
                    if (objDao.editarVeiculo(getObjFormulario().getId(), placaVeiculo, caminhoImagemVeiculo, kmAtualDouble, modelo)) {
                        operacaoConcluidaComSucesso = true;
                    } else {
                        JOptionPane.showMessageDialog(this, "Algo deu errado ao editar o veículo!", "Erro. Algo deu errado ao cadastrar o veículo.", JOptionPane.ERROR_MESSAGE);
                        limpaFormulario();
                    }
                } else {
                    if (objDao.cadastrarVeiculo(placaVeiculo, caminhoImagemVeiculo, kmAtualDouble, modelo)) {
                        operacaoConcluidaComSucesso = true;
                    } else {
                        JOptionPane.showMessageDialog(this, "Algo deu errado ao cadastrar o veículo", "Erro de cadastro de veículo", JOptionPane.ERROR_MESSAGE);
                        limpaFormulario();
                    }
                }
            }

            if (operacaoConcluidaComSucesso) {
                int resposta = JOptionPane.showConfirmDialog(this, "Veículo registrado com sucesso. Deseja fechar a tela?", "Confirmação.", JOptionPane.YES_NO_OPTION);
                if (resposta == JOptionPane.YES_OPTION) {
                    limpaVariaveis();
                    this.dispose();
                }
                limpaFormulario();

                if (getTabelaListagem() != null) {
                    getTabelaListagem().dispose();

                    RCBM007srcListagemVeiculosCadastrados srcTelaListagemAtualizada = new RCBM007srcListagemVeiculosCadastrados();
                    srcTelaListagemAtualizada.toFront();
                    srcTelaListagemAtualizada.setVisible(true);
                } else {
                    RCBM007srcListagemVeiculosCadastrados srcTelaListagemAtualizada = new RCBM007srcListagemVeiculosCadastrados();
                    srcTelaListagemAtualizada.toFront();
                    srcTelaListagemAtualizada.setVisible(true);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(RCBM006srcCadastrarVeiculos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(RCBM006srcCadastrarVeiculos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM006srcCadastrarVeiculos.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ParseException ex) {
            Logger.getLogger(RCBM006srcCadastrarVeiculos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnSalvarInformacoesActionPerformed

    private void btnAnexarImagemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnexarImagemActionPerformed
        JFileChooser fileChooser = new JFileChooser();

        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                String caminhoDaImagem = file.getAbsolutePath();
                BufferedImage imagem = ImageIO.read(file);

                int largura = 244;
                int altura = 155;

                BufferedImage imagemRedimensionada = new BufferedImage(244, 155, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = imagemRedimensionada.createGraphics();
                setCaminhoImagemVeiculo(caminhoDaImagem);

                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2d.drawImage(imagem, 0, 0, largura, altura, null);
                g2d.dispose();

                pnlFotoVeiculo.setText("");
                pnlFotoVeiculo.setIcon(new ImageIcon(imagemRedimensionada));
                pnlFotoVeiculo.repaint();
                setImagemAnexada(true);
                verificaLabelImagemAnexada();
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao carregar a imagem", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_btnAnexarImagemActionPerformed

    private void fmtTxtPlacaVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fmtTxtPlacaVeiculoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fmtTxtPlacaVeiculoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnexarImagem;
    private javax.swing.JButton btnRemoverImagem;
    private javax.swing.JButton btnSalvarInformacoes;
    private javax.swing.JFormattedTextField fmtTxtPlacaVeiculo;
    private javax.swing.JLabel lblCampoObrigatorioKMInicial;
    private javax.swing.JLabel lblCampoObrigatorioModelo;
    private javax.swing.JLabel lblCampoObrigatorioPlaca;
    private javax.swing.JLabel lblFotoVeiculo;
    private javax.swing.JLabel lblImagemAnexada;
    private javax.swing.JLabel lblKMAtual;
    private javax.swing.JLabel lblModeloVeiculo;
    private javax.swing.JLabel lblPlacaVeiculo;
    private javax.swing.JPanel pnlDadosVeiculo;
    private javax.swing.JLabel pnlFotoVeiculo;
    private javax.swing.JTextField txtKMAtual;
    private javax.swing.JTextField txtModeloVeiculo;
    // End of variables declaration//GEN-END:variables
}
