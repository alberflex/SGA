package Screen;

import API.sysVariaveis;
import Screen.Expedicao.SEXP001scrConfPedidosExped;
import Screen.Expedicao.SEXP001scrConfPedidosExped2;
import Screen.Expedicao.SEXP002scrFecCarregamento;
import Screen.Expedicao.SEXP003scrConfPedidosFaturados;
import Screen.Financeiro.SFIN001scrConfPedidosFinanc;
import Screen.Financeiro.SFIN002scrDDP;
import Screen.Financeiro.SFIN003scrRevComis;
import Screen.Financeiro.SFIN004scrVinculoPagamento;
import Screen.ForcaVendas.SFOR001scrAPIControleIntegracao;
import Screen.ForcaVendas.SFOR001scrAutorizadosSteelCase;
import Screen.ForcaVendas.SFOR001scrBuscaEM;
import Screen.ForcaVendas.SFOR001scrComissaoVendedores;
import Screen.ForcaVendas.SFOR001scrCondPagNatOper;
import Screen.ForcaVendas.SFOR001scrConsultaOrcamento;
import Screen.ForcaVendas.SFOR001scrPrazoEntrega;
import Screen.ForcaVendas.SFOR010scrGravarTabelaPreco;
import Screen.ForcaVendas.SFOR001scrTabelaPreco;
import Screen.ForcaVendas.SFOR011scrCriarListaPreco;
import Screen.ForcaVendas.SFOR012scrTabelaFretePorRegiao;
import Screen.ForcaVendas.SFOR013scrTabelaAgrupamentoAmbiente;
import Screen.ForcaVendas.SSQL001scrConsultaSQL;
import Screen.Frete.SFRE0001CadastroCubagemPeso;
import Screen.Frete.SFRE003ParametrosFrete;
import Screen.Frete.SFRE004ConsultaMontagem;
import Screen.Frete.SFRE005CadastroRegiao;
import Screen.Frete.SFRE006CadastroRegiaoCidade;
import Screen.Gerencial.SGER001scrCarteiraPedidos;
import Screen.Gerencial.SGER002scrControlePrior;
import Screen.Gerencial.SGER003scrAgendaPedidos;
import Screen.Gerencial.SGER004scrAnaliseCustoGerencial;
import Screen.Gerencial.SGER005scrAnalisePedidoCompra;
import Screen.Gerencial.SGER007scrAnaliseAtividades;
import Screen.Gerencial.SGER008scrAnaliseAtividadesVideo;
import Screen.Gerencial.SGER009AprovRecebimentoMateriais;
import Screen.Gerencial.SGER010AprovEfetivarSegundaContagem;
import Screen.Gerencial.SGER011LocalizadorDesenhos;
import Screen.Gerencial.SGER012scrEtiquetaPatrimonio;
import Screen.Manufatura.SMAN036scrIntegracaoSolidworksLogix;
import Screen.Manufatura.SMAN019scrOrdemAmostra;
import Screen.Manufatura.SMAN023scrItensInativo;
import Screen.Manufatura.SMAN024scrItensAutorizado;
import Screen.Manufatura.SMAN025srcDemandaPorItem;
import Screen.Manufatura.SMAN029scrAlteracaoEstruturaProduto;
import Screen.Manufatura.SMAN032scrGerenciamentoDeEngenharia;
import Screen.Manufatura.SMAN034scrPreparaCopiaEstruturaItem;
import Screen.Manufatura.SMAN035scr;
import Screen.Manufatura.SMAN037scrConfereEngenharia;
import Screen.Manufatura.SMAN039scrCopiaItem;
import Screen.Manufatura.SMAN040srcProgramacaoMontagemPedidos;
import Screen.Manufatura.SMAN041RelacionaFamilias;
import Screen.Manufatura.SMAN036scrIntegracaoSolidworksLogix_TESTE;
import Screen.Manufatura.SMAN042scrAnaliseMateriaPrima;
import Screen.Suprimentos.SSUP001scrAprovacaoFornecedor;
import Screen.Suprimentos.SSUP002scrEstoqueFastOffice;
import Screen.Suprimentos.SSUP003scrEstoqueAlberflex;
import Screen.Suprimentos.SSUP004scrEstoqueFastOfficeFisico;
import Screen.Suprimentos.SSUP007scrCadastroItensFastOffice;
import Screen.Suprimentos.SSUP008scrAbrirOCsLote;
import Screen.Tecnologia.STIN002scrCadUsuariosCopia;
import Screen.Tecnologia.STIN003scrCadMaquinasTI;
import Screen.Tecnologia.STIN003scrComputadores;
import Screen.Tecnologia.STIN004scrDivergencias;
import Screen.Tecnologia.STIN005scrLicencas;
import Screen.Tecnologia.STIN007scrProgramas;
import Screen.Tecnologia.STIN008scrAssociaProgramas;
import Screen.Vendas.SVEN001scrAprovacaoEletronica;
import Screen.Vendas.SVEN002scrAssistenciaTecnica;
import Screen.Vendas.SVEN003scrCadDescRevenda;
import Screen.Vendas.SVEN004scrCadFrete;
import Screen.Vendas.SVEN005scrCalcPreco;
import Screen.Vendas.SVEN006scrComisAltera;
import Screen.Vendas.SVEN007scrConfPedidosBatch;
import Screen.Vendas.SVEN008scrReversoes;
import Screen.Vendas.SVEN009scrComisCalculo;
import Screen.Vendas.SVEN011scrConfPedidos;
import Screen.Vendas.SVEN012scrFixarComissaoPedido;
import Screen.Vendas.SVEN013scrLiberacaoCarregamento2;
import Screen.Vendas.SVEN015scrPrevisaoCarregamento;
import Screen.Vendas.SVEN017scrRevComisCom;
import Screen.Vendas.SVEN019scrTabelaPreco;
import Screen.Vendas.SVEN021scrPedAssisTec;
import Screen.Vendas.SVEN023scrTabelaPreco;
import Screen.Vendas.SVEN024scrMontaTabelaPrecoNova;
import Screen.Vendas.SVEN025scrAprovacaoTabelaPreco;
import Screen.Vendas.SVEN026scrCadItemImagem;
import Screen.Vendas.SVEN027scrAcompanhamentoPedidos;
import Screen.Vendas.SVEN027scrAcompanhamentoPedidos2;
import Screen.Vendas.SVEN028scrTabeladePreco;
import Screen.Vendas.SVEN029scrCopiaPedidos;
import Screen.Vendas.SVEN030scrMontPedInternos;
import Screen.Vendas.SVEN032scrPercComisCondicoesPagamento;
import Screen.Vendas.SVEN033scrAtasPedidos;
import Screen.Vendas.SVEN034scrImportacaoItensOrcamentoFV;
import Screen.Vendas.SVEN035scrBloqueioPedidoMRP;
import Screen.Vendas.SVEN036scrRelacaoComPedidoFaturamentoPoducao;
import Screen.SegurancaTrabalho.RCBM001srcFormularioAcesso;
import Screen.SegurancaTrabalho.RCBM002srcListagemAcesso;
import Screen.SegurancaTrabalho.RCBM004srcFormularioVeiculos;
import Screen.SegurancaTrabalho.RCBM005srcListagemVeiculos;
import Screen.SegurancaTrabalho.RCBM006srcCadastrarVeiculos;
import Screen.SegurancaTrabalho.RCBM007srcListagemVeiculosCadastrados;
import java.io.IOException;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author fveloso
 */
public class Principal extends javax.swing.JFrame {

    public static boolean SFRE004;
    public static boolean SFRE007;

