package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Usuario iTC
 */
@Entity
public class ArchivoEPUB extends Documento {

    @Basic
    private String metadatosAccesibilidad;
    @Basic
    private String esquemaValidacion;
    @Basic
    private String incluyeNavegacion;
    @Basic
    private String recursosIncluidos;
    @OneToOne
    private ConversorFormato conversorFormato;
    @OneToMany
    private List<ValidadorAccesibilidad> validadorAccesibilidads;

    public String getMetadatosAccesibilidad() {
        return metadatosAccesibilidad;
    }

    public void setMetadatosAccesibilidad(String metadatosAccesibilidad) {
        this.metadatosAccesibilidad = metadatosAccesibilidad;
    }

    public String getEsquemaValidacion() {
        return esquemaValidacion;
    }

    public void setEsquemaValidacion(String esquemaValidacion) {
        this.esquemaValidacion = esquemaValidacion;
    }

    public String getIncluyeNavegacion() {
        return incluyeNavegacion;
    }

    public void setIncluyeNavegacion(String incluyeNavegacion) {
        this.incluyeNavegacion = incluyeNavegacion;
    }

    public String getRecursosIncluidos() {
        return recursosIncluidos;
    }

    public void setRecursosIncluidos(String recursosIncluidos) {
        this.recursosIncluidos = recursosIncluidos;
    }

    public ConversorFormato getConversorFormato() {
        return conversorFormato;
    }

    public void setConversorFormato(ConversorFormato conversorFormato) {
        this.conversorFormato = conversorFormato;
    }

    public List<ValidadorAccesibilidad> getValidadorAccesibilidads() {
        if (validadorAccesibilidads == null) {
            validadorAccesibilidads = new ArrayList<>();
        }
        return validadorAccesibilidads;
    }

    public void setValidadorAccesibilidads(List<ValidadorAccesibilidad> validadorAccesibilidads) {
        this.validadorAccesibilidads = validadorAccesibilidads;
    }

    public void addValidadorAccesibilidad(ValidadorAccesibilidad validadorAccesibilidad) {
        getValidadorAccesibilidads().add(validadorAccesibilidad);
    }

    public void removeValidadorAccesibilidad(ValidadorAccesibilidad validadorAccesibilidad) {
        getValidadorAccesibilidads().remove(validadorAccesibilidad);
    }

}