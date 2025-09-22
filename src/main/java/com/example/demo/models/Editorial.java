package com.example.demo.models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "Editorial")
public class Editorial {

    @Id
    @Column(name="id_editorial")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_IDEDITORIAL")
    @SequenceGenerator(name = "SEQ_IDEDITORIAL", sequenceName = "SEQ_IDEDITORIAL", allocationSize = 1)
    private Long idEditorial;
    @Column(name = "nombre")
    private String nombre;

    @Column(name = "pais")
    private String pais;

    @OneToMany(mappedBy = "editorial")
    private List<Libro> libros;

    //contructor lleno y vacio
    public Editorial() {
    }
    public Editorial(Long idEditorial, String nombre, String pais) {
        this.idEditorial = idEditorial;
        this.nombre = nombre;
        this.pais = pais;
    }

    //getters y setters
    public Long getIdEditorial() {
        return idEditorial;
    }
    public void setIdEditorial(Long idEditorial) {
        this.idEditorial = idEditorial;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    
}