    /**
     * Creates new form Principal
     */
    public Principal() {
        SFRE004 = false;
        SFRE007 = false;
        // Controle do Módulo de manutenção
        // para fechar o sistema automatixamente.
        Thread th = new Thread(new Atualizacao());
        th.start();

        initComponents();
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                mnuGeral.requestFocus();
            }
        });

        //Deixando Invisivel alguns menus quais não sera visiveis mais.
        mnuAdmin_Cont.setVisible(false);
        mnuAdmin_ContPag.setVisible(false);
        mnuAdmin_ContRec.setVisible(false);
        mnuAdmin_Sup.setVisible(false);
        mnuProd_Receb.setVisible(false);
        mnuProd_Man.setVisible(false);
        //mnuAdmin_Ger.setVisible(false);
        //mnuAdmin_Ven_PrevEntrega.setVisible(false);

        lblVersao.setText("Versão: " + sysVariaveis.VERSAO);
        lblUsuario.setText("Usuário: " + sysVariaveis.getUser());
        lblBase.setText("Base:" + sysVariaveis.getSID());

        setTitle("Sistema de Gestão Alberflex - Versão " + sysVariaveis.VERSAO);
        mnuAdmin_Ven_ConfPedidos.setEnabled(sysVariaveis.getUserGrant("CONFPEDIDOS") > 0);
        mnuAdmin_Ven_TabPreco.setEnabled(sysVariaveis.getUserGrant("TABPRECO") > 0);
        mnuAdmin_Ven_Fretes.setEnabled(sysVariaveis.getUserGrant("FRETE") > 0);
        mnuAdmin_Fin_RevComissao.setEnabled(sysVariaveis.getUserGrant("FINREVCOMIS") > 0);
        mnuAdmin_Ven_RevComissao.setEnabled(sysVariaveis.getUserGrant("COMREVCOMIS") > 0);
        mnuAdmin_Ven_PrevEntrega.setEnabled(sysVariaveis.getUserGrant("PREVENTREGA") > 0);
        mnuAdmin_Fin_DDP.setEnabled(sysVariaveis.getUserGrant("PROCDDP") > 0);
        mnuAdmin_Ven_Comissoes_Calculo.setEnabled(sysVariaveis.getUserGrant("COMISCALC") > 0);
        mnuAdmin_Ven_Comissoes_Aprovacao.setEnabled(sysVariaveis.getUserGrant("COMISAPROVA") > 0);
        mnuAdmin_Ven_Comissoes_Alteracao.setEnabled(sysVariaveis.getUserGrant("COMISALTERA") > 0);
        mnuAdmin_Ven_Comissoes_Alteracao_Aprov.setEnabled(sysVariaveis.getUserGrant("COMISALTERAAPROVA") > 0);
        mnuAdmin_Ven_CalcPreco.setEnabled(sysVariaveis.getUserGrant("CALCPRECO") > 0);
        mnuAdmin_Fin_ConfPedidos.setEnabled(sysVariaveis.getUserGrant("CONFPEDFINANC") > 0);
        mnuProd_Exp_ConfPedidos.setEnabled(sysVariaveis.getUserGrant("CONFPEDEXPED") > 0);
        /*mnuProd_Exp_Fechamento_Carregamento.setEnabled(sysVariaveis.getUserGrant("FECCARREGAMENTO") > 0);
         *Desabilitado por icorrea - 19/10/2017 - a mesma função está disponível na tela MAN022 (SGM).*/
        mnuProd_Exp_Fechamento_Carregamento.setEnabled(false);
        mnuAdmin_Ven_CadDescRevenda.setEnabled(sysVariaveis.getUserGrant("CADDESCREV") > 0);
        mnuAdmin_Ven_Rma.setEnabled(sysVariaveis.getUserGrant("RMA") > 0);
        mnuAdmin_Ven_LibCarregamento.setEnabled(sysVariaveis.getUserGrant("LIBCARREGAMENTO") > 0);
        mnuAdmin_Ven_LibCarregamento2.setEnabled(sysVariaveis.getUserGrant("LIBCARREGAMENTO") > 0);
        mnuProd_Sup_AprovacaoFornecedor.setEnabled(sysVariaveis.getUserGrant("APROVFORNEC") > 0);
        mnuAdmin_Inv_InvMaquinasTI.setEnabled(sysVariaveis.getUserGrant("ADMIN") > 0);
        mnuAdmin_Inf_CadUsuarios.setEnabled(sysVariaveis.getUserGrant("ADMIN") > 0);
        mnuAdmin_Inf_CadComputador.setEnabled(sysVariaveis.getUserGrant("CADCOMPUT") > 0);
        mnuAdmin_Inf_CadLicenca.setEnabled(sysVariaveis.getUserGrant("CADLICENCA") > 0);
        mnuAdmin_Inf_CadPrograma.setEnabled(sysVariaveis.getUserGrant("CADPROG") > 0);
        mnuAdmin_Inf_RegPendente.setEnabled(sysVariaveis.getUserGrant("REGPENDENTE") > 0);
        mnuAdmin_Ger_CarteiraPed.setEnabled(sysVariaveis.getUserGrant("CARTEIRAPED") > 0);
        mnuProd_Eng_Produto_ItensInativo.setEnabled(sysVariaveis.getUserGrant("ITENSINATIVO") > 0);
        mnuProd_Eng_Produto_ItensAutorizado.setEnabled(sysVariaveis.getUserGrant("ITENSAUT") > 0);
        mnuProd_Sup_Estoque_Alberflex.setEnabled(sysVariaveis.getUserGrant("ESTOQUEALBER") > 0);
        mnuAdmin_Ven_PedidosAssisTec.setEnabled(sysVariaveis.getUserGrant("PEDASSISTEC") > 0);
        mnuProd_Sup_Estoque_FastOffice_Fisico.setEnabled(sysVariaveis.getUserGrant("ESTFOFISICO") > 0);
        mnuAdmin_Ven_AjusteTabelaPreco.setEnabled(sysVariaveis.getUserGrant("TABELAPRECO") > 0);
        mnuAdmin_Ven_MontarTabelaPreco.setEnabled(sysVariaveis.getUserGrant("MONTATABPRECO") > 0);
        mnuProd_Sup_Cad_FastOffice.setEnabled(sysVariaveis.getUserGrant("CADFASTOFFICE") > 0);
        mnuProd_Eng_Produto_AlteraEstrutProduto.setEnabled(sysVariaveis.getUserGrant("ALTERESTRUTPROD") > 0);
        mnuProd_Eng_produto_OrdemAmostra.setEnabled(sysVariaveis.getUserGrant("ORDEMAMOSTRA") > 0);
        mnuProd_Sup_Estoque_FastOffice.setEnabled(sysVariaveis.getUserGrant("ESTOQUEFO") > 0);
        mnuAdmin_Inf_AssociaProgramas.setEnabled(sysVariaveis.getUserGrant("ASSOCPROG") > 0);
        mnuAprovTabelaPreco.setEnabled(sysVariaveis.getUserGrant("TABPRECOAPROV") > 0);
        mnuEngProc_GerenciamentodeEstrutura.setEnabled(sysVariaveis.getUserGrant("GERESTRUTURA") > 0);
        mnuAdmin_Ven_CadImagemItem.setEnabled(sysVariaveis.getUserGrant("CADIMAGEMITEM") > 0);
        mnuAdmin_Ven_AcompanhamentoPedidos.setEnabled(sysVariaveis.getUserGrant("ACOMPPEDIDOS") > 0);
        mnuAdmin_Ven_AcompanhamentoPedidos2.setEnabled(sysVariaveis.getUserGrant("ACOMPPEDIDOS") > 0);
        mnuEngProc_DemandaPorItem.setEnabled(sysVariaveis.getUserGrant("DEMANDAPORITEM") > 0);
        mnuAdmin_Ger_AnaliseCustGer.setEnabled(sysVariaveis.getUserGrant("ANALISECUSTO") > 0);
        mnuProd_Eng_Produto_ManutencaoParametros.setEnabled(sysVariaveis.getUserGrant("SMAN035") > 0);
        mnuProd_Eng_Produto_CopiaItem.setEnabled(sysVariaveis.getUserGrant("SMAN039") > 0);
        mnuAdmin_Ger_AnaliseCompras.setEnabled(sysVariaveis.getUserGrant("APROVPEDBENEF") > 0
                || sysVariaveis.getUserGrant("APROVPEDFRO") > 0
                || sysVariaveis.getUserGrant("APROVPEDIND") > 0
                || sysVariaveis.getUserGrant("APROVPEDMONT") > 0
                || sysVariaveis.getUserGrant("APROVPEDREFE") > 0
                || sysVariaveis.getUserGrant("APROVDEMAISPED") > 0);
        mnuAdmin_Ven_CopiaPedidos.setEnabled(sysVariaveis.getUserGrant("SVEN029") > 0);
        mnuAdmin_Ger_ProgrEntrega.setEnabled(sysVariaveis.getUserGrant("AGENDAPED") > 0);
        mnuProd_Pcp_ProgramacaoMontagemPedidos.setEnabled(sysVariaveis.getUserGrant("SMAN040") > 0);
        mnuFamiliaRelac.setEnabled(sysVariaveis.getUserGrant("SMAN041") > 0);
        mnuAdmin_Ger_ControlePrior.setEnabled(sysVariaveis.getUserGrant("CONTROLPRIOR") > 0);
        mnuAdmin_Ven_ConfPedBatch.setEnabled(sysVariaveis.getUserGrant("CONFPEDBATCH") > 0);
        mnuProd_Sup_AbrirOCsLote.setEnabled(sysVariaveis.getUserGrant("ABRIROCXML") > 0);
        mnuAdmin_Ven_Assist_MontPedInternos.setEnabled(sysVariaveis.getUserGrant("MONTPEDINTERN") > 0);
        mnuAdmin_Ven_Comissoes_PercComisCondPgto.setEnabled(sysVariaveis.getUserGrant("COMISCONDPGTO") > 0);
        mnuAdmin_Ven_AtaPedidos.setEnabled(sysVariaveis.getUserGrant("ATAPEDIDO") > 0);
        mnuAdmin_Ven_BloqueioPedidosMRP.setEnabled(sysVariaveis.getUserGrant("BLOQUEIOPEDIDOSMRP") > 0);
        mnuAdmin_Ger_AprovRecebMateriais.setEnabled(sysVariaveis.getUserGrant("APROVRECEB") > 0);
        mnuAdmin_Ven_ReversPedidos.setEnabled(sysVariaveis.getUserGrant("REVERSPEDIDOS") > 0);
        mnuProd_Eng_Produto_IntegraSolidworks__TESTE.setEnabled(sysVariaveis.getUserGrant("TESTEMAN036") > 0);
        mnuAdmin_Ven_Arq_ImpItensFV.setEnabled(sysVariaveis.getUserGrant("SVEN034") > 0);
        mnuProd_PCP_AnaliseMatPrima.setEnabled(sysVariaveis.getUserGrant("SMAN042") > 0);
        //FRETE
        mnuProd_Fre_CadastroCubagemPeso.setEnabled(sysVariaveis.getUserGrant("SFRE001") > 0);
        // mnuProd_Fre_MontagemDaCarga.setEnabled(sysVariaveis.getUserGrant("SFRE002") > 0);      
        mnuProd_Fre_ParametroFrete.setEnabled(sysVariaveis.getUserGrant("SFRE003") > 0);
        mnuProd_Fre_Consulta_Montagem.setEnabled(sysVariaveis.getUserGrant("SFRE004") > 0);
        mnuProd_Fre_CadastroRegiao.setEnabled(sysVariaveis.getUserGrant("SFRE005") > 0);
        mnuProd_Fre_CadastroRegiaoCidade.setEnabled(sysVariaveis.getUserGrant("SFRE006") > 0);
        //mnuProd_Fre_Consulta_MontagemFV.setEnabled(sysVariaveis.getUserGrant("SFRE007") > 0);
        mnuAdmin_Ger_EfetivarSegundaContagem.setEnabled(sysVariaveis.getUserGrant("SGER010") > 0);
        itenstabelaPreco.setEnabled(sysVariaveis.getUserGrant("SFOR010") > 0);
        
        mnItemFormularioAcesso.setEnabled(sysVariaveis.getUserGrant("RCBM001") > 0);
        mnItemListagemDeAcesso.setEnabled(sysVariaveis.getUserGrant("RCBM002") > 0);
        
        mnItemCadastrarVeiculo.setEnabled(sysVariaveis.getUserGrant("RCBM006" ) > 0);
        mnItemListagemVeiculos.setEnabled(sysVariaveis.getUserGrant("RCBM007" ) > 0);
        
        mnItemEntradaSaidaListagemVeiculo.setEnabled(sysVariaveis.getUserGrant("RCBM005") > 0);
        mnItemFormularioVeiculos.setEnabled(sysVariaveis.getUserGrant("RCBM004") > 0);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenu3 = new javax.swing.JMenu();
        jMenu4 = new javax.swing.JMenu();
        dskPainel = new javax.swing.JDesktopPane();
        pnlVersao = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblVersao = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lblUsuario = new javax.swing.JLabel();
        lblBase = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        mnuGeral = new javax.swing.JMenuBar();
        mnuAdmin = new javax.swing.JMenu();
        mnuAdmin_Ven = new javax.swing.JMenu();
        mnuAdmin_Ven_Arquitetura = new javax.swing.JMenu();
        mnuAdmin_Ven_Arq_ImpItensFV = new javax.swing.JMenuItem();
        mnuAdmin_Ven_AssisTecnica = new javax.swing.JMenu();
        mnuAdmin_Ven_Rma = new javax.swing.JMenuItem();
        mnuAdmin_Ven_PedidosAssisTec = new javax.swing.JMenuItem();
        mnuAdmin_Ven_Assist_MontPedInternos = new javax.swing.JMenuItem();
        mnuAdmin_Ven_Comissoes = new javax.swing.JMenu();
        mnuAdmin_Ven_Comissoes_Aprovacao = new javax.swing.JMenuItem();
        mnuAdmin_Ven_Comissoes_Alteracao = new javax.swing.JMenuItem();
        mnuAdmin_Ven_Comissoes_Calculo = new javax.swing.JMenuItem();
        mnuAdmin_Ven_Comissoes_Alteracao_Aprov = new javax.swing.JMenuItem();
        mnuAdmin_Ven_Comissoes_PercComisCondPgto = new javax.swing.JMenuItem();
        mnuAdmin_Ven_TabelaPreco = new javax.swing.JMenu();
        mnuAdmin_Ven_CalcPreco = new javax.swing.JMenuItem();
        mnuAdmin_Ven_TabPreco = new javax.swing.JMenuItem();
        mnuAdmin_Ven_AjusteTabelaPreco = new javax.swing.JMenuItem();
        mnuAdmin_Ven_MontarTabelaPreco = new javax.swing.JMenuItem();
        mnuAprovTabelaPreco = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        mnuAdmin_Ven_CadDescRevenda = new javax.swing.JMenuItem();
        mnuAdmin_Ven_Fretes = new javax.swing.JMenuItem();
        mnuAdmin_Ven_ConfPedBatch = new javax.swing.JMenuItem();
        mnuAdmin_Ven_ReversPedidos = new javax.swing.JMenuItem();
        mnuAdmin_Ven_ConfPedidos = new javax.swing.JMenuItem();
        mnuAdmin_Ven_LibCarregamento = new javax.swing.JMenuItem();
        mnuAdmin_Ven_LibCarregamento2 = new javax.swing.JMenuItem();
        mnuAdmin_Ven_PrevEntrega = new javax.swing.JMenuItem();
        mnuAdmin_Ven_RevComissao = new javax.swing.JMenuItem();
        mnuAdmin_Ven_CadImagemItem = new javax.swing.JMenuItem();
        mnuAdmin_Ven_AcompanhamentoPedidos = new javax.swing.JMenuItem();
        mnuAdmin_Ven_AcompanhamentoPedidos2 = new javax.swing.JMenuItem();
        mnuAdmin_Ven_CopiaPedidos = new javax.swing.JMenuItem();
        mnuAdmin_Ven_AtaPedidos = new javax.swing.JMenuItem();
        mnuAdmin_Ven_BloqueioPedidosMRP = new javax.swing.JMenuItem();
        mnuAdmin_Ven_ConsultaEM = new javax.swing.JMenuItem();
        mnuAdmin_Ven_ConsultaEM1 = new javax.swing.JMenuItem();
        mnuAdmin_Ger = new javax.swing.JMenu();
        mnuAdmin_Ger_CarteiraPed = new javax.swing.JMenuItem();
        mnuAdmin_Ger_ControlePrior = new javax.swing.JMenuItem();
        mnuAdmin_Ger_ProgrEntrega = new javax.swing.JMenuItem();
        mnuAdmin_Ger_AnaliseCustGer = new javax.swing.JMenuItem();
        mnuAdmin_Ger_AnaliseCompras = new javax.swing.JMenuItem();
        mnuAdmin_Ger_AnaliseAtividades = new javax.swing.JMenuItem();
        mnuAdmin_Ger_AnaliseAtividadesVideo = new javax.swing.JMenuItem();
        mnuAdmin_Ger_AprovRecebMateriais = new javax.swing.JMenuItem();
        mnuAdmin_Ger_EfetivarSegundaContagem = new javax.swing.JMenuItem();
        jMenuItem6 = new javax.swing.JMenuItem();
        mnuAdmin_Fin = new javax.swing.JMenu();
        mnuAdmin_Fin_ConfPedidos = new javax.swing.JMenuItem();
        mnuAdmin_Fin_DDP = new javax.swing.JMenuItem();
        mnuAdmin_Fin_RevComissao = new javax.swing.JMenuItem();
        jMenuItem13 = new javax.swing.JMenuItem();
        mnuAdmin_Cont = new javax.swing.JMenu();
        mnuAdmin_ContPag = new javax.swing.JMenu();
        mnuAdmin_ContRec = new javax.swing.JMenu();
        mnuAdmin_Sup = new javax.swing.JMenu();
        mnuAdmin_Sup_AprovacaoFornecedor = new javax.swing.JMenuItem();
        mnuAdmin_Sup_Estoque = new javax.swing.JMenu();
        mnuAdmin_Sup_Estoque_FastOffice = new javax.swing.JMenuItem();
        mnuAdmin_Sup_Estoque_Alberflex = new javax.swing.JMenuItem();
        mnuAdmin_Sup_Estoque_FastOffice_Fisico = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem4 = new javax.swing.JMenuItem();
        jMenuItem5 = new javax.swing.JMenuItem();
        jMenuItem7 = new javax.swing.JMenuItem();
        jMenuItem8 = new javax.swing.JMenuItem();
        jMenuItem9 = new javax.swing.JMenuItem();
        jMenuItem10 = new javax.swing.JMenuItem();
        jMenuItem11 = new javax.swing.JMenuItem();
        jMenuItem12 = new javax.swing.JMenuItem();
        itenstabelaPreco2 = new javax.swing.JMenuItem();
        itenstabelaPreco = new javax.swing.JMenuItem();
        itenstabelaPreco1 = new javax.swing.JMenuItem();
        itenstabelaPreco3 = new javax.swing.JMenuItem();
        itenstabelaPreco4 = new javax.swing.JMenuItem();
        mnuAdmin_Inf = new javax.swing.JMenu();
        mnuAdmin_Inf_Inventario = new javax.swing.JMenu();
        mnuAdmin_Inf_CadComputador = new javax.swing.JMenuItem();
        mnuAdmin_Inf_RegPendente = new javax.swing.JMenuItem();
        mnuAdmin_Inf_CadLicenca = new javax.swing.JMenuItem();
        mnuAdmin_Inf_CadPrograma = new javax.swing.JMenuItem();
        mnuAdmin_Inf_AssociaProgramas = new javax.swing.JMenuItem();
        mnuAdmin_Inv_InvMaquinasTI = new javax.swing.JMenuItem();
        mnuAdmin_Inf_CadUsuarios = new javax.swing.JMenuItem();
        menuSegurancaTrabalho = new javax.swing.JMenu();
        mnControleVeiculos = new javax.swing.JMenu();
        mnItemCadastrarVeiculo = new javax.swing.JMenuItem();
        mnItemListagemVeiculos = new javax.swing.JMenuItem();
        jSeparator3 = new javax.swing.JPopupMenu.Separator();
        mnItemEntradaSaidaListagemVeiculo = new javax.swing.JMenuItem();
        mnItemFormularioVeiculos = new javax.swing.JMenuItem();
        mnControleAcesso = new javax.swing.JMenu();
        mnItemListagemDeAcesso = new javax.swing.JMenuItem();
        mnItemFormularioAcesso = new javax.swing.JMenuItem();
        jMenu5 = new javax.swing.JMenu();
        jSeparator2 = new javax.swing.JSeparator();
        mnuAdmin_Sair = new javax.swing.JMenuItem();
        mnuProd = new javax.swing.JMenu();
        mnuProd_Receb = new javax.swing.JMenu();
        mnuProd_Sup = new javax.swing.JMenu();
        mnuProd_Sup_AprovacaoFornecedor = new javax.swing.JMenuItem();
        mnuProd_Sup_Estoque = new javax.swing.JMenu();
        mnuProd_Sup_Estoque_FastOffice = new javax.swing.JMenuItem();
        mnuProd_Sup_Estoque_Alberflex = new javax.swing.JMenuItem();
        mnuProd_Sup_Estoque_FastOffice_Fisico = new javax.swing.JMenuItem();
        mnuProd_Sup_Cad_FastOffice = new javax.swing.JMenuItem();
        mnuProd_Sup_AbrirOCsLote = new javax.swing.JMenuItem();
        mnuProd_Man = new javax.swing.JMenu();
        mnuProd_Eng = new javax.swing.JMenu();
        mnuProd_Eng_Produto = new javax.swing.JMenu();
        mnuProd_Eng_produto_OrdemAmostra = new javax.swing.JMenuItem();
        mnuProd_Eng_Produto_ItensInativo = new javax.swing.JMenuItem();
        mnuProd_Eng_Produto_ItensAutorizado = new javax.swing.JMenuItem();
        mnuProd_Eng_Produto_AlteraEstrutProduto = new javax.swing.JMenuItem();
        mnuProd_Eng_Produto_ManutencaoParametros = new javax.swing.JMenuItem();
        mnuProd_Eng_Produto_IntegraSolidworks = new javax.swing.JMenuItem();
        mnuProd_Eng_Produto_ValidaEstrutura = new javax.swing.JMenuItem();
        mnuProd_Eng_Produto_CopiaItem = new javax.swing.JMenuItem();
        mnuProd_Eng_Produto_IntegraSolidworks__TESTE = new javax.swing.JMenuItem();
        mnuProd_Eng_Processo = new javax.swing.JMenu();
        mnuEngProc_GerenciamentodeEstrutura = new javax.swing.JMenuItem();
        mnuEngProc_DemandaPorItem = new javax.swing.JMenuItem();
        mnuProd_Exp = new javax.swing.JMenu();
        mnuProd_Exp_ConfPedidos = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        mnuProd_Exp_Fechamento_Carregamento = new javax.swing.JMenuItem();
        jMenuItem14 = new javax.swing.JMenuItem();
        mnuProd_PCP = new javax.swing.JMenu();
        mnuProd_Pcp_ProgramacaoMontagemPedidos = new javax.swing.JMenuItem();
        mnuFamiliaRelac = new javax.swing.JMenuItem();
        mnuProd_PCP_AnaliseMatPrima = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        mnuProd_Fre_CadastroCubagemPeso = new javax.swing.JMenuItem();
        mnuProd_Fre_ParametroFrete = new javax.swing.JMenuItem();
        mnuProd_Fre_Consulta_Montagem = new javax.swing.JMenuItem();
        mnuProd_Fre_CadastroRegiao = new javax.swing.JMenuItem();
        mnuProd_Fre_CadastroRegiaoCidade = new javax.swing.JMenuItem();
        mnuSobre = new javax.swing.JMenu();
        mnuSobre_Historico = new javax.swing.JMenuItem();
        jMenuItem3 = new javax.swing.JMenuItem();

        jMenu3.setText("jMenu3");

        jMenu4.setText("jMenu4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Gestão Alberflex"); // NOI18N
        setBackground(new java.awt.Color(255, 255, 255));
        setBounds(new java.awt.Rectangle(0, 0, 1200, 720));
        setMaximizedBounds(new java.awt.Rectangle(2147483647, 2147483647, 2147483647, 2147483647));
        setMinimumSize(new java.awt.Dimension(1187, 702));
        getContentPane().setLayout(null);

        dskPainel.setBackground(new java.awt.Color(255, 255, 255));
        dskPainel.addContainerListener(new java.awt.event.ContainerAdapter() {
            public void componentRemoved(java.awt.event.ContainerEvent evt) {
                dskPainelComponentRemoved(evt);
            }
        });
        dskPainel.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
                dskPainelAncestorRemoved(evt);
            }
        });
        dskPainel.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                dskPainelMouseMoved(evt);
            }
        });
        dskPainel.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentMoved(java.awt.event.ComponentEvent evt) {
                dskPainelComponentMoved(evt);
            }
        });

        pnlVersao.setBackground(new java.awt.Color(255, 255, 255));
        pnlVersao.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        pnlVersao.setFocusCycleRoot(true);
        pnlVersao.setFocusTraversalPolicyProvider(true);
        pnlVersao.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N
        jLabel1.setText("Sistema de Gestão Alberflex - SGA"); // NOI18N
        pnlVersao.add(jLabel1);
        jLabel1.setBounds(50, 10, 240, 14);

        lblVersao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblVersao.setForeground(new java.awt.Color(153, 0, 0));
        lblVersao.setText("Versão: "); // NOI18N
        pnlVersao.add(lblVersao);
        lblVersao.setBounds(30, 30, 100, 14);

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Alberflex Ind. de Móveis Ltda"); // NOI18N
        pnlVersao.add(jLabel3);
        jLabel3.setBounds(45, 50, 240, 14);
        pnlVersao.add(jSeparator1);
        jSeparator1.setBounds(30, 47, 290, 10);

        lblUsuario.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblUsuario.setForeground(new java.awt.Color(0, 0, 153));
        lblUsuario.setText("Usuário:"); // NOI18N
        pnlVersao.add(lblUsuario);
        lblUsuario.setBounds(140, 30, 100, 14);

        lblBase.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        lblBase.setForeground(new java.awt.Color(0, 102, 0));
        lblBase.setText("Base:");
        pnlVersao.add(lblBase);
        lblBase.setBounds(260, 30, 60, 14);

        dskPainel.add(pnlVersao);
        pnlVersao.setBounds(830, 610, 340, 75);

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/SGA-G1.jpg"))); // NOI18N
        jLabel2.setOpaque(true);
        dskPainel.add(jLabel2);
        jLabel2.setBounds(0, -10, 1195, 700);

        getContentPane().add(dskPainel);
        dskPainel.setBounds(0, -10, 1195, 695);

        mnuAdmin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/my_briefcase.png"))); // NOI18N
        mnuAdmin.setText("Administrativo"); // NOI18N
        mnuAdmin.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N

        mnuAdmin_Ven.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/shopcartadd.png"))); // NOI18N
        mnuAdmin_Ven.setText("Vendas"); // NOI18N
        mnuAdmin_Ven.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuAdmin_Ven_Arquitetura.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_component.gif"))); // NOI18N
        mnuAdmin_Ven_Arquitetura.setText("Arquitetura");
        mnuAdmin_Ven_Arquitetura.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuAdmin_Ven_Arq_ImpItensFV.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_Arq_ImpItensFV.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/list_components.gif"))); // NOI18N
        mnuAdmin_Ven_Arq_ImpItensFV.setText("SVEN034 - Importação Itens Orçamento - Força de Vendas");
        mnuAdmin_Ven_Arq_ImpItensFV.setActionCommand("SVEN034 - Importação Itens Orçamento FV");
        mnuAdmin_Ven_Arq_ImpItensFV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_Arq_ImpItensFVActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_Arquitetura.add(mnuAdmin_Ven_Arq_ImpItensFV);

        mnuAdmin_Ven.add(mnuAdmin_Ven_Arquitetura);

        mnuAdmin_Ven_AssisTecnica.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_home.gif"))); // NOI18N
        mnuAdmin_Ven_AssisTecnica.setText("Assistência Técnica");
        mnuAdmin_Ven_AssisTecnica.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuAdmin_Ven_Rma.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_Rma.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/font.png"))); // NOI18N
        mnuAdmin_Ven_Rma.setText("SVEN002 - Assistência Técnica"); // NOI18N
        mnuAdmin_Ven_Rma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_RmaActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_AssisTecnica.add(mnuAdmin_Ven_Rma);

        mnuAdmin_Ven_PedidosAssisTec.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_PedidosAssisTec.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/clipboard.png"))); // NOI18N
        mnuAdmin_Ven_PedidosAssisTec.setText("SVEN021 - Pedidos de Assistência Técnica");
        mnuAdmin_Ven_PedidosAssisTec.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_PedidosAssisTecActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_AssisTecnica.add(mnuAdmin_Ven_PedidosAssisTec);

        mnuAdmin_Ven_Assist_MontPedInternos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_Assist_MontPedInternos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_package.gif"))); // NOI18N
        mnuAdmin_Ven_Assist_MontPedInternos.setText("SVEN030 - Montagens de pedidos internos");
        mnuAdmin_Ven_Assist_MontPedInternos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_Assist_MontPedInternosActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_AssisTecnica.add(mnuAdmin_Ven_Assist_MontPedInternos);

        mnuAdmin_Ven.add(mnuAdmin_Ven_AssisTecnica);

        mnuAdmin_Ven_Comissoes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/banknote.png"))); // NOI18N
        mnuAdmin_Ven_Comissoes.setText("Comissões"); // NOI18N
        mnuAdmin_Ven_Comissoes.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuAdmin_Ven_Comissoes_Aprovacao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_Comissoes_Aprovacao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/checked_shield_green.png"))); // NOI18N
        mnuAdmin_Ven_Comissoes_Aprovacao.setText("SVEN001 - Aprovação Eletrônica"); // NOI18N
        mnuAdmin_Ven_Comissoes_Aprovacao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_Comissoes_AprovacaoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_Comissoes.add(mnuAdmin_Ven_Comissoes_Aprovacao);

        mnuAdmin_Ven_Comissoes_Alteracao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_Comissoes_Alteracao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/calculator.png"))); // NOI18N
        mnuAdmin_Ven_Comissoes_Alteracao.setText("SVEN006 - Alterar Percentual de Comissão de Título a Receber"); // NOI18N
        mnuAdmin_Ven_Comissoes_Alteracao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_Comissoes_AlteracaoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_Comissoes.add(mnuAdmin_Ven_Comissoes_Alteracao);

        mnuAdmin_Ven_Comissoes_Calculo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_Comissoes_Calculo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/school.png"))); // NOI18N
        mnuAdmin_Ven_Comissoes_Calculo.setText("SVEN009 - Alteração do Roteiro de Cálculo"); // NOI18N
        mnuAdmin_Ven_Comissoes_Calculo.setName("COMISCALC"); // NOI18N
        mnuAdmin_Ven_Comissoes_Calculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_Comissoes_CalculoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_Comissoes.add(mnuAdmin_Ven_Comissoes_Calculo);

        mnuAdmin_Ven_Comissoes_Alteracao_Aprov.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_Comissoes_Alteracao_Aprov.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/app.png"))); // NOI18N
        mnuAdmin_Ven_Comissoes_Alteracao_Aprov.setText("SVEN012 - Fixar Comissão de Pedido"); // NOI18N
        mnuAdmin_Ven_Comissoes_Alteracao_Aprov.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_Comissoes_Alteracao_AprovActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_Comissoes.add(mnuAdmin_Ven_Comissoes_Alteracao_Aprov);

        mnuAdmin_Ven_Comissoes_PercComisCondPgto.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_Comissoes_PercComisCondPgto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/coins.png"))); // NOI18N
        mnuAdmin_Ven_Comissoes_PercComisCondPgto.setText("SVEN032 - Percentual Comissão Cond. Pagamento");
        mnuAdmin_Ven_Comissoes_PercComisCondPgto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_Comissoes_PercComisCondPgtoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_Comissoes.add(mnuAdmin_Ven_Comissoes_PercComisCondPgto);

        mnuAdmin_Ven.add(mnuAdmin_Ven_Comissoes);

        mnuAdmin_Ven_TabelaPreco.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/safe.png"))); // NOI18N
        mnuAdmin_Ven_TabelaPreco.setText("Tabela de Preço");
        mnuAdmin_Ven_TabelaPreco.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_TabelaPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_TabelaPrecoActionPerformed(evt);
            }
        });

        mnuAdmin_Ven_CalcPreco.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_CalcPreco.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/cash_register.png"))); // NOI18N
        mnuAdmin_Ven_CalcPreco.setText("SVEN005 - Calculo de Preço"); // NOI18N
        mnuAdmin_Ven_CalcPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_CalcPrecoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_TabelaPreco.add(mnuAdmin_Ven_CalcPreco);

        mnuAdmin_Ven_TabPreco.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_TabPreco.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/vault.png"))); // NOI18N
        mnuAdmin_Ven_TabPreco.setText("SVEN019 - Tabela de Preços"); // NOI18N
        mnuAdmin_Ven_TabPreco.setName("TABPRECO"); // NOI18N
        mnuAdmin_Ven_TabPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_TabPrecoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_TabelaPreco.add(mnuAdmin_Ven_TabPreco);

        mnuAdmin_Ven_AjusteTabelaPreco.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_AjusteTabelaPreco.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/ordinateur_off.png"))); // NOI18N
        mnuAdmin_Ven_AjusteTabelaPreco.setText("SVEN023 - Cadastro de Referencia");
        mnuAdmin_Ven_AjusteTabelaPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_AjusteTabelaPrecoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_TabelaPreco.add(mnuAdmin_Ven_AjusteTabelaPreco);

        mnuAdmin_Ven_MontarTabelaPreco.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_MontarTabelaPreco.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/school.png"))); // NOI18N
        mnuAdmin_Ven_MontarTabelaPreco.setText("SVEN024 - Criar Nova Planilha de Preço");
        mnuAdmin_Ven_MontarTabelaPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_MontarTabelaPrecoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_TabelaPreco.add(mnuAdmin_Ven_MontarTabelaPreco);

        mnuAprovTabelaPreco.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAprovTabelaPreco.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/4044_16x16.png"))); // NOI18N
        mnuAprovTabelaPreco.setText("SVEN025 - Aprovação de Preços");
        mnuAprovTabelaPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAprovTabelaPrecoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_TabelaPreco.add(mnuAprovTabelaPreco);

        jMenuItem1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem1.setText("SVEN028 - Tabela de Preços");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        mnuAdmin_Ven_TabelaPreco.add(jMenuItem1);

        mnuAdmin_Ven.add(mnuAdmin_Ven_TabelaPreco);

        mnuAdmin_Ven_CadDescRevenda.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_CadDescRevenda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/illustrator_old_school.png"))); // NOI18N
        mnuAdmin_Ven_CadDescRevenda.setText("SVEN003 - Cadastro de Desconto Revendas"); // NOI18N
        mnuAdmin_Ven_CadDescRevenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_CadDescRevendaActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_CadDescRevenda);

        mnuAdmin_Ven_Fretes.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_Fretes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/trunk_2.png"))); // NOI18N
        mnuAdmin_Ven_Fretes.setText("SVEN004 - Cadastro de Fretes"); // NOI18N
        mnuAdmin_Ven_Fretes.setName("FRETE"); // NOI18N
        mnuAdmin_Ven_Fretes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_FretesActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_Fretes);

        mnuAdmin_Ven_ConfPedBatch.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_ConfPedBatch.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/calculator.png"))); // NOI18N
        mnuAdmin_Ven_ConfPedBatch.setText("SVEN007 - Conferência de Pedidos - Batch"); // NOI18N
        mnuAdmin_Ven_ConfPedBatch.setName("CONFPEDBATCH"); // NOI18N
        mnuAdmin_Ven_ConfPedBatch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_ConfPedBatchActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_ConfPedBatch);

        mnuAdmin_Ven_ReversPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_ReversPedidos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/table_delete.gif"))); // NOI18N
        mnuAdmin_Ven_ReversPedidos.setText("SVEN008 - Reversão de Pedidos");
        mnuAdmin_Ven_ReversPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_ReversPedidosActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_ReversPedidos);

        mnuAdmin_Ven_ConfPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_ConfPedidos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/invoice.png"))); // NOI18N
        mnuAdmin_Ven_ConfPedidos.setText("SVEN011 - Conferência de Pedidos - Online"); // NOI18N
        mnuAdmin_Ven_ConfPedidos.setName("CONFPEDIDOS"); // NOI18N
        mnuAdmin_Ven_ConfPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_ConfPedidosActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_ConfPedidos);

        mnuAdmin_Ven_LibCarregamento.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_LibCarregamento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/first_year_production.png"))); // NOI18N
        mnuAdmin_Ven_LibCarregamento.setText("SVEN013 - Liberação para Carregamento"); // NOI18N
        mnuAdmin_Ven_LibCarregamento.setName("LIBCARREGAMENTO"); // NOI18N
        mnuAdmin_Ven_LibCarregamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_LibCarregamentoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_LibCarregamento);

        mnuAdmin_Ven_LibCarregamento2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_LibCarregamento2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/first_year_production.png"))); // NOI18N
        mnuAdmin_Ven_LibCarregamento2.setText("SVEN013 - Liberação para Carregamento2");
        mnuAdmin_Ven_LibCarregamento2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_LibCarregamento2ActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_LibCarregamento2);

        mnuAdmin_Ven_PrevEntrega.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_PrevEntrega.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/calendar.png"))); // NOI18N
        mnuAdmin_Ven_PrevEntrega.setText("SVEN015 - Previsão de Carregamento"); // NOI18N
        mnuAdmin_Ven_PrevEntrega.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_PrevEntregaActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_PrevEntrega);

        mnuAdmin_Ven_RevComissao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_RevComissao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/editdelete.png"))); // NOI18N
        mnuAdmin_Ven_RevComissao.setText("SVEN017 - Reversão de Comissão"); // NOI18N
        mnuAdmin_Ven_RevComissao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_RevComissaoActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_RevComissao);

        mnuAdmin_Ven_CadImagemItem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_CadImagemItem.setText("SVEN026 - Cadastro de imagem do item");
        mnuAdmin_Ven_CadImagemItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_CadImagemItemActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_CadImagemItem);

        mnuAdmin_Ven_AcompanhamentoPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_AcompanhamentoPedidos.setText("SVEN027 - Acompanhamento Pedidos");
        mnuAdmin_Ven_AcompanhamentoPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_AcompanhamentoPedidosActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_AcompanhamentoPedidos);

        mnuAdmin_Ven_AcompanhamentoPedidos2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_AcompanhamentoPedidos2.setText("SVEN027 - Acompanhamento Pedidos2");
        mnuAdmin_Ven_AcompanhamentoPedidos2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_AcompanhamentoPedidos2ActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_AcompanhamentoPedidos2);

        mnuAdmin_Ven_CopiaPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_CopiaPedidos.setText("SVEN029 - Copia de pedidos");
        mnuAdmin_Ven_CopiaPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_CopiaPedidosActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_CopiaPedidos);

        mnuAdmin_Ven_AtaPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_AtaPedidos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_tick.gif"))); // NOI18N
        mnuAdmin_Ven_AtaPedidos.setText("SVEN033 - Ata pedidos");
        mnuAdmin_Ven_AtaPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_AtaPedidosActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_AtaPedidos);

        mnuAdmin_Ven_BloqueioPedidosMRP.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_BloqueioPedidosMRP.setText("SVEN035 - Bloqueio pedidos MRP");
        mnuAdmin_Ven_BloqueioPedidosMRP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_BloqueioPedidosMRPActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_BloqueioPedidosMRP);

        mnuAdmin_Ven_ConsultaEM.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_ConsultaEM.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/human_folder_saved_search.png"))); // NOI18N
        mnuAdmin_Ven_ConsultaEM.setText("SVEN036 - Consulta EM");
        mnuAdmin_Ven_ConsultaEM.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_ConsultaEMActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_ConsultaEM);

        mnuAdmin_Ven_ConsultaEM1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ven_ConsultaEM1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/human_folder_saved_search.png"))); // NOI18N
        mnuAdmin_Ven_ConsultaEM1.setText("SVEN037 - Vinculo Pedido Faturamento Prod");
        mnuAdmin_Ven_ConsultaEM1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ven_ConsultaEM1ActionPerformed(evt);
            }
        });
        mnuAdmin_Ven.add(mnuAdmin_Ven_ConsultaEM1);

        mnuAdmin.add(mnuAdmin_Ven);

        mnuAdmin_Ger.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/newspaper.png"))); // NOI18N
        mnuAdmin_Ger.setText("Gerencial"); // NOI18N
        mnuAdmin_Ger.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_GerActionPerformed(evt);
            }
        });

        mnuAdmin_Ger_CarteiraPed.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger_CarteiraPed.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/cash_stack_add.png"))); // NOI18N
        mnuAdmin_Ger_CarteiraPed.setText("SGER001 - Carteira de Pedidos"); // NOI18N
        mnuAdmin_Ger_CarteiraPed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ger_CarteiraPedActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(mnuAdmin_Ger_CarteiraPed);

        mnuAdmin_Ger_ControlePrior.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger_ControlePrior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/app.png"))); // NOI18N
        mnuAdmin_Ger_ControlePrior.setText("SGER002 - Controle de Prioridades");
        mnuAdmin_Ger_ControlePrior.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ger_ControlePriorActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(mnuAdmin_Ger_ControlePrior);

        mnuAdmin_Ger_ProgrEntrega.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger_ProgrEntrega.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/calendar.png"))); // NOI18N
        mnuAdmin_Ger_ProgrEntrega.setText("SGER003 - Programação de Entrega - Alteração");
        mnuAdmin_Ger_ProgrEntrega.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ger_ProgrEntregaActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(mnuAdmin_Ger_ProgrEntrega);

        mnuAdmin_Ger_AnaliseCustGer.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger_AnaliseCustGer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/cash_register.png"))); // NOI18N
        mnuAdmin_Ger_AnaliseCustGer.setText("SGER004 - Analise Custo Gerencial");
        mnuAdmin_Ger_AnaliseCustGer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ger_AnaliseCustGerActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(mnuAdmin_Ger_AnaliseCustGer);

        mnuAdmin_Ger_AnaliseCompras.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger_AnaliseCompras.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/lorry_add.png"))); // NOI18N
        mnuAdmin_Ger_AnaliseCompras.setText("SGER005 - Análise de Compras");
        mnuAdmin_Ger_AnaliseCompras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ger_AnaliseComprasActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(mnuAdmin_Ger_AnaliseCompras);

        mnuAdmin_Ger_AnaliseAtividades.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger_AnaliseAtividades.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/system_monitor.png"))); // NOI18N
        mnuAdmin_Ger_AnaliseAtividades.setText("SGER007 - Análise de Atividades");
        mnuAdmin_Ger_AnaliseAtividades.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ger_AnaliseAtividadesActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(mnuAdmin_Ger_AnaliseAtividades);

        mnuAdmin_Ger_AnaliseAtividadesVideo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger_AnaliseAtividadesVideo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/movie_grey_camera.png"))); // NOI18N
        mnuAdmin_Ger_AnaliseAtividadesVideo.setText("SGER008 - Análise de Atividades em Video");
        mnuAdmin_Ger_AnaliseAtividadesVideo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ger_AnaliseAtividadesVideoActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(mnuAdmin_Ger_AnaliseAtividadesVideo);

        mnuAdmin_Ger_AprovRecebMateriais.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger_AprovRecebMateriais.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_component.gif"))); // NOI18N
        mnuAdmin_Ger_AprovRecebMateriais.setText("SGER009 - Aprovação Contagem Recebimento");
        mnuAdmin_Ger_AprovRecebMateriais.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ger_AprovRecebMateriaisActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(mnuAdmin_Ger_AprovRecebMateriais);

        mnuAdmin_Ger_EfetivarSegundaContagem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Ger_EfetivarSegundaContagem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/list_components.gif"))); // NOI18N
        mnuAdmin_Ger_EfetivarSegundaContagem.setText("SGER010 - Efetivar Segunda Contagem");
        mnuAdmin_Ger_EfetivarSegundaContagem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Ger_EfetivarSegundaContagemActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(mnuAdmin_Ger_EfetivarSegundaContagem);

        jMenuItem6.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem6.setText("SGER012 - Etiquetas Patrimonio");
        jMenuItem6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem6ActionPerformed(evt);
            }
        });
        mnuAdmin_Ger.add(jMenuItem6);

        mnuAdmin.add(mnuAdmin_Ger);

        mnuAdmin_Fin.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/colorful_chart.png"))); // NOI18N
        mnuAdmin_Fin.setText("Financeiro"); // NOI18N
        mnuAdmin_Fin.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuAdmin_Fin_ConfPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Fin_ConfPedidos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/first_year_production.png"))); // NOI18N
        mnuAdmin_Fin_ConfPedidos.setText("SFIN001 - Conferência de Pedidos"); // NOI18N
        mnuAdmin_Fin_ConfPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Fin_ConfPedidosActionPerformed(evt);
            }
        });
        mnuAdmin_Fin.add(mnuAdmin_Fin_ConfPedidos);

        mnuAdmin_Fin_DDP.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Fin_DDP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/clipboard.png"))); // NOI18N
        mnuAdmin_Fin_DDP.setText("SFIN002 - Pedidos DDPs"); // NOI18N
        mnuAdmin_Fin_DDP.setName("PROCDDP"); // NOI18N
        mnuAdmin_Fin_DDP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Fin_DDPActionPerformed(evt);
            }
        });
        mnuAdmin_Fin.add(mnuAdmin_Fin_DDP);

        mnuAdmin_Fin_RevComissao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Fin_RevComissao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/editdelete.png"))); // NOI18N
        mnuAdmin_Fin_RevComissao.setText("SFIN003 - Reversão de Comissão"); // NOI18N
        mnuAdmin_Fin_RevComissao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Fin_RevComissaoActionPerformed(evt);
            }
        });
        mnuAdmin_Fin.add(mnuAdmin_Fin_RevComissao);

        jMenuItem13.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/tables.gif"))); // NOI18N
        jMenuItem13.setText("SFIN004 - Vinculo Pagamento");
        jMenuItem13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem13ActionPerformed(evt);
            }
        });
        mnuAdmin_Fin.add(jMenuItem13);

        mnuAdmin.add(mnuAdmin_Fin);

        mnuAdmin_Cont.setText("Contabilidade");
        mnuAdmin_Cont.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin.add(mnuAdmin_Cont);

        mnuAdmin_ContPag.setText("Contas à Pagar");
        mnuAdmin_ContPag.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin.add(mnuAdmin_ContPag);

        mnuAdmin_ContRec.setText("Contas à Receber");
        mnuAdmin_ContRec.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin.add(mnuAdmin_ContRec);

        mnuAdmin_Sup.setText("Suprimentos"); // NOI18N
        mnuAdmin_Sup.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuAdmin_Sup_AprovacaoFornecedor.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Sup_AprovacaoFornecedor.setText("SSUP001 - Aprovação de Fornecedores"); // NOI18N
        mnuAdmin_Sup_AprovacaoFornecedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Sup_AprovacaoFornecedorActionPerformed(evt);
            }
        });
        mnuAdmin_Sup.add(mnuAdmin_Sup_AprovacaoFornecedor);

        mnuAdmin_Sup_Estoque.setText("Estoque");
        mnuAdmin_Sup_Estoque.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuAdmin_Sup_Estoque_FastOffice.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Sup_Estoque_FastOffice.setText("SSUP002 - Estoque FastOffice"); // NOI18N
        mnuAdmin_Sup_Estoque_FastOffice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Sup_Estoque_FastOfficeActionPerformed(evt);
            }
        });
        mnuAdmin_Sup_Estoque.add(mnuAdmin_Sup_Estoque_FastOffice);

        mnuAdmin_Sup_Estoque_Alberflex.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Sup_Estoque_Alberflex.setText("SSUP003 - Estoque Alberflex");
        mnuAdmin_Sup_Estoque_Alberflex.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Sup_Estoque_AlberflexActionPerformed(evt);
            }
        });
        mnuAdmin_Sup_Estoque.add(mnuAdmin_Sup_Estoque_Alberflex);

        mnuAdmin_Sup.add(mnuAdmin_Sup_Estoque);

        mnuAdmin_Sup_Estoque_FastOffice_Fisico.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Sup_Estoque_FastOffice_Fisico.setText("SSUP004 - Estoque FastOffice Fisico");
        mnuAdmin_Sup_Estoque_FastOffice_Fisico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Sup_Estoque_FastOffice_FisicoActionPerformed(evt);
            }
        });
        mnuAdmin_Sup.add(mnuAdmin_Sup_Estoque_FastOffice_Fisico);

        mnuAdmin.add(mnuAdmin_Sup);

        jMenu2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/coins.png"))); // NOI18N
        jMenu2.setText("Força de Vendas");
        jMenu2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        jMenuItem4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/human_folder_saved_search.png"))); // NOI18N
        jMenuItem4.setText("Orçamento");
        jMenuItem4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem4ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem4);

        jMenuItem5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/image.gif"))); // NOI18N
        jMenuItem5.setText("Localizador de Desenhos");
        jMenuItem5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem5ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem5);

        jMenuItem7.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/user1_add.png"))); // NOI18N
        jMenuItem7.setText("Autorizados Steel Case");
        jMenuItem7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem7ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem7);

        jMenuItem8.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/coins.png"))); // NOI18N
        jMenuItem8.setText("Cadastro Comissão");
        jMenuItem8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem8ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem8);

        jMenuItem9.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/switch_user.png"))); // NOI18N
        jMenuItem9.setText("Tabela Preço por Usuario");
        jMenuItem9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem9ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem9);

        jMenuItem10.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/system_monitor.png"))); // NOI18N
        jMenuItem10.setText("Consulta SQL");
        jMenuItem10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem10ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem10);

        jMenuItem11.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/checked_shield_green.png"))); // NOI18N
        jMenuItem11.setText("Cond. PG / Nat. Oper.");
        jMenuItem11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem11ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem11);

        jMenuItem12.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/door_in.png"))); // NOI18N
        jMenuItem12.setText("Controle Integração API");
        jMenuItem12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem12ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem12);

        itenstabelaPreco2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        itenstabelaPreco2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/lorry_add.png"))); // NOI18N
        itenstabelaPreco2.setText("Prazo Entrega");
        itenstabelaPreco2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itenstabelaPreco2ActionPerformed(evt);
            }
        });
        jMenu2.add(itenstabelaPreco2);

        itenstabelaPreco.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        itenstabelaPreco.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/chair.png"))); // NOI18N
        itenstabelaPreco.setText("Itens da Tabela Preço");
        itenstabelaPreco.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itenstabelaPrecoActionPerformed(evt);
            }
        });
        jMenu2.add(itenstabelaPreco);

        itenstabelaPreco1.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        itenstabelaPreco1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/document_add2.png"))); // NOI18N
        itenstabelaPreco1.setText("Griar Lista Preço");
        itenstabelaPreco1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itenstabelaPreco1ActionPerformed(evt);
            }
        });
        jMenu2.add(itenstabelaPreco1);

        itenstabelaPreco3.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        itenstabelaPreco3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/lorry_add.png"))); // NOI18N
        itenstabelaPreco3.setText("Tabela Frete Por Região");
        itenstabelaPreco3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itenstabelaPreco3ActionPerformed(evt);
            }
        });
        jMenu2.add(itenstabelaPreco3);

        itenstabelaPreco4.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        itenstabelaPreco4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/font.png"))); // NOI18N
        itenstabelaPreco4.setText("Tabela de Ambiente");
        itenstabelaPreco4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                itenstabelaPreco4ActionPerformed(evt);
            }
        });
        jMenu2.add(itenstabelaPreco4);

        mnuAdmin.add(jMenu2);

        mnuAdmin_Inf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/computer.png"))); // NOI18N
        mnuAdmin_Inf.setText("Tecnologia"); // NOI18N
        mnuAdmin_Inf.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuAdmin_Inf_Inventario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/my_computer.png"))); // NOI18N
        mnuAdmin_Inf_Inventario.setText("Inventário"); // NOI18N
        mnuAdmin_Inf_Inventario.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Inf_Inventario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Inf_InventarioActionPerformed(evt);
            }
        });

        mnuAdmin_Inf_CadComputador.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Inf_CadComputador.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/tower.png"))); // NOI18N
        mnuAdmin_Inf_CadComputador.setText("STIN003 - Cadastro de Computadores"); // NOI18N
        mnuAdmin_Inf_CadComputador.setName("CADCOMPUT"); // NOI18N
        mnuAdmin_Inf_CadComputador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Inf_CadComputadorActionPerformed(evt);
            }
        });
        mnuAdmin_Inf_Inventario.add(mnuAdmin_Inf_CadComputador);

        mnuAdmin_Inf_RegPendente.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Inf_RegPendente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/hard_drive_users_2.png"))); // NOI18N
        mnuAdmin_Inf_RegPendente.setText("STIN004 - Registros Pendentes"); // NOI18N
        mnuAdmin_Inf_RegPendente.setName("REGPENDENTE"); // NOI18N
        mnuAdmin_Inf_RegPendente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Inf_RegPendenteActionPerformed(evt);
            }
        });
        mnuAdmin_Inf_Inventario.add(mnuAdmin_Inf_RegPendente);

        mnuAdmin_Inf_CadLicenca.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Inf_CadLicenca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/folder_downloads.png"))); // NOI18N
        mnuAdmin_Inf_CadLicenca.setText("STIN005 - Cadastro de Licenças"); // NOI18N
        mnuAdmin_Inf_CadLicenca.setName("CADLICENCA"); // NOI18N
        mnuAdmin_Inf_CadLicenca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Inf_CadLicencaActionPerformed(evt);
            }
        });
        mnuAdmin_Inf_Inventario.add(mnuAdmin_Inf_CadLicenca);

        mnuAdmin_Inf_CadPrograma.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Inf_CadPrograma.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/folder_blue_software_linux.png"))); // NOI18N
        mnuAdmin_Inf_CadPrograma.setText("STIN007 - Cadastro de Programas"); // NOI18N
        mnuAdmin_Inf_CadPrograma.setName("CADPROG"); // NOI18N
        mnuAdmin_Inf_CadPrograma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Inf_CadProgramaActionPerformed(evt);
            }
        });
        mnuAdmin_Inf_Inventario.add(mnuAdmin_Inf_CadPrograma);

        mnuAdmin_Inf_AssociaProgramas.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Inf_AssociaProgramas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/generic_cdr_software.png"))); // NOI18N
        mnuAdmin_Inf_AssociaProgramas.setText("STIN008 - Associar Programa");
        mnuAdmin_Inf_AssociaProgramas.setName("ASSOCPROG"); // NOI18N
        mnuAdmin_Inf_AssociaProgramas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Inf_AssociaProgramasActionPerformed(evt);
            }
        });
        mnuAdmin_Inf_Inventario.add(mnuAdmin_Inf_AssociaProgramas);

        mnuAdmin_Inv_InvMaquinasTI.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Inv_InvMaquinasTI.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/tower.png"))); // NOI18N
        mnuAdmin_Inv_InvMaquinasTI.setText("STIN003 - Inventário de TI"); // NOI18N
        mnuAdmin_Inv_InvMaquinasTI.setName("CADCOMPUT"); // NOI18N
        mnuAdmin_Inv_InvMaquinasTI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Inv_InvMaquinasTIActionPerformed(evt);
            }
        });
        mnuAdmin_Inf_Inventario.add(mnuAdmin_Inv_InvMaquinasTI);

        mnuAdmin_Inf.add(mnuAdmin_Inf_Inventario);

        mnuAdmin_Inf_CadUsuarios.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Inf_CadUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/man_grey.png"))); // NOI18N
        mnuAdmin_Inf_CadUsuarios.setText("TIN002 - Cadastro de Usuários"); // NOI18N
        mnuAdmin_Inf_CadUsuarios.setName("CADUSUARIOS"); // NOI18N
        mnuAdmin_Inf_CadUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_Inf_CadUsuariosActionPerformed(evt);
            }
        });
        mnuAdmin_Inf.add(mnuAdmin_Inf_CadUsuarios);

        mnuAdmin.add(mnuAdmin_Inf);

        menuSegurancaTrabalho.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_user.gif"))); // NOI18N
        menuSegurancaTrabalho.setText("Segurança do trabalho");
        menuSegurancaTrabalho.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnControleVeiculos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_mail.gif"))); // NOI18N
        mnControleVeiculos.setText("Controle de veículos");
        mnControleVeiculos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnItemCadastrarVeiculo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnItemCadastrarVeiculo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/note_new.gif"))); // NOI18N
        mnItemCadastrarVeiculo.setText("Cadastro de veículos");
        mnItemCadastrarVeiculo.setEnabled(false);
        mnItemCadastrarVeiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemCadastrarVeiculoActionPerformed(evt);
            }
        });
        mnControleVeiculos.add(mnItemCadastrarVeiculo);

        mnItemListagemVeiculos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnItemListagemVeiculos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_attachment.gif"))); // NOI18N
        mnItemListagemVeiculos.setText("Listagem de veículos");
        mnItemListagemVeiculos.setEnabled(false);
        mnItemListagemVeiculos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemListagemVeiculosActionPerformed(evt);
            }
        });
        mnControleVeiculos.add(mnItemListagemVeiculos);
        mnControleVeiculos.add(jSeparator3);

        mnItemEntradaSaidaListagemVeiculo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnItemEntradaSaidaListagemVeiculo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_text.gif"))); // NOI18N
        mnItemEntradaSaidaListagemVeiculo.setText("Listagem de E/S de veículos");
        mnItemEntradaSaidaListagemVeiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemEntradaSaidaListagemVeiculoActionPerformed(evt);
            }
        });
        mnControleVeiculos.add(mnItemEntradaSaidaListagemVeiculo);

        mnItemFormularioVeiculos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnItemFormularioVeiculos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_key.gif"))); // NOI18N
        mnItemFormularioVeiculos.setText("Cadastro de E/S de veículos");
        mnItemFormularioVeiculos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemFormularioVeiculosActionPerformed(evt);
            }
        });
        mnControleVeiculos.add(mnItemFormularioVeiculos);

        menuSegurancaTrabalho.add(mnControleVeiculos);

        mnControleAcesso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_airmail.gif"))); // NOI18N
        mnControleAcesso.setText("Controle de acesso visitantes");
        mnControleAcesso.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnItemListagemDeAcesso.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnItemListagemDeAcesso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_text.gif"))); // NOI18N
        mnItemListagemDeAcesso.setText("Listagem acesso");
        mnItemListagemDeAcesso.setEnabled(false);
        mnItemListagemDeAcesso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemListagemDeAcessoActionPerformed(evt);
            }
        });
        mnControleAcesso.add(mnItemListagemDeAcesso);

        mnItemFormularioAcesso.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnItemFormularioAcesso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/note_new.gif"))); // NOI18N
        mnItemFormularioAcesso.setText("Controle de E/S de acesso");
        mnItemFormularioAcesso.setEnabled(false);
        mnItemFormularioAcesso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnItemFormularioAcessoActionPerformed(evt);
            }
        });
        mnControleAcesso.add(mnItemFormularioAcesso);

        menuSegurancaTrabalho.add(mnControleAcesso);

        jMenu5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/action_paste.gif"))); // NOI18N
        jMenu5.setText("Controle de acesso colaboradores");
        jMenu5.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        menuSegurancaTrabalho.add(jMenu5);

        mnuAdmin.add(menuSegurancaTrabalho);
        mnuAdmin.add(jSeparator2);

        mnuAdmin_Sair.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuAdmin_Sair.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/door_in.png"))); // NOI18N
        mnuAdmin_Sair.setText("Sair"); // NOI18N
        mnuAdmin_Sair.setName("Sair"); // NOI18N
        mnuAdmin_Sair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuAdmin_SairActionPerformed(evt);
            }
        });
        mnuAdmin.add(mnuAdmin_Sair);

        mnuGeral.add(mnuAdmin);

        mnuProd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/hard_hat.png"))); // NOI18N
        mnuProd.setText("Produção");
        mnuProd.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N

        mnuProd_Receb.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/trunk_2.png"))); // NOI18N
        mnuProd_Receb.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd.add(mnuProd_Receb);

        mnuProd_Sup.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/add_bk.png"))); // NOI18N
        mnuProd_Sup.setText("Suprimentos");
        mnuProd_Sup.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuProd_Sup_AprovacaoFornecedor.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Sup_AprovacaoFornecedor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/user1_add.png"))); // NOI18N
        mnuProd_Sup_AprovacaoFornecedor.setText("SUP001 - Aprovação de Fornecedores"); // NOI18N
        mnuProd_Sup_AprovacaoFornecedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Sup_AprovacaoFornecedorActionPerformed(evt);
            }
        });
        mnuProd_Sup.add(mnuProd_Sup_AprovacaoFornecedor);

        mnuProd_Sup_Estoque.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/add_files_to_archive_yellow.png"))); // NOI18N
        mnuProd_Sup_Estoque.setText("Estoque");
        mnuProd_Sup_Estoque.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuProd_Sup_Estoque_FastOffice.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Sup_Estoque_FastOffice.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/single_seater_djinn_chair.png"))); // NOI18N
        mnuProd_Sup_Estoque_FastOffice.setText("SUP002 - Estoque Fast Office");
        mnuProd_Sup_Estoque_FastOffice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Sup_Estoque_FastOfficeActionPerformed(evt);
            }
        });
        mnuProd_Sup_Estoque.add(mnuProd_Sup_Estoque_FastOffice);

        mnuProd_Sup_Estoque_Alberflex.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Sup_Estoque_Alberflex.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/cast_chair_blank.png"))); // NOI18N
        mnuProd_Sup_Estoque_Alberflex.setText("SUP003 - Estoque Alberflex");
        mnuProd_Sup_Estoque_Alberflex.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Sup_Estoque_AlberflexActionPerformed(evt);
            }
        });
        mnuProd_Sup_Estoque.add(mnuProd_Sup_Estoque_Alberflex);

        mnuProd_Sup.add(mnuProd_Sup_Estoque);

        mnuProd_Sup_Estoque_FastOffice_Fisico.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Sup_Estoque_FastOffice_Fisico.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/vault.png"))); // NOI18N
        mnuProd_Sup_Estoque_FastOffice_Fisico.setText("SSUP004 - Estoque FastOffice Fisico");
        mnuProd_Sup_Estoque_FastOffice_Fisico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Sup_Estoque_FastOffice_FisicoActionPerformed(evt);
            }
        });
        mnuProd_Sup.add(mnuProd_Sup_Estoque_FastOffice_Fisico);

        mnuProd_Sup_Cad_FastOffice.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Sup_Cad_FastOffice.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/clipboard.png"))); // NOI18N
        mnuProd_Sup_Cad_FastOffice.setText("SSUP007 - Cadastro de Fast Office");
        mnuProd_Sup_Cad_FastOffice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Sup_Cad_FastOfficeActionPerformed(evt);
            }
        });
        mnuProd_Sup.add(mnuProd_Sup_Cad_FastOffice);

        mnuProd_Sup_AbrirOCsLote.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Sup_AbrirOCsLote.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/shopcartadd.png"))); // NOI18N
        mnuProd_Sup_AbrirOCsLote.setText("SSUP008 - Abrir OCs em lote (XML)");
        mnuProd_Sup_AbrirOCsLote.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Sup_AbrirOCsLoteActionPerformed(evt);
            }
        });
        mnuProd_Sup.add(mnuProd_Sup_AbrirOCsLote);

        mnuProd.add(mnuProd_Sup);

        mnuProd_Man.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/app.png"))); // NOI18N
        mnuProd_Man.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Man.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_ManActionPerformed(evt);
            }
        });
        mnuProd.add(mnuProd_Man);

        mnuProd_Eng.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/cog_add.png"))); // NOI18N
        mnuProd_Eng.setText("Engenharia");
        mnuProd_Eng.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuProd_Eng_Produto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/engprod.png"))); // NOI18N
        mnuProd_Eng_Produto.setText("Engenharia de Produtos");
        mnuProd_Eng_Produto.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuProd_Eng_produto_OrdemAmostra.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Eng_produto_OrdemAmostra.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/node-tree.png"))); // NOI18N
        mnuProd_Eng_produto_OrdemAmostra.setText("SMAN019 - Ordens Amostra");
        mnuProd_Eng_produto_OrdemAmostra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Eng_produto_OrdemAmostraActionPerformed(evt);
            }
        });
        mnuProd_Eng_Produto.add(mnuProd_Eng_produto_OrdemAmostra);

        mnuProd_Eng_Produto_ItensInativo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Eng_Produto_ItensInativo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/space_station_chair.png"))); // NOI18N
        mnuProd_Eng_Produto_ItensInativo.setText("SMAN023 - Itens Inativos"); // NOI18N
        mnuProd_Eng_Produto_ItensInativo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Eng_Produto_ItensInativoActionPerformed1(evt);
            }
        });
        mnuProd_Eng_Produto.add(mnuProd_Eng_Produto_ItensInativo);

        mnuProd_Eng_Produto_ItensAutorizado.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Eng_Produto_ItensAutorizado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/cinema5_ok.png"))); // NOI18N
        mnuProd_Eng_Produto_ItensAutorizado.setText("SMAN024 - Itens Autorizados"); // NOI18N
        mnuProd_Eng_Produto_ItensAutorizado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Eng_Produto_ItensAutorizadoActionPerformed(evt);
            }
        });
        mnuProd_Eng_Produto.add(mnuProd_Eng_Produto_ItensAutorizado);

        mnuProd_Eng_Produto_AlteraEstrutProduto.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Eng_Produto_AlteraEstrutProduto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/first_year_production.png"))); // NOI18N
        mnuProd_Eng_Produto_AlteraEstrutProduto.setText("SMAN029 - Altera Estrutura do Produto");
        mnuProd_Eng_Produto_AlteraEstrutProduto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Eng_Produto_AlteraEstrutProdutoActionPerformed(evt);
            }
        });
        mnuProd_Eng_Produto.add(mnuProd_Eng_Produto_AlteraEstrutProduto);

        mnuProd_Eng_Produto_ManutencaoParametros.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Eng_Produto_ManutencaoParametros.setText("SMAN035 - Itens - Manutenção de Parametros");
        mnuProd_Eng_Produto_ManutencaoParametros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Eng_Produto_ManutencaoParametrosActionPerformed(evt);
            }
        });
        mnuProd_Eng_Produto.add(mnuProd_Eng_Produto_ManutencaoParametros);

        mnuProd_Eng_Produto_IntegraSolidworks.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Eng_Produto_IntegraSolidworks.setText("SMAN036 - Integração SolidWorks X LOGIX");
        mnuProd_Eng_Produto_IntegraSolidworks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Eng_Produto_IntegraSolidworksActionPerformed(evt);
            }
        });
        mnuProd_Eng_Produto.add(mnuProd_Eng_Produto_IntegraSolidworks);

        mnuProd_Eng_Produto_ValidaEstrutura.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Eng_Produto_ValidaEstrutura.setText("SMAN037 - Validação de Estrutura de Produto");
        mnuProd_Eng_Produto_ValidaEstrutura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Eng_Produto_ValidaEstruturaActionPerformed(evt);
            }
        });
        mnuProd_Eng_Produto.add(mnuProd_Eng_Produto_ValidaEstrutura);

        mnuProd_Eng_Produto_CopiaItem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Eng_Produto_CopiaItem.setText("SMAN039 - Copia");
        mnuProd_Eng_Produto_CopiaItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Eng_Produto_CopiaItemActionPerformed(evt);
            }
        });
        mnuProd_Eng_Produto.add(mnuProd_Eng_Produto_CopiaItem);

        mnuProd_Eng_Produto_IntegraSolidworks__TESTE.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Eng_Produto_IntegraSolidworks__TESTE.setText("TESTE SMAN036");
        mnuProd_Eng_Produto_IntegraSolidworks__TESTE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Eng_Produto_IntegraSolidworks__TESTEActionPerformed(evt);
            }
        });
        mnuProd_Eng_Produto.add(mnuProd_Eng_Produto_IntegraSolidworks__TESTE);

        mnuProd_Eng.add(mnuProd_Eng_Produto);

        mnuProd_Eng_Processo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/app.png"))); // NOI18N
        mnuProd_Eng_Processo.setText("Engenharia de Processo");
        mnuProd_Eng_Processo.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuEngProc_GerenciamentodeEstrutura.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuEngProc_GerenciamentodeEstrutura.setText("SMAN032 - Gerenciamento de Estrutura");
        mnuEngProc_GerenciamentodeEstrutura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuEngProc_GerenciamentodeEstruturaActionPerformed(evt);
            }
        });
        mnuProd_Eng_Processo.add(mnuEngProc_GerenciamentodeEstrutura);

        mnuEngProc_DemandaPorItem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuEngProc_DemandaPorItem.setText("SMAN025 - Demanda por Item");
        mnuEngProc_DemandaPorItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuEngProc_DemandaPorItemActionPerformed(evt);
            }
        });
        mnuProd_Eng_Processo.add(mnuEngProc_DemandaPorItem);

        mnuProd_Eng.add(mnuProd_Eng_Processo);

        mnuProd.add(mnuProd_Eng);

        mnuProd_Exp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/lorry_add.png"))); // NOI18N
        mnuProd_Exp.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Exp.setLabel("Expedição");
        mnuProd_Exp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_ExpActionPerformed(evt);
            }
        });

        mnuProd_Exp_ConfPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Exp_ConfPedidos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/first_year_production.png"))); // NOI18N
        mnuProd_Exp_ConfPedidos.setText("EXP001 - Conferência de Pedidos"); // NOI18N
        mnuProd_Exp_ConfPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Exp_ConfPedidosActionPerformed(evt);
            }
        });
        mnuProd_Exp.add(mnuProd_Exp_ConfPedidos);

        jMenuItem2.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/first_year_production.png"))); // NOI18N
        jMenuItem2.setText("EXP001 - Conferência de Pedidos2");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        mnuProd_Exp.add(jMenuItem2);

        mnuProd_Exp_Fechamento_Carregamento.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Exp_Fechamento_Carregamento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/document_add2.png"))); // NOI18N
        mnuProd_Exp_Fechamento_Carregamento.setText("EXP002 - Fechamento de Carregamento"); // NOI18N
        mnuProd_Exp_Fechamento_Carregamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Exp_Fechamento_CarregamentoActionPerformed(evt);
            }
        });
        mnuProd_Exp.add(mnuProd_Exp_Fechamento_Carregamento);

        jMenuItem14.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        jMenuItem14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_tick.gif"))); // NOI18N
        jMenuItem14.setText("EXP003 - Conferencia Pedidos Faturados");
        jMenuItem14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem14ActionPerformed(evt);
            }
        });
        mnuProd_Exp.add(jMenuItem14);

        mnuProd.add(mnuProd_Exp);

        mnuProd_PCP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/school.png"))); // NOI18N
        mnuProd_PCP.setText("PCP");
        mnuProd_PCP.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N

        mnuProd_Pcp_ProgramacaoMontagemPedidos.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Pcp_ProgramacaoMontagemPedidos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/calendar.png"))); // NOI18N
        mnuProd_Pcp_ProgramacaoMontagemPedidos.setText("SMAN040 – Programação de Montagem de Pedidos");
        mnuProd_Pcp_ProgramacaoMontagemPedidos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Pcp_ProgramacaoMontagemPedidosActionPerformed(evt);
            }
        });
        mnuProd_PCP.add(mnuProd_Pcp_ProgramacaoMontagemPedidos);

        mnuFamiliaRelac.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuFamiliaRelac.setText("SMAN041 – Relacionamento de Famílias");
        mnuFamiliaRelac.setToolTipText("");
        mnuFamiliaRelac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuFamiliaRelacActionPerformed(evt);
            }
        });
        mnuProd_PCP.add(mnuFamiliaRelac);

        mnuProd_PCP_AnaliseMatPrima.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_PCP_AnaliseMatPrima.setText("SMAN042 - Análise de Matéria Prima");
        mnuProd_PCP_AnaliseMatPrima.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_PCP_AnaliseMatPrimaActionPerformed(evt);
            }
        });
        mnuProd_PCP.add(mnuProd_PCP_AnaliseMatPrima);

        mnuProd.add(mnuProd_PCP);

        jMenu1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/list_packages.gif"))); // NOI18N
        jMenu1.setText("Frete");

        mnuProd_Fre_CadastroCubagemPeso.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Fre_CadastroCubagemPeso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/list_components.gif"))); // NOI18N
        mnuProd_Fre_CadastroCubagemPeso.setText("FRE001 - Cadastro Cubagem Peso");
        mnuProd_Fre_CadastroCubagemPeso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Fre_CadastroCubagemPesoActionPerformed(evt);
            }
        });
        jMenu1.add(mnuProd_Fre_CadastroCubagemPeso);

        mnuProd_Fre_ParametroFrete.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Fre_ParametroFrete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_settings.gif"))); // NOI18N
        mnuProd_Fre_ParametroFrete.setText("FRE003 - Parametros frete");
        mnuProd_Fre_ParametroFrete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Fre_ParametroFreteActionPerformed(evt);
            }
        });
        jMenu1.add(mnuProd_Fre_ParametroFrete);

        mnuProd_Fre_Consulta_Montagem.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Fre_Consulta_Montagem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/page_find.gif"))); // NOI18N
        mnuProd_Fre_Consulta_Montagem.setText("FRE004 - Consulta Montagem");
        mnuProd_Fre_Consulta_Montagem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Fre_Consulta_MontagemActionPerformed(evt);
            }
        });
        jMenu1.add(mnuProd_Fre_Consulta_Montagem);

        mnuProd_Fre_CadastroRegiao.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Fre_CadastroRegiao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/icon_world.gif"))); // NOI18N
        mnuProd_Fre_CadastroRegiao.setText("FRE005 - Cadastro Regiao");
        mnuProd_Fre_CadastroRegiao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Fre_CadastroRegiaoActionPerformed(evt);
            }
        });
        jMenu1.add(mnuProd_Fre_CadastroRegiao);

        mnuProd_Fre_CadastroRegiaoCidade.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuProd_Fre_CadastroRegiaoCidade.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Objects/list_world.gif"))); // NOI18N
        mnuProd_Fre_CadastroRegiaoCidade.setText("FRE006 - Cadastro Regiao x Cidade");
        mnuProd_Fre_CadastroRegiaoCidade.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuProd_Fre_CadastroRegiaoCidadeActionPerformed(evt);
            }
        });
        jMenu1.add(mnuProd_Fre_CadastroRegiaoCidade);

        mnuProd.add(jMenu1);

        mnuGeral.add(mnuProd);

        mnuSobre.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/info_box_blue.png"))); // NOI18N
        mnuSobre.setText("Sobre"); // NOI18N
        mnuSobre.setFont(new java.awt.Font("Verdana", 1, 10)); // NOI18N

        mnuSobre_Historico.setFont(new java.awt.Font("Verdana", 0, 10)); // NOI18N
        mnuSobre_Historico.setIcon(new javax.swing.ImageIcon(getClass().getResource("/br/com/alberflex/icon16x16/invoice.png"))); // NOI18N
        mnuSobre_Historico.setText("Releases"); // NOI18N
        mnuSobre_Historico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mnuSobre_HistoricoActionPerformed(evt);
            }
        });
        mnuSobre.add(mnuSobre_Historico);

        jMenuItem3.setText("jMenuItem3");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        mnuSobre.add(jMenuItem3);

        mnuGeral.add(mnuSobre);

        setJMenuBar(mnuGeral);

        setSize(new java.awt.Dimension(1203, 740));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

