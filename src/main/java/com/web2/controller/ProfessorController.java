package com.web2.controller;

import com.web2.model.Professor;
import com.web2.repository.ProfessorRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/professores")
public class ProfessorController {
    
    @Autowired
    private ProfessorRepository professorRepository;
    
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("professores", professorRepository.findAll());
        return "professor/listar";
    }
    
    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("professor", new Professor());
        return "professor/form";
    }
    
    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Professor professor, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "professor/form";
        }
        professorRepository.save(professor);
        return "redirect:/professores";
    }
    
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Professor inválido:" + id));
        model.addAttribute("professor", professor);
        return "professor/form";
    }
    
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        Professor professor = professorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Professor inválido:" + id));
        professorRepository.delete(professor);
        return "redirect:/professores";
    }
}
