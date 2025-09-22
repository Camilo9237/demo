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

import com.example.demo.models.Editorial;
import com.example.demo.models.Libro;
import com.example.demo.services.EditorialServices;

@RestController
@RequestMapping("/editorial")
public class EditorialController {

    private EditorialServices editorialServices;

    public EditorialController(EditorialServices editorialServices) {
        this.editorialServices = editorialServices;
    }

@GetMapping("/getById/{id}")
    public Editorial findById(@PathVariable Long id) {
        return this.editorialServices.findById(id);
    }

    @PostMapping("/save")
    public Editorial save(@RequestBody Editorial editorial) {
        return this.editorialServices.save(editorial);
    }

    @GetMapping("/findAll")
    public List<Editorial> findAll() {
        return this.editorialServices.findAll();
    }

    @DeleteMapping("/deleteById/{id}")
    public void deleteById(@PathVariable Long id) {
        this.editorialServices.deleteById(id);
    }

}
