package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.models.Ejemplar;
import com.example.demo.models.Libro;
import com.example.demo.repositories.EditoralRepository;
import com.example.demo.repositories.EjemplarRepository;
import com.example.demo.repositories.LibroRepository;

@Service
public class LibroServices {
    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private EditoralRepository editoralRepository;

    public LibroServices(LibroRepository libroRepository, EditoralRepository editoralRepository) {
        this.libroRepository = libroRepository;
        this.editoralRepository = editoralRepository;
    }

    public List<Libro> findAll() {
        return libroRepository.findAll();
    }

    public Libro findById(Long id) {
        return libroRepository.findById(id).orElseThrow();
    }

    @PostMapping("/save")
    public Libro save(Libro libro) {
        return libroRepository.save(libro);
    }   

    public void deleteById(Long id) {
        this.libroRepository.deleteById(id);
    }


}
