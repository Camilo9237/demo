package com.example.demo.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Libro")
public class Libro {

    @Id
    @Column(name = "id_libro")
    private Long idLibro;
    @Column(name = "titulo")
    private String titulo;
    @Column(name = "anio_publicacion")
    private Long anioPublicacion;

    @ManyToOne
    @JsonIgnoreProperties("libro")
    @JoinColumn(name="id_editorial")
    private Editorial editorial;

    @OneToMany(mappedBy = "libro")
    @JsonIgnoreProperties("libro")
    private List<Ejemplar> ejemplares;

    //contructores 
    public Libro() {
    }
    public Libro(Long idLibro, String titulo, Long anioPublicacion, Editorial editorial) {
        this.idLibro = idLibro;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.editorial = editorial;
    }

    public Long getIdLibro() {
        return idLibro;
    }
    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Long getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(Long anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }

}
