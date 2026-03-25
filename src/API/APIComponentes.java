/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package API;

import br.com.alberflex.model.dao.ItemDAO;
import br.com.alberflex.model.dto.Item;
import java.math.BigDecimal;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/**
 *
 * @author fveloso
 */
public class APIComponentes {

    private String codItemPai;
    private String acabamento;
    private String cod_grade_1;
    private String cod_grade_2;
    private String cod_grade_3;
    private String cod_grade_4;
    private String cod_grade_5;
    private String codItemCompon;
    private BigDecimal qtdNecessaria;
    private String descricao;
    private JLabel situacao;
    private String txtSituacao;

    public APIComponentes() {
    }

    public APIComponentes(String codItemPai, String cod_grade_1, String cod_grade_2, String cod_grade_3, String cod_grade_4, String cod_grade_5, String codItemCompon, String cor, BigDecimal qtdNecessaria, String descricao) {
        this.codItemPai = codItemPai;
        this.cod_grade_1 = cod_grade_1;
        this.cod_grade_2 = cod_grade_2;
        this.cod_grade_3 = cod_grade_3;
        this.cod_grade_4 = cod_grade_4;
        this.cod_grade_5 = cod_grade_5;
        this.codItemCompon = codItemCompon;
        this.qtdNecessaria = qtdNecessaria;
        this.descricao = descricao;
        this.acabamento = cor;
        situacao = new JLabel();
        atualizarSituacao();
    }

    public JLabel getSituacao() {
        return situacao;
    }

    public void atualizarSituacao() {
        Item item = (new ItemDAO()).getItem(sysVariaveis.getCodEmpresa(), codItemCompon.trim()+"."+acabamento.trim());

        txtSituacao = "";

        if (item.getIesSituacao() == null) {
                txtSituacao += "Item " + codItemCompon.trim()+"."+acabamento.trim() + " não encontrado no LOGIX.<br />";
        } else {
            if (!item.getIesSituacao().equals("A")) {
                txtSituacao += "O item não está ativo no LOGIX.<br />";
            } else {
                descricao = item.getDenItem();
            }
        }

        ImageIcon arquivo = null;
        if (txtSituacao.trim().equals("")) {
            arquivo = new ImageIcon(getClass().getResource("/Objects/icon_accept.gif"));
            situacao.setToolTipText("");
        } else {
            arquivo = new ImageIcon(getClass().getResource("/Objects/icon_alert.gif"));
            situacao.setToolTipText("<html><head><title>Ajuda</title></head><body>" + txtSituacao + "</body></html>");
        }
        situacao.setIcon(arquivo);
    }

    public String getAcabamento() {
        return acabamento;
    }

    public void setAcabamento(String acabamento) {
        this.acabamento = acabamento;
        atualizarSituacao();
    }

    public String getCodItemPai() {
        return codItemPai;
    }

    public void setCodItemPai(String codItemPai) {
        this.codItemPai = codItemPai;
    }

    public String getCod_grade_1() {
        return cod_grade_1;
    }

    public void setCod_grade_1(String cod_grade_1) {
        this.cod_grade_1 = cod_grade_1;
    }

    public String getCod_grade_2() {
        return cod_grade_2;
    }

    public void setCod_grade_2(String cod_grade_2) {
        this.cod_grade_2 = cod_grade_2;
    }

    public String getCod_grade_3() {
        return cod_grade_3;
    }

    public void setCod_grade_3(String cod_grade_3) {
        this.cod_grade_3 = cod_grade_3;
    }

    public String getCod_grade_4() {
        return cod_grade_4;
    }

    public void setCod_grade_4(String cod_grade_4) {
        this.cod_grade_4 = cod_grade_4;
    }

    public String getCod_grade_5() {
        return cod_grade_5;
    }

    public void setCod_grade_5(String cod_grade_5) {
        this.cod_grade_5 = cod_grade_5;
    }

    public String getCodItemCompon() {
        return codItemCompon;
    }

    public void setCodItemCompon(String codItemCompon) {
        this.codItemCompon = codItemCompon;
    }

    public BigDecimal getQtdNecessaria() {
        return qtdNecessaria;
    }

    public void setQtdNecessaria(BigDecimal qtdNecessaria) {
        this.qtdNecessaria = qtdNecessaria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
