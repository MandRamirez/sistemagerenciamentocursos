package com.web2.controller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.web2.dto.UsuarioDTO;
import com.web2.model.Usuario;
import com.web2.repository.UsuarioRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {
	@Autowired
	UsuarioRepository repository;
	
	@GetMapping("/inserir")
	public String inserir() {
		return "usuario/inserir";
	}
	
	@PostMapping("/inserir")
	public String inserido(@ModelAttribute @Valid UsuarioDTO dto,  BindingResult result, RedirectAttributes msg) {
		if(result.hasErrors()) {
			msg.addFlashAttribute("erro", "Erro ao inserir");
			return "redirect:/usuario/inserir";
		}
		var usuario = new Usuario();
		BeanUtils.copyProperties(dto, usuario);
		repository.save(usuario);
		msg.addFlashAttribute("sucesso", "Usuário inserido!");
		return "redirect:/usuario/inserir";
	}
	
	@GetMapping("/listar")
	public ModelAndView listar() {
		ModelAndView mv = new ModelAndView("/usuario/listar");
		List<Usuario> lista = repository.findAll();
		mv.addObject("usuarios", lista);
		return mv;
	}
}
