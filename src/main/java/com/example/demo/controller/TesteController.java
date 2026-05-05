package com.example.demo.controller;

import com.example.demo.dao.AlunoDao;
import com.example.demo.model.Aluno;
import com.example.demo.model.Professor;
import com.example.demo.repository.ProfessorRepository;
import com.example.demo.service.AlunoService;
import com.example.demo.service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TesteController {

    @Autowired
    private ProfessorService service;

    @GetMapping("/professor")
    public String testar(Model model) {
        var prof = new Professor();
        prof.setNome("Ranghetti");
        prof.setTitulo("Professor");
        prof.setEndereco("Rua A");
        service.salvar(prof);
        return "redirect:/";
    }

}
