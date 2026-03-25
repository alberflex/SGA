package br.com.alberflex.model.bo;

import br.com.alberflex.model.dao.EstrutGradeDAO;
import br.com.alberflex.dba.DataBase;
import br.com.alberflex.model.dto.EstrutGrade;
import br.com.alberflex.model.dto.ItemProduto;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author icorrea
 * @since 28/01/2020
 * @version 1.0
 */
public class EstrutGradeBO {

    private String erros = "";
    private final Connection con = DataBase.getConexao();
    private final EstrutGradeDAO daoEstrutGrade = new EstrutGradeDAO();
    private EstrutGrade estrutGrade;
    
    public boolean cadastrarEstruturaItem() {
        try {
            if (daoEstrutGrade.inserirEstrutGrade(con, estrutGrade)) {
                erros += " - Erro ao inserir na tabela ESTRUT_GRADE!\n";
            }
        } catch (SQLException ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(EstrutGradeBO.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Throwable ex) {
            erros += " - " + ex.getMessage() + "\n";
            Logger.getLogger(EstrutGradeBO.class.getName()).log(Level.SEVERE, null, ex);
        }
        boolean cadastrado = (erros.trim().isEmpty());
        return cadastrado;
    }
    
    /**
     * @param qtdNecessaria
     * @param itemProd
     * @return - Retorna lista com a estrutura do item com as quantidades calculadas no nível.
     * @throws java.io.IOException
     * @throws java.sql.SQLException
     * @throws java.lang.ClassNotFoundException
     */
    public List<EstrutGrade> explodirEstruturaPorQtdProduto(BigDecimal qtdNecessaria, ItemProduto itemProd) 
            throws IOException, SQLException, ClassNotFoundException {
        List<EstrutGrade> listaEstrutura = new LinkedList<>();
        try {
            // Busca estrutura do item.
            listaEstrutura = daoEstrutGrade.getEstruturaCompleta(itemProd.getCodItem(),
                        itemProd.getGrade1().getCodGrade(), itemProd.getGrade2().getCodGrade(),
                        itemProd.getGrade3().getCodGrade(), itemProd.getGrade4().getCodGrade(),
                        itemProd.getGrade5().getCodGrade(), itemProd.getEmpresa().getCodEmpresa());
            Map<Integer, BigDecimal> quantidades = new HashMap<>();
            // Armazena a qtd. do item na posição 0.
            quantidades.put(0, qtdNecessaria);
            // Percorre o list.
            listaEstrutura.forEach((e) -> {
                BigDecimal qtdNeces = e.getQtdNecessaria();
                // Armazena a quantidade de acordo com o nível.
                quantidades.put(e.getNivelEstrutura(), qtdNeces);
                // Percorre os níveis para encontrar a quantidade do nível acima.
                for (int i = 0; i < e.getNivelEstrutura(); i++) {
                    // Multiplica a quantidade do componente pela quantidade do nível acima.
                    qtdNeces = qtdNeces.multiply((BigDecimal) quantidades.get(i));
                }
                // Armazena a quantidade calculada no objeto.
                e.setQtdNecessaria(qtdNeces);
            });
        } catch (IOException | SQLException | ClassNotFoundException ex) {
            Logger.getLogger(EstrutGradeBO.class.getName()).log(Level.SEVERE, null, ex);
            throw ex;
        }
        return listaEstrutura;
    }

    public void setEstrutGrade(EstrutGrade estrutGrade) {
        this.estrutGrade = estrutGrade;
    }

    public String getErros() {
        return erros;
    }
    
}
