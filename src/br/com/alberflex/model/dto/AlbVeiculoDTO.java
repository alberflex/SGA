package br.com.alberflex.model.dto;

/* @author gustavo.maia */

public class AlbVeiculoDTO {
    private int id;
    private String placa;
    private String caminhoImagemVeiculo;
    private double KMAtualCadastrado;
    private String modelo;
    
    public AlbVeiculoDTO(int id, String placa, String caminhoImagemVeiculo, double KMAtualCadastrado, String modelo) {
        this.id = id;
        this.placa = placa;
        this.caminhoImagemVeiculo = caminhoImagemVeiculo;
        this.KMAtualCadastrado = KMAtualCadastrado;
        this.modelo = modelo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getCaminhoImagemVeiculo() {
        return caminhoImagemVeiculo;
    }

    public void setCaminhoImagemVeiculo(String caminhoImagemVeiculo) {
        this.caminhoImagemVeiculo = caminhoImagemVeiculo;
    }

    public double getKMAtualCadastrado() {
        return KMAtualCadastrado;
    }

    public void setKMAtualCadastrado(double KMAtualCadastrado) {
        this.KMAtualCadastrado = KMAtualCadastrado;
    }
    
}
