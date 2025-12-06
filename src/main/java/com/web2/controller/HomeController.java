package com.web2.controller;

import com.web2.model.Curso;
import com.web2.model.Categoria;
import com.web2.repository.CursoRepository;
import com.web2.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class HomeController {
    
    @Autowired
    private CursoRepository cursoRepository;
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    @GetMapping("/")
    public String home(Model model) {
        List<Curso> cursos = cursoRepository.findAll();
        List<Categoria> categorias = categoriaRepository.findAll();
        model.addAttribute("cursos", cursos);
        model.addAttribute("categorias", categorias);
        return "home";
    }
    
    @GetMapping("/categoria/{id}")
    public String cursosPorCategoria(@PathVariable Long id, Model model) {
        List<Curso> cursos = cursoRepository.findByCategoriaId(id);
        List<Categoria> categorias = categoriaRepository.findAll();
        Categoria categoriaSelecionada = categoriaRepository.findById(id).orElse(null);
        model.addAttribute("cursos", cursos);
        model.addAttribute("categorias", categorias);
        model.addAttribute("categoriaSelecionada", categoriaSelecionada);
        return "home";
    }
    
    @GetMapping("/buscar")
    public String buscarCursos(@RequestParam String termo, Model model) {
        List<Curso> cursos = cursoRepository.findByNomeContainingIgnoreCase(termo);
        List<Categoria> categorias = categoriaRepository.findAll();
        model.addAttribute("cursos", cursos);
        model.addAttribute("categorias", categorias);
        model.addAttribute("termoBusca", termo);
        return "home";
    }
    
    @GetMapping("/curso/{id}")
    public String detalhesCurso(@PathVariable Long id, Model model) {
        Curso curso = cursoRepository.findById(id).orElse(null);
        List<Categoria> categorias = categoriaRepository.findAll();
        model.addAttribute("curso", curso);
        model.addAttribute("categorias", categorias);
        return "curso-detalhes";
    }
}
