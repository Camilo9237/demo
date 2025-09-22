package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Ejemplar;
import com.example.demo.models.Libro;
import com.example.demo.services.EjemplarServices;

@RestController
@RequestMapping("/ejemplar")
public class EjemplarController {

    private EjemplarServices ejemplarServices;

    public EjemplarController(EjemplarServices ejemplarServices) {
        this.ejemplarServices = ejemplarServices;
    }

@GetMapping("/getById/{id}")
    public Ejemplar findById(@PathVariable Long id) {
        return this.ejemplarServices.findById(id);
    }

    @PostMapping("/save")
    public Ejemplar save(@RequestBody Ejemplar ejemplar) {
        return this.ejemplarServices.save(ejemplar);
    }

    @GetMapping("/findAll")
    public List<Ejemplar> findAll() {
        return this.ejemplarServices.findAll();
    }

    @DeleteMapping("/deleteById/{id}")
    public void deleteById(@PathVariable Long id) {
        this.ejemplarServices.deleteById(id);
    }
    
}
