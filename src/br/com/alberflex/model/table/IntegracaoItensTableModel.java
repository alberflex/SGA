/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package br.com.alberflex.model.table;

import br.com.alberflex.model.dto.ItemEngenharia;
import br.com.alberflex.model.bo.IntegracaoItens;
import API.sysVariaveis;
import br.com.alberflex.model.bo.ItemBO;
import br.com.alberflex.model.dto.Empresa;
import br.com.alberflex.model.dto.EstrutGrade;
import br.com.alberflex.model.dto.Item;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 * @author icorrea
 * @since 10/02/2020
 * @version 1.0
 */
public class IntegracaoItensTableModel extends AbstractTableModel {
    
    // Constantes para identificar colunas
    private final int SITUACAO = 0;
    public final int NIVEL = 1;
    public final int COMPONENTE = 2;
    public final int ACABAMENTO = 3;
    public final int QTD_NECES = 4;
    public final int DESCRICAO = 5;
    public final int MATERIAL = 6;
    public final int ITEM_SIMILAR = 7;
    public final int TIPO = 8;
    public final int FAMILIA = 9;
    public final int GRP_CTRL_ESTOQ = 10;
    public final int UNIDADE_MEDIDA = 11;
    public final int PESO = 12;
    public final int CTRL_ESTOQ = 13;
    public final int LOCAL_ESTOQ = 14;
    public final int LOCAL_PROD = 15;
    public final int SOFRE_BAIXA = 16;
    
    private final String colunas[] = new String[]{ "", "Nível", "Componente", "Acab.", "Qtd.", 
        "Descrição", "*", "Item Similar", "Tipo", "Fam.", "Grp. Ctr. Est.", "UM", "Peso", 
        "Ctr. Est?", "Loc. Est.", "Loc. Prod.", "Sofre baixa?"
    };
    private final Class tiposColunas[] = new Class[]{ javax.swing.JLabel.class, java.lang.String.class, 
        java.lang.String.class, java.lang.String.class, BigDecimal.class, java.lang.String.class, 
        javax.swing.JLabel.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, 
        java.lang.Integer.class, java.lang.String.class, BigDecimal.class, java.lang.String.class, 
        java.lang.String.class, java.lang.String.class, java.lang.String.class//javax.swing.JComboBox.class
    };
    private final boolean colunasEditaveis[] = new boolean[]{ false, false, true, true, false, true, false, true, 
            true, true, true, true, true, true, true, true, true 
        };
    private final List<IntegracaoItens> dados;

    public IntegracaoItensTableModel() {
        dados = new LinkedList<>();
    }
    
    public IntegracaoItensTableModel(List<IntegracaoItens> dados) {
        this.dados = dados;
    }

    @Override
    public int getRowCount() {
        //retorna o total de linhas na tabela
        return dados.size();
    }

    @Override
    public int getColumnCount() {
        //retorna o total de colunas
        return colunas.length;
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        // Retorna o tipo de dado de cada coluna
        return tiposColunas[columnIndex];
    }
    
