package com.example.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Ejemplar")   
public class Ejemplar {

    @Id
    @Column(name = "id_ejemplar")
    private Long idEjemplar;
    @Column(name = "codigo_barra")
    private String codigoBarra;
    @Column(name = "estado")
    private String estado;
    @ManyToOne
    @JoinColumn(name="id_libro")
    private Libro libro;

    public Ejemplar() {
    }

    // Constructor
    public Ejemplar(Long idEjemplar, String codigoBarra, String estado, Libro libro) {
        this.idEjemplar = idEjemplar;
        this.codigoBarra = codigoBarra;
        this.estado = estado;
        this.libro = libro;
    }

    // Getters y Setters
    public Long getIdEjemplar() {
        return idEjemplar;
    }

    public void setIdEjemplar(Long idEjemplar) {
        this.idEjemplar = idEjemplar;
    }

    public String getCodigoBarra() {
        return codigoBarra;
    }

    public void setCodigoBarra(String codigoBarra) {
        this.codigoBarra = codigoBarra;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

}
