/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import br.com.alberflex.model.dao.EngenhariaDeProdutoDAO;
import br.com.alberflex.model.dto.EngenhariaProduto;
import java.awt.Component;
import java.text.DecimalFormat;
import java.util.LinkedList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeCellRenderer;

/**
 *
 * @author tsutilo
 */
public class EstrutGrade extends DefaultMutableTreeNode {

    private EngenhariaDeProdutoDAO engDAO = new EngenhariaDeProdutoDAO();
    private double qtde = 0.0;

    public EstrutGrade() {
    }

    public EstrutGrade(String qtd, String coditem, boolean destaque, String codEmpresa) {
        try {
            DecimalFormat formato = new DecimalFormat("000000.0000");
            qtde = Double.valueOf(qtd.trim());

            this.userObject = new APIItemTree("[" + formato.format(qtde) + "]  " + coditem.trim() + " - " + (engDAO.buscaItemDesc(coditem, codEmpresa))[0], destaque, coditem.trim(), qtde);

            List<EngenhariaProduto> lista = new LinkedList<EngenhariaProduto>();
            lista = engDAO.estruturaProdutos(coditem, " ", " ", " ", " ", " ", codEmpresa);

            for (EngenhariaProduto engenhariaProduto : lista) {
                EngenhariaProduto dto = engenhariaProduto;

                if (!(engDAO.buscaItemDesc(dto.getCodItemCompon(), codEmpresa)[1]).equals("C")) {
                    this.allowsChildren = true;
                    this.add(new EstrutGrade(dto.getQtdNecessaria(), dto.getCodItemCompon(), destaque, codEmpresa));
                } else {
                    qtde = Double.valueOf(dto.getQtdNecessaria());
                    this.add(new DefaultMutableTreeNode(new APIItemTree("[" + formato.format(qtde) + "]  " + dto.getCodItemCompon() + " - " + (engDAO.buscaItemDesc(dto.getCodItemCompon(), codEmpresa)[0]), destaque, dto.getCodItemCompon(), qtde)));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
