package com.firstProject.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.firstProject.demo.service.ProjetService;

@RestController
@RequestMapping("/api/projets")
public class ProjetController {
    
    private final ProjetService projetService;
    
    @Autowired
    public ProjetController(ProjetService projetService) {
        this.projetService = projetService;
    }    

    @GetMapping
    public String getAllProjets() {
        return projetService.getAllProjets().toString();
    }
}
