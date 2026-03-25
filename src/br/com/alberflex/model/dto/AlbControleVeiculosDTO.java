package br.com.alberflex.model.dto;

/* @author gustavo.maia */
public class AlbControleVeiculosDTO {

    private int id;
    private String placa;
    private String destino;
    private String dataSolicitacao;
    private String horarioSaida;
    private Double kmInicialVeiculo;
    private String dataChegada;
    private String horarioChegada;
    private Double kmFinalVeiculo;
    private String nomeResponsavelLiberacao;
    private String nomeResponsavelVeiculo;
    private String localizacao;
    private String caminhoImagem;
    private String nomeResponsavelRetornoMotorista;
    private String nomeResponsavelFinalizacaoRegistro;

    public AlbControleVeiculosDTO(int id, String placa, String destino, String dataSolicitacao, String horarioSaida, Double kmInicialVeiculo, String dataChegada, String horarioChegada, Double kmFinalVeiculo, String nomeResponsavelLiberacao, String nomeResponsavelVeiculo, String localizacao, String nomeResponsavelRetornoMotorista, String nomeResponsavelFinalizacaoRegistro) {
        this.id = id;
        this.placa = placa;
        this.destino = destino;
        this.dataSolicitacao = dataSolicitacao;
        this.horarioSaida = horarioSaida;
        this.kmInicialVeiculo = kmInicialVeiculo;
        this.dataChegada = dataChegada;
        this.horarioChegada = horarioChegada;
        this.kmFinalVeiculo = kmFinalVeiculo;
        this.nomeResponsavelLiberacao = nomeResponsavelLiberacao;
        this.nomeResponsavelVeiculo = nomeResponsavelVeiculo;
        this.localizacao = localizacao;
        this.nomeResponsavelRetornoMotorista = nomeResponsavelRetornoMotorista;
        this.nomeResponsavelFinalizacaoRegistro = nomeResponsavelFinalizacaoRegistro;
    }

    public String getNomeResponsavelRetornoMotorista() {
        return nomeResponsavelRetornoMotorista;
    }

    public void setNomeResponsavelRetornoMotorista(String nomeResponsavelRetornoMotorista) {
        this.nomeResponsavelRetornoMotorista = nomeResponsavelRetornoMotorista;
    }

    public String getNomeResponsavelFinalizacaoRegistro() {
        return nomeResponsavelFinalizacaoRegistro;
    }

    public void setNomeResponsavelFinalizacaoRegistro(String nomeResponsavelFinalizacaoRegistro) {
        this.nomeResponsavelFinalizacaoRegistro = nomeResponsavelFinalizacaoRegistro;
    }

    public String getCaminhoImagem() {
        return caminhoImagem;
    }

    public void setCaminhoImagem(String caminhoImagem) {
        this.caminhoImagem = caminhoImagem;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(String dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public String getHorarioSaida() {
        return horarioSaida;
    }

    public void setHorarioSaida(String horarioSaida) {
        this.horarioSaida = horarioSaida;
    }

    public Double getKmInicialVeiculo() {
        return kmInicialVeiculo;
    }

    public void setKmInicialVeiculo(Double kmInicialVeiculo) {
        this.kmInicialVeiculo = kmInicialVeiculo;
    }

    public String getDataChegada() {
        return dataChegada;
    }

    public void setDataChegada(String dataChegada) {
        this.dataChegada = dataChegada;
    }

    public String getHorarioChegada() {
        return horarioChegada;
    }

    public void setHorarioChegada(String horarioChegada) {
        this.horarioChegada = horarioChegada;
    }

    public Double getKmFinalVeiculo() {
        return kmFinalVeiculo;
    }

    public void setKmFinalVeiculo(Double kmFinalVeiculo) {
        this.kmFinalVeiculo = kmFinalVeiculo;
    }

    public String getNomeResponsavelLiberacao() {
        return nomeResponsavelLiberacao;
    }

    public void setNomeResponsavelLiberacao(String nomeResponsavelLiberacao) {
        this.nomeResponsavelLiberacao = nomeResponsavelLiberacao;
    }

    public String getNomeResponsavelVeiculo() {
        return nomeResponsavelVeiculo;
    }

    public void setNomeResponsavelVeiculo(String nomeResponsavelVeiculo) {
        this.nomeResponsavelVeiculo = nomeResponsavelVeiculo;
    }

}
