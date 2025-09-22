package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.models.Ejemplar;
import com.example.demo.models.Libro;
import com.example.demo.repositories.EjemplarRepository;
import com.example.demo.repositories.LibroRepository;

@Service
public class EjemplarServices {
    @Autowired
    private EjemplarRepository ejemplarRepository;

    @Autowired
    private LibroRepository libroRepository;

    public EjemplarServices(EjemplarRepository ejemplarRepository, LibroRepository libroRepository) {
        this.ejemplarRepository = ejemplarRepository;
        this.libroRepository = libroRepository;
    }

    public List<Ejemplar> findAll() {
        return ejemplarRepository.findAll();
    }

    public Ejemplar findById(Long id) {
        return ejemplarRepository.findById(id).orElseThrow();
    }

    @PostMapping("/save")
    public Ejemplar save(Ejemplar ejemplar) {
        return ejemplarRepository.save(ejemplar);
    }   

    public void deleteById(Long id) {
        this.ejemplarRepository.deleteById(id);
    }

}
