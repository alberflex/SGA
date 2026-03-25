/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import br.com.alberflex.model.dao.ItemDAO;
import br.com.alberflex.model.dto.Item;
import java.util.LinkedList;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/**
 *
 * @author fveloso
 */
public class APIItemTree extends JLabel {

    private String texto;
    private String icone;
    private boolean destaque;
    private String componente;
    private Double qtde;
    public static int SitPendente = 0;
    public static int SitRevisado = 1;
    public static int SitAlerta = 2;
    private int situacao;
    private List textoSituacao;

    public APIItemTree(String texto, boolean destaque, String componente, Double qtde) {
        this.texto = texto;
        this.icone = icone;
        this.destaque = destaque;
        this.componente = componente;
        this.qtde = qtde;
        this.situacao = SitPendente;
        this.textoSituacao = new LinkedList();
        atualizarSituacao();
    }

    public Double getQtde() {
        return qtde;
    }

    public int getSituacao() {
        return situacao;
    }

    public void setSituacao(int situacao) {
        this.situacao = situacao;
        atualizarSituacao();
    }

    public void setQtde(Double qtde) {
        this.qtde = qtde;
    }

    public String getComponente() {
        return componente;
    }

    public void setComponente(String componente) {
        this.componente = componente;
    }

    public boolean isDestaque() {
        return destaque;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public ImageIcon getIcone() {
        ImageIcon arquivo = null;
        if (situacao == SitAlerta) {
            arquivo = new ImageIcon(getClass().getResource("/Objects/icon_alert.gif"));
        }
        if (situacao == SitRevisado) {
            arquivo = new ImageIcon(getClass().getResource("/Objects/icon_accept.gif"));
        }
        return arquivo;
    }

    public List getTextoSituacao() {
        return textoSituacao;
    }

    public void setTextoSituacao(List textoSituacao) {
        this.textoSituacao = textoSituacao;
    }

    public void addTextoSituacao(String textoSituacao) {
        this.textoSituacao.add(textoSituacao);
    }

    private void atualizarSituacao() {
        int sit = SitPendente;
        Item item = new Item();
        ItemDAO itemDAO = new ItemDAO();
        item = itemDAO.getItem(sysVariaveis.getCodEmpresa(), componente);
        //limpa textos de avisos
        textoSituacao.clear();
        
        if (item == null) {
            sit = SitAlerta;
            addTextoSituacao("Item não encontrado na consulta");
        } else {
            //Verifica se o item está ativo
            if (!item.getIesSituacao().equals("A")) {
                sit = SitAlerta;
                addTextoSituacao("Item Inativo");
            } else {
                // item revisado
                if (item.isRevisado()) {
                    sit = SitRevisado;
                } else {
                    //****************************************
                    //Verifica se o item controla estoque e está com local
                    if (item.getIesCtrEstoque().equals("N") || item.getCodLocalEstoque() == null) {
                        sit = SitAlerta;
                        addTextoSituacao("Item sem controle de estoque ou sem local informado.");
                    }
                    
                    //Item produzido com apontamento automático
                    if ( item.getIesTipItem().equals("P") && item.isApontAutomatico() ) {
                        sit = SitAlerta;
                        addTextoSituacao("Item produzido com apontamento automático.");
                    }
                    
                    //Item sem SOFRE BAIXA
                    if ( !item.isIesSofreBaixa() ) {
                        sit = SitAlerta;
                        addTextoSituacao("Item com sofre baixa desabilitado.");
                    }
                    
                }
            }
        }
        situacao = sit;
    }
}
