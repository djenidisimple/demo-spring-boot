package com.firstProject.demo.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.firstProject.demo.model.Projet;
import com.firstProject.demo.repository.ProjetRepository;

@Service
public class ProjetService {
    private final ProjetRepository projetRepository;

    @Autowired
    public ProjetService(ProjetRepository projetRepository) {
        this.projetRepository = projetRepository;
    }

    public Iterable<Projet> getAllProjets() {
        return projetRepository.findAll();
    }
}
