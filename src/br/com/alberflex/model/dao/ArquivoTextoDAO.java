package br.com.alberflex.model.dao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Persistências em arquivos de texto.
 * @author Israel Murat Corrêa
 * @since 12/02/2021
 */
public class ArquivoTextoDAO {
    
    public List<String> getListaDadosPorLinha(String nomeCompletoArquivo) throws IOException {
        Path path = Paths.get(nomeCompletoArquivo);
        return Files.readAllLines(path);
    }
    
}
