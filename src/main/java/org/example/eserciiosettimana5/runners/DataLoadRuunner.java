package org.example.eserciiosettimana5.runners;


import org.example.eserciiosettimana5.models.Libro;
import org.example.eserciiosettimana5.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component

public class DataLoadRuunner implements CommandLineRunner {

    @Autowired BookService bookService;
    @Autowired CategoryService categoryService;
    @Autowired AuthorService authorService;
    @Autowired UserService userService;
    @Autowired LoanService loanService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Running data runner muemuemue");
        if (bookService.getAllLibro().isEmpty()){
            for (int i = 0; i < 10; i++) {
                bookService.saveLibro(bookService.createFAkeLibro());
            }
        }
        if (authorService.getAllAutori().isEmpty()){
            for (int i = 0; i < 10; i++) {
                authorService.saveAutore(authorService.creaFakeAutore());
            }
        }
        if (categoryService.findAllCategoria().isEmpty()){
            for (int i = 0; i < 10; i++) {
                categoryService.saveCategoria(categoryService.creaFakeCategoria());
            }
        }

        if( userService.findAllUsers().isEmpty()){
            for (int i = 0; i < 10; i++) {
                userService.saveUser(userService.createFakeUser());
            }
        }
//        System.out.println("HAAAA");
//        bookService.getBooksFromTitleLike("The").forEach(libro -> System.out.println(libro.getTitolo()));
    }

}
