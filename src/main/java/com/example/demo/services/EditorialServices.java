package com.example.demo.services;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Editorial;
import com.example.demo.repositories.EditoralRepository;

@Service
public class EditorialServices {

    @Autowired
    private EditoralRepository editorialRepository;

    public List<Editorial> findAll() {
        return editorialRepository.findAll();
    }

    public Editorial findById(Long id) {
        return editorialRepository.findById(id).orElse(null);
    }

    public Editorial save(Editorial editorial) {
        return editorialRepository.save(editorial);
    }

    public Editorial updateEditorial(Editorial editorial, Long id) {
        Editorial editorial2 = this.findById(id);
        BeanUtils.copyProperties(editorial, editorial2, "id");
        return this.save(editorial2);
    }

    public void deleteById(Long id) {
        this.editorialRepository.deleteById(id);
    }
    
    
}
