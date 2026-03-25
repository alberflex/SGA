package Screen.SegurancaTrabalho;

import br.com.alberflex.model.dao.AlbControleVeiculoDAO;
import br.com.alberflex.model.dao.AlbVeiculoDAO;
import br.com.alberflex.model.dto.AlbControleVeiculosDTO;
import br.com.alberflex.model.dto.AlbVeiculoDTO;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;

/* @author gustavo.maia */
public class RCBM004srcFormularioVeiculos extends javax.swing.JFrame {

    private String caminhoImagemVeiculo;
    private final String campoModalReponsavelVeiculo = "VEICULO_SOLICITANTE";
    private final String campoModalLiberacaoVeiculo = "LIBERACAO_FROTA";
    private final String campoModalResponsavelRetorno = "AUTOMOVEL_APROVACAO";
    private final String campoModalMotoristaRetorno = "RETORNO_ACEITE";

    private AlbVeiculoDTO objControleVeiculoFiltroPlaca;
    private static RCBM004srcFormularioVeiculos instancia;
    private AlbControleVeiculosDTO objFormulario;
    private boolean ehEdicao;
    private RCBM005srcListagemVeiculos tabelaListagem;
    private AlbControleVeiculosDTO objFormularioEdicao;

    public RCBM004srcFormularioVeiculos(AlbControleVeiculosDTO objFormulario, boolean ehEdicao, RCBM005srcListagemVeiculos srcTela) {
        initComponents();
        setLocationRelativeTo(null);
        carregaPlacasVeiculos();
        adicionaMascaraNosInputs();
        indicaHorarioAtual(fmtTxtHorarioSaida);
        desativaInputsIniciais();

        this.objFormularioEdicao = objFormulario;
        this.ehEdicao = ehEdicao;
        this.tabelaListagem = srcTela;

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                limpaVariaveis();
                limpaFormulario();
            }
        });
        if (ehEdicao) {
            configuraInputsNaEdicao();

            if (objFormulario.getDataChegada() != null) {
                desativaInputs();
            }
        }
    }

    private void atualizaToolTip() {
        lblCampoObrigatorioHoraChegada.setToolTipText("");
        lblCampoObrigatorioKMFinal.setToolTipText("");
    }

    public RCBM005srcListagemVeiculos getTabelaListagem() {
        return tabelaListagem;
    }

    public void setTabelaListagem(RCBM005srcListagemVeiculos tabelaListagem) {
        this.tabelaListagem = tabelaListagem;
    }

    public AlbControleVeiculosDTO getObjFormularioEdicao() {
        return objFormularioEdicao;
    }

    public boolean isEhEdicao() {
        return ehEdicao;
    }

    public void setEhEdicao(boolean ehEdicao) {
        this.ehEdicao = ehEdicao;
    }

    public void setObjFormularioEdicao(AlbControleVeiculosDTO objFormularioEdicao) {
        this.objFormularioEdicao = objFormularioEdicao;
    }

    public AlbVeiculoDTO getObjControleVeiculoFiltroPlaca() {
        return objControleVeiculoFiltroPlaca;
    }

    public void setObjControleVeiculoFiltroPlaca(AlbVeiculoDTO objControleVeiculoFiltroPlaca) {
        this.objControleVeiculoFiltroPlaca = objControleVeiculoFiltroPlaca;
    }

    public String getCaminhoImagemVeiculo() {
        return caminhoImagemVeiculo;
    }

    public void setCaminhoImagemVeiculo(String caminhoImagemVeiculo) {
        this.caminhoImagemVeiculo = caminhoImagemVeiculo;
    }

    public static RCBM004srcFormularioVeiculos getInstancia(AlbControleVeiculosDTO objFormulario, boolean ehEdicao, RCBM005srcListagemVeiculos srcTela) {
        if (instancia == null) {
            instancia = new RCBM004srcFormularioVeiculos(objFormulario, ehEdicao, srcTela);
        } else {
            instancia.toFront();
        }
        return instancia;
    }

    private void desativaInputs() {
        cbxPlacaVeiculoFiltro.setEnabled(false);
        fmtTxtHorarioSaida.setEnabled(false);
        txtDestino.setEnabled(false);
        txtKMInicial.setEnabled(false);
        btnRealizarFiltroPlaca.setEnabled(false);
        btnBuscarResponsavel.setEnabled(false);
        btnBuscarResponsavelPorteiro.setEnabled(false);
        txtLocalizacao.setEnabled(false);
        txtKMfinal.setEnabled(false);
        fmtxtHorarioChegada.setEnabled(false);
        btnSalvarInformacoes.setEnabled(false);

        btnMotoristaRetorno.setEnabled(false);
        btnBuscaResponsavelEntrada.setEnabled(false);
    }

    private void desativaInputsIniciais() {
        cbxPlacaVeiculoFiltro.setEnabled(true);
        btnRealizarFiltroPlaca.setEnabled(true);
        fmtTxtHorarioSaida.setEnabled(false);
        txtDestino.setEnabled(false);
        txtKMInicial.setEnabled(false);
        btnBuscarResponsavel.setEnabled(false);
        btnBuscarResponsavelPorteiro.setEnabled(false);
        txtLocalizacao.setEnabled(false);
        txtKMfinal.setEnabled(false);
        fmtxtHorarioChegada.setEnabled(false);

        btnMotoristaRetorno.setEnabled(false);
        btnBuscaResponsavelEntrada.setEnabled(false);
    }

    private void limpaVariaveis() {
        objFormulario = null;
        quadroImagemVeiculo.setIcon(null);
        instancia = null;
    }

    private boolean verificaCamposObrigatoriosNoCadastro() {
        boolean registroAprovado = true;

        if (fmtTxtHorarioSaida.getText().isEmpty()
                || txtDestino.getText().isEmpty()
                || txtNomeResponsavelVeiculo.getText().isEmpty()
                || txtNomeResponsavelLiberacao.getText().isEmpty()) {
            registroAprovado = false;
        }

        return registroAprovado;
    }

    private boolean verificaCamposObrigatoriosNaEdicao() {
        boolean registroAprovado = true;

        if (fmtxtHorarioChegada.getText().isEmpty()
                || txtKMfinal.getText().isEmpty() || txtResponsavelEntrada.getText().isEmpty()) {
            registroAprovado = false;
        }

        return registroAprovado;
    }

    private void configuraInputsNaEdicao() {
        cbxPlacaVeiculoFiltro.setSelectedItem(getObjFormularioEdicao().getPlaca());
        fmtTxtHorarioSaida.setText(getObjFormularioEdicao().getHorarioSaida());
        txtDestino.setText(getObjFormularioEdicao().getDestino());
        txtKMInicial.setText(String.valueOf(getObjFormularioEdicao().getKmInicialVeiculo()));
        txtNomeResponsavelVeiculo.setText(getObjFormularioEdicao().getNomeResponsavelVeiculo());
        txtNomeResponsavelLiberacao.setText(getObjFormularioEdicao().getNomeResponsavelLiberacao());
        txtLocalizacao.setText(getObjFormularioEdicao().getLocalizacao());
        txtKMfinal.setText(String.valueOf(getObjFormularioEdicao().getKmFinalVeiculo()));

        txtResponsavelLiberacaoRetorno.setText(getObjFormularioEdicao().getNomeResponsavelRetornoMotorista());
        txtResponsavelEntrada.setText(getObjFormularioEdicao().getNomeResponsavelFinalizacaoRegistro());

        indicaHorarioAtual(fmtxtHorarioChegada);

        String caminhoDaImagem = getObjFormularioEdicao().getCaminhoImagem();
        if (caminhoDaImagem != null) {
            quadroImagemVeiculo.setText("");
            setCaminhoImagemVeiculo(caminhoDaImagem);

            ImageIcon icon = new ImageIcon(getObjFormularioEdicao().getCaminhoImagem());
            BufferedImage imagemOriginal = new BufferedImage(
                    icon.getIconWidth(),
                    icon.getIconHeight(),
                    BufferedImage.TYPE_INT_ARGB);
            Graphics g = imagemOriginal.createGraphics();
            icon.paintIcon(null, g, 0, 0);
            g.dispose();

            BufferedImage imagemRedimensionada = redimensionaImagem(imagemOriginal, 260, 155);
            quadroImagemVeiculo.setIcon(new ImageIcon(imagemRedimensionada));
        } else {
            quadroImagemVeiculo.setIcon(null);
            setCaminhoImagemVeiculo(null);
            quadroImagemVeiculo.setText("Cadastro sem imagem.");
            quadroImagemVeiculo.setHorizontalAlignment(JLabel.CENTER);
            quadroImagemVeiculo.setVerticalAlignment(JLabel.CENTER);
            quadroImagemVeiculo.repaint();
        }
        cbxPlacaVeiculoFiltro.setEnabled(false);
        fmtTxtHorarioSaida.setEnabled(false);
        txtDestino.setEnabled(false);
        txtKMInicial.setEnabled(false);
        btnRealizarFiltroPlaca.setEnabled(false);
        btnBuscarResponsavel.setEnabled(false);
        btnBuscarResponsavelPorteiro.setEnabled(false);
        txtLocalizacao.setEditable(false);
        btnMotoristaRetorno.setEnabled(false);
        btnBuscaResponsavelEntrada.setEnabled(false);

        fmtxtHorarioChegada.setEnabled(true);
        txtKMfinal.setEnabled(true);

        btnMotoristaRetorno.setEnabled(true);
        btnBuscaResponsavelEntrada.setEnabled(true);
    }

    private void limpaFormulario() {
        cbxPlacaVeiculoFiltro.setSelectedIndex(0);
        quadroImagemVeiculo.setIcon(null);
        setCaminhoImagemVeiculo(null);
        quadroImagemVeiculo.setText("Nenhum imagem encontrada.");
        quadroImagemVeiculo.setHorizontalAlignment(JLabel.CENTER);
        quadroImagemVeiculo.setVerticalAlignment(JLabel.CENTER);
        quadroImagemVeiculo.repaint();
        fmtTxtHorarioSaida.setText(null);
        fmtxtHorarioChegada.setText(null);
        txtDestino.setText(null);
        txtKMfinal.setText(null);
        txtKMInicial.setText(null);
        txtNomeResponsavelVeiculo.setText(null);
        txtNomeResponsavelLiberacao.setText(null);
    }

    private void indicaHorarioAtual(JFormattedTextField campoSolicitado) {
        LocalTime agora = LocalTime.now();
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("HH:mm");
        String horarioAtual = agora.format(formatador);
        campoSolicitado.setText(horarioAtual);
    }

    private void habilitaCamposNoFiltroPlacaCadastro() {
        fmtTxtHorarioSaida.setEnabled(true);
        txtDestino.setEnabled(true);
        txtLocalizacao.setEnabled(true);
        btnBuscarResponsavel.setEnabled(true);
        btnBuscarResponsavelPorteiro.setEnabled(true);
        btnMotoristaRetorno.setEnabled(true);
    }

    protected void atualizarNomeResponsavel(String campoDesejado) {
        if (campoDesejado.contains("VEICULO_SOLICITANTE")) {
            txtNomeResponsavelVeiculo.setText(RCBM003srcPesquisarColaboradorInterno.getResponsavelVeiculo());
        }

        if (campoDesejado.contains("LIBERACAO_FROTA")) {
            txtNomeResponsavelLiberacao.setText(RCBM003srcPesquisarColaboradorInterno.getLiberacaoVeiculo());
        }

        if (campoDesejado.contains("AUTOMOVEL_APROVACAO")) {
            txtResponsavelLiberacaoRetorno.setText(RCBM003srcPesquisarColaboradorInterno.getResponsavelFrota());
        }

        if (campoDesejado.contains("RETORNO_ACEITE")) {
            txtResponsavelEntrada.setText(RCBM003srcPesquisarColaboradorInterno.getResponsavelRetorno());
        }
    }

    private void carregaPlacasVeiculos() {
        try {
            AlbVeiculoDAO objDAO = new AlbVeiculoDAO();
            LinkedList<String> listaPlacas = objDAO.listarPlacasVeiculos();
            DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>(listaPlacas.toArray(new String[0]));

            cbxPlacaVeiculoFiltro.setModel(model);
        } catch (SQLException | IOException | ClassNotFoundException ex) {
            Logger.getLogger(RCBM007srcListagemVeiculosCadastrados.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private String obterDataAtual() {
        Date data = new Date();
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        return formato.format(data);
    }

    private BufferedImage redimensionaImagem(BufferedImage imagem, int largura, int altura) {
        Image imagemTemp = imagem.getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
        BufferedImage imagemRedimensionada = new BufferedImage(largura, altura, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = imagemRedimensionada.createGraphics();
        g2d.drawImage(imagemTemp, 0, 0, null);
        g2d.dispose();
        return imagemRedimensionada;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        pnlDadosVeiculo = new javax.swing.JPanel();
        lblHorarioSaida = new javax.swing.JLabel();
        lblHoraChegada = new javax.swing.JLabel();
        lblKMiniciais = new javax.swing.JLabel();
        lblKMFinais = new javax.swing.JLabel();
        fmtxtHorarioChegada = new javax.swing.JFormattedTextField();
        fmtTxtHorarioSaida = new javax.swing.JFormattedTextField();
        txtKMInicial = new javax.swing.JTextField();
        txtKMfinal = new javax.swing.JTextField();
        lblCampoObrigatorioHoraSaida = new javax.swing.JLabel();
        lblCampoObrigatorioHoraChegada = new javax.swing.JLabel();
        lblCampoObrigatorioHoraInicial = new javax.swing.JLabel();
        lblCampoObrigatorioKMFinal = new javax.swing.JLabel();
        txtDestino = new javax.swing.JTextField();
        lblDestino = new javax.swing.JLabel();
        lblCampoDestinoObrigatorio = new javax.swing.JLabel();
        lblLocalizacao = new javax.swing.JLabel();
        txtLocalizacao = new javax.swing.JTextField();
        lblCampoLocalizacaoObrigatorio = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblNomeResponsavelVeiculo = new javax.swing.JLabel();
        txtNomeResponsavelVeiculo = new javax.swing.JTextField();
        lblNomeResponsavelLiberacao = new javax.swing.JLabel();
        txtNomeResponsavelLiberacao = new javax.swing.JTextField();
        btnBuscarResponsavelPorteiro = new javax.swing.JButton();
        btnBuscarResponsavel = new javax.swing.JButton();
        lblCampoObrigatorioResponsavelVeiculo = new javax.swing.JLabel();
        lblCampoObrigatorioLiberacao = new javax.swing.JLabel();
        txtResponsavelEntrada = new javax.swing.JTextField();
        txtResponsavelLiberacaoRetorno = new javax.swing.JTextField();
        btnMotoristaRetorno = new javax.swing.JButton();
        btnBuscaResponsavelEntrada = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnSalvarInformacoes = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        lblPlacaFiltro = new javax.swing.JLabel();
        btnRealizarFiltroPlaca = new javax.swing.JButton();
        cbxPlacaVeiculoFiltro = new javax.swing.JComboBox<>();
        quadroImagemVeiculo = new javax.swing.JLabel();
        lblFotoVeiculo = new javax.swing.JLabel();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Formulário de E/S de veículos");
        setName("RCBM004srcFormularioVeiculos"); // NOI18N

        pnlDadosVeiculo.setBorder(javax.swing.BorderFactory.createTitledBorder("Dados do veículo:"));

        lblHorarioSaida.setText("Horário de saída:");

        lblHoraChegada.setText("Horário de chegada:");

        lblKMiniciais.setText("Kilometros iniciais do veículo:");

        lblKMFinais.setText("Kilometros finais do veículo:");

        fmtTxtHorarioSaida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fmtTxtHorarioSaidaActionPerformed(evt);
            }
        });

        txtKMInicial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKMInicialActionPerformed(evt);
            }
        });

        lblCampoObrigatorioHoraSaida.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioHoraSaida.setToolTipText("Campo \"Hora de saída\" é obrigatório no cadastro");

        lblCampoObrigatorioHoraChegada.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioHoraChegada.setToolTipText("Campo \"Hora de chegada\" é obrigatório no fechamento");

        lblCampoObrigatorioHoraInicial.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioHoraInicial.setToolTipText("Campo \"Kilometros iniciais\" é obrigatório no cadastro");

        lblCampoObrigatorioKMFinal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioKMFinal.setToolTipText("Campo \"Kilometros finais\" é obrigatório no fechamento");

        lblDestino.setText("Destino veículo:");

        lblCampoDestinoObrigatorio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoDestinoObrigatorio.setToolTipText("O campo \"Destino\" é obrigatório no cadastro");

        lblLocalizacao.setText("Localização:");

        lblCampoLocalizacaoObrigatorio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoLocalizacaoObrigatorio.setToolTipText("O campo \"Localização\" é obrigatório no cadastro");

        javax.swing.GroupLayout pnlDadosVeiculoLayout = new javax.swing.GroupLayout(pnlDadosVeiculo);
        pnlDadosVeiculo.setLayout(pnlDadosVeiculoLayout);
        pnlDadosVeiculoLayout.setHorizontalGroup(
            pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addComponent(lblDestino)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCampoDestinoObrigatorio))
                    .addComponent(txtDestino, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlDadosVeiculoLayout.createSequentialGroup()
                        .addComponent(lblHorarioSaida)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCampoObrigatorioHoraSaida))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlDadosVeiculoLayout.createSequentialGroup()
                        .addComponent(lblHoraChegada)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCampoObrigatorioHoraChegada))
                    .addComponent(fmtTxtHorarioSaida, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(fmtxtHorarioChegada, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 273, Short.MAX_VALUE)
                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                            .addComponent(lblKMiniciais)
                            .addGap(91, 91, 91)
                            .addComponent(lblCampoObrigatorioHoraInicial))
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                                .addComponent(lblKMFinais)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblCampoObrigatorioKMFinal))
                            .addComponent(txtKMInicial)
                            .addComponent(txtKMfinal, javax.swing.GroupLayout.DEFAULT_SIZE, 263, Short.MAX_VALUE)))
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addComponent(lblLocalizacao)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblCampoLocalizacaoObrigatorio))
                    .addComponent(txtLocalizacao))
                .addGap(24, 24, 24))
        );
        pnlDadosVeiculoLayout.setVerticalGroup(
            pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblHorarioSaida)
                            .addComponent(lblCampoObrigatorioHoraSaida))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(fmtTxtHorarioSaida, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblHoraChegada)
                            .addComponent(lblCampoObrigatorioHoraChegada))
                        .addGap(4, 4, 4)
                        .addComponent(fmtxtHorarioChegada, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblKMiniciais)
                            .addComponent(lblCampoObrigatorioHoraInicial))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtKMInicial, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblKMFinais)
                            .addComponent(lblCampoObrigatorioKMFinal))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtKMfinal, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(14, 14, 14)
                .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCampoDestinoObrigatorio)
                            .addComponent(lblDestino))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12))
                    .addGroup(pnlDadosVeiculoLayout.createSequentialGroup()
                        .addGroup(pnlDadosVeiculoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCampoLocalizacaoObrigatorio)
                            .addComponent(lblLocalizacao))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtLocalizacao, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Responsáveis pelo veículo:"));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblNomeResponsavelVeiculo.setText("Nome do motorista de saída do veículo:");
        jPanel2.add(lblNomeResponsavelVeiculo, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 32, 223, -1));

        txtNomeResponsavelVeiculo.setEnabled(false);
        txtNomeResponsavelVeiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNomeResponsavelVeiculoActionPerformed(evt);
            }
        });
        jPanel2.add(txtNomeResponsavelVeiculo, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 54, 223, 39));

        lblNomeResponsavelLiberacao.setText("Nome do responsável do registro de saída:");
        jPanel2.add(lblNomeResponsavelLiberacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 30, 230, -1));

        txtNomeResponsavelLiberacao.setEnabled(false);
        txtNomeResponsavelLiberacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNomeResponsavelLiberacaoActionPerformed(evt);
            }
        });
        jPanel2.add(txtNomeResponsavelLiberacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 50, 200, 39));

        btnBuscarResponsavelPorteiro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBuscarResponsavelPorteiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarResponsavelPorteiroActionPerformed(evt);
            }
        });
        jPanel2.add(btnBuscarResponsavelPorteiro, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 50, 51, 39));

        btnBuscarResponsavel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBuscarResponsavel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarResponsavelActionPerformed(evt);
            }
        });
        jPanel2.add(btnBuscarResponsavel, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 54, 51, 39));

        lblCampoObrigatorioResponsavelVeiculo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioResponsavelVeiculo.setToolTipText("Campo \"Nome motorista\" é obrigatório na criação do registro.");
        jPanel2.add(lblCampoObrigatorioResponsavelVeiculo, new org.netbeans.lib.awtextra.AbsoluteConstraints(303, 30, -1, 18));

        lblCampoObrigatorioLiberacao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        lblCampoObrigatorioLiberacao.setToolTipText("Campo \"Nome responsável da liberação\" é obrigatório no cadastro");
        jPanel2.add(lblCampoObrigatorioLiberacao, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 30, -1, 18));

        txtResponsavelEntrada.setEnabled(false);
        jPanel2.add(txtResponsavelEntrada, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 130, 200, 36));

        txtResponsavelLiberacaoRetorno.setEnabled(false);
        jPanel2.add(txtResponsavelLiberacaoRetorno, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 133, 223, 36));

        btnMotoristaRetorno.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnMotoristaRetorno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMotoristaRetornoActionPerformed(evt);
            }
        });
        jPanel2.add(btnMotoristaRetorno, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 133, 51, 37));

        btnBuscaResponsavelEntrada.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnBuscaResponsavelEntrada.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscaResponsavelEntradaActionPerformed(evt);
            }
        });
        jPanel2.add(btnBuscaResponsavelEntrada, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 130, 50, 37));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/sem_vermelho.gif"))); // NOI18N
        jLabel1.setToolTipText("Campo \"Nome responsável de finalização\" é obrigatório na finalização do registro.");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 110, -1, -1));

        jLabel3.setText("Nome do responsável do registro de entrada:");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 110, 240, -1));

        jLabel4.setText("Nome do responsável pela frota:");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(26, 111, 220, -1));

        btnSalvarInformacoes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_accept.gif"))); // NOI18N
        btnSalvarInformacoes.setText("Salvar informações");
        btnSalvarInformacoes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalvarInformacoesActionPerformed(evt);
            }
        });

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Filtro de veículo:"));

        lblPlacaFiltro.setText("Placa do veículo:");

        btnRealizarFiltroPlaca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/8574_16x16.png"))); // NOI18N
        btnRealizarFiltroPlaca.setText("Filtrar veículo por placa");
        btnRealizarFiltroPlaca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRealizarFiltroPlacaActionPerformed(evt);
            }
        });

        cbxPlacaVeiculoFiltro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbxPlacaVeiculoFiltro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxPlacaVeiculoFiltroActionPerformed(evt);
            }
        });

        quadroImagemVeiculo.setText("                            Imagem do veículo.");
        quadroImagemVeiculo.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        lblFotoVeiculo.setText("Foto do veículo");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(btnRealizarFiltroPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPlacaFiltro)
                            .addComponent(cbxPlacaVeiculoFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 275, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(quadroImagemVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(lblFotoVeiculo)
                        .addGap(116, 116, 116))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPlacaFiltro)
                    .addComponent(lblFotoVeiculo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(cbxPlacaVeiculoFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRealizarFiltroPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(quadroImagemVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(11, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSalvarInformacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlDadosVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 860, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlDadosVeiculo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSalvarInformacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtKMInicialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKMInicialActionPerformed

    }//GEN-LAST:event_txtKMInicialActionPerformed

    private void btnBuscarResponsavelPorteiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarResponsavelPorteiroActionPerformed
        RCBM003srcPesquisarColaboradorInterno tela = new RCBM003srcPesquisarColaboradorInterno(RCBM004srcFormularioVeiculos.this, campoModalLiberacaoVeiculo);
        tela.setVisible(true);
        tela.toFront();
        txtNomeResponsavelLiberacao.setText(tela.getLiberacaoVeiculo());
    }//GEN-LAST:event_btnBuscarResponsavelPorteiroActionPerformed

    private void txtNomeResponsavelVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeResponsavelVeiculoActionPerformed

    }//GEN-LAST:event_txtNomeResponsavelVeiculoActionPerformed

    private void btnRealizarFiltroPlacaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRealizarFiltroPlacaActionPerformed
        try {
            AlbVeiculoDAO objDAO = new AlbVeiculoDAO();
            AlbVeiculoDTO objVeiculo = objDAO.filtrarVeiculoPelaPlaca(cbxPlacaVeiculoFiltro.getSelectedItem().toString());
            setObjControleVeiculoFiltroPlaca(objVeiculo);

            txtKMInicial.setText(String.valueOf(getObjControleVeiculoFiltroPlaca().getKMAtualCadastrado()));
            String caminhoDaImagem = getObjControleVeiculoFiltroPlaca().getCaminhoImagemVeiculo();
            if (caminhoDaImagem != null) {
                quadroImagemVeiculo.setText("");
                setCaminhoImagemVeiculo(caminhoDaImagem);
                ImageIcon icon = new ImageIcon(getCaminhoImagemVeiculo());
                BufferedImage imagemOriginal = new BufferedImage(
                        icon.getIconWidth(),
                        icon.getIconHeight(),
                        BufferedImage.TYPE_INT_ARGB);
                Graphics g = imagemOriginal.createGraphics();
                icon.paintIcon(null, g, 0, 0);
                g.dispose();

                BufferedImage imagemRedimensionada = redimensionaImagem(imagemOriginal, 260, 155);
                quadroImagemVeiculo.setIcon(new ImageIcon(imagemRedimensionada));
            } else {
                quadroImagemVeiculo.setIcon(null);
                setCaminhoImagemVeiculo(null);
                quadroImagemVeiculo.setText("Cadastro sem imagem.");
                quadroImagemVeiculo.setHorizontalAlignment(JLabel.CENTER);
                quadroImagemVeiculo.setVerticalAlignment(JLabel.CENTER);
                quadroImagemVeiculo.repaint();
            }
        } catch (SQLException | IOException | ClassNotFoundException ex) {
            Logger.getLogger(RCBM004srcFormularioVeiculos.class.getName()).log(Level.SEVERE, null, ex);
        }

        habilitaCamposNoFiltroPlacaCadastro();
    }//GEN-LAST:event_btnRealizarFiltroPlacaActionPerformed

    private void btnBuscarResponsavelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarResponsavelActionPerformed
        RCBM003srcPesquisarColaboradorInterno tela = new RCBM003srcPesquisarColaboradorInterno(RCBM004srcFormularioVeiculos.this, campoModalReponsavelVeiculo);
        tela.setVisible(true);
        tela.toFront();
        txtNomeResponsavelVeiculo.setText(tela.getResponsavelVeiculo());
    }//GEN-LAST:event_btnBuscarResponsavelActionPerformed

    private void txtNomeResponsavelLiberacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNomeResponsavelLiberacaoActionPerformed
    }//GEN-LAST:event_txtNomeResponsavelLiberacaoActionPerformed

    private void cbxPlacaVeiculoFiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxPlacaVeiculoFiltroActionPerformed
    }//GEN-LAST:event_cbxPlacaVeiculoFiltroActionPerformed

    private void fmtTxtHorarioSaidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fmtTxtHorarioSaidaActionPerformed
    }//GEN-LAST:event_fmtTxtHorarioSaidaActionPerformed

    private boolean isTempoValido(String horario) {
        try {
            LocalTime.parse(horario, DateTimeFormatter.ofPattern("HH:mm"));
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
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

    private void adicionaMascaraNosInputs() {
        setMascara(fmtTxtHorarioSaida, "##:##");
        setMascara(fmtxtHorarioChegada, "##:##");
    }

    private void btnSalvarInformacoesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarInformacoesActionPerformed
        AlbControleVeiculoDAO objControleVeiculoDAO = new AlbControleVeiculoDAO();
        AlbVeiculoDAO objVeiculosDAO = new AlbVeiculoDAO();

        try {
            if (isEhEdicao()) {
                
                if (!verificaCamposObrigatoriosNaEdicao()) {
                    JOptionPane.showMessageDialog(this, "Os campos Horário de chegada, kilometros final do veículo e porteiro responsável são obrigatórios.", "Campos obrigatórios.", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    String placaSelecionada = cbxPlacaVeiculoFiltro.getSelectedItem().toString();
                    AlbVeiculoDTO objVeiculo = objVeiculosDAO.filtrarVeiculoPelaPlaca(placaSelecionada);
                    String horarioSaida = fmtTxtHorarioSaida.getText();
                    String horarioChegada = fmtxtHorarioChegada.getText();

                    String kmFinalStr = txtKMfinal.getText();
                    kmFinalStr = kmFinalStr.replace(",", ".");
                    double kmFinal = Double.valueOf(kmFinalStr);

                    String nomeResponsavelLiberacao = txtNomeResponsavelLiberacao.getText();
                    String nomeResponsavelVeiculo = txtNomeResponsavelVeiculo.getText();
                    String localizacao = txtLocalizacao.getText();
                    String destino = txtDestino.getText();

                    String nomeResponsavelAutorizacao = txtResponsavelLiberacaoRetorno.getText();
                    String nomeResponsavelRecebimento = txtResponsavelEntrada.getText();

                    if (!isTempoValido(horarioChegada)) {
                        JOptionPane.showMessageDialog(this, "Informe uma hora de chegada válida no formato HH:mm!", "Erro", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    boolean sucesso = objControleVeiculoDAO.editarRegistroVeiculo(
                            getObjFormularioEdicao().getId(),
                            objVeiculo.getPlaca(),
                            horarioSaida,
                            obterDataAtual(),
                            obterDataAtual(),
                            horarioChegada,
                            objVeiculo.getKMAtualCadastrado(),
                            kmFinal,
                            nomeResponsavelLiberacao,
                            nomeResponsavelVeiculo,
                            localizacao,
                            destino,
                            nomeResponsavelAutorizacao,
                            nomeResponsavelRecebimento
                    );

                    if (objVeiculosDAO.atualizarKilometragem(objVeiculo.getId(), kmFinal)) {
                        if (sucesso) {
                            JOptionPane.showMessageDialog(this, "Sucesso ao editar o registro de veículo.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                            limpaFormulario();
                            limpaVariaveis();
                            dispose();

                            if (getTabelaListagem() != null) {
                                getTabelaListagem().dispose();
                                RCBM005srcListagemVeiculos srcTelaListagemAtualizada = new RCBM005srcListagemVeiculos();
                                srcTelaListagemAtualizada.toFront();
                                srcTelaListagemAtualizada.setVisible(true);
                            } else {
                                RCBM005srcListagemVeiculos srcTelaListagemAtualizada = new RCBM005srcListagemVeiculos();
                                srcTelaListagemAtualizada.toFront();
                                srcTelaListagemAtualizada.setVisible(true);
                            }
                        } else {
                            JOptionPane.showMessageDialog(this, "Algo deu errado ao editar um registro de veículo.", "Algo deu erro", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Algo deu errado ao atualizar a kilometragem do veículo utilizado.", "Erro ao atualizar a kilometragem do veículo", JOptionPane.ERROR_MESSAGE);

                    }

                }
            } else {
                if (getObjControleVeiculoFiltroPlaca() != null) {
                    if (verificaCamposObrigatoriosNoCadastro()) {
                        if (!isTempoValido(fmtTxtHorarioSaida.getText())) {
                            JOptionPane.showMessageDialog(this, "Informe uma hora de saída válida no formato HH:mm!", "Erro", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        if (objControleVeiculoDAO.cadastrarRegistroVeiculo(cbxPlacaVeiculoFiltro.getSelectedItem().toString(),
                                obterDataAtual(),
                                fmtTxtHorarioSaida.getText(),
                                Double.valueOf(txtKMInicial.getText()),
                                txtNomeResponsavelVeiculo.getText(),
                                txtNomeResponsavelLiberacao.getText(),
                                txtLocalizacao.getText(), txtResponsavelLiberacaoRetorno.getText(), txtDestino.getText())) {
                            JOptionPane.showMessageDialog(this, "Sucesso ao inserir um novo registro de veículo.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                            limpaFormulario();
                            limpaVariaveis();
                            dispose();

                            if (getTabelaListagem() != null) {
                                getTabelaListagem().dispose();

                                RCBM005srcListagemVeiculos srcTelaListagemAtualizada = new RCBM005srcListagemVeiculos();
                                srcTelaListagemAtualizada.toFront();
                                srcTelaListagemAtualizada.setVisible(true);
                            } else {
                                RCBM005srcListagemVeiculos srcTelaListagemAtualizada = new RCBM005srcListagemVeiculos();
                                srcTelaListagemAtualizada.toFront();
                                srcTelaListagemAtualizada.setVisible(true);
                            }
                        } else {
                            JOptionPane.showMessageDialog(this, "Algo deu errado ao inserir um novo registro de veículo.", "Algo deu erro", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Os campos Horário de saída, kilometros iníciais, destino, nome do responsável pelo veículo e nome do responsável pela liberação são obrigatórios.", "Campos obrigatórios.", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Filtre pelo menos um veículo antes de inserir um novo registro.", "Alerta!", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (SQLException | IOException | ClassNotFoundException ex) {
            Logger.getLogger(RCBM004srcFormularioVeiculos.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnSalvarInformacoesActionPerformed

    private void btnMotoristaRetornoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMotoristaRetornoActionPerformed
        RCBM003srcPesquisarColaboradorInterno tela = new RCBM003srcPesquisarColaboradorInterno(RCBM004srcFormularioVeiculos.this, campoModalResponsavelRetorno);
        tela.setVisible(true);
        tela.toFront();
        txtResponsavelLiberacaoRetorno.setText(tela.getResponsavelVeiculo());
    }//GEN-LAST:event_btnMotoristaRetornoActionPerformed

    private void btnBuscaResponsavelEntradaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscaResponsavelEntradaActionPerformed
        RCBM003srcPesquisarColaboradorInterno tela = new RCBM003srcPesquisarColaboradorInterno(RCBM004srcFormularioVeiculos.this, campoModalMotoristaRetorno);
        tela.setVisible(true);
        tela.toFront();
        txtResponsavelEntrada.setText(tela.getResponsavelVeiculo());
    }//GEN-LAST:event_btnBuscaResponsavelEntradaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscaResponsavelEntrada;
    private javax.swing.JButton btnBuscarResponsavel;
    private javax.swing.JButton btnBuscarResponsavelPorteiro;
    private javax.swing.JButton btnMotoristaRetorno;
    private javax.swing.JButton btnRealizarFiltroPlaca;
    private javax.swing.JButton btnSalvarInformacoes;
    private javax.swing.JComboBox<String> cbxPlacaVeiculoFiltro;
    private javax.swing.JFormattedTextField fmtTxtHorarioSaida;
    private javax.swing.JFormattedTextField fmtxtHorarioChegada;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel lblCampoDestinoObrigatorio;
    private javax.swing.JLabel lblCampoLocalizacaoObrigatorio;
    private javax.swing.JLabel lblCampoObrigatorioHoraChegada;
    private javax.swing.JLabel lblCampoObrigatorioHoraInicial;
    private javax.swing.JLabel lblCampoObrigatorioHoraSaida;
    private javax.swing.JLabel lblCampoObrigatorioKMFinal;
    private javax.swing.JLabel lblCampoObrigatorioLiberacao;
    private javax.swing.JLabel lblCampoObrigatorioResponsavelVeiculo;
    private javax.swing.JLabel lblDestino;
    private javax.swing.JLabel lblFotoVeiculo;
    private javax.swing.JLabel lblHoraChegada;
    private javax.swing.JLabel lblHorarioSaida;
    private javax.swing.JLabel lblKMFinais;
    private javax.swing.JLabel lblKMiniciais;
    private javax.swing.JLabel lblLocalizacao;
    private javax.swing.JLabel lblNomeResponsavelLiberacao;
    private javax.swing.JLabel lblNomeResponsavelVeiculo;
    private javax.swing.JLabel lblPlacaFiltro;
    private javax.swing.JPanel pnlDadosVeiculo;
    private javax.swing.JLabel quadroImagemVeiculo;
    private javax.swing.JTextField txtDestino;
    private javax.swing.JTextField txtKMInicial;
    private javax.swing.JTextField txtKMfinal;
    private javax.swing.JTextField txtLocalizacao;
    private javax.swing.JTextField txtNomeResponsavelLiberacao;
    private javax.swing.JTextField txtNomeResponsavelVeiculo;
    private javax.swing.JTextField txtResponsavelEntrada;
    private javax.swing.JTextField txtResponsavelLiberacaoRetorno;
    // End of variables declaration//GEN-END:variables
}