private void mnuAdmin_Fin_ConfPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Fin_ConfPedidosActionPerformed
    SFIN001scrConfPedidosFinanc scrConfPedidosFinanc = new SFIN001scrConfPedidosFinanc();
    scrConfPedidosFinanc.setVisible(true);
    dskPainel.add(scrConfPedidosFinanc);
    scrConfPedidosFinanc.toFront();
}//GEN-LAST:event_mnuAdmin_Fin_ConfPedidosActionPerformed

private void mnuAdmin_Ven_CalcPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_CalcPrecoActionPerformed
    SVEN005scrCalcPreco scrCalcPreco = new SVEN005scrCalcPreco();
    scrCalcPreco.setVisible(true);
    dskPainel.add(scrCalcPreco);
    scrCalcPreco.toFront();
}//GEN-LAST:event_mnuAdmin_Ven_CalcPrecoActionPerformed

private void mnuAdmin_Ven_Comissoes_Alteracao_AprovActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_Comissoes_Alteracao_AprovActionPerformed
    SVEN012scrFixarComissaoPedido scrFixarComissaoPedido = new SVEN012scrFixarComissaoPedido();
    scrFixarComissaoPedido.setVisible(true);
    dskPainel.add(scrFixarComissaoPedido);
    scrFixarComissaoPedido.toFront();
}//GEN-LAST:event_mnuAdmin_Ven_Comissoes_Alteracao_AprovActionPerformed

