package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Usuario iTC
 */
@Entity
public class ConversorFormato {

    @Id
    @GeneratedValue
    private Long id;
    @Basic
    private String formatoDestino;
    @Basic
    private String fechaConversion;
    @Basic
    private String TiempoEjecucion;
    @OneToOne(mappedBy = "conversorFormato")
    private DocumentoPDF documentoPDF;
    @OneToOne(mappedBy = "conversorFormato")
    private ArchivoEPUB archivoEPUB;
    @OneToOne(mappedBy = "conversorFormato")
    private ArchivoHTML archivoHTML;
    @OneToOne(mappedBy = "conversorFormato")
    private ReporteConversion reporteConversion;
    @OneToMany
    private List<ValidadorAccesibilidad> validadorAccesibilidads;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFormatoDestino() {
        return formatoDestino;
    }

    public void setFormatoDestino(String formatoDestino) {
        this.formatoDestino = formatoDestino;
    }

    public String getFechaConversion() {
        return fechaConversion;
    }

    public void setFechaConversion(String fechaConversion) {
        this.fechaConversion = fechaConversion;
    }

    public String getTiempoEjecucion() {
        return TiempoEjecucion;
    }

    public void setTiempoEjecucion(String TiempoEjecucion) {
        this.TiempoEjecucion = TiempoEjecucion;
    }

    public DocumentoPDF getDocumentoPDF() {
        return documentoPDF;
    }

    public void setDocumentoPDF(DocumentoPDF documentoPDF) {
        this.documentoPDF = documentoPDF;
    }

    public ArchivoEPUB getArchivoEPUB() {
        return archivoEPUB;
    }

    public void setArchivoEPUB(ArchivoEPUB archivoEPUB) {
        this.archivoEPUB = archivoEPUB;
    }

    public ArchivoHTML getArchivoHTML() {
        return archivoHTML;
    }

    public void setArchivoHTML(ArchivoHTML archivoHTML) {
        this.archivoHTML = archivoHTML;
    }

    public ReporteConversion getReporteConversion() {
        return reporteConversion;
    }

    public void setReporteConversion(ReporteConversion reporteConversion) {
        this.reporteConversion = reporteConversion;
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