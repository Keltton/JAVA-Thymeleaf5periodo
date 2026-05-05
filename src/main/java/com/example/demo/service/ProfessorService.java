package com.example.demo.service;

import com.example.demo.model.Professor;
import com.example.demo.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository repository;

    public Professor salvar(Professor entity){

        return repository.save(entity);
    }

    public List<Professor> listar(){
        return repository.findAll();
    }

    public Professor listar (Long id){
        return repository.findById(id).get();
    }

}