private void mnuAdmin_Ven_Comissoes_AlteracaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_Comissoes_AlteracaoActionPerformed
    SVEN006scrComisAltera scrComisAltera = new SVEN006scrComisAltera();
    scrComisAltera.setVisible(true);
    dskPainel.add(scrComisAltera);
    scrComisAltera.toFront();
}//GEN-LAST:event_mnuAdmin_Ven_Comissoes_AlteracaoActionPerformed

    private void mnuAdmin_Inf_RegPendenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Inf_RegPendenteActionPerformed
        STIN004scrDivergencias scrDivergencias = new STIN004scrDivergencias();
        scrDivergencias.setVisible(true);
        dskPainel.add(scrDivergencias);
        scrDivergencias.toFront();
    }//GEN-LAST:event_mnuAdmin_Inf_RegPendenteActionPerformed

    private void mnuAdmin_Inf_CadLicencaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Inf_CadLicencaActionPerformed
        STIN005scrLicencas scrLicencas = new STIN005scrLicencas();
        scrLicencas.setVisible(true);
        dskPainel.add(scrLicencas);
        scrLicencas.toFront();
    }//GEN-LAST:event_mnuAdmin_Inf_CadLicencaActionPerformed

    private void mnuAdmin_Inf_CadProgramaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Inf_CadProgramaActionPerformed
        STIN007scrProgramas scrProgramas = new STIN007scrProgramas();
        scrProgramas.setVisible(true);
        dskPainel.add(scrProgramas);
        scrProgramas.toFront();
    }//GEN-LAST:event_mnuAdmin_Inf_CadProgramaActionPerformed

    private void mnuAdmin_Inf_CadComputadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Inf_CadComputadorActionPerformed

        STIN003scrComputadores scrCadComputador = new STIN003scrComputadores();
        scrCadComputador.setVisible(true);
        dskPainel.add(scrCadComputador);
        scrCadComputador.toFront();

    }//GEN-LAST:event_mnuAdmin_Inf_CadComputadorActionPerformed

    private void mnuAdmin_Ven_Comissoes_AprovacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_Comissoes_AprovacaoActionPerformed
        SVEN001scrAprovacaoEletronica scrAprovacaoEletronica = new SVEN001scrAprovacaoEletronica();
        scrAprovacaoEletronica.setVisible(true);
        dskPainel.add(scrAprovacaoEletronica);
        scrAprovacaoEletronica.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_Comissoes_AprovacaoActionPerformed

    private void mnuAdmin_Ven_Comissoes_CalculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_Comissoes_CalculoActionPerformed
        SVEN009scrComisCalculo scrComisCalculo = new SVEN009scrComisCalculo();
        scrComisCalculo.setVisible(true);
        dskPainel.add(scrComisCalculo);
        scrComisCalculo.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_Comissoes_CalculoActionPerformed

    private void mnuAdmin_Fin_DDPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Fin_DDPActionPerformed
        SFIN002scrDDP scrDDP = new SFIN002scrDDP();
        scrDDP.setVisible(true);
        dskPainel.add(scrDDP);
        scrDDP.toFront();
    }//GEN-LAST:event_mnuAdmin_Fin_DDPActionPerformed

    private void mnuAdmin_Ven_PrevEntregaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_PrevEntregaActionPerformed
        SVEN015scrPrevisaoCarregamento scrPrevisaoCarregamento = new SVEN015scrPrevisaoCarregamento();
        scrPrevisaoCarregamento.setVisible(true);
        dskPainel.add(scrPrevisaoCarregamento);
        scrPrevisaoCarregamento.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_PrevEntregaActionPerformed

    private void mnuAdmin_Ven_RevComissaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_RevComissaoActionPerformed
        SVEN017scrRevComisCom scrRevComisCom = new SVEN017scrRevComisCom();
        scrRevComisCom.setVisible(true);
        dskPainel.add(scrRevComisCom);
        scrRevComisCom.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_RevComissaoActionPerformed

    private void mnuAdmin_Fin_RevComissaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Fin_RevComissaoActionPerformed
        SFIN003scrRevComis scrRevComis = new SFIN003scrRevComis();
        scrRevComis.setVisible(true);
        dskPainel.add(scrRevComis);
        scrRevComis.toFront();
    }//GEN-LAST:event_mnuAdmin_Fin_RevComissaoActionPerformed

    private void mnuSobre_HistoricoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuSobre_HistoricoActionPerformed
        scrReleases releases = new scrReleases();
        releases.setVisible(true);
        dskPainel.add(releases);
        releases.toFront();
    }//GEN-LAST:event_mnuSobre_HistoricoActionPerformed

    private void mnuAdmin_Inf_CadUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Inf_CadUsuariosActionPerformed
        STIN002scrCadUsuariosCopia scrCadUsuarios = new STIN002scrCadUsuariosCopia();
        scrCadUsuarios.setVisible(true);
