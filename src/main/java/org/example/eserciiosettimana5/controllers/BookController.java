package org.example.eserciiosettimana5.controllers;

import org.example.eserciiosettimana5.models.Autore;
import org.example.eserciiosettimana5.models.DettagliLibro;
import org.example.eserciiosettimana5.models.Libro;
import org.example.eserciiosettimana5.services.AuthorService;
import org.example.eserciiosettimana5.services.BookService;
import org.example.eserciiosettimana5.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class BookController {
    /*
    - /books
    - /books/new
    - /books/save
    - /books/edit/{id}
    - /books/delete/{id}
    */
    @Autowired
    BookService bookService;
    @Autowired
    AuthorService authorService;
    @Autowired
    CategoryService categoryService;

    @GetMapping("/")
    public ModelAndView books() {
        ModelAndView m = new ModelAndView("books");
        m.addObject("libri", bookService.getAllLibro());
        return m;
    }

    @GetMapping("/book/new")
    public ModelAndView addBook() {
        ModelAndView m = new ModelAndView("book-form");
        Libro libro = new Libro();
        libro.setAutore(new Autore());
        libro.setDettagli(new DettagliLibro());
        m.addObject("libro", libro);
        m.addObject("categorie", categoryService.findAllCategoria());
        m.addObject("autori", authorService.getAllAutori());
        return m;
    }


    @PostMapping("/book/save")
    public String saveBook(@ModelAttribute Libro libro,  RedirectAttributes redirectAttributes) {
//        System.out.println("save book: " +  libro.toString());
        Autore autore = (libro.getAutore().getId() != null) ? authorService.getAutore(libro.getAutore().getId()) : null;
//        List<Categoria> categorie = categoryService.findAllCategoriesById(idsCategorie);
//        libro.setCategorie(categorie);
//        DettagliLibro details = bookService.createDettagliLibro(libro.getLingua(), libro.getEditore(), libro.getN_pagine(), libro.getSinossi(), libro.getUrl());
//        Libro l = bookService.createBookCutstom(libro.getTitolo(), libro.getIsbn(), libro.getAnno(), details, autore, categorie);
        DettagliLibro dettagli = libro.getDettagli();
        dettagli.setLibro(libro);
        try {
            bookService.saveLibro(libro);
            redirectAttributes.addFlashAttribute("message", "Libro salvato con successo!");
            return "redirect:/";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Errore: " + e.getMessage());
            return "redirect:/book/new";
        }
    }



    @GetMapping("/book/edit/{id}")
    public ModelAndView editBook(@PathVariable String id) {
        Libro libro = bookService.getLibro(Long.parseLong(id));
        ModelAndView m = new ModelAndView("book-form");
        m.addObject("libro", libro);
        m.addObject("categorie", categoryService.findAllCategoria());
        m.addObject("autori", authorService.getAllAutori());
        return m;
    }

    @GetMapping("/book/delete/{id}")
    public String deleteBook(@PathVariable String id, RedirectAttributes  redirectAttributes) {
        Libro libro = bookService.getLibro(Long.parseLong(id));
        redirectAttributes.addFlashAttribute("message","Libro " + libro.getTitolo() + " eliminato correttamente");
        bookService.deleteLibro(libro);
        return "redirect:/";
    }

    @GetMapping("/book/details/{id}")
    public ModelAndView detailsBook(@PathVariable String id) {
        Libro libro = bookService.getLibro(Long.parseLong(id));
        ModelAndView m = new ModelAndView("book-details");
        m.addObject("libro", libro);
        return m;
    }

    @GetMapping("/book/search/{ricerca}")
    public ModelAndView searchBook(@RequestParam String ricerca) {
        ModelAndView m = new ModelAndView("books");
        m.addObject("libri", bookService.getBooksFromTitleLike(ricerca));
        return m;
    }


}