    @Override
    public String getColumnName(int columnIndex) {
        // retorna o nome da cada coluna
        return colunas[columnIndex];
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        
        // retorna o valor, de acordo com a linha e coluna.
        IntegracaoItens integraItens = dados.get(rowIndex);
        
        switch (columnIndex) {
            case SITUACAO:
                return integraItens.getLabelSituacaoLogix();
            case NIVEL:
                return integraItens.getItemEngenharia().getNivel();
            case COMPONENTE:
                return integraItens.getItemEngenharia().getCodItemComponente();
            case ACABAMENTO:
                return integraItens.getItemEngenharia().getAcabamento();
            case QTD_NECES:
                return integraItens.getItemEngenharia().getQuantidade();
            case DESCRICAO:
                return integraItens.getItemEngenharia().getDescricao();
            case MATERIAL:
                return integraItens.getLabelMaterial();
            case ITEM_SIMILAR:
                if (integraItens.getItemLogix().getCodItem() != null && integraItens.getItemLogix().getCodItem()
                        .equals(integraItens.getItemEngenharia().getCodItemComponente() + "." 
                                + integraItens.getItemEngenharia().getAcabamento())) {

                    integraItens.getItemLogix().setCodItem("");

                }
                return integraItens.getItemLogix().getCodItem();
            case TIPO:
                return integraItens.getItemLogix().getIesTipItem();
            case FAMILIA:
                return integraItens.getItemLogix().getCodFamilia();
            case GRP_CTRL_ESTOQ:
                return integraItens.getItemLogix().getGruCtrEstoq();
            case UNIDADE_MEDIDA:
                return integraItens.getItemLogix().getCodUnidMed();
            case PESO:
                return integraItens.getItemLogix().getPesUnit();
            case CTRL_ESTOQ:
                return integraItens.getItemLogix().getIesCtrEstoque();
            case LOCAL_ESTOQ:
                return integraItens.getItemLogix().getCodLocalEstoque();
            case LOCAL_PROD:
                return integraItens.getItemLogix().getItemMan().getCodLocalProd();
            case SOFRE_BAIXA:
                return integraItens.getItemLogix().getItemMan().getIesSofreBaixa();
            default:
                throw new UnsupportedOperationException("Coluna inválida."); 
        }
        
    }
    
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        // Retorna o tipo de edicao da coluna
        return colunasEditaveis[columnIndex];
    }
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        
        if (aValue instanceof String) {
            aValue = ((String)aValue).toUpperCase();
        }
        
        ItemBO boItem = new ItemBO();
        EstrutGrade estrut = new EstrutGrade();
        IntegracaoItens integraItens = dados.get(rowIndex);

        if (columnIndex == ITEM_SIMILAR) {
            // Atribui dados do item de referencia
            if (aValue instanceof String && !((String)aValue).isEmpty()) {
                String codItemSim = aValue.toString().trim();
                Item itemSimilar = new Item(new Empresa(sysVariaveis.getCodEmpresa()), codItemSim);
                itemSimilar = boItem.buscarInfoItem(itemSimilar);
                if (itemSimilar instanceof Item) {
                    integraItens.getItemLogix().setCodItem(itemSimilar.getCodItem().trim());
                    integraItens.getItemEngenharia().setDescricao(itemSimilar.getDenItem().trim());
                    integraItens.getItemLogix().setIesTipItem(itemSimilar.getIesTipItem().trim());
                    integraItens.getItemLogix().setCodFamilia(itemSimilar.getCodFamilia().trim());
                    integraItens.getItemLogix().setGruCtrEstoq(itemSimilar.getGruCtrEstoq());
                    integraItens.getItemLogix().setCodUnidMed(itemSimilar.getCodUnidMed().trim());
                    integraItens.getItemLogix().setPesUnit(itemSimilar.getPesUnit());
                    integraItens.getItemLogix().setIesCtrEstoque(itemSimilar.getIesCtrEstoque().trim());
                    integraItens.getItemLogix().setCodLocalEstoque(itemSimilar.getCodLocalEstoque().trim());
                    integraItens.getItemLogix().getItemMan().setCodLocalProd(itemSimilar.getItemMan().getCodLocalProd().trim());
                    integraItens.getItemLogix().getItemMan().setIesSofreBaixa(itemSimilar.getItemMan().getIesSofreBaixa().trim());
                }
            }
            
        } else {
            
            switch (columnIndex) {
                case COMPONENTE:
                    if (aValue instanceof String) {
                        integraItens.setCodItemComponente(aValue.toString().trim());
                    }
                    break;
                case ACABAMENTO:
                    if (aValue instanceof String) {
                        integraItens.setAcabamento(aValue.toString().trim());
                    }
                    break;
                case DESCRICAO:
                    if (aValue instanceof String) {
                        integraItens.getItemEngenharia().setDescricao(aValue.toString().trim());
                    }
                    break;
                case TIPO:
                    if (aValue instanceof String) {
                        integraItens.getItemLogix().setIesTipItem(aValue.toString().trim());
                    }
                    break;
                case FAMILIA:
                    if (aValue instanceof String) {
                        integraItens.getItemLogix().setCodFamilia(aValue.toString().trim());
                    }
                    break;
                case GRP_CTRL_ESTOQ:
                    if (aValue instanceof Integer) {
                        integraItens.getItemLogix().setGruCtrEstoq((int)aValue);
                    }
                    break;
                case UNIDADE_MEDIDA:
                    if (aValue instanceof String) {
                        integraItens.getItemLogix().setCodUnidMed(aValue.toString().trim());
                    }
                    break;
                case PESO:
                    if (aValue instanceof BigDecimal) {
                        integraItens.getItemLogix().setPesUnit((BigDecimal)aValue);
                    }
                    break;
                case CTRL_ESTOQ:
                    if (aValue instanceof String) {
                        if (aValue.equals("SIM")) {
                            integraItens.getItemLogix().setIesCtrEstoque("S");
                        } else {
                            if (aValue.equals("NÃO")) {
                                integraItens.getItemLogix().setIesCtrEstoque("N");
                            } else {
                                integraItens.getItemLogix().setIesCtrEstoque("");
                            }
                        }
                    }
                    break;
                case LOCAL_ESTOQ:
                    if (aValue instanceof String) {
                        integraItens.getItemLogix().setCodLocalEstoque(aValue.toString().trim());
                    }
                    break;
                case LOCAL_PROD:
                    if (aValue instanceof String) {
                        integraItens.getItemLogix().getItemMan().setCodLocalProd(aValue.toString().trim());
                    }
                    break;
                case SOFRE_BAIXA:
                    if (aValue instanceof String) {
                        if (aValue.equals("SIM")) {
                            integraItens.getItemLogix().getItemMan().setIesSofreBaixa("S");
                        } else {
                            if (aValue.equals("NÃO")) {
                                integraItens.getItemLogix().getItemMan().setIesSofreBaixa("N");
                            } else {
                                integraItens.getItemLogix().getItemMan().setIesSofreBaixa("");
                            }
                        }
                    }
                    break;
                default:
                    break; 
            }
            
        }
        
        integraItens.getItemLogix().getEstrutGrade().setItemPai(new Item(new Empresa(sysVariaveis.getCodEmpresa()), integraItens.getItemEngenharia().getCodItemPai()));
        integraItens.getItemLogix().getEstrutGrade().setQtdNecessaria(integraItens.getItemEngenharia().getQuantidade());
        fireTableRowsUpdated(rowIndex, rowIndex);
    }
    
    public IntegracaoItens getRow(int rowIndex) {
        return dados.get(rowIndex);
    }
    
    public void addRow(IntegracaoItens integraItens) {
        dados.add(integraItens);
    }
    
    public int indexOf(ItemEngenharia itemEng) {
        return dados.indexOf(itemEng);
    }
    
    public void addAll(List<IntegracaoItens> dados) {
        this.dados.addAll(dados);
        fireTableDataChanged();
    }
    
    public void removeRow(int rowIndex) {
        dados.remove(rowIndex);
        fireTableRowsDeleted(rowIndex, rowIndex);
    }
    
    public void removeAll() {
        dados.clear();
        fireTableDataChanged();
    }
    
}
