package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.Embeddable;

/**
 * @author Usuario iTC
 */
@Embeddable
public class Herramienta {

    @Basic
    private String EPUBCHECK;
    @Basic
    private String WAVE;

    public String getEPUBCHECK() {
        return EPUBCHECK;
    }

    public void setEPUBCHECK(String EPUBCHECK) {
        this.EPUBCHECK = EPUBCHECK;
    }

    public String getWAVE() {
        return WAVE;
    }

    public void setWAVE(String WAVE) {
        this.WAVE = WAVE;
    }

}