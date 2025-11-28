package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.Embeddable;

/**
 * @author Usuario iTC
 */
@Embeddable
public class EstadoDocumento {

    @Basic
    private String PENDIENTE;
    @Basic
    private String VALIDADO;
    @Basic
    private String CONVERTIDO;
    @Basic
    private String NO_CONVERTIDO;
    @Basic
    private String EN_PROCESO;

    public String getPENDIENTE() {
        return PENDIENTE;
    }

    public void setPENDIENTE(String PENDIENTE) {
        this.PENDIENTE = PENDIENTE;
    }

    public String getVALIDADO() {
        return VALIDADO;
    }

    public void setVALIDADO(String VALIDADO) {
        this.VALIDADO = VALIDADO;
    }

    public String getCONVERTIDO() {
        return CONVERTIDO;
    }

    public void setCONVERTIDO(String CONVERTIDO) {
        this.CONVERTIDO = CONVERTIDO;
    }

    public String getNO_CONVERTIDO() {
        return NO_CONVERTIDO;
    }

    public void setNO_CONVERTIDO(String NO_CONVERTIDO) {
        this.NO_CONVERTIDO = NO_CONVERTIDO;
    }

    public String getEN_PROCESO() {
        return EN_PROCESO;
    }

    public void setEN_PROCESO(String EN_PROCESO) {
        this.EN_PROCESO = EN_PROCESO;
    }

}