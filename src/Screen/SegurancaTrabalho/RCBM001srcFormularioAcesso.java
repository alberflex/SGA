package Screen.SegurancaTrabalho;

import br.com.alberflex.model.dao.AlbControleAcessoDAO;
import br.com.alberflex.model.dto.AlbControleAcessoDTO;
import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamException;
import com.github.sarxos.webcam.WebcamResolution;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;

/* @author gustavo.maia */
public class RCBM001srcFormularioAcesso extends javax.swing.JFrame {

    String campoModalResponsavel = "RESPONSAVEL";
    String campoModalPorteiroEntrada = "PORTEIRO_ENTRADA";
    String campoModalPorteiroSaida = "PORTEIRO_SAIDA";

    private static RCBM001srcFormularioAcesso instancia;
    private String caminhoImagem;
    private String tipoPlaca;
    private static Dimension dimensaoPadrao;
    private static boolean cameraLigada = false;
    private static Webcam webcam;
    private RCBM003srcPesquisarColaboradorInterno modalPesquisarColaborador;
    private AlbControleAcessoDTO objFormulario;
    private boolean ehEdicao;
    private RCBM002srcListagemAcesso tabelaListagem;
    private boolean ehBuscaPorCartao = false;
    private AlbControleAcessoDTO objPesquisaPorCartao = null;

