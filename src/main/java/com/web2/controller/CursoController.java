package com.web2.controller;

import com.web2.model.Curso;
import com.web2.repository.CursoRepository;
import com.web2.repository.ProfessorRepository;
import com.web2.repository.CategoriaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {
    
    @Autowired
    private CursoRepository cursoRepository;
    
    @Autowired
    private ProfessorRepository professorRepository;
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cursos", cursoRepository.findAll());
        return "curso/listar";
    }
    
    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("professores", professorRepository.findAll());
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "curso/form";
    }
    
    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute Curso curso, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("professores", professorRepository.findAll());
            model.addAttribute("categorias", categoriaRepository.findAll());
            return "curso/form";
        }
        cursoRepository.save(curso);
        return "redirect:/cursos";
    }
    
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso inválido:" + id));
        model.addAttribute("curso", curso);
        model.addAttribute("professores", professorRepository.findAll());
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "curso/form";
    }
    
    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso inválido:" + id));
        cursoRepository.delete(curso);
        return "redirect:/cursos";
    }
}
