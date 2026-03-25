package br.com.alberflex.model.bo;

import API.sysVariaveis;
import br.com.alberflex.model.dao.ArquivoTextoDAO;
import br.com.alberflex.model.dao.CsvOrcamentoItemDAO;
import br.com.alberflex.model.dao.ExcelOrcamentoItemDAO;
import br.com.alberflex.model.dao.OrcamentoDAO;
import br.com.alberflex.model.dao.OrcamentoItemDAO;
import br.com.alberflex.model.dto.Agrupamento;
import br.com.alberflex.model.dto.Ambiente;
import br.com.alberflex.model.dto.Cliente;
import br.com.alberflex.model.dto.CsvOrcamentoItem;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.ExcelOrcamentoItem;
import br.com.alberflex.model.dto.ItemProduto;
import br.com.alberflex.model.dto.Orcamento;
import br.com.alberflex.model.dto.OrcamentoItem;
import br.com.alberflex.model.enumeracao.TiposDeArquivo;
import br.com.alberflex.model.exception.NegocioException;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Classe de negócio, referente à classe ...model.dto.Orcamento
 * @author Israel Murat Corrêa
 * @since  27/10/2020
 */
public class GestaoOrcamento {
    
    public static final String EXTENSAO_ARQUIVO_EXPORTACAO      = TiposDeArquivo.CSV.getExtensao();
    private static final String EXTENSAO_ARQUIVO_EXCEL_97       = TiposDeArquivo.EXCEL_97.getExtensao();
    private static final String EXTENSAO_ARQUIVO_EXCEL_2007     = TiposDeArquivo.EXCEL_2007.getExtensao();
    
    private final Orcamento orcamento;
    private final CsvOrcamentoItemDAO csvOrcamentoItemDAO = new CsvOrcamentoItemDAO();
    private final ExcelOrcamentoItemDAO excelOrcamentoItemDAO = new ExcelOrcamentoItemDAO();
    private final GestaoOrcamentoItem gestaoOrcamentoItem = new GestaoOrcamentoItem();

    public GestaoOrcamento() {
        orcamento = new Orcamento();
        orcamento.setEmpresa(new Empresa(sysVariaveis.getCodEmpresa()));
        orcamento.setItensAvulso(new LinkedList<>());
    }
    
    public GestaoOrcamento(Orcamento orcamento) {
        this.orcamento = orcamento;
        orcamento.setItensAvulso(new LinkedList<>());
    }
    
    public List<Orcamento> getRevendasEmAbertoPorCliente(Cliente cliente) throws Exception {
        return new OrcamentoDAO().listarRevendasPorCliente(cliente, Orcamento.TiposStatus.ABERTO);
    }
    
    public void importarItensBlocosAutoCadLT(String nomeCompletoArquivo) 
            throws IOException, ClassNotFoundException, SQLException {
        List<OrcamentoItem> itens = getItensBlocosAutoCadLT(nomeCompletoArquivo);
        for (OrcamentoItem item : itens) {
            gestaoOrcamentoItem.definirPropriedadesItem(item);
            definirSequenciaItem(item);
            orcamento.getItensAvulso().add(item);
        }
    }
    
    private List<OrcamentoItem> getItensBlocosAutoCadLT(String nomeCompletoArquivo) throws IOException {
        List<OrcamentoItem> itensOrcamento = new LinkedList<>();
        List<String> linhas = new ArquivoTextoDAO().getListaDadosPorLinha(nomeCompletoArquivo);
        List<String[]> linhasPorColunas = new LinkedList<>();
        
        // Separa por linha
        linhas.forEach((linha) -> {
            linhasPorColunas.add(linha.split(","));
        });
        
        //// Agrupa itens no Map
        // Agrupa por: Ambiente, Agrupamento, item e grades, contabilizando a qtd de itens em cada grupo.
        Map<String, Long> mapItens = linhasPorColunas.stream()
                .collect(Collectors.groupingBy(e -> {
                    String amb = e[0] == null ? "" : e[0];
                    String agrup = e[1] == null ? "" : e[1];
                    String item = e[2] == null ? "" : e[2];
                    String grades = e[3] == null ? "" : e[3];
                    return amb + "|" + agrup + "|" + item + "|" + grades;
                }, Collectors.counting()));
        
        // Separa os campos agrupados no Map, por linha
        mapItens.keySet().stream().forEach((e) -> {
            
            String campos[] = e.replace("'","").split("\\|");
            Ambiente ambiente = null;
            Agrupamento agrupamento = null;
            Empresa empresa = new Empresa(sysVariaveis.getCodEmpresa());
            OrcamentoItem itemOrcamento = new OrcamentoItem();
            itemOrcamento.setEmpresa(new Empresa(sysVariaveis.getCodEmpresa()));
            String itemCompleto = "";
            
            // Faz a tratativa dos campos de cada linha
            for (int i = 0; i < campos.length; i++) {
                if (campos[i] != null && !campos[i].trim().isEmpty()) {
                    switch (i) {
                        case 0:
                            ambiente = new Ambiente();
                            ambiente.setNomeAmbiente(campos[i].trim());
                            break;
                        case 1:
                            agrupamento = new Agrupamento();
                            agrupamento.setDescricaoAgrup(campos[i].trim());
                            break;
                        case 2:
                            itemCompleto = campos[i].trim();
                            break;
                        case 3:
                            itemCompleto += "_" + campos[i].trim();
                            break;
                        default:
                            break;
                    }
                }
            }
            
            ItemProduto itemProduto = new ItemProduto();
            itemProduto.setEmpresa(empresa);
            itemProduto.setProduto(itemCompleto);
            itemOrcamento.setAmbiente(ambiente);
            itemOrcamento.setAgrupamento(agrupamento);
            itemOrcamento.setItem(itemProduto);
            itemOrcamento.setQtdItem(new BigDecimal(String.valueOf(mapItens.get(e))));
            itensOrcamento.add(itemOrcamento);
            
        });
        
        // Ordena itens
        Collections.sort(itensOrcamento);
        return itensOrcamento;
    }
    
