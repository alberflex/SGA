/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package util.logix.tabela;

import Screen.Vendas.SVEN031scrItensPedInternos;
import br.com.alberflex.model.dto.PedItensGrade;
import java.math.BigDecimal;
import java.math.RoundingMode;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author icorrea
 * @version 4.0
 * Criado em 06/11/2017 - editado em 08/11/2017
 * Editado em 19/02/2019 | 31/01/2020
 * Constrói tabelas usando DefaultTableModel.
 * Utilizada na telas: SVEN030, SVEN031.
 * 
 */

public class ModeloTabelaDTM_SVEN030_31 extends DefaultTableModel {
    
    private final String[] nomesColunas;
    private final Class[] tiposColunas;
    private final boolean[] editarColunas;
    private final boolean selUnicaLinha;
    private final boolean somaValoresSel;
    private String nomeTelaAtual;
    private SVEN031scrItensPedInternos telaAtual;
    
    // |--> #47908 - icorrea - 20/02/2019, recebe parâmetros selUnicaLinha, somaValoresSel
    // |--> this.selUnicaLinha = true - Permite selecionar apenas uma linha com JCheckBox selecionado.
    // |--> this.somaValoresSel = true - Soma os valores das linhas que estão com JCheckBox selecionado.
    public ModeloTabelaDTM_SVEN030_31(String[] nomesColunas, Class[] tiposColunas, boolean[] editarColunas, boolean selUnicaLinha, boolean somaValoresSel) {
        this.nomesColunas = nomesColunas;
        this.tiposColunas = tiposColunas;
        this.editarColunas = editarColunas;
        setColumnIdentifiers(this.nomesColunas);
        setRowCount(0);
        this.selUnicaLinha = selUnicaLinha;
        this.somaValoresSel = somaValoresSel;
        this.nomeTelaAtual = "";
    }
    
    @Override
    public Class getColumnClass(int coluna) {
        return this.tiposColunas[coluna];
    }
    
    public void setColumnClass(Class tipoColuna, int coluna){
        this.tiposColunas[coluna] = tipoColuna;
    }

    @Override
    public boolean isCellEditable(int linha, int coluna) {
        return this.editarColunas[coluna];
    }
    
    @Override
    public void setValueAt(Object obj, int linha, int coluna) {
        
        if (this.selUnicaLinha) {
            for (int i = 0; i < getRowCount(); i++) {
                if (getValueAt(i, 0) instanceof Boolean) {
                    if (i != linha && (Boolean) getValueAt(i, 0)) {
                        setValueAt(false, i, 0);
                    }
                }
            }
        }
        
        super.setValueAt(obj, linha, coluna);
        
        this.calcularCampos(linha, coluna, "SET");
        
    }
    
    @Override
    public Object getValueAt(int linha, int coluna) {
        return super.getValueAt(linha, coluna);
    }
    
    public void setColunaEditavel(int coluna){
        this.editarColunas[coluna] = true;
    }
    
    public void setColunaNaoEditavel(int coluna){
        this.editarColunas[coluna] = false;
    }
    
    @Override
    public void addRow(Object[] rowData) {
        
        super.addRow(rowData);
        
        if (getRowCount() > 0) {
            int linha = getRowCount() - 1;
            if (this.nomeTelaAtual.equals("SVEN031")) {
                this.calcularCampos(linha, 0, "ADD");
            }
        } 
        
    }

    // |--> #47908 - icorrea - 20/02/2019 - Personalização para a tela SVEN031.
    public void setTelaAtual(SVEN031scrItensPedInternos telaAtual) {
        this.telaAtual = telaAtual;
        this.nomeTelaAtual = telaAtual.getName();
    }
    
    private void calcularCampos(int linha, int coluna, String Tipo) {
        // |--> #47908 - icorrea - 20/02/2019 - Permite calcular e atualizar os dados diretamente na tela.
        // |--> Parâmetro Tipo: ADD -> Adição de dados na tabela, SET -> Alterar status de um campo em específico.
        
        if (this.somaValoresSel) {
            
            if (this.nomeTelaAtual.equals("SVEN031")) {
                
                if (coluna == 0 || (coluna == 6 && (Boolean)getValueAt(linha, 0))) {
                    
                    BigDecimal valMontagemOld = BigDecimal.ZERO;
                    PedItensGrade dtoPed = (PedItensGrade) getValueAt(linha, 8);
                    BigDecimal qtdItens = (BigDecimal) getValueAt(linha, 3);
                    
                    if (coluna == 6) {
                        if (dtoPed.getValMontagem() != null) {
                            valMontagemOld = dtoPed.getValMontagem().multiply(qtdItens);
                        }
                        dtoPed.setValMontagem((BigDecimal) getValueAt(linha, 6));
                    }
                    
                    if ((Boolean) getValueAt(linha, 0)) {
                        
                        // Desconta o valor da montagem anterior antes de aplicar o novo valor da montagem.
                        this.telaAtual.setValTotalMontagem(this.telaAtual.getValTotalMontagem().subtract(valMontagemOld)
                                .add(qtdItens.multiply((BigDecimal)getValueAt(linha, 6))) .setScale(2, RoundingMode.HALF_EVEN));
                        if (coluna == 0) {
                            // |--> #48158 - Alterado para setValTotalNF
                            //  -- this.telaAtual.setValTotalTabela(this.telaAtual.getValTotalTabela()
                            //  --         .add(qtdItens.multiply((BigDecimal)getValueAt(linha, 4))) .setScale(2, RoundingMode.HALF_EVEN));
                            this.telaAtual.setValTotalNF(qtdItens.multiply((BigDecimal)getValueAt(linha, 5)), dtoPed.getCodItem(), "SOMA");
                            System.out.println("SOMA");
                            System.out.println("qtdItens"+qtdItens);
                            System.out.println("5 "+(BigDecimal)getValueAt(linha, 5));
                        }
                        
                    } else {
                        
                        if (Tipo.equals("SET")) {
                            this.telaAtual.setValTotalMontagem(this.telaAtual.getValTotalMontagem()
                                    .subtract(qtdItens.multiply((BigDecimal)getValueAt(linha, 6))) .setScale(2, RoundingMode.HALF_EVEN));
                            if (coluna == 0) {
                                // |--> #48158 - Alterado para setValTotalNF
                                //  -- this.telaAtual.setValTotalTabela(this.telaAtual.getValTotalTabela()
                                //  --         .subtract(qtdItens.multiply((BigDecimal)getValueAt(linha, 4))) .setScale(2, RoundingMode.HALF_EVEN));
                                this.telaAtual.setValTotalNF(qtdItens.multiply((BigDecimal)getValueAt(linha, 5)), dtoPed.getCodItem(), "SUBT");
                            }
                        }
                        
                    }
                    
                }
                
            }
            
        }
        
    }
    
}