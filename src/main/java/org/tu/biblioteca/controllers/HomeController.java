package org.tu.biblioteca.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.tu.biblioteca.service.LibroService;

@Controller
public class HomeController {
    
    private final LibroService libroService;
    
    public HomeController(LibroService libroService) {
        this.libroService = libroService;
    }
    
    @GetMapping("/")
    public String index(Model model) {
        var libros = libroService.listarLibros();
        model.addAttribute("libroNuevo", libros.isEmpty() ? null : libros.get(0));
        return "index";
    }
}
