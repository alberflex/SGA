package br.com.alberflex.model.dao;

import br.com.alberflex.model.dto.ExcelOrcamentoItem;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Persistência em arquivo Excel, referente à classe ExcelOrcamentoItem.
 * @author Israel Murat Corrêa
 * @since 19/02/2021
 */
public class ExcelOrcamentoItemDAO {
    
    public List<ExcelOrcamentoItem> getItensBlocosAutoCadArquivoXls(String nomeCompletoArquivo) 
            throws FileNotFoundException, IOException {
        
        FileInputStream inputStream = new FileInputStream(new File(nomeCompletoArquivo));
        Workbook workbook = new HSSFWorkbook(inputStream);
        List<ExcelOrcamentoItem> dados = getItensBlocosAutoCad(workbook);
        inputStream.close();
        return dados;
        
    }
    
    public List<ExcelOrcamentoItem> getItensBlocosAutoCadArquivoXlsx(String nomeCompletoArquivo) 
            throws FileNotFoundException, IOException {
        
        FileInputStream inputStream = new FileInputStream(new File(nomeCompletoArquivo));
        Workbook workbook = new XSSFWorkbook(inputStream);
        List<ExcelOrcamentoItem> dados = getItensBlocosAutoCad(workbook);
        inputStream.close();
        return dados;
        
    }
    
    private List<ExcelOrcamentoItem> getItensBlocosAutoCad(Workbook workbook) 
            throws FileNotFoundException, IOException {
        
        Sheet firstSheet = workbook.getSheetAt(0);
        Iterator<Row> iterator = firstSheet.iterator();
        List<ExcelOrcamentoItem> itensExcel = new LinkedList<>();
        int linha = 1;
        while (iterator.hasNext()) {
            Row row = iterator.next();
            if (linha > 1) {
                ExcelOrcamentoItem itemExcel = new ExcelOrcamentoItem();
                itemExcel.setNomeAmbiente(row.getCell(0) == null ? "" : row.getCell(0).getStringCellValue());
                itemExcel.setNomeAgrupamento(row.getCell(1) == null ? "" : row.getCell(1).getStringCellValue());
                itemExcel.setCodItem(row.getCell(2) == null ? "" : row.getCell(2).getStringCellValue());
                String[] grades = (row.getCell(3) == null ? "" : row.getCell(3).getStringCellValue()).split("_");
                itemExcel.setCodGrade1(grades.length >= 1 ? grades[0] : "");
                itemExcel.setCodGrade2(grades.length >= 2 ? grades[1] : "");
                itemExcel.setCodGrade3(grades.length >= 3 ? grades[2] : "");
                itemExcel.setCodGrade4(grades.length >= 4 ? grades[3] : "");
                itemExcel.setCodGrade5(grades.length >= 5 ? grades[4] : "");
                itemExcel.setQtdItem(row.getCell(4) == null ? null : new BigDecimal(String.valueOf(row.getCell(4).getNumericCellValue())));
                itensExcel.add(itemExcel);
            }
            linha++;
        }
        return itensExcel;
        
    }
    
}
