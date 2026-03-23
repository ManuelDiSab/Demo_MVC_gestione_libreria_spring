package org.example.eserciiosettimana5.controllers;

import org.example.eserciiosettimana5.models.Categoria;
import org.example.eserciiosettimana5.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CategoryController {

    @Autowired CategoryService categoryService;

    @GetMapping("/categories")
    public ModelAndView categories() {
        ModelAndView m = new ModelAndView("categories");
        m.addObject("categorie", categoryService.findAllCategoria());
        m.addObject("categoria", new Categoria());
        return m;
    }

    @GetMapping("/category/edit/{id}")
    public String editCategory(@PathVariable Long id, Model model   ) {
        Categoria c = categoryService.findCategoria(id.intValue());
        model.addAttribute("categoria", c);
        model.addAttribute("categorie", categoryService.findAllCategoria());
        return "categories";
    }

    @PostMapping("/category/save")
    public String saveCategory(@ModelAttribute Categoria categoria, RedirectAttributes ra) {
        if (categoria.getNome() == null || categoria.getNome().length() <= 2) {
            ra.addFlashAttribute("error", "Nome invalido");
            return "redirect:/categories";
        }
        categoryService.saveCategoria(categoria);
        ra.addFlashAttribute("message", "Categoria salvata correttamente");
        return "redirect:/categories";
    }

    @GetMapping("category/delete/{id}")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes ra) {
        categoryService.deleteCategoria(categoryService.findCategoria(id));
        ra.addFlashAttribute("message", "Categoria eliminata correttamente");
        return "redirect:/categories";
    }
}
