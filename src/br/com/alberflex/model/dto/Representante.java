package br.com.alberflex.model.dto;

/**
 * Referencia a entidade de Representante -> tabela LOGIX.REPRESENTANTE
 * @author cmestre
 */
public class Representante {

    private int codRepres;
    private String razSocial;
    private String email;
    private String emailSecund;
    private String nomGuerra;
    private String nivelRepres;

    public Representante() {
    }

    public Representante(int codRepres) {
        this.codRepres = codRepres;
    }

    public String getNomGuerra() {
        return nomGuerra;
    }

    public void setNomGuerra(String nomGuerra) {
        this.nomGuerra = nomGuerra;
    }

    public int getCodRepres() {
        return codRepres;
    }

    public void setCodRepres(int codRepres) {
        this.codRepres = codRepres;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmailSecund() {
        return emailSecund;
    }

    public void setEmailSecund(String emailSecund) {
        this.emailSecund = emailSecund;
    }

    public String getRazSocial() {
        return razSocial;
    }

    public void setRazSocial(String razSocial) {
        this.razSocial = razSocial;
    }

    public String getNivelRepres() {
        return nivelRepres;
    }

    public void setNivelRepres(String nivelRepres) {
        this.nivelRepres = nivelRepres;
    }

}
