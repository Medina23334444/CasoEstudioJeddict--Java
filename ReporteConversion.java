package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

/**
 * @author Usuario iTC
 */
@Entity
public class ReporteConversion {

    @Id
    @GeneratedValue
    private Long id;
    @Basic
    private String fechaGeneracion;
    @Basic
    private String resumenErrores;
    @Basic
    private String resumenAdvertencias;
    @OneToOne
    private ConversorFormato conversorFormato;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(String fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public String getResumenErrores() {
        return resumenErrores;
    }

    public void setResumenErrores(String resumenErrores) {
        this.resumenErrores = resumenErrores;
    }

    public String getResumenAdvertencias() {
        return resumenAdvertencias;
    }

    public void setResumenAdvertencias(String resumenAdvertencias) {
        this.resumenAdvertencias = resumenAdvertencias;
    }

    public ConversorFormato getConversorFormato() {
        return conversorFormato;
    }

    public void setConversorFormato(ConversorFormato conversorFormato) {
        this.conversorFormato = conversorFormato;
    }

}