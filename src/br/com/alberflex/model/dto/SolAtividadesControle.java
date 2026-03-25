package br.com.alberflex.model.dto;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;
import util.Data;

public class SolAtividadesControle {
    
    private Timestamp dataHoraIni;
    private Timestamp dataHoraAtu;
    private Timestamp dataHoraFim;
    private String descricao;
    private String codUsuario;

    public Timestamp getDataHoraIni() {
        return dataHoraIni;
    }

    public void setDataHoraIni(Timestamp dataHoraIni) {
        this.dataHoraIni = dataHoraIni;
    }

    public Timestamp getDataHoraAtu() {
        return dataHoraAtu;
    }

    public void setDataHoraAtu(Timestamp dataHoraAtu) {
        this.dataHoraAtu = dataHoraAtu;
    }

    public Timestamp getDataHoraFim() {
        return dataHoraFim;
    }

    public void setDataHoraFim(Timestamp dataHoraFim) {
        this.dataHoraFim = dataHoraFim;
    }

    public long getTempo() {
        long minutos;
        if ( dataHoraFim == null ) {
            minutos = System.currentTimeMillis() - dataHoraIni.getTime();
        } else {
            minutos = dataHoraFim.getTime() - dataHoraIni.getTime();
        }
        return minutos;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCodUsuario() {
        return codUsuario;
    }

    public void setCodUsuario(String codUsuario) {
        this.codUsuario = codUsuario;
    }
    
    
    
}
