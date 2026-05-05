package com.example.demo.controller;

import com.example.demo.model.Professor;
import com.example.demo.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ProfessorController {
    @Autowired
    private ProfessorService service;

    @GetMapping("/professores")
    public String listar(Model model) {
        model.addAttribute("professores", service.listar());
        return "professor/professorList";
    }

    @GetMapping("/novoProfessor")
    public String abrirFormProf(Model model){
        return "professor/professorForm";
    }

    @PostMapping("/salvarProfessor")
    public String salvar(Professor professor, Model model){
        service.salvar(professor);
        return "redirect:/professores";
    }
}