//        dskPainel.add(scrCadUsuarios);
        scrCadUsuarios.toFront();
    }//GEN-LAST:event_mnuAdmin_Inf_CadUsuariosActionPerformed

    private void mnuAdmin_Ven_FretesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_FretesActionPerformed
        SVEN004scrCadFrete scrCadFrete = new SVEN004scrCadFrete();
        scrCadFrete.setVisible(true);
        dskPainel.add(scrCadFrete);
        scrCadFrete.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_FretesActionPerformed

    private void mnuAdmin_Ven_TabPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_TabPrecoActionPerformed
        SVEN019scrTabelaPreco scrTabelaPreco = new SVEN019scrTabelaPreco(dskPainel);
        scrTabelaPreco.setVisible(true);
        dskPainel.add(scrTabelaPreco);
        scrTabelaPreco.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_TabPrecoActionPerformed

    private void mnuAdmin_SairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_SairActionPerformed
        System.exit(0);
    }//GEN-LAST:event_mnuAdmin_SairActionPerformed

    private void dskPainelMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dskPainelMouseMoved
    }//GEN-LAST:event_dskPainelMouseMoved

    private void dskPainelComponentRemoved(java.awt.event.ContainerEvent evt) {//GEN-FIRST:event_dskPainelComponentRemoved
    }//GEN-LAST:event_dskPainelComponentRemoved

    private void dskPainelComponentMoved(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_dskPainelComponentMoved
    }//GEN-LAST:event_dskPainelComponentMoved

    private void dskPainelAncestorRemoved(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_dskPainelAncestorRemoved
    }//GEN-LAST:event_dskPainelAncestorRemoved

    private void mnuAdmin_Ven_ConfPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_ConfPedidosActionPerformed
        SVEN011scrConfPedidos scrConfPedidos = new SVEN011scrConfPedidos();
        scrConfPedidos.setVisible(true);
        scrConfPedidos.setFramePai(this);
        dskPainel.add(scrConfPedidos);
        scrConfPedidos.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_ConfPedidosActionPerformed

