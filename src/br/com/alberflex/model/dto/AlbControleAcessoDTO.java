package br.com.alberflex.model.dto;

/* @author gustavo.maia */
public class AlbControleAcessoDTO {

    private int identificador;
    private String dataEntrada;
    private String horaEntrada;
    private String dataSaida;
    private String horaSaida;
    private String nomeVisitante;
    private String CPF;
    private String empresa;
    private String placa;
    private String destino;
    private String nomeResponsavel;
    private String caminhoImagemVisitante;
    private String tipoPlaca;
    private String numeroCartao;
    private String rg;
    private String nomePorteiroEntrada;
    private String nomePorteiroSaida;

    public AlbControleAcessoDTO(
            int identificador, String dataEntrada, String horaEntrada,
            String dataSaida, String horaSaida, String nomeVisitante,
            String CPF, String empresa, String placa,
            String destino, String nomeResponsavel, String caminhoImagemVisitante,
            String tipoPlaca, String numeroCartao, String RG, String nomePorteiroEntrada, String nomePorteiroSaida) {
        this.identificador = identificador;
        this.dataEntrada = dataEntrada;
        this.horaEntrada = horaEntrada;
        this.dataSaida = dataSaida;
        this.horaSaida = horaSaida;
        this.nomeVisitante = nomeVisitante;
        this.CPF = CPF;
        this.empresa = empresa;
        this.placa = placa;
        this.destino = destino;
        this.nomeResponsavel = nomeResponsavel;
        this.caminhoImagemVisitante = caminhoImagemVisitante;
        this.tipoPlaca = tipoPlaca;
        this.numeroCartao = numeroCartao;
        this.rg = RG;
        this.nomePorteiroEntrada = nomePorteiroEntrada;
        this.nomePorteiroSaida = nomePorteiroSaida;
    }

    public String getNomePorteiroEntrada() {
        return nomePorteiroEntrada;
    }

    public void setNomePorteiroEntrada(String nomePorteiroEntrada) {
        this.nomePorteiroEntrada = nomePorteiroEntrada;
    }

    public String getNomePorteiroSaida() {
        return nomePorteiroSaida;
    }

    public void setNomePorteiroSaida(String nomePorteiroSaida) {
        this.nomePorteiroSaida = nomePorteiroSaida;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public int getIdentificador() {
        return identificador;
    }

    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    public String getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(String dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public String getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(String horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public String getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(String dataSaida) {
        this.dataSaida = dataSaida;
    }

    public String getHoraSaida() {
        return horaSaida;
    }

    public void setHoraSaida(String horaSaida) {
        this.horaSaida = horaSaida;
    }

    public String getNomeVisitante() {
        return nomeVisitante;
    }

    public void setNomeVisitante(String nomeVisitante) {
        this.nomeVisitante = nomeVisitante;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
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

    public String getNomeResponsavel() {
        return nomeResponsavel;
    }

    public void setNomeResponsavel(String nomeResponsavel) {
        this.nomeResponsavel = nomeResponsavel;
    }

    public String getCaminhoImagemVisitante() {
        return caminhoImagemVisitante;
    }

    public void setCaminhoImagemVisitante(String caminhoImagemVisitante) {
        this.caminhoImagemVisitante = caminhoImagemVisitante;
    }

    public String getTipoPlaca() {
        return tipoPlaca;
    }

    public void setTipoPlaca(String tipoPlaca) {
        this.tipoPlaca = tipoPlaca;
    }
}
