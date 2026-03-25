/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util.logix.tabela;

import br.com.alberflex.util.TabelaOrdenada;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import static javax.swing.SwingConstants.CENTER;
import static javax.swing.SwingConstants.LEFT;
import static javax.swing.SwingConstants.RIGHT;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumnModel;

/**
 * Atribui propriedades e configurações do JTable. 
 * @author icorrea
 * @since 06/02/2020
 * @version 1.0
 */
public class PropriedadesJTable {
    
    private final JTable table;
    private final int qtdColunas;
    private TableColumnModel colunaModelo;
    private final int[] tamanhoColunas;
    private final String[] alinhamColunas;
    private Font fontCabecalho = new Font("Verdana", Font.BOLD, 10);
    private Font fontLinhas = new Font("Verdana", Font.PLAIN, 10);
    private boolean resizingAllowed = true;
    private boolean reorderingAllowed = true;
    private boolean tabelaOrdenada = true;
    private int tipoSelecao = 0;
    private boolean autoScroll = true;

    public PropriedadesJTable(JTable table, int qtdColunas) {
        this.table = table;
        this.qtdColunas = qtdColunas;
        this.tamanhoColunas = new int[this.qtdColunas];
        this.alinhamColunas = new String[this.qtdColunas];
    }
    
    public void definirPropriedades() {
        for (int i = 0; i < qtdColunas; i++) {
            this.setPropriedadesColuna(i);
        }
    }
    
    private void setPropriedadesColuna(int column) {
        
        this.colunaModelo = this.table.getColumnModel();
        
        int tamColuna = this.tamanhoColunas[column];
        if (tamColuna == 0) {
            colunaModelo.getColumn(column).setPreferredWidth(0);
            colunaModelo.getColumn(column).setMinWidth(0);
            colunaModelo.getColumn(column).setMaxWidth(0);
        } else {
            colunaModelo.getColumn(column).setPreferredWidth(tamColuna);
            colunaModelo.getColumn(column).setMinWidth(tamColuna - tamColuna + 10);
            colunaModelo.getColumn(column).setMaxWidth(tamColuna + tamColuna);
        }
        
        if (tamColuna > 0 && this.alinhamColunas[column] != null && !this.alinhamColunas[column].trim().isEmpty()) {
            DefaultTableCellRenderer alinhaCentral = new DefaultTableCellRenderer();
            DefaultTableCellRenderer alinhaEsquerdo = new DefaultTableCellRenderer();
            DefaultTableCellRenderer alinhaDireito = new DefaultTableCellRenderer();
            alinhaCentral.setHorizontalAlignment(CENTER);
            alinhaEsquerdo.setHorizontalAlignment(LEFT);
            alinhaDireito.setHorizontalAlignment(RIGHT);
            switch (alinhamColunas[column]) {
                case "D":
                    colunaModelo.getColumn(column).setCellRenderer(alinhaDireito);
                    break;
                case "E":
                    colunaModelo.getColumn(column).setCellRenderer(alinhaEsquerdo);
                    break;
                case "C":
                    colunaModelo.getColumn(column).setCellRenderer(alinhaCentral);
                    break;
                default:
                    colunaModelo.getColumn(column).setCellRenderer(alinhaCentral);
                    break;
            }
        }
        
        // Cabeçalho - alinhamento e fonte.
        ((DefaultTableCellRenderer) table.getTableHeader().getDefaultRenderer()).setHorizontalAlignment(SwingConstants.CENTER);
        table.getTableHeader().setFont(fontCabecalho);
        table.getTableHeader().setResizingAllowed(resizingAllowed);
        table.getTableHeader().setReorderingAllowed(reorderingAllowed);
        table.setFont(fontLinhas);

        // Seleciona linha inteira na tabela
        table.setCellSelectionEnabled(true);
        table.setColumnSelectionAllowed(false);
        
        this.setAutoScroll();
        this.ordenarTabela();
        this.definirSelecaoLinha();
        
    }
    
    private void setAutoScroll() {
        if (autoScroll) {
            ListSelectionModel selectionModel = this.table.getSelectionModel();
            selectionModel.addListSelectionListener(new ListSelectionListener() {
                @Override
                public void valueChanged(ListSelectionEvent event) {
                    table.scrollRectToVisible(table.getCellRect(table.getSelectedRow(), 0, true));
                }
            });
        }
    }
    
    private void ordenarTabela() {
        if (tabelaOrdenada) {
            new TabelaOrdenada(table);
        }
    }

    private void definirSelecaoLinha() {
        switch (tipoSelecao) {
            case 0:
                table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
                break;
            case 1:
                table.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
                break;
            case 2:
                table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
                break;
            default:
                table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
                break;
        }
    }
    
    public void setTamanhoColunas(int pos, int valor) {
        this.tamanhoColunas[pos] = valor;
    }
    
    public void setAlinhamColunas(int pos, String valor) {
        this.alinhamColunas[pos] = valor;
    }

    public void setFontCabecalho(Font fontCabecalho) {
        this.fontCabecalho = fontCabecalho;
    }

    public void setFontLinhas(Font fontLinhas) {
        this.fontLinhas = fontLinhas;
    }

    public void setResizingAllowed(boolean resizingAllowed) {
        this.resizingAllowed = resizingAllowed;
    }

    public void setReorderingAllowed(boolean reorderingAllowed) {
        this.reorderingAllowed = reorderingAllowed;
    }

    public void setTabelaOrdenada(boolean tabelaOrdenada) {
        this.tabelaOrdenada = tabelaOrdenada;
    }

    public void setTipoSelecao(int tipoSelecao) {
        this.tipoSelecao = tipoSelecao;
    }

    public void setAutoScroll(boolean autoScroll) {
        this.autoScroll = autoScroll;
    }
    
}