private void mnuAdmin_Ger_CarteiraPedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ger_CarteiraPedActionPerformed
    SGER001scrCarteiraPedidos scrCarteiraPedidos = new SGER001scrCarteiraPedidos();
    scrCarteiraPedidos.setVisible(true);
    dskPainel.add(scrCarteiraPedidos);
    scrCarteiraPedidos.toFront();
}//GEN-LAST:event_mnuAdmin_Ger_CarteiraPedActionPerformed

private void mnuAdmin_Ven_CadDescRevendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_CadDescRevendaActionPerformed
    SVEN003scrCadDescRevenda scrCadDescRevenda = new SVEN003scrCadDescRevenda();
    scrCadDescRevenda.setVisible(true);
    dskPainel.add(scrCadDescRevenda);
    scrCadDescRevenda.toFront();
}//GEN-LAST:event_mnuAdmin_Ven_CadDescRevendaActionPerformed

    private void mnuAdmin_Ven_RmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_RmaActionPerformed
        try {
            SVEN002scrAssistenciaTecnica scrAssistenciaTecnica = new SVEN002scrAssistenciaTecnica();
            scrAssistenciaTecnica.setVisible(true);
            dskPainel.add(scrAssistenciaTecnica);
            scrAssistenciaTecnica.toFront();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
}//GEN-LAST:event_mnuAdmin_Ven_RmaActionPerformed

    private void mnuAdmin_Ven_LibCarregamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_LibCarregamentoActionPerformed
