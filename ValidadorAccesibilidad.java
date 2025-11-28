package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Usuario iTC
 */
@Entity
public class ValidadorAccesibilidad {

    @Id
    @GeneratedValue
    private Long id;
    @Basic
    private String herramienta;
    @Basic
    private String tieneEtiquetas;
    @Basic
    private String fechaValidacion;
    @ElementCollection
    private List<Herramienta> herramientas;
    @OneToMany(mappedBy = "validadorAccesibilidad")
    private List<ArchivoHTML> archivoHTMLs;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHerramienta() {
        return herramienta;
    }

    public void setHerramienta(String herramienta) {
        this.herramienta = herramienta;
    }

    public String getTieneEtiquetas() {
        return tieneEtiquetas;
    }

    public void setTieneEtiquetas(String tieneEtiquetas) {
        this.tieneEtiquetas = tieneEtiquetas;
    }

    public String getFechaValidacion() {
        return fechaValidacion;
    }

    public void setFechaValidacion(String fechaValidacion) {
        this.fechaValidacion = fechaValidacion;
    }

    public List<Herramienta> getHerramientas() {
        if (herramientas == null) {
            herramientas = new ArrayList<>();
        }
        return herramientas;
    }

    public void setHerramientas(List<Herramienta> herramientas) {
        this.herramientas = herramientas;
    }

    public void addHerramienta(Herramienta herramienta) {
        getHerramientas().add(herramienta);
    }

    public void removeHerramienta(Herramienta herramienta) {
        getHerramientas().remove(herramienta);
    }

    public List<ArchivoHTML> getArchivoHTMLs() {
        if (archivoHTMLs == null) {
            archivoHTMLs = new ArrayList<>();
        }
        return archivoHTMLs;
    }

    public void setArchivoHTMLs(List<ArchivoHTML> archivoHTMLs) {
        this.archivoHTMLs = archivoHTMLs;
    }

    public void addArchivoHTML(ArchivoHTML archivoHTML) {
        getArchivoHTMLs().add(archivoHTML);
        archivoHTML.setValidadorAccesibilidad(this);
    }

    public void removeArchivoHTML(ArchivoHTML archivoHTML) {
        getArchivoHTMLs().remove(archivoHTML);
        archivoHTML.setValidadorAccesibilidad(null);
    }

}