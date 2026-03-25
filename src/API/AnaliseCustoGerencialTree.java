/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import br.com.alberflex.model.dao.AnaliseCustoGerencialDAO;
import br.com.alberflex.model.dto.AnaliseCustoGerencial;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.LinkedList;
import java.util.List;
import javax.swing.tree.DefaultMutableTreeNode;

/**
 *
 * @author ddalalibera
 */
public class AnaliseCustoGerencialTree extends DefaultMutableTreeNode {

    AnaliseCustoGerencialDAO dao = new AnaliseCustoGerencialDAO();
    private AnaliseCustoGerencial objeto;

    public AnaliseCustoGerencialTree(BigDecimal qtde, String coditem, String codEmpresa, BigDecimal vr_final, String link_pai) {

        DecimalFormat formato = new DecimalFormat("0000.000000");
        objeto = new AnaliseCustoGerencial();
        try {
            objeto.setLinkPai(link_pai);
            objeto.setCodItemCompon(coditem);
            objeto.setCodItem("nao definido");
            objeto.setVr_final(vr_final);
            objeto.setQtdNecessaria(qtde);
            this.userObject = objeto;

            List<AnaliseCustoGerencial> lista = new LinkedList<AnaliseCustoGerencial>();
            lista = dao.selectEstrutura_path(link_pai + "_" + coditem);

            for (AnaliseCustoGerencial analise : lista) {
                AnaliseCustoGerencial dto = analise;

                if (!(dao.IES_TIP_ITEM(dto.getCodItemCompon())).equals("C")) {
                    this.allowsChildren = true;
                    this.add(new AnaliseCustoGerencialTree(dto.getQtdNecessaria(), dto.getCodItemCompon(), codEmpresa, dto.getVr_final(), dto.getLinkPai()));
                } else {
                    this.add(new DefaultMutableTreeNode("[" + formato.format(dto.getQtdNecessaria()) + "]  " + dto.getCodItemCompon() + " _R$" + lpad(dto.getVr_final().setScale(2, BigDecimal.ROUND_UP).toString(), 6, " ") + " - " + dto.getDescItem()));
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public AnaliseCustoGerencialTree(AnaliseCustoGerencial itemAnalise, int tipo) {
        DecimalFormat formato = new DecimalFormat("0000.000000");
        objeto = new AnaliseCustoGerencial();
        try {
            objeto.setLinkPai(itemAnalise.getLinkPai());
            objeto.setCodItemCompon(itemAnalise.getCodItemCompon());
            objeto.setCodItem(itemAnalise.getCodItem());
            objeto.setVr_final(itemAnalise.getVr_final());
            objeto.setVr_total(itemAnalise.getVr_total());
            objeto.setQtdNecessaria(itemAnalise.getQtdNecessaria());
            this.userObject = objeto;
            if (tipo != 2) {
                List<AnaliseCustoGerencial> lista = new LinkedList<AnaliseCustoGerencial>();
                lista = dao.selectEstrutura_path(itemAnalise.getLinkPai() + "_" + itemAnalise.getCodItemCompon());

                for (AnaliseCustoGerencial analise : lista) {
                    AnaliseCustoGerencial dto = analise;

                    if (!(dao.IES_TIP_ITEM(dto.getCodItemCompon())).equals("C")) {
                        this.allowsChildren = true;
                        this.add(new AnaliseCustoGerencialTree(dto.getQtdNecessaria(), dto.getCodItemCompon(), sysVariaveis.getCodEmpresa(), dto.getVr_final(), dto.getLinkPai()));
                    } else {
                        this.add(new DefaultMutableTreeNode("[" + formato.format(dto.getQtdNecessaria()) + "]  " + dto.getCodItemCompon() + " _R$" + lpad(dto.getVr_final().setScale(2, BigDecimal.ROUND_UP).toString(), 6, " ") + " - " + dto.getDescItem()));
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public AnaliseCustoGerencial getObjeto() {
        return objeto;
    }

    private String lpad(String valueToPad, int size, String filler) {
        while (valueToPad.length() < size) {
            valueToPad = filler + valueToPad;
        }
        return valueToPad;
    }
}
