package br.com.alberflex.model.dto;

import java.util.Collections;
import java.util.List;

/**
 * @author Israel Murat Corrêa
 * @since  05/10/2020
 * Referência à tabela FVLECOM.LEC_AMBIENTE
 */
public class Ambiente implements Comparable<Ambiente>{
    
    protected String codEmpresa;
    protected long codAmbiente;
    protected String nomeAmbiente;
    protected List<OrcamentoItem> itensAmbienteOrc;
    protected List<Agrupamento> agrupamentos;

    public Ambiente() {}

    public Ambiente(String codEmpresa, long codAmbiente) {
        this.codEmpresa = codEmpresa;
        this.codAmbiente = codAmbiente;
    }

    public Ambiente(String codEmpresa, String nomeAmbiente) {
        this.codEmpresa = codEmpresa;
        this.nomeAmbiente = nomeAmbiente;
    }

    @Override
    public int compareTo(Ambiente a) {
        Collections.sort(agrupamentos);
        return this.nomeAmbiente.compareTo(a.nomeAmbiente);
    }

    public String getCodEmpresa() {
        return codEmpresa;
    }

    public void setCodEmpresa(String codEmpresa) {
        this.codEmpresa = codEmpresa;
    }

    public long getCodAmbiente() {
        return codAmbiente;
    }

    public void setCodAmbiente(long codAmbiente) {
        this.codAmbiente = codAmbiente;
    }

    public String getNomeAmbiente() {
        return nomeAmbiente;
    }

    public void setNomeAmbiente(String nomeAmbiente) {
        this.nomeAmbiente = nomeAmbiente;
    }

    public List<OrcamentoItem> getItensAmbienteOrc() {
        return itensAmbienteOrc;
    }

    public void setItensAmbienteOrc(List<OrcamentoItem> itensAmbienteOrc) {
        this.itensAmbienteOrc = itensAmbienteOrc;
    }

    public List<Agrupamento> getAgrupamentos() {
        return agrupamentos;
    }

    public void setAgrupamentos(List<Agrupamento> agrupamentos) {
        this.agrupamentos = agrupamentos;
    }
    
}
