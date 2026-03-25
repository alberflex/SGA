package br.com.alberflex.model.dao;

import br.com.alberflex.model.dto.CsvOrcamentoItem;
import com.opencsv.bean.ColumnPositionMappingStrategy;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

/**
 * Persistência em arquivo Excel, referente à classe CsvOrcamentoItem.
 * @author Israel Murat Corrêa
 * @since 18/02/2021
 */
public class CsvOrcamentoItemDAO {
    
    private final static String[] COLUMNS = new String[] { 
        "COD_ITEM","COD_GRADE_1","COD_GRADE_2","COD_GRADE_3","COD_GRADE_4","COD_GRADE_5",
        "QTD_PECAS_SOLIC","PRE_UNIT","NOM_AMBIENTE","NOM_AGRUP","IMG_AGRUP","QTD_AGRUP","DEN_TEXTO_1",
        "DEN_TEXTO_2","DEN_TEXTO_3","DEN_TEXTO_4","DEN_TEXTO_5"
    };
 
    public List<CsvOrcamentoItem> importarItens(String nomeCompletoArquivo) throws IOException {
        Reader reader = Files.newBufferedReader(Paths.get(nomeCompletoArquivo));
        ColumnPositionMappingStrategy strategy = new ColumnPositionMappingStrategy();
        strategy.setType(CsvOrcamentoItem.class);
        strategy.setColumnMapping(COLUMNS);
        CsvToBean<CsvOrcamentoItem> csvToBean = new CsvToBeanBuilder<CsvOrcamentoItem>(reader)
                .withType(CsvOrcamentoItem.class)
                .withMappingStrategy(strategy)
                .withSeparator(';')
                .withSkipLines(1)
                .build();
        
        return csvToBean.parse();
    }
    
}
