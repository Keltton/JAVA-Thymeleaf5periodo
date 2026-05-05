package com.example.demo.controller;

import com.example.demo.model.Aluno;
import com.example.demo.service.AlunoService;
import org.apache.catalina.util.ServerInfo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("alunos")
public class AlunoController {

    @GetMapping
    public String listarAlunos(Model model) {
        var service = new AlunoService();
        var alunos = service.listarAlunos();
        model.addAttribute("alunos", alunos);
        return "aluno/alunoList";
    }

    @GetMapping("/new")
    public String abrirform(Model model){
        return "aluno/alunoForm";
    }

    @PostMapping("/salvar")
    public String salvar(Aluno aluno, Model model){
        var service = new AlunoService();
        service.salvar(aluno);
        return "redirect:/alunos";
    }
}
