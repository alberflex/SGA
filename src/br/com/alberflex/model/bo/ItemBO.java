/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.bo;

import API.sysVariaveis;
import br.com.alberflex.model.dao.AuditItemDAO;
import br.com.alberflex.model.dao.EmpresaDAO;
import br.com.alberflex.model.dao.EstoqueDAO;
import br.com.alberflex.model.dao.ItemAbcDAO;
import br.com.alberflex.model.dao.ItemAlterDAO;
import br.com.alberflex.model.dao.ItemBarraDAO;
import br.com.alberflex.model.dao.ItemCustoAuditDAO;
import br.com.alberflex.model.dao.ItemCustoDAO;
import br.com.alberflex.model.dao.ItemDAO;
import br.com.alberflex.model.dao.ItemEmbalagemDAO;
import br.com.alberflex.model.dao.ItemManDAO;
import br.com.alberflex.model.dao.ItemParametroDAO;
import br.com.alberflex.model.dao.ItemSupComplDAO;
import br.com.alberflex.model.dao.ItemSupDAO;
import br.com.alberflex.model.dao.ItemVdpDAO;
import br.com.alberflex.model.dao.ManItemComplDAO;
import br.com.alberflex.model.dao.ManProcessoItemDAO;
import br.com.alberflex.model.dao.ObfParametroItemDAO;
import br.com.alberflex.model.dao.VdpParametroItemDAO;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.AuditItem;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.Estoque;
import br.com.alberflex.model.dto.EstrutGrade;
import br.com.alberflex.model.dto.Item;
import br.com.alberflex.model.dto.ItemAbc;
import br.com.alberflex.model.dto.ItemAlter;
import br.com.alberflex.model.dto.ItemBarra;
import br.com.alberflex.model.dto.ItemCusto;
import br.com.alberflex.model.dto.ItemCustoAudit;
import br.com.alberflex.model.dto.ItemEmbalagem;
import br.com.alberflex.model.dto.ItemMan;
import br.com.alberflex.model.dto.ItemParametro;
import br.com.alberflex.model.dto.ItemSup;
import br.com.alberflex.model.dto.ItemSupCompl;
import br.com.alberflex.model.dto.ItemVdp;
import br.com.alberflex.model.dto.ManItemCompl;
import br.com.alberflex.model.dto.ManProcessoItem;
import br.com.alberflex.model.dto.ObfParametroItem;
import br.com.alberflex.model.dto.VdpParametroItem;
import br.com.alberflex.util.Data;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.List;

/**
 * @author Israel Murat Corrêa
 * @since 27/01/2020
 * Classe de negócios, referente à classe ...model.dto.Item
 */
public class ItemBO {

    protected String erros = "";
    protected final Connection con = DataBase.getConexao();
    private final ItemDAO daoItem = new ItemDAO();
    private Item item;
    private List<Item> listaItens;
    protected boolean processado;
    private ItemBarra itemBarra;
    private ItemCusto itemCusto;
    private ItemCustoAudit itemCustoAudit;
    private ItemMan itemMan;
    private ItemSup itemSup;
    private List<ItemParametro> itemParametros;
    private Estoque estoque;
    private List<ObfParametroItem> obfParametrosItem;
    private ItemAbc itemAbc;
    private ItemVdp itemVdp;
    private ItemAlter itemAlter;
    private ItemEmbalagem itemEmbalagem;
    private List<VdpParametroItem> vdpParametrosItem;
    private EstrutGrade estrutGrade;
    private AuditItem auditItem;
    
