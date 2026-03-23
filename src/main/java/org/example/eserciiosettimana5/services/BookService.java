package org.example.eserciiosettimana5.services;

import org.example.eserciiosettimana5.models.*;
import org.example.eserciiosettimana5.repositories.BookRepository;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    @Autowired BookRepository db;
    @Autowired @Qualifier("createLibro") ObjectProvider<Libro> libroProvider;
    @Autowired @Qualifier("createFakeLibro") ObjectProvider<Libro> fakeLibroProvider;
    @Autowired @Qualifier("createLibroCustom") ObjectProvider<Libro> customLibroProvider;
    @Autowired @Qualifier("createDettagliLibro") ObjectProvider<DettagliLibro> dettagliLibroProvider;


    public Libro createBookCutstom(String titolo, String isbn, String anno, DettagliLibro dettagliLibro, Autore autore, List<Categoria> categorie ) {
        Libro libro = libroProvider.getObject();
        libro.setTitolo(titolo);
        libro.setIsbn(isbn);
        libro.setDettagli(dettagliLibro);
        libro.setAutore(autore);
        libro.setCategorie(categorie);
        libro.setAnnoPubblicazione(anno);
        return libro;
    }
    public Libro createFAkeLibro(){
        return fakeLibroProvider.getObject();
    }

    public void saveLibro(Libro libro){
        System.out.println("LIBRO: " + libro.getTitolo());
        db.save(libro);
        System.out.println("Libro salvato: " + libro.getTitolo());
    }

    public Libro getLibro(long id){
        return db.findById(id).orElse(null);
    }

    public void deleteLibro(Libro libro){
        db.delete(libro);
    }
    public List<Libro> getAllLibro(){
        return db.findAll();
    }

    public void assignCategory(long id, Categoria categoria) {
        Libro libro = getLibro(id);
        libro.getCategorie().add(categoria);
        db.save(libro);
    }

    public void assignAuthor(long id, Autore autore) {
        Libro libro = getLibro(id);
        libro.setAutore(autore);
        db.save(libro);
    }

    public DettagliLibro createDettagliLibro(String  lingua, String editore, Integer nPagine, String sinossi, String urlImg) {
        DettagliLibro d = dettagliLibroProvider.getObject();
        d.setNPagine(nPagine);
        d.setEditore(editore);
        d.setLingua(lingua);
        d.setSinossi(sinossi);
        d.setUrlImg(urlImg);
        return d;
    }

    public List<Libro> getBooksFromTitleLike(String title) {
        return db.findByTitoloLike(title);
    }


}
