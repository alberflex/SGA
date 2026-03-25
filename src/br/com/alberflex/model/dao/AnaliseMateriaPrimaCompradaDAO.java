package br.com.alberflex.model.dao;

import br.com.alberflex.model.dto.AnaliseMateriaPrima;
import br.com.alberflex.model.dto.AnaliseMateriaPrimaComprada;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

/**
 * Classe de persitência, referente à classe ...model.dto.AnaliseMateriaPrimaComprada
 * @author Israel Murat Corrêa
 * @since  04/11/2020
 */
public class AnaliseMateriaPrimaCompradaDAO extends AnaliseMateriaPrimaDAO {
    
    // Adicionado - #52112 Vinicius Bignardi 25/02/2021
    public void exportExcel(List<AnaliseMateriaPrimaComprada> listaDados, File dados) {

        if (listaDados.size() > 0) {

            try {
                if (dados instanceof File) {

                    FileOutputStream out = new FileOutputStream(dados);
                    SXSSFWorkbook workbook = new SXSSFWorkbook();
                    Sheet sh = workbook.createSheet();
                    workbook.setSheetName(0, "Plan01");

                    // Quantidade de colunas
                    int qtdColumns = 8;

                    //Titulo da planilha
                    String description = "SMAN042 - Análise de Matéria Prima";

                    Row row;
                    Cell cell;

                    // Centraliza a linha 1
                    sh.addMergedRegion(new CellRangeAddress(
                            0, //first row (0-based)
                            0, //last row  (0-based)
                            0, //first column (0-based)
                            qtdColumns - 1 //last column  (0-based) 
                    ));
                    row = sh.createRow(0);
                    String desc = "";

                    // Tipo de fonte
                    Font font = workbook.createFont();
                    font.setFontHeightInPoints((short) 14);
                    font.setFontName("Verdana");
                    font.setItalic(true);

                    // Organizando as colunas
                    cell = row.createCell(0);
                    CellStyle cellStyle = workbook.createCellStyle();
                    cellStyle.setFont(font);
                    cell.setCellStyle(cellStyle);
                    cell.setCellValue(description);

                    // Cabeçalho
                    row = sh.createRow(1);
                    for (int colnum = 0; colnum < qtdColumns; colnum++) {

                        font = workbook.createFont();
                        font.setFontHeightInPoints((short) 11);
                        font.setFontName("Calibri");
                        font.setItalic(true);

                        cell = row.createCell(colnum);
                        cellStyle = workbook.createCellStyle();
                        cellStyle.setFont(font);
                        cell.setCellStyle(cellStyle);

                        switch (colnum) {
                            case 0:
                                cell.setCellValue("NUMERO");
                                break;
                            case 1:
                                cell.setCellValue("TIPO");
                                break;    
                            case 2:
                                cell.setCellValue("COD_ITEM");
                                break;
                            case 3:
                                cell.setCellValue("DESCRICAO");
                                break;
                            case 4:
                                cell.setCellValue("QTD_NECES");
                                break;
                            case 5:
                                cell.setCellValue("SALDO_ESTOQUE");
                                break;
                            case 6:
                                cell.setCellValue("SALDO_NECESSIDADE");
                                break;
                            case 7:
                                cell.setCellValue("SALDO_TOTAL");
                            default:
                                break;
                        }

                    }

                    // Insere os dados
                    for (int rownum = 0; rownum < listaDados.size(); rownum++) {

                        AnaliseMateriaPrima analise = listaDados.get(rownum);

                        row = sh.createRow(rownum + 2);

                        for (int colnum = 0; colnum < qtdColumns; colnum++) {

                            cell = row.createCell(colnum);
                            cellStyle = workbook.createCellStyle();

                            switch (colnum) {
                                case 0:
                                    cell.setCellValue(analise.getNumero());
                                    break;
                                case 1:
                                    cell.setCellValue(analise.getBaseDados());
                                    break;    
                                case 2:
                                    cell.setCellValue(analise.getMateriaPrima().getCodItem());
                                    break;
                                case 3:
                                    cell.setCellValue(analise.getMateriaPrima().getDenItem());
                                    break;
                                case 4:
                                    cell.setCellValue(analise.getQtdNecessaria().doubleValue());
                                    break;
                                case 5:
                                    cell.setCellValue(analise.getSaldoEstoque().doubleValue());
                                    break;
                                case 6:
                                    cell.setCellValue(analise.getSaldoNecessidade().doubleValue());
                                    break;
                                case 7:
                                    cell.setCellValue(analise.getSaldoTotal().doubleValue());
                                default:
                                    break;
                            }
                            cell.setCellStyle(cellStyle);
                        }

                    }

                    // Ajusta automaticamente o tamanho das colunas.
                    for (int colnum = 0; colnum < qtdColumns; colnum++) {
                        sh.autoSizeColumn(colnum);
                    }

                    workbook.write(out);
                    out.close();
                }
            } catch (Exception e) {
            }
        }
    }

}
