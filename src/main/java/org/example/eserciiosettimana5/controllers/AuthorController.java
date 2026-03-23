package org.example.eserciiosettimana5.controllers;

import org.example.eserciiosettimana5.models.Autore;
import org.example.eserciiosettimana5.services.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthorController {
    @Autowired
    AuthorService authorService;

    @GetMapping("/authors")
    public ModelAndView autori() {
        ModelAndView m = new ModelAndView("authors");
        m.addObject("autori", authorService.getAllAutori());
        return m;
    }

    @GetMapping("/authors/new")
    public ModelAndView newAutori() {
        ModelAndView m = new ModelAndView("authors-form");
        Autore a = new Autore();
        m.addObject("autore", a);
        return m;
    }

    @PostMapping("/authors/save")
    public String saveAutori(RedirectAttributes redirectAttributes, @ModelAttribute("autore") Autore autore ) {
        if(autore.getNome() == null){
            redirectAttributes.addFlashAttribute("message", "Il nome è obbligatorio");
            return "redirect:/authors/new";
        }
        authorService.saveAutore(autore);
        return "redirect:/authors";
    }

    @GetMapping("/authors/edit/{id}")
    public String editCategory(@PathVariable Long id, Model model   ) {
        Autore a = authorService.getAutore(id);
        model.addAttribute("autore", a);
        return "authors-form";
    }
}
