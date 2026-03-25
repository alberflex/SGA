package br.com.alberflex.model.enumeracao;

/**
 * @author Israel Murat Corrêa
 * @since 17/02/2021
 */
public enum TiposDeArquivo {
    
    TEXTO_WINDOWS("txt"),
    CSV("csv"),
    EXCEL_97("xls"),
    EXCEL_2007("xlsx");

    private final String extensao;

    private TiposDeArquivo(String extensao) {
        this.extensao = extensao;
    }

    public String getExtensao() {
        return extensao;
    }
    
}

