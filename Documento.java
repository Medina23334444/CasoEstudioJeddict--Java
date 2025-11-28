package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Usuario iTC
 */
@Entity
public class Documento {

    @Id
    @GeneratedValue
    private Long id;
    @Basic
    private String nombreArchivo;
    @Basic
    private String rutaArchivo;
    @Basic
    private String tamanio;
    @Basic
    private String estado;
    @Basic
    private String version;
    @Basic
    private String numeroPaginas;
    @ElementCollection
    private List<EstadoDocumento> estadoDocumentoes;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(String numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public List<EstadoDocumento> getEstadoDocumentoes() {
        if (estadoDocumentoes == null) {
            estadoDocumentoes = new ArrayList<>();
        }
        return estadoDocumentoes;
    }

    public void setEstadoDocumentoes(List<EstadoDocumento> estadoDocumentoes) {
        this.estadoDocumentoes = estadoDocumentoes;
    }

    public void addEstadoDocumento(EstadoDocumento estadoDocumento) {
        getEstadoDocumentoes().add(estadoDocumento);
    }

    public void removeEstadoDocumento(EstadoDocumento estadoDocumento) {
        getEstadoDocumentoes().remove(estadoDocumento);
    }

}