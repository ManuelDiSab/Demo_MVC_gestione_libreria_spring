package org.example.eserciiosettimana5.controllers;


import org.example.eserciiosettimana5.models.Libro;
import org.example.eserciiosettimana5.models.Prestito;
import org.example.eserciiosettimana5.models.User;
import org.example.eserciiosettimana5.services.BookService;
import org.example.eserciiosettimana5.services.LoanService;
import org.example.eserciiosettimana5.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LoanController {

    @Autowired
    LoanService loanService;

    @Autowired
    UserService userService;

    @Autowired
    BookService bookService;

    @GetMapping("/loans")
    public ModelAndView loans() {
        ModelAndView m = new ModelAndView("loans");
        m.addObject("prestiti", loanService.findAllLoans());
        return m;
    }


    @GetMapping({"/loans/new/{id}", "/loans/new"})
    public ModelAndView newAutori(@PathVariable(required = false) Long id) {
        ModelAndView m = new ModelAndView("loan-form");
        Libro l = new Libro();
        if(id != null) {
            l = bookService.getLibro(id);
        }
        m.addObject("users",  userService.findAllUsers());
        m.addObject("books", bookService.getAllLibro());
        m.addObject("loan", new Prestito());
        m.addObject("book", l);
        return m;
    }

    @PostMapping("/loans/save")
    public String saveLone(RedirectAttributes redirectAttributes, @RequestParam Long user, @RequestParam Long libro) {
        if(libro == null || user == null) {
            redirectAttributes.addFlashAttribute("message", "Errore nel prestito");
            return "redirect:/loans/new";
        }
        User u = userService.findUserByID(user);
        Libro l = bookService.getLibro(libro);
        loanService.savePrestito(loanService.creaPrestito(l, u));
        redirectAttributes.addFlashAttribute("message", "Prestito aggiunto con successo");
        return "redirect:/loans";
    }

    @GetMapping("/loans/close/{id}")
    public String close(@PathVariable Long id){
        Prestito p = loanService.findPrestitoById(id);
        loanService.chiudiPrestito(p);
        return "redirect:/loans";
    }
}