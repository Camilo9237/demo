package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Libro;
import com.example.demo.services.LibroServices;

@RestController
@RequestMapping("/libro")
public class LibroController {
    
    @Autowired
    private LibroServices libroServices;

    public LibroController(LibroServices libroServices) {
        this.libroServices = libroServices;
    }

@GetMapping("/getById/{id}")
    public Libro findById(@PathVariable Long id) {
        return this.libroServices.findById(id);
    }

    @PostMapping("/save")
    public Libro save(@RequestBody Libro libro) {
        return this.libroServices.save(libro);
    }

    @GetMapping("/findAll")
    public List<Libro> findAll() {
        return this.libroServices.findAll();
    }

    @DeleteMapping("/deleteById/{id}")
    public void deleteById(@PathVariable Long id) {
        this.libroServices.deleteById(id);
    }

}