//        SVEN013scrLiberacaoCarregamento scrLiberacaoCarregamento = new SVEN013scrLiberacaoCarregamento();
//        scrLiberacaoCarregamento.setVisible(true);
//        dskPainel.add(scrLiberacaoCarregamento);
//        scrLiberacaoCarregamento.toFront();

        JOptionPane.showMessageDialog(this, "Tela Desabilitada");

    }//GEN-LAST:event_mnuAdmin_Ven_LibCarregamentoActionPerformed

    private void mnuAdmin_Sup_Estoque_FastOfficeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Sup_Estoque_FastOfficeActionPerformed
        try {
            SSUP002scrEstoqueFastOffice scrEstoqueFastOffice = new SSUP002scrEstoqueFastOffice();
            scrEstoqueFastOffice.setVisible(true);
            dskPainel.add(scrEstoqueFastOffice);
            scrEstoqueFastOffice.toFront();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
}//GEN-LAST:event_mnuAdmin_Sup_Estoque_FastOfficeActionPerformed

    private void mnuAdmin_Sup_AprovacaoFornecedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Sup_AprovacaoFornecedorActionPerformed
        SSUP001scrAprovacaoFornecedor scrAprovacaoFornecedor = new SSUP001scrAprovacaoFornecedor();
        scrAprovacaoFornecedor.setVisible(true);
        dskPainel.add(scrAprovacaoFornecedor);
        scrAprovacaoFornecedor.toFront();
}//GEN-LAST:event_mnuAdmin_Sup_AprovacaoFornecedorActionPerformed

    private void mnuAdmin_Sup_Estoque_AlberflexActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Sup_Estoque_AlberflexActionPerformed
        try {
            SSUP003scrEstoqueAlberflex scrEstoqueAlberflex = new SSUP003scrEstoqueAlberflex();
            scrEstoqueAlberflex.setVisible(true);
            dskPainel.add(scrEstoqueAlberflex);
            scrEstoqueAlberflex.toFront();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_mnuAdmin_Sup_Estoque_AlberflexActionPerformed

    private void mnuProd_Exp_ConfPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Exp_ConfPedidosActionPerformed

        SEXP001scrConfPedidosExped scrConfPedidosExped = new SEXP001scrConfPedidosExped();
        scrConfPedidosExped.setVisible(true);
        dskPainel.add(scrConfPedidosExped);
        scrConfPedidosExped.toFront();
    }//GEN-LAST:event_mnuProd_Exp_ConfPedidosActionPerformed

    private void mnuProd_Exp_Fechamento_CarregamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Exp_Fechamento_CarregamentoActionPerformed
        SEXP002scrFecCarregamento scrFecCarregamento = new SEXP002scrFecCarregamento();
        scrFecCarregamento.setVisible(true);
        dskPainel.add(scrFecCarregamento);
        scrFecCarregamento.toFront();
    }//GEN-LAST:event_mnuProd_Exp_Fechamento_CarregamentoActionPerformed

    private void mnuProd_ExpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_ExpActionPerformed
    }//GEN-LAST:event_mnuProd_ExpActionPerformed

    private void mnuProd_ManActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_ManActionPerformed
    }//GEN-LAST:event_mnuProd_ManActionPerformed

    private void mnuProd_Sup_AprovacaoFornecedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Sup_AprovacaoFornecedorActionPerformed
        SSUP001scrAprovacaoFornecedor scr = new SSUP001scrAprovacaoFornecedor();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
    }//GEN-LAST:event_mnuProd_Sup_AprovacaoFornecedorActionPerformed

    private void mnuProd_Sup_Estoque_FastOfficeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Sup_Estoque_FastOfficeActionPerformed
        try {
            SSUP002scrEstoqueFastOffice scr = new SSUP002scrEstoqueFastOffice();
            scr.setVisible(true);
            dskPainel.add(scr);
            scr.toFront();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_mnuProd_Sup_Estoque_FastOfficeActionPerformed

    private void mnuProd_Sup_Estoque_AlberflexActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Sup_Estoque_AlberflexActionPerformed
        try {
            SSUP003scrEstoqueAlberflex scr = new SSUP003scrEstoqueAlberflex();
            scr.setVisible(true);
            dskPainel.add(scr);
            scr.toFront();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_mnuProd_Sup_Estoque_AlberflexActionPerformed

    private void mnuAdmin_Inf_InventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Inf_InventarioActionPerformed
    }//GEN-LAST:event_mnuAdmin_Inf_InventarioActionPerformed

    private void mnuAdmin_Ven_PedidosAssisTecActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_PedidosAssisTecActionPerformed
        SVEN021scrPedAssisTec srcPedAssisTec = new SVEN021scrPedAssisTec();
        srcPedAssisTec.setVisible(true);
        dskPainel.add(srcPedAssisTec);
        srcPedAssisTec.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_PedidosAssisTecActionPerformed

    private void mnuAdmin_Sup_Estoque_FastOffice_FisicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Sup_Estoque_FastOffice_FisicoActionPerformed
}//GEN-LAST:event_mnuAdmin_Sup_Estoque_FastOffice_FisicoActionPerformed

    private void mnuAdmin_Inf_AssociaProgramasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Inf_AssociaProgramasActionPerformed
        STIN008scrAssociaProgramas scrAssociaProgramas = new STIN008scrAssociaProgramas();
        scrAssociaProgramas.setVisible(true);
        dskPainel.add(scrAssociaProgramas);
        scrAssociaProgramas.toFront();
    }//GEN-LAST:event_mnuAdmin_Inf_AssociaProgramasActionPerformed

    private void mnuAdmin_Ven_AjusteTabelaPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_AjusteTabelaPrecoActionPerformed
        SVEN023scrTabelaPreco scrTabelaPreco = new SVEN023scrTabelaPreco();
        scrTabelaPreco.setVisible(true);
        dskPainel.add(scrTabelaPreco);
        scrTabelaPreco.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_AjusteTabelaPrecoActionPerformed

    private void mnuAdmin_Ven_MontarTabelaPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_MontarTabelaPrecoActionPerformed
        SVEN024scrMontaTabelaPrecoNova scrMontaTabelaPrecoNova = new SVEN024scrMontaTabelaPrecoNova();
        scrMontaTabelaPrecoNova.setVisible(true);
        dskPainel.add(scrMontaTabelaPrecoNova);
        scrMontaTabelaPrecoNova.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_MontarTabelaPrecoActionPerformed

    private void mnuProd_Sup_Estoque_FastOffice_FisicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Sup_Estoque_FastOffice_FisicoActionPerformed
        SSUP004scrEstoqueFastOfficeFisico scrEstoqueFastOfficeFisico = new SSUP004scrEstoqueFastOfficeFisico();
        scrEstoqueFastOfficeFisico.setVisible(true);
        dskPainel.add(scrEstoqueFastOfficeFisico);
        scrEstoqueFastOfficeFisico.toFront();
    }//GEN-LAST:event_mnuProd_Sup_Estoque_FastOffice_FisicoActionPerformed

    private void mnuProd_Eng_Produto_ItensInativoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_Produto_ItensInativoActionPerformed
        SMAN023scrItensInativo scrItensInativo = new SMAN023scrItensInativo();
        scrItensInativo.setVisible(true);
        dskPainel.add(scrItensInativo);
        scrItensInativo.toFront();
    }//GEN-LAST:event_mnuProd_Eng_Produto_ItensInativoActionPerformed

    private void mnuProd_Eng_Produto_ItensAutorizadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_Produto_ItensAutorizadoActionPerformed
        SMAN024scrItensAutorizado scrItensAutorizado = new SMAN024scrItensAutorizado();
        scrItensAutorizado.setVisible(true);
        dskPainel.add(scrItensAutorizado);
        scrItensAutorizado.toFront();
    }//GEN-LAST:event_mnuProd_Eng_Produto_ItensAutorizadoActionPerformed

    private void mnuProd_Man_PreparaCopiaEstruturaItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Man_PreparaCopiaEstruturaItemActionPerformed
        SMAN034scrPreparaCopiaEstruturaItem scrPreparaCopiaEstruturaItem = new SMAN034scrPreparaCopiaEstruturaItem();
        scrPreparaCopiaEstruturaItem.setVisible(true);
        dskPainel.add(scrPreparaCopiaEstruturaItem);
        scrPreparaCopiaEstruturaItem.toFront();
    }//GEN-LAST:event_mnuProd_Man_PreparaCopiaEstruturaItemActionPerformed

    private void mnuProd_Sup_Cad_FastOfficeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Sup_Cad_FastOfficeActionPerformed
        SSUP007scrCadastroItensFastOffice scrCadastroItensFastOffice = new SSUP007scrCadastroItensFastOffice();
        scrCadastroItensFastOffice.setVisible(true);
        dskPainel.add(scrCadastroItensFastOffice);
        scrCadastroItensFastOffice.toFront();
    }//GEN-LAST:event_mnuProd_Sup_Cad_FastOfficeActionPerformed

    private void mnuProd_Eng_Produto_AlteraEstrutProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_Produto_AlteraEstrutProdutoActionPerformed
        SMAN029scrAlteracaoEstruturaProduto scrAlteracaoEstruturaProduto = new SMAN029scrAlteracaoEstruturaProduto();
        scrAlteracaoEstruturaProduto.setVisible(true);
        dskPainel.add(scrAlteracaoEstruturaProduto);
        scrAlteracaoEstruturaProduto.toFront();
    }//GEN-LAST:event_mnuProd_Eng_Produto_AlteraEstrutProdutoActionPerformed

    private void mnuProd_Eng_produto_OrdemAmostraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_produto_OrdemAmostraActionPerformed
        SMAN019scrOrdemAmostra scrOrdemAmostra = new SMAN019scrOrdemAmostra();
        scrOrdemAmostra.setVisible(true);
        dskPainel.add(scrOrdemAmostra);
        scrOrdemAmostra.toFront();
    }//GEN-LAST:event_mnuProd_Eng_produto_OrdemAmostraActionPerformed

    private void mnuProd_Eng_Produto_ItensInativoActionPerformed1(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_Produto_ItensInativoActionPerformed1
        SMAN023scrItensInativo scrItensInativo = new SMAN023scrItensInativo();
        scrItensInativo.setVisible(true);
        dskPainel.add(scrItensInativo);
        scrItensInativo.toFront();
    }//GEN-LAST:event_mnuProd_Eng_Produto_ItensInativoActionPerformed1

    private void mnuAdmin_Ven_TabelaPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_TabelaPrecoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_mnuAdmin_Ven_TabelaPrecoActionPerformed

    private void mnuAprovTabelaPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAprovTabelaPrecoActionPerformed
        SVEN025scrAprovacaoTabelaPreco scr = new SVEN025scrAprovacaoTabelaPreco();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
    }//GEN-LAST:event_mnuAprovTabelaPrecoActionPerformed

    private void mnuEngProc_GerenciamentodeEstruturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuEngProc_GerenciamentodeEstruturaActionPerformed
        SMAN032scrGerenciamentoDeEngenharia scr = new SMAN032scrGerenciamentoDeEngenharia();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
    }//GEN-LAST:event_mnuEngProc_GerenciamentodeEstruturaActionPerformed

    private void mnuAdmin_Ven_AcompanhamentoPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_AcompanhamentoPedidosActionPerformed
        SVEN027scrAcompanhamentoPedidos scr = new SVEN027scrAcompanhamentoPedidos();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();
    }//GEN-LAST:event_mnuAdmin_Ven_AcompanhamentoPedidosActionPerformed

    private void mnuAdmin_Ven_CadImagemItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_CadImagemItemActionPerformed
        SVEN026scrCadItemImagem scr = new SVEN026scrCadItemImagem();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();
    }//GEN-LAST:event_mnuAdmin_Ven_CadImagemItemActionPerformed

    private void mnuEngProc_DemandaPorItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuEngProc_DemandaPorItemActionPerformed
        SMAN025srcDemandaPorItem scr = new SMAN025srcDemandaPorItem();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();
    }//GEN-LAST:event_mnuEngProc_DemandaPorItemActionPerformed

    private void mnuAdmin_Ger_AnaliseCustGerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ger_AnaliseCustGerActionPerformed
        SGER004scrAnaliseCustoGerencial scr = new SGER004scrAnaliseCustoGerencial();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();
    }//GEN-LAST:event_mnuAdmin_Ger_AnaliseCustGerActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        SVEN028scrTabeladePreco scr = new SVEN028scrTabeladePreco();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void mnuProd_Eng_Produto_ManutencaoParametrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_Produto_ManutencaoParametrosActionPerformed
        SMAN035scr scr = new SMAN035scr();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();
    }//GEN-LAST:event_mnuProd_Eng_Produto_ManutencaoParametrosActionPerformed

    private void mnuProd_Eng_Produto_IntegraSolidworksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_Produto_IntegraSolidworksActionPerformed
        // TODO add your handling code here:
        SMAN036scrIntegracaoSolidworksLogix scr = new SMAN036scrIntegracaoSolidworksLogix();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();
    }//GEN-LAST:event_mnuProd_Eng_Produto_IntegraSolidworksActionPerformed

    private void mnuProd_Eng_Produto_ValidaEstruturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_Produto_ValidaEstruturaActionPerformed
        // TODO add your handling code here:
        SMAN037scrConfereEngenharia scr = new SMAN037scrConfereEngenharia();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();

    }//GEN-LAST:event_mnuProd_Eng_Produto_ValidaEstruturaActionPerformed

    private void mnuProd_Eng_Produto_CopiaItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_Produto_CopiaItemActionPerformed
        // TODO add your handling code here:
        SMAN039scrCopiaItem scr = new SMAN039scrCopiaItem();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();
    }//GEN-LAST:event_mnuProd_Eng_Produto_CopiaItemActionPerformed

    private void mnuAdmin_Ger_AnaliseComprasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ger_AnaliseComprasActionPerformed
        try {
            SGER005scrAnalisePedidoCompra scr = SGER005scrAnalisePedidoCompra.getInstance();
            scr.setVisible(true);
            dskPainel.add(scr);
            scr.toFront();
            scr.requestFocus();
        } catch (Exception ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro!", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_mnuAdmin_Ger_AnaliseComprasActionPerformed

    private void mnuAdmin_Ven_CopiaPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_CopiaPedidosActionPerformed
        SVEN029scrCopiaPedidos scr = new SVEN029scrCopiaPedidos();
        dskPainel.add(scr);
        scr.setVisible(true);
        scr.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_CopiaPedidosActionPerformed

    private void mnuAdmin_Ger_ProgrEntregaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ger_ProgrEntregaActionPerformed
        SGER003scrAgendaPedidos scrEntr = new SGER003scrAgendaPedidos();
        scrEntr.setVisible(true);
        dskPainel.add(scrEntr);
        scrEntr.toFront();
    }//GEN-LAST:event_mnuAdmin_Ger_ProgrEntregaActionPerformed

    private void mnuAdmin_Ger_AnaliseAtividadesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ger_AnaliseAtividadesActionPerformed
        SGER007scrAnaliseAtividades scrAtiv = new SGER007scrAnaliseAtividades();
        scrAtiv.setVisible(true);
        dskPainel.add(scrAtiv);
        scrAtiv.toFront();
    }//GEN-LAST:event_mnuAdmin_Ger_AnaliseAtividadesActionPerformed

    private void mnuAdmin_GerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_GerActionPerformed

    }//GEN-LAST:event_mnuAdmin_GerActionPerformed

    private void mnuAdmin_Ger_AnaliseAtividadesVideoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ger_AnaliseAtividadesVideoActionPerformed
        SGER008scrAnaliseAtividadesVideo scrAtivV = new SGER008scrAnaliseAtividadesVideo();
        scrAtivV.setVisible(true);
        dskPainel.add(scrAtivV);
        scrAtivV.toFront();
    }//GEN-LAST:event_mnuAdmin_Ger_AnaliseAtividadesVideoActionPerformed

    private void mnuProd_Pcp_ProgramacaoMontagemPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Pcp_ProgramacaoMontagemPedidosActionPerformed
        // TODO add your handling code here:
        SMAN040srcProgramacaoMontagemPedidos scrAtivV = new SMAN040srcProgramacaoMontagemPedidos();
        scrAtivV.setVisible(true);
        dskPainel.add(scrAtivV);
        scrAtivV.toFront();
    }//GEN-LAST:event_mnuProd_Pcp_ProgramacaoMontagemPedidosActionPerformed

    //adicionado em 08/06/2016 - #43758
    private void mnuAdmin_Ger_ControlePriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ger_ControlePriorActionPerformed
        SGER002scrControlePrior scrCtrlP = new SGER002scrControlePrior();
        scrCtrlP.setVisible(true);
        dskPainel.add(scrCtrlP);
        scrCtrlP.toFront();
    }//GEN-LAST:event_mnuAdmin_Ger_ControlePriorActionPerformed

    //adicionado em 15/02/2017 - #44131
    private void mnuAdmin_Ven_ConfPedBatchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_ConfPedBatchActionPerformed
        SVEN007scrConfPedidosBatch scrCalcComisBatch = new SVEN007scrConfPedidosBatch();
        scrCalcComisBatch.setVisible(true);
        scrCalcComisBatch.setFramePai(this);
        dskPainel.add(scrCalcComisBatch);
        scrCalcComisBatch.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_ConfPedBatchActionPerformed

    private void mnuProd_Sup_AbrirOCsLoteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Sup_AbrirOCsLoteActionPerformed
        SSUP008scrAbrirOCsLote scrAbrirOCsLote = new SSUP008scrAbrirOCsLote();
        scrAbrirOCsLote.setVisible(true);
        dskPainel.add(scrAbrirOCsLote);
        scrAbrirOCsLote.toFront();
    }//GEN-LAST:event_mnuProd_Sup_AbrirOCsLoteActionPerformed

    private void mnuAdmin_Inv_InvMaquinasTIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Inv_InvMaquinasTIActionPerformed
        STIN003scrCadMaquinasTI scr = new STIN003scrCadMaquinasTI();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
    }//GEN-LAST:event_mnuAdmin_Inv_InvMaquinasTIActionPerformed

    private void mnuFamiliaRelacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuFamiliaRelacActionPerformed
        SMAN041RelacionaFamilias scrFam = new SMAN041RelacionaFamilias();
        scrFam.setVisible(true);
        dskPainel.add(scrFam);
        scrFam.toFront();
    }//GEN-LAST:event_mnuFamiliaRelacActionPerformed

    private void mnuAdmin_Ven_Assist_MontPedInternosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_Assist_MontPedInternosActionPerformed
        SVEN030scrMontPedInternos scr = new SVEN030scrMontPedInternos();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.setDskPainel(dskPainel);
        scr.setFramePai(this);
        scr.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_Assist_MontPedInternosActionPerformed

    private void mnuAdmin_Ven_Comissoes_PercComisCondPgtoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_Comissoes_PercComisCondPgtoActionPerformed
        SVEN032scrPercComisCondicoesPagamento scr = new SVEN032scrPercComisCondicoesPagamento();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.setDskPainelPai(dskPainel);
        scr.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_Comissoes_PercComisCondPgtoActionPerformed

    private void mnuAdmin_Ven_AtaPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_AtaPedidosActionPerformed
        SVEN033scrAtasPedidos scr = new SVEN033scrAtasPedidos();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_AtaPedidosActionPerformed

    private void mnuAdmin_Ger_AprovRecebMateriaisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ger_AprovRecebMateriaisActionPerformed
        SGER009AprovRecebimentoMateriais scrAprov = new SGER009AprovRecebimentoMateriais();
        scrAprov.setVisible(true);
        dskPainel.add(scrAprov);
        scrAprov.toFront();
    }//GEN-LAST:event_mnuAdmin_Ger_AprovRecebMateriaisActionPerformed

    private void mnuAdmin_Ven_ReversPedidosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_ReversPedidosActionPerformed
        SVEN008scrReversoes scr = new SVEN008scrReversoes();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_ReversPedidosActionPerformed

    private void mnuProd_Eng_Produto_IntegraSolidworks__TESTEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Eng_Produto_IntegraSolidworks__TESTEActionPerformed
        SMAN036scrIntegracaoSolidworksLogix_TESTE scr = new SMAN036scrIntegracaoSolidworksLogix_TESTE();
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
    }//GEN-LAST:event_mnuProd_Eng_Produto_IntegraSolidworks__TESTEActionPerformed

    private void mnuAdmin_Ven_Arq_ImpItensFVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_Arq_ImpItensFVActionPerformed
        SVEN034scrImportacaoItensOrcamentoFV scr = new SVEN034scrImportacaoItensOrcamentoFV(this);
        scr.setVisible(true);
        dskPainel.add(scr);
        scr.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_Arq_ImpItensFVActionPerformed

    private void mnuProd_PCP_AnaliseMatPrimaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_PCP_AnaliseMatPrimaActionPerformed
        SMAN042scrAnaliseMateriaPrima view = new SMAN042scrAnaliseMateriaPrima();
        view.setVisible(true);
        dskPainel.add(view);
        view.toFront();
    }//GEN-LAST:event_mnuProd_PCP_AnaliseMatPrimaActionPerformed

    private void mnuAdmin_Ven_BloqueioPedidosMRPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_BloqueioPedidosMRPActionPerformed
        SVEN035scrBloqueioPedidoMRP view = new SVEN035scrBloqueioPedidoMRP();
        view.setVisible(true);
        dskPainel.add(view);
        view.toFront();
    }//GEN-LAST:event_mnuAdmin_Ven_BloqueioPedidosMRPActionPerformed

    private void mnuProd_Fre_CadastroCubagemPesoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Fre_CadastroCubagemPesoActionPerformed
        SFRE0001CadastroCubagemPeso fre001 = new SFRE0001CadastroCubagemPeso();
        fre001.setVisible(true);
        //dskPainel.add(fre001);
        fre001.toFront();
    }//GEN-LAST:event_mnuProd_Fre_CadastroCubagemPesoActionPerformed

    private void mnuProd_Fre_ParametroFreteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Fre_ParametroFreteActionPerformed
        SFRE003ParametrosFrete fre003 = new SFRE003ParametrosFrete();
        fre003.setVisible(true);
        //dskPainel.add(fre003);
        fre003.toFront();
    }//GEN-LAST:event_mnuProd_Fre_ParametroFreteActionPerformed

    private void mnuProd_Fre_CadastroRegiaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Fre_CadastroRegiaoActionPerformed
        SFRE005CadastroRegiao fre005 = new SFRE005CadastroRegiao();
        fre005.setVisible(true);
        //dskPainel.add(fre005);
        fre005.toFront();
    }//GEN-LAST:event_mnuProd_Fre_CadastroRegiaoActionPerformed

    private void mnuProd_Fre_CadastroRegiaoCidadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Fre_CadastroRegiaoCidadeActionPerformed
        SFRE006CadastroRegiaoCidade fre006 = new SFRE006CadastroRegiaoCidade();
        fre006.setVisible(true);
        // dskPainel.add(fre006);
        fre006.toFront();

    }//GEN-LAST:event_mnuProd_Fre_CadastroRegiaoCidadeActionPerformed

    private void mnuProd_Fre_Consulta_MontagemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProd_Fre_Consulta_MontagemActionPerformed
        if (!SFRE004) {
            SFRE004 = true;
            SFRE004ConsultaMontagem SFRE004 = new SFRE004ConsultaMontagem();
            SFRE004.setVisible(true);
            //dskPainel.add(SFRE004);
        } else {
            JOptionPane.showMessageDialog(this, "Ja existe uma tela aberta.");
        }
        //fre004.toFront();     
    }//GEN-LAST:event_mnuProd_Fre_Consulta_MontagemActionPerformed

    private void mnuAdmin_Ger_EfetivarSegundaContagemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ger_EfetivarSegundaContagemActionPerformed
        SGER010AprovEfetivarSegundaContagem scrAprov = new SGER010AprovEfetivarSegundaContagem();
        scrAprov.setVisible(true);
        dskPainel.add(scrAprov);
        scrAprov.toFront();        // TODO add your handling code here:
    }//GEN-LAST:event_mnuAdmin_Ger_EfetivarSegundaContagemActionPerformed

    private void mnuAdmin_Ven_LibCarregamento2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_LibCarregamento2ActionPerformed
        SVEN013scrLiberacaoCarregamento2 scrLiberacaoCarregamento = new SVEN013scrLiberacaoCarregamento2();
        scrLiberacaoCarregamento.setVisible(true);
        // dskPainel.add(scrLiberacaoCarregamento);
    }//GEN-LAST:event_mnuAdmin_Ven_LibCarregamento2ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        SEXP001scrConfPedidosExped2 scrConfPedidosExped = new SEXP001scrConfPedidosExped2();
        scrConfPedidosExped.setVisible(true);
        //dskPainel.add(scrConfPedidosExped);

    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
        Screen.teste.JFrameTeste xx = new Screen.teste.JFrameTeste();
        xx.setVisible(true);

    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void mnuAdmin_Ven_AcompanhamentoPedidos2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_AcompanhamentoPedidos2ActionPerformed
        SVEN027scrAcompanhamentoPedidos2 scr = new SVEN027scrAcompanhamentoPedidos2();
        dskPainel.add(scr);
        scr.toFront();
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_mnuAdmin_Ven_AcompanhamentoPedidos2ActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
        SFOR001scrConsultaOrcamento scr = new SFOR001scrConsultaOrcamento();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem5ActionPerformed
        SGER011LocalizadorDesenhos SGER011 = new SGER011LocalizadorDesenhos();
        SGER011.setVisible(true);
        //dskPainel.add(fre001);
        SGER011.toFront();
    }//GEN-LAST:event_jMenuItem5ActionPerformed

    private void jMenuItem6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem6ActionPerformed
        SGER012scrEtiquetaPatrimonio scr = new SGER012scrEtiquetaPatrimonio();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_jMenuItem6ActionPerformed

    private void mnuAdmin_Ven_ConsultaEMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_ConsultaEMActionPerformed
        SFOR001scrBuscaEM scr = new SFOR001scrBuscaEM();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_mnuAdmin_Ven_ConsultaEMActionPerformed

    private void jMenuItem7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem7ActionPerformed
        SFOR001scrAutorizadosSteelCase scr = new SFOR001scrAutorizadosSteelCase();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_jMenuItem7ActionPerformed

    private void jMenuItem8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem8ActionPerformed
        SFOR001scrComissaoVendedores scr = new SFOR001scrComissaoVendedores();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_jMenuItem8ActionPerformed

    private void jMenuItem9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem9ActionPerformed
        SFOR001scrTabelaPreco scr = new SFOR001scrTabelaPreco();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_jMenuItem9ActionPerformed

    private void jMenuItem10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem10ActionPerformed
        SSQL001scrConsultaSQL scr = new SSQL001scrConsultaSQL();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_jMenuItem10ActionPerformed

    private void jMenuItem11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem11ActionPerformed
        SFOR001scrCondPagNatOper scr = new SFOR001scrCondPagNatOper();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_jMenuItem11ActionPerformed

    private void jMenuItem12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem12ActionPerformed
        SFOR001scrAPIControleIntegracao scr = new SFOR001scrAPIControleIntegracao();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_jMenuItem12ActionPerformed

    private void itenstabelaPrecoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itenstabelaPrecoActionPerformed
        SFOR010scrGravarTabelaPreco scr = new SFOR010scrGravarTabelaPreco();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_itenstabelaPrecoActionPerformed

    private void itenstabelaPreco1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itenstabelaPreco1ActionPerformed
        SFOR011scrCriarListaPreco scr = new SFOR011scrCriarListaPreco();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_itenstabelaPreco1ActionPerformed

    private void itenstabelaPreco2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itenstabelaPreco2ActionPerformed
        SFOR001scrPrazoEntrega scr = new SFOR001scrPrazoEntrega();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_itenstabelaPreco2ActionPerformed

    private void mnuAdmin_Ven_ConsultaEM1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuAdmin_Ven_ConsultaEM1ActionPerformed
        SVEN036scrRelacaoComPedidoFaturamentoPoducao scr = new SVEN036scrRelacaoComPedidoFaturamentoPoducao();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_mnuAdmin_Ven_ConsultaEM1ActionPerformed

    private void jMenuItem13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem13ActionPerformed
        SFIN004scrVinculoPagamento scr = new SFIN004scrVinculoPagamento();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_jMenuItem13ActionPerformed

    private void jMenuItem14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem14ActionPerformed
        SEXP003scrConfPedidosFaturados scrConfPedidosExped = new SEXP003scrConfPedidosFaturados();
        scrConfPedidosExped.setVisible(true);
    }//GEN-LAST:event_jMenuItem14ActionPerformed

    private void itenstabelaPreco3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itenstabelaPreco3ActionPerformed
        SFOR012scrTabelaFretePorRegiao scr = new SFOR012scrTabelaFretePorRegiao();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_itenstabelaPreco3ActionPerformed

    private void itenstabelaPreco4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itenstabelaPreco4ActionPerformed
        SFOR013scrTabelaAgrupamentoAmbiente scr = new SFOR013scrTabelaAgrupamentoAmbiente();
        dskPainel.add(scr);
        scr.toFront();
        scr.setLocation((dskPainel.getWidth() - scr.getWidth()) / 2, (dskPainel.getHeight() - scr.getHeight()) / 2);
        scr.requestFocus();
        scr.setVisible(true);
    }//GEN-LAST:event_itenstabelaPreco4ActionPerformed

    private void mnItemFormularioAcessoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemFormularioAcessoActionPerformed
        try {
            RCBM002srcListagemAcesso scrTela = new RCBM002srcListagemAcesso();
            RCBM001srcFormularioAcesso telaFormularioAcesso = RCBM001srcFormularioAcesso.getInstancia(null, false, scrTela);
            if (telaFormularioAcesso != null) {
                telaFormularioAcesso.toFront();
                telaFormularioAcesso.setVisible(true);
            } else {
                telaFormularioAcesso.setVisible(true);
                telaFormularioAcesso.toFront();
            }
        } catch (ParseException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_mnItemFormularioAcessoActionPerformed

    private void mnItemListagemDeAcessoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemListagemDeAcessoActionPerformed
        try {
            RCBM002srcListagemAcesso scrTela = new RCBM002srcListagemAcesso();
            scrTela.toFront();
            scrTela.setVisible(true);
        } catch (ParseException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_mnItemListagemDeAcessoActionPerformed

    private void mnItemFormularioVeiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemFormularioVeiculosActionPerformed
        RCBM005srcListagemVeiculos scrTela = new RCBM005srcListagemVeiculos();
        RCBM004srcFormularioVeiculos telaFormularioAcesso = RCBM004srcFormularioVeiculos.getInstancia(null, false, scrTela);
        if (telaFormularioAcesso != null) {
            telaFormularioAcesso.toFront();
            telaFormularioAcesso.setVisible(true);
        } else {
            telaFormularioAcesso.setVisible(true);
            telaFormularioAcesso.toFront();
        }
    }//GEN-LAST:event_mnItemFormularioVeiculosActionPerformed

    private void mnItemListagemVeiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemListagemVeiculosActionPerformed
        try {
            RCBM007srcListagemVeiculosCadastrados objTela = new RCBM007srcListagemVeiculosCadastrados();
            objTela.setVisible(true);
            objTela.toFront();
        } catch (ParseException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_mnItemListagemVeiculosActionPerformed

    private void mnItemEntradaSaidaListagemVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemEntradaSaidaListagemVeiculoActionPerformed
        RCBM005srcListagemVeiculos objTela = new RCBM005srcListagemVeiculos();
        objTela.setVisible(true);
        objTela.toFront();
        setLocationRelativeTo(null);
    }//GEN-LAST:event_mnItemEntradaSaidaListagemVeiculoActionPerformed

    private void mnItemCadastrarVeiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnItemCadastrarVeiculoActionPerformed
        try {
            RCBM007srcListagemVeiculosCadastrados scrTela = new RCBM007srcListagemVeiculosCadastrados();
            RCBM006srcCadastrarVeiculos telaFormularioVeiculo = new RCBM006srcCadastrarVeiculos(null, false, scrTela);
            if (telaFormularioVeiculo != null) {
                telaFormularioVeiculo.toFront();
                telaFormularioVeiculo.setVisible(true);
            } else {
                telaFormularioVeiculo.setVisible(true);
                telaFormularioVeiculo.toFront();
            }
        } catch (ParseException ex) {
            Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_mnItemCadastrarVeiculoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JDesktopPane dskPainel;
    private javax.swing.JMenuItem itenstabelaPreco;
    private javax.swing.JMenuItem itenstabelaPreco1;
    private javax.swing.JMenuItem itenstabelaPreco2;
    private javax.swing.JMenuItem itenstabelaPreco3;
    private javax.swing.JMenuItem itenstabelaPreco4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem10;
    private javax.swing.JMenuItem jMenuItem11;
    private javax.swing.JMenuItem jMenuItem12;
    private javax.swing.JMenuItem jMenuItem13;
    private javax.swing.JMenuItem jMenuItem14;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JMenuItem jMenuItem5;
    private javax.swing.JMenuItem jMenuItem6;
    private javax.swing.JMenuItem jMenuItem7;
    private javax.swing.JMenuItem jMenuItem8;
    private javax.swing.JMenuItem jMenuItem9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JPopupMenu.Separator jSeparator3;
    private javax.swing.JLabel lblBase;
    private javax.swing.JLabel lblUsuario;
    private javax.swing.JLabel lblVersao;
    private javax.swing.JMenu menuSegurancaTrabalho;
    private javax.swing.JMenu mnControleAcesso;
    private javax.swing.JMenu mnControleVeiculos;
    private javax.swing.JMenuItem mnItemCadastrarVeiculo;
    private javax.swing.JMenuItem mnItemEntradaSaidaListagemVeiculo;
    private javax.swing.JMenuItem mnItemFormularioAcesso;
    private javax.swing.JMenuItem mnItemFormularioVeiculos;
    private javax.swing.JMenuItem mnItemListagemDeAcesso;
    private javax.swing.JMenuItem mnItemListagemVeiculos;
    private javax.swing.JMenu mnuAdmin;
    private javax.swing.JMenu mnuAdmin_Cont;
    private javax.swing.JMenu mnuAdmin_ContPag;
    private javax.swing.JMenu mnuAdmin_ContRec;
    private javax.swing.JMenu mnuAdmin_Fin;
    private javax.swing.JMenuItem mnuAdmin_Fin_ConfPedidos;
    private javax.swing.JMenuItem mnuAdmin_Fin_DDP;
    private javax.swing.JMenuItem mnuAdmin_Fin_RevComissao;
    private javax.swing.JMenu mnuAdmin_Ger;
    private javax.swing.JMenuItem mnuAdmin_Ger_AnaliseAtividades;
    private javax.swing.JMenuItem mnuAdmin_Ger_AnaliseAtividadesVideo;
    private javax.swing.JMenuItem mnuAdmin_Ger_AnaliseCompras;
    private javax.swing.JMenuItem mnuAdmin_Ger_AnaliseCustGer;
    private javax.swing.JMenuItem mnuAdmin_Ger_AprovRecebMateriais;
    private javax.swing.JMenuItem mnuAdmin_Ger_CarteiraPed;
    private javax.swing.JMenuItem mnuAdmin_Ger_ControlePrior;
    private javax.swing.JMenuItem mnuAdmin_Ger_EfetivarSegundaContagem;
    private javax.swing.JMenuItem mnuAdmin_Ger_ProgrEntrega;
    private javax.swing.JMenu mnuAdmin_Inf;
    private javax.swing.JMenuItem mnuAdmin_Inf_AssociaProgramas;
    private javax.swing.JMenuItem mnuAdmin_Inf_CadComputador;
    private javax.swing.JMenuItem mnuAdmin_Inf_CadLicenca;
    private javax.swing.JMenuItem mnuAdmin_Inf_CadPrograma;
    private javax.swing.JMenuItem mnuAdmin_Inf_CadUsuarios;
    private javax.swing.JMenu mnuAdmin_Inf_Inventario;
    private javax.swing.JMenuItem mnuAdmin_Inf_RegPendente;
    private javax.swing.JMenuItem mnuAdmin_Inv_InvMaquinasTI;
    private javax.swing.JMenuItem mnuAdmin_Sair;
    private javax.swing.JMenu mnuAdmin_Sup;
    private javax.swing.JMenuItem mnuAdmin_Sup_AprovacaoFornecedor;
    private javax.swing.JMenu mnuAdmin_Sup_Estoque;
    private javax.swing.JMenuItem mnuAdmin_Sup_Estoque_Alberflex;
    private javax.swing.JMenuItem mnuAdmin_Sup_Estoque_FastOffice;
    private javax.swing.JMenuItem mnuAdmin_Sup_Estoque_FastOffice_Fisico;
    private javax.swing.JMenu mnuAdmin_Ven;
    private javax.swing.JMenuItem mnuAdmin_Ven_AcompanhamentoPedidos;
    private javax.swing.JMenuItem mnuAdmin_Ven_AcompanhamentoPedidos2;
    private javax.swing.JMenuItem mnuAdmin_Ven_AjusteTabelaPreco;
    private javax.swing.JMenuItem mnuAdmin_Ven_Arq_ImpItensFV;
    private javax.swing.JMenu mnuAdmin_Ven_Arquitetura;
    private javax.swing.JMenu mnuAdmin_Ven_AssisTecnica;
    private javax.swing.JMenuItem mnuAdmin_Ven_Assist_MontPedInternos;
    private javax.swing.JMenuItem mnuAdmin_Ven_AtaPedidos;
    private javax.swing.JMenuItem mnuAdmin_Ven_BloqueioPedidosMRP;
    private javax.swing.JMenuItem mnuAdmin_Ven_CadDescRevenda;
    private javax.swing.JMenuItem mnuAdmin_Ven_CadImagemItem;
    private javax.swing.JMenuItem mnuAdmin_Ven_CalcPreco;
    private javax.swing.JMenu mnuAdmin_Ven_Comissoes;
    private javax.swing.JMenuItem mnuAdmin_Ven_Comissoes_Alteracao;
    private javax.swing.JMenuItem mnuAdmin_Ven_Comissoes_Alteracao_Aprov;
    private javax.swing.JMenuItem mnuAdmin_Ven_Comissoes_Aprovacao;
    private javax.swing.JMenuItem mnuAdmin_Ven_Comissoes_Calculo;
    private javax.swing.JMenuItem mnuAdmin_Ven_Comissoes_PercComisCondPgto;
    private javax.swing.JMenuItem mnuAdmin_Ven_ConfPedBatch;
    private javax.swing.JMenuItem mnuAdmin_Ven_ConfPedidos;
    private javax.swing.JMenuItem mnuAdmin_Ven_ConsultaEM;
    private javax.swing.JMenuItem mnuAdmin_Ven_ConsultaEM1;
    private javax.swing.JMenuItem mnuAdmin_Ven_CopiaPedidos;
    private javax.swing.JMenuItem mnuAdmin_Ven_Fretes;
    private javax.swing.JMenuItem mnuAdmin_Ven_LibCarregamento;
    private javax.swing.JMenuItem mnuAdmin_Ven_LibCarregamento2;
    private javax.swing.JMenuItem mnuAdmin_Ven_MontarTabelaPreco;
    private javax.swing.JMenuItem mnuAdmin_Ven_PedidosAssisTec;
    private javax.swing.JMenuItem mnuAdmin_Ven_PrevEntrega;
    private javax.swing.JMenuItem mnuAdmin_Ven_RevComissao;
    private javax.swing.JMenuItem mnuAdmin_Ven_ReversPedidos;
    private javax.swing.JMenuItem mnuAdmin_Ven_Rma;
    private javax.swing.JMenuItem mnuAdmin_Ven_TabPreco;
    private javax.swing.JMenu mnuAdmin_Ven_TabelaPreco;
    private javax.swing.JMenuItem mnuAprovTabelaPreco;
    private javax.swing.JMenuItem mnuEngProc_DemandaPorItem;
    private javax.swing.JMenuItem mnuEngProc_GerenciamentodeEstrutura;
    private javax.swing.JMenuItem mnuFamiliaRelac;
    private javax.swing.JMenuBar mnuGeral;
    private javax.swing.JMenu mnuProd;
    private javax.swing.JMenu mnuProd_Eng;
    private javax.swing.JMenu mnuProd_Eng_Processo;
    private javax.swing.JMenu mnuProd_Eng_Produto;
    private javax.swing.JMenuItem mnuProd_Eng_Produto_AlteraEstrutProduto;
    private javax.swing.JMenuItem mnuProd_Eng_Produto_CopiaItem;
    private javax.swing.JMenuItem mnuProd_Eng_Produto_IntegraSolidworks;
    private javax.swing.JMenuItem mnuProd_Eng_Produto_IntegraSolidworks__TESTE;
    private javax.swing.JMenuItem mnuProd_Eng_Produto_ItensAutorizado;
    private javax.swing.JMenuItem mnuProd_Eng_Produto_ItensInativo;
    private javax.swing.JMenuItem mnuProd_Eng_Produto_ManutencaoParametros;
    private javax.swing.JMenuItem mnuProd_Eng_Produto_ValidaEstrutura;
    private javax.swing.JMenuItem mnuProd_Eng_produto_OrdemAmostra;
    private javax.swing.JMenu mnuProd_Exp;
    private javax.swing.JMenuItem mnuProd_Exp_ConfPedidos;
    private javax.swing.JMenuItem mnuProd_Exp_Fechamento_Carregamento;
    private javax.swing.JMenuItem mnuProd_Fre_CadastroCubagemPeso;
    private javax.swing.JMenuItem mnuProd_Fre_CadastroRegiao;
    private javax.swing.JMenuItem mnuProd_Fre_CadastroRegiaoCidade;
    private javax.swing.JMenuItem mnuProd_Fre_Consulta_Montagem;
    private javax.swing.JMenuItem mnuProd_Fre_ParametroFrete;
    private javax.swing.JMenu mnuProd_Man;
    private javax.swing.JMenu mnuProd_PCP;
    private javax.swing.JMenuItem mnuProd_PCP_AnaliseMatPrima;
    private javax.swing.JMenuItem mnuProd_Pcp_ProgramacaoMontagemPedidos;
    private javax.swing.JMenu mnuProd_Receb;
    private javax.swing.JMenu mnuProd_Sup;
    private javax.swing.JMenuItem mnuProd_Sup_AbrirOCsLote;
    private javax.swing.JMenuItem mnuProd_Sup_AprovacaoFornecedor;
    private javax.swing.JMenuItem mnuProd_Sup_Cad_FastOffice;
    private javax.swing.JMenu mnuProd_Sup_Estoque;
    private javax.swing.JMenuItem mnuProd_Sup_Estoque_Alberflex;
    private javax.swing.JMenuItem mnuProd_Sup_Estoque_FastOffice;
    private javax.swing.JMenuItem mnuProd_Sup_Estoque_FastOffice_Fisico;
    private javax.swing.JMenu mnuSobre;
    private javax.swing.JMenuItem mnuSobre_Historico;
    private javax.swing.JPanel pnlVersao;
    // End of variables declaration//GEN-END:variables
}