    public RCBM001srcFormularioAcesso(AlbControleAcessoDTO objFormulario, boolean ehEdicao, RCBM002srcListagemAcesso srcTela) {
        initComponents();
        setLocationRelativeTo(null);
        setModalPesquisarColaborador(new RCBM003srcPesquisarColaboradorInterno(this, campoModalResponsavel));
        configuraTamanhoCamera();
        adicionaMascaraNosInputs();
        setIndicaHorarioAtualDeEntrada();
        exibeImagemPadrao();
        defineTamanhoDeInformacoesAceitaveis();
        criaFluxoDeFocoParaFormulario();

        this.objFormulario = objFormulario;
        this.ehEdicao = ehEdicao;
        this.tabelaListagem = srcTela;

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                limpaVariaveis();
                desligarCamera();
            }
        });

        if (ehEdicao) {
            configuraInputsNaEdicao();
            desligaPesquisaEdicao();
        } else {
            fmtTxtHoraSaida.setEnabled(false);
        }
    }

    public static RCBM001srcFormularioAcesso getInstancia(AlbControleAcessoDTO objFormulario, boolean ehEdicao, RCBM002srcListagemAcesso srcTela) {
        if (instancia == null) {
            instancia = new RCBM001srcFormularioAcesso(objFormulario, ehEdicao, srcTela);
        } else {
            instancia.toFront();
        }
        return instancia;
    }

    public boolean isEhBuscaPorCartao() {
        return ehBuscaPorCartao;
    }

    public void setEhBuscaPorCartao(boolean ehBuscaPorCartao) {
        this.ehBuscaPorCartao = ehBuscaPorCartao;
    }

    public RCBM002srcListagemAcesso getSrcTela() {
        return tabelaListagem;
    }

    public void setTabelaListagem(RCBM002srcListagemAcesso srcTela) {
        this.tabelaListagem = srcTela;
    }

    public boolean isEhEdicao() {
        return ehEdicao;
    }

    public void setEhEdicao(boolean ehEdicao) {
        this.ehEdicao = ehEdicao;
    }

    public AlbControleAcessoDTO getObjFormulario() {
        return objFormulario;
    }

    public void setObjFormulario(AlbControleAcessoDTO objFormulario) {
        this.objFormulario = objFormulario;
    }

    public void setModalPesquisarColaborador(RCBM003srcPesquisarColaboradorInterno modalPesquisarColaborador) {
        this.modalPesquisarColaborador = modalPesquisarColaborador;
    }

    public RCBM003srcPesquisarColaboradorInterno getModalPesquisarColaborador() {
        return modalPesquisarColaborador;
    }

    public String getTipoPlaca() {
        return tipoPlaca;
    }

    public void setTipoPlaca(String tipoPlaca) {
        this.tipoPlaca = tipoPlaca;
    }

    public boolean isCameraLigada() {
        return cameraLigada;
    }

    public void setCameraLigada(boolean cameraLigada) {
        this.cameraLigada = cameraLigada;
    }

    public Dimension getDimensaoPadrao() {
        return dimensaoPadrao;
    }

    public void setDimensaoPadrao(Dimension dimensaoPadrao) {
        this.dimensaoPadrao = dimensaoPadrao;
    }

    public Webcam getWebcam() {
        return webcam;
    }

    public void setWebcam(Webcam webcam) {
        this.webcam = webcam;
    }

    public String getCaminhoImagem() {
        return caminhoImagem;
    }

    public void setCaminhoImagem(String caminhoImagem) {
        this.caminhoImagem = caminhoImagem;
    }

    public AlbControleAcessoDTO getObjPesquisaPorCartao() {
        return objPesquisaPorCartao;
    }

    public void setObjPesquisaPorCartao(AlbControleAcessoDTO setObjPesquisaPorCartao) {
        this.objPesquisaPorCartao = setObjPesquisaPorCartao;
    }

    private void criaFluxoDeFocoParaFormulario() {
        txtNomeVisitante.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    fmtTxtCPF.requestFocus();
                }
            }
        });

        fmtTxtCPF.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    fmtTxtPlaca.requestFocus();
                }
            }
        });

        fmtTxtPlaca.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    txtEmpresa.requestFocus();
                }
            }
        });

        txtEmpresa.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    txtMotivoVisita.requestFocus();
                }
            }
        });

        txtMotivoVisita.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    fmtTxtHoraEntrada.requestFocus();
                }
            }
        });

        fmtTxtHoraEntrada.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    if (isEhEdicao()) {
                        fmtTxtHoraSaida.requestFocus();
                    } else {
                        cbxNumeroCartao.requestFocus();
                    }
                }
            }
        });

        if (isEhEdicao()) {
            fmtTxtHoraSaida.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                        cbxNumeroCartao.requestFocus();
                    }
                }
            });
        }

        cbxNumeroCartao.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    btnPesquisarResponsavel.requestFocus();
                }
            }
        });

        btnPesquisarResponsavel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    btnSalvar.requestFocus();
                }
            }
        });
    }

    private void defineTamanhoDeInformacoesAceitaveis() {
        txtNomeVisitante.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (txtNomeVisitante.getText().length() >= 50) {
                    e.consume();
                    JOptionPane.showMessageDialog(RCBM001srcFormularioAcesso.this, "O nome do visitante deve ter no máximo 50 caracteres", "Erro no campo nome do visitante!", JOptionPane.ERROR_MESSAGE);
                    txtNomeVisitante.setText("");
                }
            }
        });

        txtEmpresa.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (txtEmpresa.getText().length() >= 50) {
                    e.consume();
                    JOptionPane.showMessageDialog(RCBM001srcFormularioAcesso.this, "O nome da empresa deve ter no máximo 50 caracteres", "Erro no campo nome da empresa!", JOptionPane.ERROR_MESSAGE);
                    txtEmpresa.setText("");
                }
            }
        });

        txtMotivoVisita.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (txtMotivoVisita.getText().length() >= 100) {
                    e.consume();
                    JOptionPane.showMessageDialog(RCBM001srcFormularioAcesso.this, "O motivo da visita deve ter no máximo 100 caracteres", "Erro no campo motivo da visita!", JOptionPane.ERROR_MESSAGE);
                    txtMotivoVisita.setText("");
                }
            }
        });
    }

    public void centralizarNaTela(JFrame frame) {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        Dimension frameSize = frame.getPreferredSize();

        int x = (screenSize.width - frameSize.width) / 2;
        int y = (screenSize.height - frameSize.height) / 2;

        frame.setLocation(x, y);
    }

    private void limpaVariaveis() {
        objFormulario = null;
        quadroImagemCamera.setIcon(null);
        instancia = null;
    }

    private boolean camposObrigatoriosPreenchidos() {
        boolean todosCamposObrigatoriosPreenchidos = false;

        if (txtNomeVisitante.getText().isEmpty() || txtEmpresa.getText().isEmpty() || txtMotivoVisita.getText().isEmpty() || fmtTxtCPF.getText().contains("___.___.___-__")) {
            todosCamposObrigatoriosPreenchidos = true;
            return todosCamposObrigatoriosPreenchidos;
        }

        return todosCamposObrigatoriosPreenchidos;
    }

    private void adicionaMascaraNoInputDePlaca() {
        fmtTxtPlaca.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                fmtTxtPlaca.setText(formatarPlaca(fmtTxtPlaca.getText()));
            }
        });
    }

    private String formatarPlaca(String placa) {
        placa = placa.replaceAll("[^a-zA-Z0-9]", "");

        if (placa.length() != 7) {
            JOptionPane.showMessageDialog(this, "Placa inválida. Tente novamente.", "Forneça uma placa válida.", JOptionPane.ERROR_MESSAGE);
            fmtTxtPlaca.setText("");
            return "";
        }

        boolean placaMercosulDetectada = isNovaPlacaMercosul(placa);

        if (placaMercosulDetectada) {
            setTipoPlaca("M");
            return placa;
        } else {
            if (!placa.matches("(?i)^[A-Z]{3}[0-9]{4}$")) {
                JOptionPane.showMessageDialog(this, "Placa antiga inválida. Tente novamente.", "Forneça uma placa válida.", JOptionPane.ERROR_MESSAGE);
                fmtTxtPlaca.setText("");
                return "";
            }
            setTipoPlaca("A");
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

    private boolean ehCPFValido(String CPF) {
        final String CPFLimpo = CPF.replaceAll("\\D", "");
        int soma1 = 0;
        int peso1 = 10;

        if (CPFLimpo.length() != 11) {
            return false;
        }

        if (CPFLimpo.chars().allMatch(c -> c == CPFLimpo.charAt(0))) {
            return false;
        }

        for (int i = 0; i < 9; i++) {
            soma1 += (CPFLimpo.charAt(i) - '0') * peso1--;
        }

        int digito1 = 11 - (soma1 % 11);
        digito1 = (digito1 >= 10) ? 0 : digito1;

        int soma2 = 0;
        int peso2 = 11;
        for (int i = 0; i < 10; i++) {
            soma2 += (CPFLimpo.charAt(i) - '0') * peso2--;
        }
        int digito2 = 11 - (soma2 % 11);
        digito2 = (digito2 >= 10) ? 0 : digito2;

        return CPFLimpo.charAt(9) == digito1 + '0' && CPFLimpo.charAt(10) == digito2 + '0';
    }

    private void setIndicaHorarioAtualDeEntrada() {
        LocalTime agora = LocalTime.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm");
        String horarioAtual = agora.format(formatador);
        fmtTxtHoraEntrada.setText(horarioAtual);
    }

    private void setIndicaHorarioAtualDeSaida() {
        LocalTime agora = LocalTime.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm");
        String horarioAtual = agora.format(formatador);
        fmtTxtHoraSaida.setText(horarioAtual);
    }

    private void limparCampos() {
        fmtTxtCPF.setText("");
        fmtTxtPlaca.setText("");
        quadroImagemCamera.setIcon(null);
        txtEmpresa.setText("");
        txtMotivoVisita.setText("");
        txtNomeVisitante.setText("");
        cbxNumeroCartao.setSelectedIndex(0);
        txtResponsavelInterno.setText("");
        txtDadosPorteiroEntrada.setText("");
        txtDadosPorteiroSaida.setText("");
        setCaminhoImagem("");
    }

    private void configuraTamanhoCamera() {
        setDimensaoPadrao(WebcamResolution.VGA.getSize());
        webcam = Webcam.getDefault();
        if (webcam == null) {
            System.out.println("Nenhuma webcam encontrada.");
            return;
        }
        webcam.setViewSize(dimensaoPadrao);
    }

    private void iniciarCamera() {
        new Thread(() -> {
            try {
                if (webcam != null && !webcam.isOpen()) {
                    webcam.open();
                    setCameraLigada(true);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void inicializaVideoCamera() {
        quadroImagemCamera.setText("");
        new Thread(() -> {
            while (webcam != null && webcam.isOpen()) {
                try {
                    if (!webcam.isOpen()) {
                        System.out.println("Webcam não está aberta.");
                        return;
                    }

                    BufferedImage image = webcam.getImage();
                    if (image != null) {
                        quadroImagemCamera.setText("");
                        ImageIcon icon = new ImageIcon(image);
                        Image scaledImage = icon.getImage().getScaledInstance(
                                quadroImagemCamera.getWidth(), quadroImagemCamera.getHeight(), Image.SCALE_SMOOTH);
                        icon.setImage(scaledImage);
                        SwingUtilities.invokeLater(() -> quadroImagemCamera.setIcon(icon));
                    } else {
                        quadroImagemCamera.setIcon(null);
                        quadroImagemCamera.setHorizontalAlignment((int) CENTER_ALIGNMENT);
                        quadroImagemCamera.setVerticalAlignment((int) CENTER_ALIGNMENT);
                        quadroImagemCamera.setText("Carregando imagem...");
                    }
                    Thread.sleep(40);
                } catch (InterruptedException ex) {
                    Logger.getLogger(RCBM001srcFormularioAcesso.class.getName()).log(Level.SEVERE, null, ex);
                    break;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }).start();
    }

    private void desligarCamera() {
        if (webcam != null && webcam.isOpen()) {
            try {
                webcam.close();
                cameraLigada = false;
                SwingUtilities.invokeLater(() -> {
                    quadroImagemCamera.setIcon(null);
                    quadroImagemCamera.setText("Câmera desligada.");
                    quadroImagemCamera.setHorizontalAlignment((int) CENTER_ALIGNMENT);
                    quadroImagemCamera.setVerticalAlignment((int) CENTER_ALIGNMENT);
                });

            } catch (WebcamException e) {
                e.printStackTrace();
            }
        }
    }

    private void tirarFoto() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH-mm-ss");
        String dataHoraAtual = dateFormat.format(new Date());

        try {
            if (webcam == null || !webcam.isOpen()) {
                System.out.println("Webcam não está aberta.");
                return;
            }

            BufferedImage image = webcam.getImage();
            if (image == null) {
                System.out.println("Não foi possível capturar a imagem.");
                return;
            }

            String pastaDestino = "G:\\Controle de acesso - Portaria\\Imagens de acesso";
            File pasta = new File(pastaDestino);
            if (!pasta.exists()) {
                boolean criada = pasta.mkdirs();
                if (!criada) {
                    System.out.println("Não foi possível criar a pasta.");
                    return;
                }
            }

            String nomeArquivo = String.format("imagemSeguranca_%s_%s.jpg", txtNomeVisitante.getText(), dataHoraAtual);
            File file = new File(pastaDestino, nomeArquivo);
            try {
                ImageIO.write(image, "JPG", file);
                setCaminhoImagem(file.getAbsolutePath());
            } catch (IOException ex) {
                Logger.getLogger(RCBM001srcFormularioAcesso.class.getName()).log(Level.SEVERE, null, ex);
            }

        } catch (WebcamException e) {
            e.printStackTrace();
        }
    }

    private void exibeImagemPadrao() {
        try {
            quadroImagemCamera.setText("");
            quadroImagemCamera.setHorizontalAlignment((int) CENTER_ALIGNMENT);
            quadroImagemCamera.setVerticalAlignment((int) CENTER_ALIGNMENT);
            BufferedImage imagemPadrao = ImageIO.read(getClass().getResource("/Objects/user_160x160.png"));
            BufferedImage imagemRedimensionada = redimensionaImagem(imagemPadrao, 100, 100);
            quadroImagemCamera.setIcon(new ImageIcon(imagemRedimensionada));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private BufferedImage redimensionaImagem(BufferedImage imagem, int largura, int altura) {
        Image imagemTemp = imagem.getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
        BufferedImage imagemRedimensionada = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = imagemRedimensionada.createGraphics();
        g2d.drawImage(imagemTemp, 0, 0, null);
        g2d.dispose();
        return imagemRedimensionada;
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

    private void desligaPesquisaEdicao() {
        if (isEhEdicao()) {
            btnPesquisarRegistro.setEnabled(false);
            fmtTxtCPFPesquisa.setEnabled(false);
            cbxCartao.setEnabled(false);
            btnFiltroCartao.setEnabled(false);
        }
    }

    private void adicionaMascaraNosInputs() {
        setMascara(fmtTxtCPF, "###.###.###-##");
        setMascara(fmtTxtCPFPesquisa, "###.###.###-##");

        setMascara(fmtTxtHoraEntrada, "##:##");
        setMascara(fmtTxtHoraSaida, "##:##");
        adicionaMascaraNoInputDePlaca();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollPane1 = new java.awt.ScrollPane();
        jPanel1 = new javax.swing.JPanel();
        lblNomeVisitante = new javax.swing.JLabel();
        lblCPF = new javax.swing.JLabel();
        lblPlaca = new javax.swing.JLabel();
        txtNomeVisitante = new javax.swing.JTextField();
        fmtTxtCPF = new javax.swing.JFormattedTextField();
        fmtTxtPlaca = new javax.swing.JFormattedTextField();
        lblImagemDaCamera = new javax.swing.JLabel();
        quadroImagemCamera = new javax.swing.JLabel();
        btnTirarFoto = new javax.swing.JButton();
        btnAnexarFoto = new javax.swing.JButton();
        btnLigarDesligarCamera = new javax.swing.JButton();
        lblCampoObrigatorioNomeVisitante = new javax.swing.JLabel();
        lblCampoObrigatorioCPF = new javax.swing.JLabel();
        pnlDadosProfissionais = new javax.swing.JPanel();
        lblMotivoVisita = new javax.swing.JLabel();
        lblEmpresa = new javax.swing.JLabel();
        txtMotivoVisita = new javax.swing.JTextField();
        txtEmpresa = new javax.swing.JTextField();
        lblHoraEntrada = new javax.swing.JLabel();
        lblHoraSaida = new javax.swing.JLabel();
        fmtTxtHoraEntrada = new javax.swing.JFormattedTextField();
        fmtTxtHoraSaida = new javax.swing.JFormattedTextField();
        lblNumeroCartao = new javax.swing.JLabel();
        txtResponsavelInterno = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnPesquisarResponsavel = new javax.swing.JButton();
        cbxNumeroCartao = new javax.swing.JComboBox<>();
        lblCampoNomeEmpresaObrigatorio = new javax.swing.JLabel();
        btnSalvar = new javax.swing.JButton();
        pnlPesquisaRegistro = new javax.swing.JPanel();
        fmtTxtCPFPesquisa = new javax.swing.JFormattedTextField();
        btnPesquisarRegistro = new javax.swing.JButton();
        lblCPFPesquisa1 = new javax.swing.JLabel();
        cbxCartao = new javax.swing.JComboBox<>();
        btnFiltroCartao = new javax.swing.JButton();
        lblCartao = new javax.swing.JLabel();
        pnlDadosPorteiro = new javax.swing.JPanel();
        txtDadosPorteiroSaida = new javax.swing.JTextField();
        txtDadosPorteiroEntrada = new javax.swing.JTextField();
        lblNomePorteiroEntrada = new javax.swing.JLabel();
        lblNomePorteiroSaida = new javax.swing.JLabel();
        btnAbrirModalPorteiroEntrada = new javax.swing.JButton();
        btnAbrirModalPorteiroSaida = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Controle de entrada e saída de acesso");
        setName("RCBM001"); // NOI18N

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Dados pessoais:"));

        lblNomeVisitante.setText("Nome visitante:");

        lblCPF.setText("CPF:");

        lblPlaca.setText("Placa do veículo:");

        txtNomeVisitante.setToolTipText("");
        txtNomeVisitante.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNomeVisitanteActionPerformed(evt);
            }
        });

        fmtTxtCPF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fmtTxtCPFActionPerformed(evt);
            }
        });

        fmtTxtPlaca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fmtTxtPlacaActionPerformed(evt);
            }
        });

        lblImagemDaCamera.setText("Imagem da câmera:");

        quadroImagemCamera.setText("                  Imagem da câmera");
        quadroImagemCamera.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnTirarFoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_accept.gif"))); // NOI18N
        btnTirarFoto.setText("Tirar foto.");
        btnTirarFoto.setEnabled(false);
        btnTirarFoto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTirarFotoActionPerformed(evt);
            }
        });

        btnAnexarFoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_attachment.gif"))); // NOI18N
        btnAnexarFoto.setText("Anexar foto.");
        btnAnexarFoto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnexarFotoActionPerformed(evt);
            }
        });

        btnLigarDesligarCamera.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        btnLigarDesligarCamera.setText("Pressione para ligar a câmera.");
        btnLigarDesligarCamera.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLigarDesligarCameraActionPerformed(evt);
            }
        });

        lblCampoObrigatorioNomeVisitante.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioNomeVisitante.setToolTipText("Campo \"Nome visitante\" é obrigatório");

        lblCampoObrigatorioCPF.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioCPF.setToolTipText("Campo \"CPF\" é obrigatório");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPlaca)
                            .addComponent(fmtTxtPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(lblNomeVisitante)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblCampoObrigatorioNomeVisitante))
                            .addComponent(txtNomeVisitante, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(fmtTxtCPF, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblCPF)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCampoObrigatorioCPF)))
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnTirarFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLigarDesligarCamera, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAnexarFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addComponent(lblImagemDaCamera))
                    .addComponent(quadroImagemCamera, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(btnTirarFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(btnLigarDesligarCamera, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(btnAnexarFoto, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblNomeVisitante)
                                .addComponent(lblCampoObrigatorioNomeVisitante))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtNomeVisitante, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lblCampoObrigatorioCPF)
                                .addComponent(lblCPF, javax.swing.GroupLayout.Alignment.TRAILING))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(fmtTxtCPF, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(12, 12, 12)
                            .addComponent(lblPlaca)
                            .addGap(6, 6, 6)
                            .addComponent(fmtTxtPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(lblImagemDaCamera)
                            .addGap(6, 6, 6)
                            .addComponent(quadroImagemCamera, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(16, 16, 16))
        );

        pnlDadosProfissionais.setBorder(javax.swing.BorderFactory.createTitledBorder("Dados profissionais:"));

        lblMotivoVisita.setText("Motivo da visita:");

        lblEmpresa.setText("Empresa:");

        txtMotivoVisita.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMotivoVisitaActionPerformed(evt);
            }
        });

        lblHoraEntrada.setText("Hora da entrada:");

        lblHoraSaida.setText("Hora da saída:");

        lblNumeroCartao.setText("Número do cartão de visitante:");

        txtResponsavelInterno.setEnabled(false);

        jLabel1.setText("Nome do responsável:");

        btnPesquisarResponsavel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnPesquisarResponsavel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesquisarResponsavelActionPerformed(evt);
            }
        });

        cbxNumeroCartao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10" }));

        lblCampoNomeEmpresaObrigatorio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoNomeEmpresaObrigatorio.setToolTipText("Campo \"Nome empresa\" é obrigatório");

        javax.swing.GroupLayout pnlDadosProfissionaisLayout = new javax.swing.GroupLayout(pnlDadosProfissionais);
        pnlDadosProfissionais.setLayout(pnlDadosProfissionaisLayout);
        pnlDadosProfissionaisLayout.setHorizontalGroup(
            pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDadosProfissionaisLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlDadosProfissionaisLayout.createSequentialGroup()
                        .addComponent(txtMotivoVisita, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(fmtTxtHoraEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlDadosProfissionaisLayout.createSequentialGroup()
                        .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlDadosProfissionaisLayout.createSequentialGroup()
                                .addComponent(lblMotivoVisita)
                                .addGap(177, 177, 177))
                            .addGroup(pnlDadosProfissionaisLayout.createSequentialGroup()
                                .addComponent(lblEmpresa)
                                .addGap(75, 75, 75)))
                        .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblHoraEntrada)
                            .addComponent(lblHoraSaida))
                        .addGap(69, 69, 69))
                    .addGroup(pnlDadosProfissionaisLayout.createSequentialGroup()
                        .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblCampoNomeEmpresaObrigatorio)
                            .addComponent(txtEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(fmtTxtHoraSaida, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(56, 56, 56)
                .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblNumeroCartao)
                    .addGroup(pnlDadosProfissionaisLayout.createSequentialGroup()
                        .addComponent(txtResponsavelInterno, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnPesquisarResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1)
                    .addComponent(cbxNumeroCartao, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlDadosProfissionaisLayout.setVerticalGroup(
            pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDadosProfissionaisLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMotivoVisita)
                    .addComponent(lblHoraEntrada)
                    .addComponent(lblNumeroCartao))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlDadosProfissionaisLayout.createSequentialGroup()
                        .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtMotivoVisita, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                            .addComponent(fmtTxtHoraEntrada)
                            .addComponent(cbxNumeroCartao))
                        .addGap(18, 18, 18)
                        .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblEmpresa)
                            .addComponent(lblHoraSaida)
                            .addComponent(jLabel1)))
                    .addComponent(lblCampoNomeEmpresaObrigatorio))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDadosProfissionaisLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnPesquisarResponsavel, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(txtResponsavelInterno)
                    .addComponent(txtEmpresa)
                    .addComponent(fmtTxtHoraSaida))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnSalvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_accept.gif"))); // NOI18N
        btnSalvar.setText("Salvar informações.");
        btnSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarActionPerformed(evt);
            }
        });

        pnlPesquisaRegistro.setBorder(javax.swing.BorderFactory.createTitledBorder("Pesquisar registro:"));

        btnPesquisarRegistro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnPesquisarRegistro.setToolTipText("Filtre por CPF:");
        btnPesquisarRegistro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPesquisarRegistroActionPerformed(evt);
            }
        });

        lblCPFPesquisa1.setText("Informe o CPF:");

        cbxCartao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08" }));

        btnFiltroCartao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnFiltroCartao.setToolTipText("Filtre por número de cartão");
        btnFiltroCartao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltroCartaoActionPerformed(evt);
            }
        });

        lblCartao.setText("Selecione o cartão:");

        javax.swing.GroupLayout pnlPesquisaRegistroLayout = new javax.swing.GroupLayout(pnlPesquisaRegistro);
        pnlPesquisaRegistro.setLayout(pnlPesquisaRegistroLayout);
        pnlPesquisaRegistroLayout.setHorizontalGroup(
            pnlPesquisaRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPesquisaRegistroLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(pnlPesquisaRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPesquisaRegistroLayout.createSequentialGroup()
                        .addComponent(fmtTxtCPFPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11)
                        .addComponent(btnPesquisarRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblCPFPesquisa1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlPesquisaRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlPesquisaRegistroLayout.createSequentialGroup()
                        .addComponent(cbxCartao, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnFiltroCartao, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblCartao, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        pnlPesquisaRegistroLayout.setVerticalGroup(
            pnlPesquisaRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPesquisaRegistroLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(pnlPesquisaRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCPFPesquisa1)
                    .addComponent(lblCartao))
                .addGap(4, 4, 4)
                .addGroup(pnlPesquisaRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(fmtTxtCPFPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPesquisarRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlPesquisaRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cbxCartao, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnFiltroCartao, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        pnlDadosPorteiro.setBorder(javax.swing.BorderFactory.createTitledBorder("Dados de liberação"));

        txtDadosPorteiroSaida.setEnabled(false);
        txtDadosPorteiroSaida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDadosPorteiroSaidaActionPerformed(evt);
            }
        });

        txtDadosPorteiroEntrada.setEnabled(false);
        txtDadosPorteiroEntrada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDadosPorteiroEntradaActionPerformed(evt);
            }
        });

        lblNomePorteiroEntrada.setText("Nome do porteiro de entrada:");

        lblNomePorteiroSaida.setText("Nome do porteiro de saída:");

        btnAbrirModalPorteiroEntrada.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnAbrirModalPorteiroEntrada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbrirModalPorteiroEntradaActionPerformed(evt);
            }
        });

        btnAbrirModalPorteiroSaida.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnAbrirModalPorteiroSaida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbrirModalPorteiroSaidaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlDadosPorteiroLayout = new javax.swing.GroupLayout(pnlDadosPorteiro);
        pnlDadosPorteiro.setLayout(pnlDadosPorteiroLayout);
        pnlDadosPorteiroLayout.setHorizontalGroup(
            pnlDadosPorteiroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDadosPorteiroLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDadosPorteiroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(lblNomePorteiroEntrada, javax.swing.GroupLayout.DEFAULT_SIZE, 207, Short.MAX_VALUE)
                    .addComponent(txtDadosPorteiroEntrada))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAbrirModalPorteiroEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlDadosPorteiroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDadosPorteiroLayout.createSequentialGroup()
                        .addComponent(lblNomePorteiroSaida, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDadosPorteiroLayout.createSequentialGroup()
                        .addComponent(txtDadosPorteiroSaida)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAbrirModalPorteiroSaida, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        pnlDadosPorteiroLayout.setVerticalGroup(
            pnlDadosPorteiroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDadosPorteiroLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDadosPorteiroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNomePorteiroSaida)
                    .addComponent(lblNomePorteiroEntrada))
                .addGroup(pnlDadosPorteiroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDadosPorteiroLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlDadosPorteiroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnAbrirModalPorteiroSaida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(pnlDadosPorteiroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtDadosPorteiroEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnAbrirModalPorteiroEntrada, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(pnlDadosPorteiroLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtDadosPorteiroSaida, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(pnlDadosPorteiro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSalvar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlDadosProfissionais, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlPesquisaRegistro, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(pnlPesquisaRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlDadosProfissionais, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(pnlDadosPorteiro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(btnSalvar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private boolean isTempoValido(String horario) {
        try {
            LocalTime.parse(horario, DateTimeFormatter.ofPattern("HH:mm"));
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    private void fmtTxtCPFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fmtTxtCPFActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fmtTxtCPFActionPerformed

    private void btnLigarDesligarCameraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLigarDesligarCameraActionPerformed
        if (isCameraLigada()) {
            setCameraLigada(false);
            btnLigarDesligarCamera.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif")));
            btnLigarDesligarCamera.setText("Pressione para ligar a câmera.");
            btnTirarFoto.setEnabled(false);
            btnAnexarFoto.setEnabled(true);
            desligarCamera();
        } else {
            setCameraLigada(true);
            btnAnexarFoto.setEnabled(false);
            btnLigarDesligarCamera.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_verde.gif")));
            btnLigarDesligarCamera.setText("Pressione para desligar a câmera.");
            btnLigarDesligarCamera.setEnabled(false);
            btnTirarFoto.setEnabled(true);
            iniciarCamera();
            inicializaVideoCamera();
        }
        btnLigarDesligarCamera.setEnabled(true);

    }//GEN-LAST:event_btnLigarDesligarCameraActionPerformed

    private void btnAnexarFotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnexarFotoActionPerformed
        JFileChooser fileChooser = new JFileChooser();

        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                String caminhoDaImagem = file.getAbsolutePath();
                BufferedImage imagem = ImageIO.read(file);

                int largura = 240;
                int altura = 110;

                BufferedImage imagemRedimensionada = new BufferedImage(212, 178, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = imagemRedimensionada.createGraphics();
                setCaminhoImagem(caminhoDaImagem);

                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2d.drawImage(imagem, 0, 0, largura, altura, null);
                g2d.dispose();

                quadroImagemCamera.setText("");
                quadroImagemCamera.setIcon(new ImageIcon(imagemRedimensionada));
                quadroImagemCamera.repaint();
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao carregar a imagem", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_btnAnexarFotoActionPerformed

    private void fmtTxtPlacaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fmtTxtPlacaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fmtTxtPlacaActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        try {
            boolean sucesso = false;
            boolean sucessoAlteracaoCartao = false;
            AlbControleAcessoDAO objDAO = new AlbControleAcessoDAO();
            LocalDate dataAtual = LocalDate.now();
            DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            String diaAtual = dataAtual.format(formatadorData);
            String horaEntradaText = fmtTxtHoraEntrada.getText();
            String horaSaidaText = fmtTxtHoraSaida.getText();

            if (camposObrigatoriosPreenchidos()) {
                JOptionPane.showMessageDialog(this, "Os campos de nome visitante, CPF e empresa do visitante são obrigatórios.", "Preencha os campos obrigatórios.", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!ehCPFValido(fmtTxtCPF.getText())) {
                JOptionPane.showMessageDialog(this, "Informe um CPF válido!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (isEhBuscaPorCartao()) {
                if (!isTempoValido(horaSaidaText)) {
                    JOptionPane.showMessageDialog(this, "Informe uma hora de saída válida no formato HH:mm!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (!isTempoValido(horaEntradaText)) {
                    JOptionPane.showMessageDialog(this, "Informe uma hora de entrada válida no formato HH:mm!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String caminhoImagem = getObjPesquisaPorCartao().getCaminhoImagemVisitante();
                String caminhoImagemFinal = (caminhoImagem == null || caminhoImagem.isEmpty()) ? getCaminhoImagem() : caminhoImagem;

                sucessoAlteracaoCartao = objDAO.alterarAcesso(
                        getObjPesquisaPorCartao().getIdentificador(), getObjPesquisaPorCartao().getDataEntrada(), horaEntradaText,
                        diaAtual, horaSaidaText, txtNomeVisitante.getText(),
                        fmtTxtCPF.getText(), txtEmpresa.getText(), fmtTxtPlaca.getText(),
                        txtMotivoVisita.getText(), txtResponsavelInterno.getText(), getCaminhoImagem(),
                        getObjPesquisaPorCartao().getTipoPlaca(), cbxNumeroCartao.getSelectedItem().toString(), txtDadosPorteiroSaida.getText()
                );
                setEhBuscaPorCartao(false);
            } else {
                if (isEhEdicao()) {
                    if (!isTempoValido(horaSaidaText)) {
                        JOptionPane.showMessageDialog(this, "Informe uma hora de saída válida no formato HH:mm!", "Erro", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    if (!isTempoValido(horaEntradaText)) {
                        JOptionPane.showMessageDialog(this, "Informe uma hora de entrada válida no formato HH:mm!", "Erro", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    String caminhoImagem = getObjFormulario().getCaminhoImagemVisitante();
                    String caminhoImagemFinal = (caminhoImagem == null || caminhoImagem.isEmpty()) ? getCaminhoImagem() : caminhoImagem;

                    sucesso = objDAO.alterarAcesso(
                            getObjFormulario().getIdentificador(), getObjFormulario().getDataEntrada(), horaEntradaText,
                            diaAtual, horaSaidaText, txtNomeVisitante.getText(),
                            fmtTxtCPF.getText(), txtEmpresa.getText(), fmtTxtPlaca.getText(),
                            txtMotivoVisita.getText(), txtResponsavelInterno.getText(), caminhoImagemFinal,
                            getObjFormulario().getTipoPlaca(), cbxNumeroCartao.getSelectedItem().toString(), txtDadosPorteiroSaida.getText()
                    );
                } else {
                    if (!isTempoValido(horaEntradaText)) {
                        JOptionPane.showMessageDialog(this, "Informe uma hora de entrada válida no formato HH:mm!", "Erro", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    sucesso = objDAO.registrarEntrada(
                            diaAtual, horaEntradaText, txtNomeVisitante.getText(),
                            fmtTxtCPF.getText(), txtEmpresa.getText(),
                            fmtTxtPlaca.getText(), txtMotivoVisita.getText(), txtResponsavelInterno.getText(),
                            getCaminhoImagem(), getTipoPlaca(), cbxNumeroCartao.getSelectedItem().toString(), txtDadosPorteiroEntrada.getText(), txtDadosPorteiroSaida.getText());
                }

            }

            if (sucesso || sucessoAlteracaoCartao) {
                int resposta = JOptionPane.showConfirmDialog(this, "Acesso registrado com sucesso. Deseja fechar a tela?", "Confirmação", JOptionPane.YES_NO_OPTION);
                if (resposta == JOptionPane.YES_OPTION) {
                    limpaVariaveis();
                    desligarCamera();
                    limparCampos();
                    this.dispose();
                } else {
                    desligarCamera();
                    limparCampos();
                }

                if (getSrcTela() != null) {
                    getSrcTela().dispose();

                    RCBM002srcListagemAcesso srcTelaListagemAtualizada = new RCBM002srcListagemAcesso();
                    centralizarNaTela(srcTelaListagemAtualizada);
                    srcTelaListagemAtualizada.toFront();
                    srcTelaListagemAtualizada.setVisible(true);
                } else {
                    RCBM002srcListagemAcesso srcTelaListagemAtualizada = new RCBM002srcListagemAcesso();
                    centralizarNaTela(srcTelaListagemAtualizada);
                    srcTelaListagemAtualizada.toFront();
                    srcTelaListagemAtualizada.setVisible(true);
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(RCBM001srcFormularioAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(RCBM001srcFormularioAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(RCBM001srcFormularioAcesso.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ParseException ex) {
            Logger.getLogger(RCBM001srcFormularioAcesso.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnTirarFotoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTirarFotoActionPerformed
        if (isCameraLigada()) {
            tirarFoto();
            JOptionPane.showMessageDialog(this, "A imagem foi armazenada na pasta: G:\\Controle de acesso - Portaria\\Imagens de acesso. Foto do visitante tirada com sucesso!", "Foto capturada com sucesso.", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnTirarFotoActionPerformed

    protected void atualizarNomeResponsavel(String campoDesejado) {
        if (campoDesejado.contains("RESPONSAVEL")) {
            txtResponsavelInterno.setText(RCBM003srcPesquisarColaboradorInterno.getResponsavelSelecionado());
        }

        if (campoDesejado.contains("PORTEIRO_ENTRADA")) {
            txtDadosPorteiroEntrada.setText(RCBM003srcPesquisarColaboradorInterno.getPorteiroEntrada());
        }

        if (campoDesejado.contains("PORTEIRO_SAIDA")) {
            txtDadosPorteiroSaida.setText(RCBM003srcPesquisarColaboradorInterno.getPorteiroSaida());
        }
    }

    private void configuraInputsNaEdicao() {
        quadroImagemCamera.setIcon(null);
        txtNomeVisitante.setText(getObjFormulario().getNomeVisitante());
        txtResponsavelInterno.setText(getObjFormulario().getNomeResponsavel());
        txtEmpresa.setText(getObjFormulario().getEmpresa());
        fmtTxtCPF.setText(getObjFormulario().getCPF());
        fmtTxtPlaca.setText(getObjFormulario().getPlaca());
        cbxNumeroCartao.setSelectedItem(getObjFormulario().getNumeroCartao());
        txtMotivoVisita.setText(getObjFormulario().getDestino());
        fmtTxtHoraEntrada.setText(getObjFormulario().getHoraEntrada());
        txtDadosPorteiroEntrada.setText(getObjFormulario().getNomePorteiroEntrada());
        txtDadosPorteiroSaida.setText(getObjFormulario().getNomePorteiroSaida());

        if (fmtTxtHoraSaida.getText().contains("__:__")) {
            setIndicaHorarioAtualDeSaida();
        } else {
            fmtTxtHoraSaida.setText(getObjFormulario().getHoraSaida());
        }

        String caminhoDaImagem = getObjFormulario().getCaminhoImagemVisitante();
        if (caminhoDaImagem != null) {
            quadroImagemCamera.setText("");

            ImageIcon icon = new ImageIcon(getObjFormulario().getCaminhoImagemVisitante());
            BufferedImage imagemOriginal = new BufferedImage(
                    icon.getIconWidth(),
                    icon.getIconHeight(),
                    BufferedImage.TYPE_INT_ARGB);
            Graphics g = imagemOriginal.createGraphics();
            icon.paintIcon(null, g, 0, 0);
            g.dispose();

            BufferedImage imagemRedimensionada = redimensionaImagem(imagemOriginal, 212, 178);
            quadroImagemCamera.setIcon(new ImageIcon(imagemRedimensionada));

        } else {
            try {
                quadroImagemCamera.setText("");
                quadroImagemCamera.setHorizontalAlignment((int) CENTER_ALIGNMENT);
                quadroImagemCamera.setVerticalAlignment((int) CENTER_ALIGNMENT);
                BufferedImage imagemPadrao = ImageIO.read(getClass().getResource("/Objects/user_160x160.png"));
                BufferedImage imagemRedimensionada = redimensionaImagem(imagemPadrao, 100, 100);
                quadroImagemCamera.setIcon(new ImageIcon(imagemRedimensionada));
            } catch (IOException ex) {
                Logger.getLogger(RCBM001srcFormularioAcesso.class
                        .getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    private void btnPesquisarResponsavelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarResponsavelActionPerformed
        RCBM003srcPesquisarColaboradorInterno tela = new RCBM003srcPesquisarColaboradorInterno(RCBM001srcFormularioAcesso.this, campoModalResponsavel);
        tela.setVisible(true);
        tela.toFront();
        txtResponsavelInterno.setText(tela.getResponsavelSelecionado());
    }//GEN-LAST:event_btnPesquisarResponsavelActionPerformed

    private void txtMotivoVisitaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMotivoVisitaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMotivoVisitaActionPerformed

    private void btnPesquisarRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPesquisarRegistroActionPerformed
        try {
            String cpfInformado = fmtTxtCPFPesquisa.getText();
            AlbControleAcessoDTO objControleAcesso = null;

            if (cpfInformado.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe um CPF para pesquisa.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            AlbControleAcessoDAO objDAO = new AlbControleAcessoDAO();
            objControleAcesso = objDAO.filtrarAcessoPorCPF(fmtTxtCPFPesquisa.getText());
            if (objControleAcesso != null) {
                fmtTxtHoraEntrada.setEnabled(true);
                fmtTxtHoraSaida.setEnabled(false);

                setIndicaHorarioAtualDeEntrada();

                txtNomeVisitante.setText(objControleAcesso.getNomeVisitante());
                fmtTxtCPF.setText(objControleAcesso.getCPF());
                fmtTxtPlaca.setText(objControleAcesso.getPlaca());
                txtEmpresa.setText(objControleAcesso.getEmpresa());

                quadroImagemCamera.setText("");
                ImageIcon icon = new ImageIcon(objControleAcesso.getCaminhoImagemVisitante());
                setCaminhoImagem(objControleAcesso.getCaminhoImagemVisitante());
                BufferedImage imagemOriginal = new BufferedImage(
                        icon.getIconWidth(),
                        icon.getIconHeight(),
                        BufferedImage.TYPE_INT_ARGB);
                Graphics g = imagemOriginal.createGraphics();
                icon.paintIcon(null, g, 0, 0);
                g.dispose();

                BufferedImage imagemRedimensionada = redimensionaImagem(imagemOriginal, 212, 178);
                quadroImagemCamera.setIcon(new ImageIcon(imagemRedimensionada));

                fmtTxtCPFPesquisa.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Nenhum registro encontrado por este CPF.", "Não há registro encontrado.", JOptionPane.ERROR_MESSAGE);

            }
        } catch (SQLException | IOException | ClassNotFoundException ex) {
            Logger.getLogger(RCBM001srcFormularioAcesso.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnPesquisarRegistroActionPerformed

    private void btnAbrirModalPorteiroEntradaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirModalPorteiroEntradaActionPerformed
        RCBM003srcPesquisarColaboradorInterno tela = new RCBM003srcPesquisarColaboradorInterno(RCBM001srcFormularioAcesso.this, campoModalPorteiroEntrada);
        tela.setVisible(true);
        tela.toFront();
        txtDadosPorteiroEntrada.setText(tela.getPorteiroEntrada());
    }//GEN-LAST:event_btnAbrirModalPorteiroEntradaActionPerformed

    private void btnAbrirModalPorteiroSaidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbrirModalPorteiroSaidaActionPerformed
        RCBM003srcPesquisarColaboradorInterno tela = new RCBM003srcPesquisarColaboradorInterno(RCBM001srcFormularioAcesso.this, campoModalPorteiroSaida);
        tela.setVisible(true);
        tela.toFront();
        txtDadosPorteiroSaida.setText(tela.getPorteiroSaida());
    }//GEN-LAST:event_btnAbrirModalPorteiroSaidaActionPerformed

    private void txtDadosPorteiroEntradaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDadosPorteiroEntradaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDadosPorteiroEntradaActionPerformed

    private void txtDadosPorteiroSaidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDadosPorteiroSaidaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDadosPorteiroSaidaActionPerformed

    private void txtNomeVisitanteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeVisitanteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNomeVisitanteActionPerformed

    private void btnFiltroCartaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltroCartaoActionPerformed
        try {
            int valorSelecionado = Integer.parseInt(cbxCartao.getSelectedItem().toString());
            AlbControleAcessoDTO objControleAcesso = null;

            AlbControleAcessoDAO objDAO = new AlbControleAcessoDAO();
            objControleAcesso = objDAO.filtrarAcessoPorCartao(valorSelecionado);
            setObjPesquisaPorCartao(objControleAcesso);
            if (getObjPesquisaPorCartao() != null) {
                fmtTxtHoraEntrada.setEnabled(false);
                fmtTxtHoraSaida.setEnabled(true);

                setEhBuscaPorCartao(true);

                setIndicaHorarioAtualDeSaida();

                txtNomeVisitante.setText(getObjPesquisaPorCartao().getNomeVisitante());
                fmtTxtCPF.setText(getObjPesquisaPorCartao().getCPF());
                fmtTxtPlaca.setText(getObjPesquisaPorCartao().getPlaca());
                txtEmpresa.setText(getObjPesquisaPorCartao().getEmpresa());
                txtMotivoVisita.setText(getObjPesquisaPorCartao().getDestino());
                quadroImagemCamera.setText("");
                txtDadosPorteiroEntrada.setText(getObjPesquisaPorCartao().getNomePorteiroEntrada());
                txtResponsavelInterno.setText(getObjPesquisaPorCartao().getNomeResponsavel());
                cbxNumeroCartao.setSelectedItem(getObjPesquisaPorCartao().getNumeroCartao());
                fmtTxtHoraEntrada.setText(getObjPesquisaPorCartao().getHoraEntrada());
                setCaminhoImagem(getObjPesquisaPorCartao().getCaminhoImagemVisitante());

                String caminhoDaImagem = null;
                caminhoDaImagem = getObjPesquisaPorCartao().getCaminhoImagemVisitante();
                if (caminhoDaImagem != null) {
                    ImageIcon icon = new ImageIcon(getObjPesquisaPorCartao().getCaminhoImagemVisitante());
                    setCaminhoImagem(getObjPesquisaPorCartao().getCaminhoImagemVisitante());
                    BufferedImage imagemOriginal = new BufferedImage(
                            icon.getIconWidth(),
                            icon.getIconHeight(),
                            BufferedImage.TYPE_INT_ARGB);
                    Graphics g = imagemOriginal.createGraphics();
                    icon.paintIcon(null, g, 0, 0);
                    g.dispose();
                    BufferedImage imagemRedimensionada = redimensionaImagem(imagemOriginal, 212, 178);
                    quadroImagemCamera.setIcon(new ImageIcon(imagemRedimensionada));
                } else {
                    try {
                        quadroImagemCamera.setText("");
                        quadroImagemCamera.setHorizontalAlignment((int) CENTER_ALIGNMENT);
                        quadroImagemCamera.setVerticalAlignment((int) CENTER_ALIGNMENT);
                        BufferedImage imagemPadrao = ImageIO.read(getClass().getResource("/Objects/user_160x160.png"));
                        BufferedImage imagemRedimensionada = redimensionaImagem(imagemPadrao, 100, 100);
                        quadroImagemCamera.setIcon(new ImageIcon(imagemRedimensionada));
                    } catch (IOException ex) {
                        Logger.getLogger(RCBM001srcFormularioAcesso.class
                                .getName()).log(Level.SEVERE, null, ex);
                    }
                }
                fmtTxtCPFPesquisa.setText("");
                cbxCartao.setSelectedIndex(0);
            } else {
                JOptionPane.showMessageDialog(this, "Nenhum registro encontrado por este cartão.", "Não há registro encontrado.", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException | IOException | ClassNotFoundException ex) {
            Logger.getLogger(RCBM001srcFormularioAcesso.class
                    .getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnFiltroCartaoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbrirModalPorteiroEntrada;
    private javax.swing.JButton btnAbrirModalPorteiroSaida;
    private javax.swing.JButton btnAnexarFoto;
    private javax.swing.JButton btnFiltroCartao;
    private javax.swing.JButton btnLigarDesligarCamera;
    private javax.swing.JButton btnPesquisarRegistro;
    private javax.swing.JButton btnPesquisarResponsavel;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnTirarFoto;
    private javax.swing.JComboBox<String> cbxCartao;
    private javax.swing.JComboBox<String> cbxNumeroCartao;
    private javax.swing.JFormattedTextField fmtTxtCPF;
    private javax.swing.JFormattedTextField fmtTxtCPFPesquisa;
    private javax.swing.JFormattedTextField fmtTxtHoraEntrada;
    private javax.swing.JFormattedTextField fmtTxtHoraSaida;
    private javax.swing.JFormattedTextField fmtTxtPlaca;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblCPF;
    private javax.swing.JLabel lblCPFPesquisa1;
    private javax.swing.JLabel lblCampoNomeEmpresaObrigatorio;
    private javax.swing.JLabel lblCampoObrigatorioCPF;
    private javax.swing.JLabel lblCampoObrigatorioNomeVisitante;
    private javax.swing.JLabel lblCartao;
    private javax.swing.JLabel lblEmpresa;
    private javax.swing.JLabel lblHoraEntrada;
    private javax.swing.JLabel lblHoraSaida;
    private javax.swing.JLabel lblImagemDaCamera;
    private javax.swing.JLabel lblMotivoVisita;
    private javax.swing.JLabel lblNomePorteiroEntrada;
    private javax.swing.JLabel lblNomePorteiroSaida;
    private javax.swing.JLabel lblNomeVisitante;
    private javax.swing.JLabel lblNumeroCartao;
    private javax.swing.JLabel lblPlaca;
    private javax.swing.JPanel pnlDadosPorteiro;
    private javax.swing.JPanel pnlDadosProfissionais;
    private javax.swing.JPanel pnlPesquisaRegistro;
    private javax.swing.JLabel quadroImagemCamera;
    private java.awt.ScrollPane scrollPane1;
    private javax.swing.JTextField txtDadosPorteiroEntrada;
    private javax.swing.JTextField txtDadosPorteiroSaida;
    private javax.swing.JTextField txtEmpresa;
    private javax.swing.JTextField txtMotivoVisita;
    private javax.swing.JTextField txtNomeVisitante;
    private javax.swing.JTextField txtResponsavelInterno;
    // End of variables declaration//GEN-END:variables
}
