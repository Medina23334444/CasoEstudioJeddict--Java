package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.Embeddable;

/**
 * @author Usuario iTC
 */
@Embeddable
public class TipoDocumento {

    @Basic
    private String TEXTUAL;
    @Basic
    private String MIXTO;
    @Basic
    private String IMAGEN;

    public String getTEXTUAL() {
        return TEXTUAL;
    }

    public void setTEXTUAL(String TEXTUAL) {
        this.TEXTUAL = TEXTUAL;
    }

    public String getMIXTO() {
        return MIXTO;
    }

    public void setMIXTO(String MIXTO) {
        this.MIXTO = MIXTO;
    }

    public String getIMAGEN() {
        return IMAGEN;
    }

    public void setIMAGEN(String IMAGEN) {
        this.IMAGEN = IMAGEN;
    }

}