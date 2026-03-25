package br.com.alberflex.model.dto;

/* @author gustavo.maia */

public class AlbPessoalDTO {

    private int chapa;
    private String nomeFuncionario;

    public AlbPessoalDTO(int chapa, String nomeFuncionario) {
        this.chapa = chapa;
        this.nomeFuncionario = nomeFuncionario;
    }

    public int getChapa() {
        return chapa;
    }

    public void setChapa(int chapa) {
        this.chapa = chapa;
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }
}