    public boolean cadastrarItem() {
        try {
            if (this.validarItem()) {
                if (!daoItem.inserirItem(con, item)) {
                    erros += " - Erro ao inserir item!\n";
                }
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarBarra() {
        try {
            if (!new ItemBarraDAO().inserirItemBarra(con, itemBarra)) {
                erros += " - Erro ao inserir na tabela ITEM_BARRA!\n";
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarCusto() {
        String errosCad = "";
        try {    
            if (new ItemCustoDAO().inserirItemCusto(con, itemCusto)) {
                ItemCustoAuditDAO daoItemCustoAudit = new ItemCustoAuditDAO();
                itemCustoAudit = itemCusto.getItemCustoAudit();
                if (daoItemCustoAudit.atualizarVersao(con, itemCustoAudit)) {
                    if (!daoItemCustoAudit.inserirItemCustoAudit(con, itemCustoAudit)) {
                        errosCad += " - Erro ao inserir na tabela ITEM_CUSTO_AUDIT!\n";
                    }
                } else {
                    errosCad += " - Erro ao atualizar versão, tabela ITEM_CUSTO_AUDIT!\n";
                }
            } else {
                errosCad += " - Erro ao inserir na tabela ITEM_CUSTO!\n";
            }
        } catch (SQLException ex) {
            errosCad += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            errosCad += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (errosCad.trim().isEmpty());
        this.erros += errosCad;
        return cadastrado;
    }
    
    private boolean cadastrarManufatura() {
        ItemManBO boItemMan = new ItemManBO(itemMan);
        boolean cadastrado = boItemMan.cadastrar();
        erros += boItemMan.getErros();
        return cadastrado;
    }
    
    private boolean cadastrarSuprimentos() {
        try {
            ItemSupDAO daoItemSup = new ItemSupDAO();
            ItemSup consulta = daoItemSup.buscarItemSup(itemSup);
            if (consulta == null) {
                if (daoItemSup.inserirItemSup(con, itemSup)) {
                    ItemSupCompl compl = itemSup.getItemSupCompl();
                    if (compl instanceof ItemSupCompl) {
                        if (!new ItemSupComplDAO().inserirItemSupCompl(con, compl)) {
                            erros += " - Erro ao inserir na tabela ITEM_SUP_COMPL!\n";
                        }
                    }
                } else {
                    erros += " - Erro ao inserir na tabela ITEM_SUP!\n";
                }
            } else {
                erros += " - Item já cadastrado na tabela ITEM_SUP!\n";
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarParametros() {
        for (ItemParametro itemParametro : itemParametros) {
            try {
                if (!new ItemParametroDAO().inserirItemParametro(con, itemParametro)) {
                    erros += " - Erro ao inserir na tabela ITEM_PARAMETRO!\n";
                }
            } catch (SQLException ex) {
                erros += " - " + ex.getMessage() + "\n";
                Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (Throwable ex) {
                erros += " - " + ex.getMessage() + "\n";
                Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarEstoque() {
        EstoqueBO boEstoque = new EstoqueBO();
        boEstoque.setEstoque(estoque);
        boolean cadastrado = boEstoque.cadastrarEstoque();
        erros += boEstoque.getErros();
        return cadastrado;
    }
    
    private boolean cadastrarParametrosFiscal() {
        for (ObfParametroItem obfParametroItem : obfParametrosItem) {
            try {
                if (!new ObfParametroItemDAO().inserirObfParametroItem(con, obfParametroItem)) {
                    erros += " - Erro ao inserir na tabela OBF_PARAMETRO_ITEM!\n";
                }
            } catch (SQLException ex) {
                erros += " - " + ex.getMessage() + "\n";
                Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (Throwable ex) {
                erros += " - " + ex.getMessage() + "\n";
                Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarABC() {
        try {
            if (!new ItemAbcDAO().inserirItemAbc(con, itemAbc)) {
                erros += " - Erro ao inserir na tabela ITEM_ABC!\n";
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarParametrosVDP() {
        for (VdpParametroItem vdpParametroItem : vdpParametrosItem) {
            try {
                if (!new VdpParametroItemDAO().inserir(con, vdpParametroItem)) {
                    erros += " - Erro ao inserir na tabela VDP_PARAMETRO_ITEM!\n";
                }
            } catch (SQLException ex) {
                erros += " - " + ex.getMessage();
                Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
            } catch (Throwable ex) {
                erros += " - " + ex.getMessage();
                Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarEstrutura() {
        EstrutGradeBO boEstrut = new EstrutGradeBO();
        boEstrut.setEstrutGrade(estrutGrade);
        boolean cadastrado = boEstrut.cadastrarEstruturaItem();
        erros += boEstrut.getErros();
        return cadastrado;
    }
    
    private boolean cadastrarVDP() {
        try {
            if (!new ItemVdpDAO().inserirItemVdp(con, itemVdp)) {
                erros += " - Erro ao inserir na tabela ITEM_VDP!\n";
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarAlter() {
        try {
            if (!new ItemAlterDAO().inserirItemAlter(con, itemAlter)) {
                erros += " - Erro ao inserir na tabela ITEM_ALTER!\n";
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarEmbalagem() {
        try {
            ItemEmbalagemDAO daoItemEmb = new ItemEmbalagemDAO();
            ItemEmbalagem consulta = daoItemEmb.buscar(itemEmbalagem);
            if (consulta == null) {
                if (!daoItemEmb.inserir(con, itemEmbalagem)) {
                    erros += " - Erro ao inserir na tabela ITEM_EMBALAGEM!\n";
                }
            } else {
                erros += " - Item já cadastrado na tabela ITEM_EMBALAGEM!\n";
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    private boolean cadastrarAuditoria() {
        try {
            if (!new AuditItemDAO().inserirAuditItem(con, auditItem)) {
                erros += " - Erro ao inserir na tabela AUDIT_ITEM!\n";
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    public Item buscarInfoItem(Item item) {
        Item itemCons = new Item(item.getEmpresa(), item.getCodItem());
        try {
            itemCons = daoItem.buscarDadosItem(itemCons);
        } catch (ClassNotFoundException | IOException | SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        return itemCons;
    }
    
    public void cadastrarItemProducao(Item novoItem, boolean replicarEmpresas) {
        
        try {
            
            this.redefinirAtributos();
            con.setAutoCommit(false);
            List<Empresa> empresas;
            
            if (replicarEmpresas) {
                // Busca empresas cadastradas.
                empresas = new EmpresaDAO().listar();
            } else {
                // Adiciona empresa logada.
                Empresa e = new Empresa();
                e.setCodEmpresa(sysVariaveis.getCodEmpresa());
                empresas = new LinkedList<>();
                empresas.add(e);
            }
            
            for (Empresa empresa : empresas) {
            
                // Cadastrar item
                item = new Item();
                item.setEmpresa(empresa);
                item.setCodItem(novoItem.getCodItem());
                item.setDenItem(novoItem.getDenItem());
                item.setDenItemReduz(novoItem.getDenItemReduz().substring(0, 17).toUpperCase());
                item.setIesTipItem(novoItem.getIesTipItem());
                item.setCodFamilia(novoItem.getCodFamilia());
                item.setGruCtrEstoq(novoItem.getGruCtrEstoq());
                item.setCodUnidMed(novoItem.getCodUnidMed());
                item.setPesUnit(novoItem.getPesUnit());
                item.setIesCtrEstoque(novoItem.getIesCtrEstoque());
                item.setCodLocalEstoque(novoItem.getCodLocalEstoque());
                item.setItemMan(novoItem.getItemMan());
                item.setEstrutGrade(novoItem.getEstrutGrade());
                item.setDatCadastro(Data.getDataBanco());
                item.setIesSituacao("A");
                item.setIesTemInspecao("N");
                item.setCodLocalInsp(null);
                item.setIesCtrLote("N");
                item.setCodClaFisc("0");
                item.setPctIpi(BigDecimal.ZERO);
                item.setCodLinProd(0);
                item.setCodLinRecei(0);
                item.setCodSegMerc(0);
                item.setCodClaUso(0);
                item.setFatConver(BigDecimal.ONE);
                this.cadastrarItem();

                if (erros.trim().isEmpty()) {

                    // Cadastrar item barra
                    itemBarra = new ItemBarra(empresa, novoItem.getCodItem(), 0, null, null, "N", null);
                    this.cadastrarBarra();

                    // Cadastrar suprimentos
                    itemSup = new ItemSup(empresa, novoItem.getCodItem(), "N", "N", 0, 0, 0, null, 0, 
                            "AUTOMATICO", null, null, null, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, 
                            BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, null, 0, 0, 0, 0, 0, 
                            0, 0, 0, 0, 0, Data.toDate("31/12/1899 00:00:00"), BigDecimal.ZERO, null, null, null, 0, null);
                    this.cadastrarSuprimentos();

                    // Cadastrar custo
                    itemCusto = new ItemCusto(empresa, novoItem.getCodItem(), BigDecimal.ZERO, BigDecimal.ZERO, null);
                    ItemCustoAudit audit = new ItemCustoAudit(empresa, novoItem.getCodItem(), "S");
                    audit = new ItemCustoAuditDAO().buscarItemCustoAudit(audit);
                    if (audit instanceof ItemCustoAudit) {
                        audit.setNumVersao(audit.getNumVersao() + 1);
                    } else {
                        audit = new ItemCustoAudit();
                        audit.setEmpresa(empresa);
                        audit.setCodItem(novoItem.getCodItem());
                        audit.setNumVersao(1);
                        audit.setIesVersaoAtual("S");
                    }
                    audit.setNomUsuario(sysVariaveis.getUser());
                    audit.setDatHorProces(Data.getDataHoraBanco());
                    audit.setNumPrograma("CAD_SGA");
                    audit.setCusUnitMedio(itemCusto.getCusUnitMedio());
                    audit.setCusUnitForte(itemCusto.getCusUnitForte());
                    audit.setCodCompCust(null);
                    itemCusto.setItemCustoAudit(audit);
                    this.cadastrarCusto();

                    // Cadastrar manufatura
                    itemMan = new ItemMan(empresa, novoItem.getCodItem(), BigDecimal.ZERO, BigDecimal.ZERO, 1, 0, 
                            BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, novoItem.getItemMan().getCodLocalProd(), 
                            "2", 0, "2", "1", "1", "1", "2", 7, novoItem.getItemMan().getNumNivel(), "PADRAO", 0, "2", BigDecimal.ZERO, 
                            BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, null, Data.getDataBanco(), 
                            novoItem.getItemMan().getIesSofreBaixa(), "3", "N", "N", 0, null, null);
                    ManItemCompl compl = new ManItemCompl();
                    compl.setEmpresa(empresa);
                    compl.setCodItem(novoItem.getCodItem());
                    compl.setDatUltimaAlteracao(Data.getDataBanco());
                    compl.setConsideraEstoque("S");
                    compl.setConsideraOrdem("S");
                    itemMan.setManItemCompl(compl);
                    this.cadastrarManufatura();

                    // Cadastrar estoque
                    estoque = new Estoque(empresa, novoItem);
                    this.cadastrarEstoque();

                    // cadastrar VDP
                    itemVdp = new ItemVdp(empresa, novoItem.getCodItem(), BigDecimal.ZERO, "001", "S", BigDecimal.ZERO, "01");
                    this.cadastrarVDP();

                    // cadastrar alter
                    // - Não replica empresa, de acordo com o Logix.
                    if (empresa.getCodEmpresa().equals(sysVariaveis.getCodEmpresa())) {
                        itemAlter = new ItemAlter(empresa, novoItem.getCodItem());
                        this.cadastrarAlter();
                    }

                    // cadastrar embalagem
                    // - Não replica empresa, de acordo com o Logix.
                    if (empresa.getCodEmpresa().equals(sysVariaveis.getCodEmpresa())) {
                        itemEmbalagem = new ItemEmbalagem(empresa, novoItem.getCodItem(), "N", BigDecimal.ONE, BigDecimal.ONE, "N");
                        this.cadastrarEmbalagem();
                    }

                    // cadastrar parametros VDP
                    VdpParametroItem vdpParam1 = new VdpParametroItem(empresa, novoItem.getCodItem(), 
                            "cnae_nfse", "Codigo CNAE Nacional - NFSE.");
                    VdpParametroItem vdpParam2 = new VdpParametroItem(empresa, novoItem.getCodItem(), 
                            "item_lista_servico", "Item da Lista de Servico - NFSE.");
                    VdpParametroItem vdpParam3 = new VdpParametroItem(empresa, novoItem.getCodItem(), 
                            "serv_trib_municipio", "Codigo Tributacao no Municipio - NFSE.");
                    VdpParametroItem vdpParam4 = new VdpParametroItem(empresa, novoItem.getCodItem(), 
                            "tipo_item", "Indicador se o item e produto (P) ou servico (S).");
                    vdpParam4.setParametroInd("P");
                    vdpParametrosItem = new LinkedList<>();
                    vdpParametrosItem.add(vdpParam1);
                    vdpParametrosItem.add(vdpParam2);
                    vdpParametrosItem.add(vdpParam3);
                    vdpParametrosItem.add(vdpParam4);
                    this.cadastrarParametrosVDP();

                    // cadastrar auditoria
                    // - Não replica empresa, de acordo com o Logix.
                    if (empresa.getCodEmpresa().equals(sysVariaveis.getCodEmpresa())) {
                        auditItem = new AuditItem(empresa, novoItem.getCodItem(), 
                                "INCLUSAO DE ITEM DE PRODUCAO.", "SGA", Data.getDataBanco(), Data.getDataBanco(),
                                new AuditItemDAO().getNumRevisao(empresa.getCodEmpresa(), novoItem.getCodItem()),
                                Data.getHorarioBanco(), sysVariaveis.getUser()
                        );
                        this.cadastrarAuditoria();
                    }

                }

                processado = (erros.trim().isEmpty());
                if (processado) {
                    con.commit();
                } else {
                    con.rollback();
                }
            
            }
            
            con.setAutoCommit(true);
            
        } catch (SQLException | ClassNotFoundException | IOException ex) {
            erros += ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public void copiarItem(Item novoItem, String itemReferencia, boolean replicarEmpresas) {
        
        try {
            this.redefinirAtributos();
            con.setAutoCommit(false);
            List<Empresa> empresas;
            
            if (replicarEmpresas) {
                // Busca empresas cadastradas.
                empresas = new EmpresaDAO().listar();
            } else {
                // Adiciona empresa logada.
                Empresa e = new Empresa();
                e.setCodEmpresa(sysVariaveis.getCodEmpresa());
                empresas = new LinkedList<>();
                empresas.add(e);
            }
            
            for (Empresa empresa : empresas) {
            
                // Cadastrar item
                item = new Item(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                item = daoItem.buscarItem(item, null);
                if (item instanceof Item) {
                    item.setEmpresa(empresa);
                    item.setCodItem(novoItem.getCodItem());
                    item.setDenItem(novoItem.getDenItem().toUpperCase());
                    item.setDenItemReduz(novoItem.getDenItemReduz().substring(0, 17).toUpperCase());
                    item.setDatCadastro(Data.getDataBanco());
                    item.setEstrutGrade(novoItem.getEstrutGrade());
                    item.setIesSituacao("A");
                    if (!novoItem.getIesTipItem().trim().isEmpty()) {
                        item.setIesTipItem(novoItem.getIesTipItem());
                    }
                    if (!novoItem.getCodFamilia().trim().isEmpty()) {
                        item.setCodFamilia(novoItem.getCodFamilia());
                    }
                    if (novoItem.getGruCtrEstoq() > 0) {
                        item.setGruCtrEstoq(novoItem.getGruCtrEstoq());
                    }
                    if (!novoItem.getCodUnidMed().trim().isEmpty()) {
                        item.setCodUnidMed(novoItem.getCodUnidMed().toUpperCase());
                    }
                    if (novoItem.getPesUnit().compareTo(BigDecimal.ZERO) > 0) {
                        item.setPesUnit(novoItem.getPesUnit());
                    }
                    if (!novoItem.getIesCtrEstoque().trim().isEmpty()) {
                        item.setIesCtrEstoque(novoItem.getIesCtrEstoque());
                    }
                    if (!novoItem.getCodLocalEstoque().trim().isEmpty()) {
                        item.setCodLocalEstoque(novoItem.getCodLocalEstoque());
                    }
                    this.cadastrarItem();
                } else {
                    erros += " - Item referência não encontrado!\n";  
                }

                if (erros.trim().isEmpty()) {

                    // Cadastrar item barra
                    itemBarra = new ItemBarra(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                    itemBarra = new ItemBarraDAO().buscarItemBarra(itemBarra);
                    if (itemBarra instanceof ItemBarra) {
                        itemBarra.setEmpresa(empresa);
                        itemBarra.setCodItem(novoItem.getCodItem());
                        this.cadastrarBarra();
                    }

                    // Cadastrar suprimentos
                    itemSup = new ItemSup(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                    itemSup = new ItemSupDAO().buscarItemSup(itemSup);
                    if (itemSup instanceof ItemSup) {
                        itemSup.setEmpresa(empresa);
                        itemSup.setCodItem(novoItem.getCodItem());
                        ItemSupCompl compl = new ItemSupCompl(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                        compl = new ItemSupComplDAO().buscarItemSupCompl(compl);
                        if (compl instanceof ItemSupCompl) {
                            compl.setEmpresa(empresa);
                            compl.setCodItem(novoItem.getCodItem());
                            itemSup.setItemSupCompl(compl);
                        }
                        this.cadastrarSuprimentos();
                    }

                    // Cadastrar custo
                    itemCusto = new ItemCusto(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                    itemCusto = new ItemCustoDAO().buscarItemCusto(itemCusto);
                    if (itemCusto instanceof ItemCusto) {
                        itemCusto.setEmpresa(empresa);
                        itemCusto.setCodItem(novoItem.getCodItem());
                        itemCusto.setCusUnitMedio(BigDecimal.ZERO);
                        itemCusto.setCusUnitForte(BigDecimal.ZERO);
                        ItemCustoAudit audit = new ItemCustoAudit(itemCusto.getEmpresa(), itemCusto.getCodItem(), "S");
                        audit = new ItemCustoAuditDAO().buscarItemCustoAudit(audit);
                        if (audit instanceof ItemCustoAudit) {
                            audit.setNumVersao(audit.getNumVersao() + 1);
                        } else {
                            audit = new ItemCustoAudit();
                            audit.setEmpresa(itemCusto.getEmpresa());
                            audit.setCodItem(itemCusto.getCodItem());
                            audit.setNumVersao(1);
                            audit.setIesVersaoAtual("S");
                        }
                        audit.setNomUsuario(sysVariaveis.getUser());
                        audit.setDatHorProces(Data.getDataHoraBanco());
                        audit.setNumPrograma("COPI_SGA");
                        audit.setCusUnitMedio(itemCusto.getCusUnitMedio());
                        audit.setCusUnitForte(itemCusto.getCusUnitForte());
                        audit.setCodCompCust(null);
                        itemCusto.setItemCustoAudit(audit);
                        this.cadastrarCusto();
                    }

                    // Cadastrar manufatura
                    itemMan = new ItemMan(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                    itemMan = new ItemManDAO().buscarItemMan(itemMan);
                    if (itemMan instanceof ItemMan) {
                        itemMan.setEmpresa(empresa);
                        itemMan.setCodItem(novoItem.getCodItem());
                        itemMan.setDatAtualizCad(Data.getDataBanco());
                        itemMan.setNumNivel(novoItem.getItemMan().getNumNivel());
                        if (!novoItem.getItemMan().getCodLocalProd().isEmpty()) {
                            itemMan.setCodLocalProd(novoItem.getItemMan().getCodLocalProd());
                        }
                        if (!novoItem.getItemMan().getIesSofreBaixa().isEmpty()) {
                            itemMan.setIesSofreBaixa(novoItem.getItemMan().getIesSofreBaixa());
                        }
                        ManItemCompl compl = new ManItemCompl(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                        compl = new ManItemComplDAO().buscarManItemCompl(compl);
                        if (compl instanceof ManItemCompl) {
                            compl.setEmpresa(empresa);
                            compl.setCodItem(novoItem.getCodItem());
                            compl.setDatUltimaAlteracao(Data.getDataBanco());
                            itemMan.setManItemCompl(compl);
                        }
                        this.cadastrarManufatura();
                    }

                    // Cadastrar parametros
                    ItemParametro itemParametro = new ItemParametro(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                    itemParametros = new ItemParametroDAO().listarParametros(itemParametro);
                    if (itemParametros.size() > 0) {
                        for (ItemParametro param : itemParametros) {
                            param.setEmpresa(empresa);
                            param.setCodItem(novoItem.getCodItem());
                        }
                        this.cadastrarParametros();
                    }

                    // Cadastrar estoque
                    estoque = new Estoque(new Empresa(sysVariaveis.getCodEmpresa()), 
                            new Item(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia));
                    estoque = new EstoqueDAO().buscarEstoque(estoque);
                    if (estoque instanceof Estoque) {
                        estoque.setEmpresa(empresa);
                        estoque.setItem(novoItem);
                        this.cadastrarEstoque();
                    }

                    // Cadastrar parametros fiscais
                    ObfParametroItem obfParametroItem = new ObfParametroItem(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                    obfParametrosItem = new ObfParametroItemDAO().listarObfParametroItem(obfParametroItem);
                    if (obfParametrosItem.size() > 0) {
                        for (ObfParametroItem p : obfParametrosItem) {
                            p.setEmpresa(empresa);
                            p.setCodItem(novoItem.getCodItem());
                        }
                        this.cadastrarParametrosFiscal();
                    }

                    // cadastrar ABC
                    // - Não replica empresa, de acordo com o Logix.
                    if (empresa.getCodEmpresa().equals(sysVariaveis.getCodEmpresa())) {
                        itemAbc = new ItemAbc(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                        itemAbc = new ItemAbcDAO().buscarItemAbc(itemAbc);
                        if (itemAbc instanceof ItemAbc) {
                            itemAbc.setEmpresa(empresa);
                            itemAbc.setCodItem(novoItem.getCodItem());
                            this.cadastrarABC();
                        }
                    }

                    // cadastrar VDP
                    itemVdp = new ItemVdp(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                    itemVdp = new ItemVdpDAO().buscarItemVdp(itemVdp);
                    if (itemVdp instanceof ItemVdp) {
                        itemVdp.setEmpresa(empresa);
                        itemVdp.setCodItem(novoItem.getCodItem());
                        this.cadastrarVDP(); 
                    }

                    // cadastrar alter
                    itemAlter = new ItemAlter(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                    itemAlter = new ItemAlterDAO().buscarItemAlter(itemAlter);
                    if (itemAlter instanceof ItemAlter) {
                        itemAlter.setEmpresa(empresa);
                        itemAlter.setCodItem(novoItem.getCodItem());
                        this.cadastrarAlter();
                    }

                    // cadastrar embalagem
                    // - Não replica empresa, de acordo com o Logix.
                    if (empresa.getCodEmpresa().equals(sysVariaveis.getCodEmpresa())) {
                        itemEmbalagem = new ItemEmbalagem(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                        itemEmbalagem = new ItemEmbalagemDAO().buscar(itemEmbalagem);
                        if (itemEmbalagem instanceof ItemEmbalagem) {
                            itemEmbalagem.setEmpresa(empresa);
                            itemEmbalagem.setCodItem(novoItem.getCodItem());
                            this.cadastrarEmbalagem();
                        }
                    }

                    // cadastrar parametros VDP
                    VdpParametroItem vdpParametroItem = new VdpParametroItem(new Empresa(sysVariaveis.getCodEmpresa()), itemReferencia);
                    vdpParametrosItem = new VdpParametroItemDAO().listar(vdpParametroItem);
                    if (vdpParametrosItem.size() > 0) {
                        for (VdpParametroItem p : vdpParametrosItem) {
                            p.setEmpresa(empresa);
                            p.setCodItem(novoItem.getCodItem());
                        }
                        this.cadastrarParametrosVDP();
                    }

                    // cadastrar processo
                    // - Não replica empresa, de acordo com o Logix.
                    if (empresa.getCodEmpresa().equals(sysVariaveis.getCodEmpresa())) {
                        ManProcessoItem manProcessoItem = new ManProcessoItem();
                        manProcessoItem.setEmpresa(sysVariaveis.getCodEmpresa());
                        manProcessoItem.setItem(itemReferencia);
                        List<ManProcessoItem> manProcessosItem = new ManProcessoItemDAO().listar(manProcessoItem);
                        if (manProcessosItem.size() > 0) {
                            for (ManProcessoItem m : manProcessosItem) {
                                m.setEmpresa(empresa.getCodEmpresa());
                                m.setItem(novoItem.getCodItem());
                            }
                            ManProcessoItemBO boProcItem = new ManProcessoItemBO();
                            boProcItem.setManProcessosItem(manProcessosItem);
                            boProcItem.cadastrar();
                            erros += boProcItem.getErros();
                        }
                    }

                    // cadastrar auditoria
                    // - Não replica empresa, de acordo com o Logix.
                    if (empresa.getCodEmpresa().equals(sysVariaveis.getCodEmpresa())) {
                        auditItem = new AuditItem(new Empresa(sysVariaveis.getCodEmpresa()), novoItem.getCodItem(), 
                                "CÓPIA ITEM. ITEM '" + novoItem.getCodItem().trim() + "' COPIADO DE: ' " + itemReferencia.trim() + "'.",
                                "SGA", Data.getDataBanco(), Data.getDataBanco(),
                                new AuditItemDAO().getNumRevisao(sysVariaveis.getCodEmpresa(), novoItem.getCodItem()),
                                Data.getHorarioBanco(), sysVariaveis.getUser()
                        );
                        this.cadastrarAuditoria();
                    }

                    processado = (erros.trim().isEmpty());
                    if (processado) {
                        con.commit();
                    } else {
                        con.rollback();
                    }

                }
            
            }
            
            con.setAutoCommit(true);
            
        } catch (Exception ex ) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(ItemBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
    public void adicionarDescricao(Item item) throws ClassNotFoundException, IOException, SQLException {
        item.setDenItem(daoItem.buscarItem(item, null).getDenItem());
    }
    
    private void redefinirAtributos() {
        erros = "";
        item = null;
        listaItens = null;
        processado = false;
        itemBarra = null;
        itemCusto = null;
        itemCustoAudit = null;
        itemMan = null;
        itemSup = null;
        itemParametros = null;
        estoque = null;
        obfParametrosItem = null;
        itemAbc = null;
        itemVdp = null;
        itemAlter = null;
        itemEmbalagem = null;
        vdpParametrosItem = null;
        estrutGrade = null;
        auditItem = null;
    }
    
    private boolean validarItem() {
        String errosItem = "";
        if (item.getIesTipItem() == null || item.getIesTipItem().trim().isEmpty()) {
            errosItem += "Tipo do item " + item.getCodItem().trim() + " deve ser informado!\n";
        }
        if (item.getCodFamilia() == null || item.getCodFamilia().trim().isEmpty()) {
            errosItem += "Família do item " + item.getCodItem().trim() + " deve ser informada!\n";
        }
        if (item.getGruCtrEstoq() <= 0) {
            errosItem += "Grupo de controle de estoque do item " + item.getCodItem().trim() + " deve ser maior que 0!\n";
        }
        if (item.getCodUnidMed() == null || item.getCodUnidMed().trim().isEmpty()) {
            errosItem += "Unidade de medida do item " + item.getCodItem().trim() + " deve ser informada!\n";
        }
        /*if (item.getPesUnit().compareTo(BigDecimal.ZERO) <= 0) {
            errosItem += "Peso unitário do item " + item.getCodItem().trim() + " deve ser maior que 0!\n";
        }*/
        if (item.getIesCtrEstoque() == null || item.getIesCtrEstoque().trim().isEmpty() 
                || (!item.getIesCtrEstoque().trim().equals("S") && !item.getIesCtrEstoque().trim().equals("N"))) {
            errosItem += "Item " + item.getCodItem().trim() + " deve ser informado se controla estoque, com S ou N!\n";
        }
        if (item.getCodLocalEstoque() == null || item.getCodLocalEstoque().trim().isEmpty()) {
            errosItem += "Local de estoque do item " + item.getCodItem().trim() + " deve ser informado!\n";
        }
        boolean validado = (errosItem.trim().isEmpty());
        this.erros += errosItem;
        return validado;
    }
    
    public void validarItemFixo(Item itemDto) throws ClassNotFoundException, IOException, SQLException {
        itemDto.setItemValido(daoItem.buscarItem(itemDto, Item.Situacao.ATIVO) != null);
    }

    public void setItem(Item item) {
        this.item = item;
    }

    public List<Item> getListaItens() {
        return listaItens;
    }

    public void setListaItens(List<Item> listaItens) {
        this.listaItens = listaItens;
    }
    
    public String getErros() {
        return erros;
    }

    public boolean isProcessado() {
        return processado;
    }
    
}
