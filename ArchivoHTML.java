package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

/**
 * @author Usuario iTC
 */
@Entity
public class ArchivoHTML extends Documento {

    @Basic
    private String etiquetasSemanticas;
    @Basic
    private String nivelAccesibilidad;
    @Basic
    private String cantidadEtiquetas;
    @Basic
    private String lenguajeHTML;
    @OneToOne
    private ConversorFormato conversorFormato;
    @ManyToOne
    private ValidadorAccesibilidad validadorAccesibilidad;

    public String getEtiquetasSemanticas() {
        return etiquetasSemanticas;
    }

    public void setEtiquetasSemanticas(String etiquetasSemanticas) {
        this.etiquetasSemanticas = etiquetasSemanticas;
    }

    public String getNivelAccesibilidad() {
        return nivelAccesibilidad;
    }

    public void setNivelAccesibilidad(String nivelAccesibilidad) {
        this.nivelAccesibilidad = nivelAccesibilidad;
    }

    public String getCantidadEtiquetas() {
        return cantidadEtiquetas;
    }

    public void setCantidadEtiquetas(String cantidadEtiquetas) {
        this.cantidadEtiquetas = cantidadEtiquetas;
    }

    public String getLenguajeHTML() {
        return lenguajeHTML;
    }

    public void setLenguajeHTML(String lenguajeHTML) {
        this.lenguajeHTML = lenguajeHTML;
    }

    public ConversorFormato getConversorFormato() {
        return conversorFormato;
    }

    public void setConversorFormato(ConversorFormato conversorFormato) {
        this.conversorFormato = conversorFormato;
    }

    public ValidadorAccesibilidad getValidadorAccesibilidad() {
        return validadorAccesibilidad;
    }

    public void setValidadorAccesibilidad(ValidadorAccesibilidad validadorAccesibilidad) {
        this.validadorAccesibilidad = validadorAccesibilidad;
    }

}