    public void importarItensBlocosAutoCadFull(String nomeCompletoArquivo) 
            throws IOException, ClassNotFoundException, SQLException {
        
        String[] tokens = nomeCompletoArquivo.substring(nomeCompletoArquivo.trim().length() - 10).split("\\.");
        String extensaoArquivo = tokens[tokens.length - 1];
        List<ExcelOrcamentoItem> itensExcel = new LinkedList<>();
        if (extensaoArquivo.equals(EXTENSAO_ARQUIVO_EXCEL_97)) {
            itensExcel = excelOrcamentoItemDAO.getItensBlocosAutoCadArquivoXls(nomeCompletoArquivo);
        } else if (extensaoArquivo.equals(EXTENSAO_ARQUIVO_EXCEL_2007)) {
            itensExcel = excelOrcamentoItemDAO.getItensBlocosAutoCadArquivoXlsx(nomeCompletoArquivo);
        }
        for (ExcelOrcamentoItem itemExcel : itensExcel) {
            OrcamentoItem item = itemExcel.convertToOrcamentoItem();
            gestaoOrcamentoItem.definirPropriedadesItem(item);
            definirSequenciaItem(item);
            orcamento.getItensAvulso().add(item);
        }
        
    }
    
    public void importarItensArquivoCSV(String nomeCompletoArquivo) 
            throws IOException, ClassNotFoundException, SQLException {
        List<CsvOrcamentoItem> itensCsv = csvOrcamentoItemDAO.importarItens(nomeCompletoArquivo);
        for (CsvOrcamentoItem itemCsv : itensCsv) {
            OrcamentoItem item = itemCsv.convertToOrcamentoItem();
            gestaoOrcamentoItem.definirPropriedadesItem(item);
            definirSequenciaItem(item);
            orcamento.getItensAvulso().add(item);
        }
    }
    
    public void exportarItensArquivoCSV(List<OrcamentoItem> itens, String caminhoCompleto) throws NegocioException, IOException {
        if (!caminhoCompleto.substring(caminhoCompleto.length() - 4).equals("." + EXTENSAO_ARQUIVO_EXPORTACAO)) {
            throw new NegocioException("Extensão do arquivo inválida!");
        }
        File file = new File(caminhoCompleto);
        for (OrcamentoItem item : itens) {
            gestaoOrcamentoItem.definirRegrasExportacaoItem(item);
        }
        // Processamento
        new OrcamentoItemDAO().exportarItensArquivoCSV(itens, file);
    }
    
    public void adicionarItem(OrcamentoItem item) throws IOException, ClassNotFoundException, SQLException {
        gestaoOrcamentoItem.definirPropriedadesItem(item);
        definirSequenciaItem(item);
        orcamento.getItensAvulso().add(item);
    }
    
    private void definirSequenciaItem(OrcamentoItem item) {
        if (orcamento.getItensAvulso().isEmpty())
            item.setNumSequencia(1);
        else
            item.setNumSequencia(
                    orcamento.getItensAvulso().get(orcamento.getItensAvulso().size() - 1).getNumSequencia() + 1
            );
    }
    
    public void excluirItem(OrcamentoItem item) {
        if (orcamento.getItensAvulso() != null) {
            orcamento.getItensAvulso().remove(item);
        }
    }
    
    public void excluirTodosItens() {
        if (orcamento.getItensAvulso() != null) {
            orcamento.getItensAvulso().clear();
        }
    }

    public Orcamento getOrcamento() {
        return orcamento;
    }
    
}
