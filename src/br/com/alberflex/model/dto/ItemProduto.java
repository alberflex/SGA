package br.com.alberflex.model.dto;

import API.sysVariaveis;
import java.util.List;
import java.util.Objects;

/**
 * @author Israel Murat Corrêa
 * @since  10/09/2020
 * Referência aos itens finais (produto)
 */
public class ItemProduto extends Item implements Comparable<ItemProduto>{
    
    protected AlbGrade grade1;
    protected AlbGrade grade2;
    protected AlbGrade grade3;
    protected AlbGrade grade4;
    protected AlbGrade grade5;
    protected String descricaoCompleta;
    protected List<AlbGrade> opcoesGrade1;
    protected List<AlbGrade> opcoesGrade2;
    protected List<AlbGrade> opcoesGrade3;
    protected List<AlbGrade> opcoesGrade4;
    protected List<AlbGrade> opcoesGrade5;
    protected boolean validaGrade1;
    protected boolean validaGrade2;
    protected boolean validaGrade3;
    protected boolean validaGrade4;
    protected boolean validaGrade5;
    
    public ItemProduto() {
    }

    public ItemProduto(Empresa empresa, String codItem, AlbGrade grade1, AlbGrade grade2, 
            AlbGrade grade3, AlbGrade grade4, AlbGrade grade5) {
        
        super(empresa, codItem);
        this.grade1 = grade1;
        this.grade2 = grade2;
        this.grade3 = grade3;
        this.grade4 = grade4;
        this.grade5 = grade5;
        
    }

    @Override
    public int compareTo(ItemProduto itemProd) {
        return this.getProduto().compareTo(itemProd.getProduto());
    }

    public AlbGrade getGrade1() {
        return grade1;
    }

    public void setGrade1(AlbGrade grade1) {
        this.grade1 = grade1;
    }

    public AlbGrade getGrade2() {
        return grade2;
    }

    public void setGrade2(AlbGrade grade2) {
        this.grade2 = grade2;
    }

    public AlbGrade getGrade3() {
        return grade3;
    }

    public void setGrade3(AlbGrade grade3) {
        this.grade3 = grade3;
    }

    public AlbGrade getGrade4() {
        return grade4;
    }

    public void setGrade4(AlbGrade grade4) {
        this.grade4 = grade4;
    }

    public AlbGrade getGrade5() {
        return grade5;
    }

    public void setGrade5(AlbGrade grade5) {
        this.grade5 = grade5;
    }
    
    public String getDescricaoCompleta() {
        return descricaoCompleta;
    }

    public void setDescricaoCompleta(String descricaoCompleta) {
        this.descricaoCompleta = descricaoCompleta;
    }

    public List<AlbGrade> getOpcoesGrade1() {
        return opcoesGrade1;
    }

    public void setOpcoesGrade1(List<AlbGrade> opcoesGrade1) {
        this.opcoesGrade1 = opcoesGrade1;
    }

    public List<AlbGrade> getOpcoesGrade2() {
        return opcoesGrade2;
    }

    public void setOpcoesGrade2(List<AlbGrade> opcoesGrade2) {
        this.opcoesGrade2 = opcoesGrade2;
    }

    public List<AlbGrade> getOpcoesGrade3() {
        return opcoesGrade3;
    }

    public void setOpcoesGrade3(List<AlbGrade> opcoesGrade3) {
        this.opcoesGrade3 = opcoesGrade3;
    }

    public List<AlbGrade> getOpcoesGrade4() {
        return opcoesGrade4;
    }

    public void setOpcoesGrade4(List<AlbGrade> opcoesGrade4) {
        this.opcoesGrade4 = opcoesGrade4;
    }

    public List<AlbGrade> getOpcoesGrade5() {
        return opcoesGrade5;
    }

    public void setOpcoesGrade5(List<AlbGrade> opcoesGrade5) {
        this.opcoesGrade5 = opcoesGrade5;
    }

    public boolean isValidaGrade1() {
        return validaGrade1;
    }

    public void setValidaGrade1(boolean validaGrade1) {
        this.validaGrade1 = validaGrade1;
    }

    public boolean isValidaGrade2() {
        return validaGrade2;
    }

