package com.mycompany.proyectoestudiocaso.domain;

import jakarta.persistence.Basic;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Usuario iTC
 */
@Entity
public class DocumentoPDF extends Documento {

    @Basic
    private String tipoContenido;
    @Basic
    private String tieneEtiquetas;
    @ElementCollection
    private List<TipoDocumento> tipoDocumentoes;
    @OneToOne
    private ConversorFormato conversorFormato;

    public String getTipoContenido() {
        return tipoContenido;
    }

    public void setTipoContenido(String tipoContenido) {
        this.tipoContenido = tipoContenido;
    }

    public String getTieneEtiquetas() {
        return tieneEtiquetas;
    }

    public void setTieneEtiquetas(String tieneEtiquetas) {
        this.tieneEtiquetas = tieneEtiquetas;
    }

    public List<TipoDocumento> getTipoDocumentoes() {
        if (tipoDocumentoes == null) {
            tipoDocumentoes = new ArrayList<>();
        }
        return tipoDocumentoes;
    }

    public void setTipoDocumentoes(List<TipoDocumento> tipoDocumentoes) {
        this.tipoDocumentoes = tipoDocumentoes;
    }

    public void addTipoDocumento(TipoDocumento tipoDocumento) {
        getTipoDocumentoes().add(tipoDocumento);
    }

    public void removeTipoDocumento(TipoDocumento tipoDocumento) {
        getTipoDocumentoes().remove(tipoDocumento);
    }

    public ConversorFormato getConversorFormato() {
        return conversorFormato;
    }

    public void setConversorFormato(ConversorFormato conversorFormato) {
        this.conversorFormato = conversorFormato;
    }

}