    public void setValidaGrade2(boolean validaGrade2) {
        this.validaGrade2 = validaGrade2;
    }

    public boolean isValidaGrade3() {
        return validaGrade3;
    }

    public void setValidaGrade3(boolean validaGrade3) {
        this.validaGrade3 = validaGrade3;
    }

    public boolean isValidaGrade4() {
        return validaGrade4;
    }

    public void setValidaGrade4(boolean validaGrade4) {
        this.validaGrade4 = validaGrade4;
    }

    public boolean isValidaGrade5() {
        return validaGrade5;
    }

    public void setValidaGrade5(boolean validaGrade5) {
        this.validaGrade5 = validaGrade5;
    }
    
    /**
     * @return Cód. Produto, sendo Cód. Fixo + Grades, separadas por "_" 
     */
    public String getProduto() {
        String produto = "";
        if (this.codItem != null && !this.codItem.trim().isEmpty()) {
            produto = this.codItem;
            if (this.grade1 != null && this.grade1.getCodGrade() != null && !this.grade1.getCodGrade().trim().isEmpty()) {
                produto += "_" + this.grade1.getCodGrade();
            }
            if (this.grade2 != null && this.grade2.getCodGrade() != null && !this.grade2.getCodGrade().trim().isEmpty()) {
                produto += "_" + this.grade2.getCodGrade();
            }
            if (this.grade3 != null && this.grade3.getCodGrade() != null && !this.grade3.getCodGrade().trim().isEmpty()) {
                produto += "_" + this.grade3.getCodGrade();
            }
            if (this.grade4 != null && this.grade4.getCodGrade() != null && !this.grade4.getCodGrade().trim().isEmpty()) {
                produto += "_" + this.grade4.getCodGrade();
            }
            if (this.grade5 != null && this.grade5.getCodGrade() != null && !this.grade5.getCodGrade().trim().isEmpty()) {
                produto += "_" + this.grade5.getCodGrade();
            }
        }
        return produto;
    }
    
    /**
     * @param produto - informar produto, separando as grades por "_", ex.: M4GTR1_1406_R30D_CP_25B70_06 
     */
    public void setProduto(String produto) {
        if (produto != null && !produto.trim().isEmpty()) {
            String[] separaGrades = produto.trim().split("_");
            this.codItem = separaGrades[0];
            if (separaGrades.length > 1) {
                this.setGrade1(new AlbGrade(new Empresa(sysVariaveis.getCodEmpresa()), separaGrades[1]));
            }
            if (separaGrades.length > 2) {
                this.setGrade2(new AlbGrade(new Empresa(sysVariaveis.getCodEmpresa()), separaGrades[2]));
            }
            if (separaGrades.length > 3) {
                this.setGrade3(new AlbGrade(new Empresa(sysVariaveis.getCodEmpresa()), separaGrades[3]));
            }
            if (separaGrades.length > 4) {
                this.setGrade4(new AlbGrade(new Empresa(sysVariaveis.getCodEmpresa()), separaGrades[4]));
            }
            if (separaGrades.length > 5) {
                this.setGrade5(new AlbGrade(new Empresa(sysVariaveis.getCodEmpresa()), separaGrades[5]));
            }
        }
    }
    
    public void resetarOpcoesGrade() {
        opcoesGrade1 = null;
        opcoesGrade2 = null;
        opcoesGrade3 = null;
        opcoesGrade4 = null;
        opcoesGrade5 = null;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 37 * hash + Objects.hashCode(this.grade1);
        hash = 37 * hash + Objects.hashCode(this.grade2);
        hash = 37 * hash + Objects.hashCode(this.grade3);
        hash = 37 * hash + Objects.hashCode(this.grade4);
        hash = 37 * hash + Objects.hashCode(this.grade5);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ItemProduto other = (ItemProduto) obj;
        if (!Objects.equals(this.grade1, other.grade1)) {
            return false;
        }
        if (!Objects.equals(this.grade2, other.grade2)) {
            return false;
        }
        if (!Objects.equals(this.grade3, other.grade3)) {
            return false;
        }
        if (!Objects.equals(this.grade4, other.grade4)) {
            return false;
        }
        if (!Objects.equals(this.grade5, other.grade5)) {
            return false;
        }
        return true;
    }
    
    
    
}
