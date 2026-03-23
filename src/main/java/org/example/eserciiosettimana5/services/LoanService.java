package org.example.eserciiosettimana5.services;

import org.example.eserciiosettimana5.models.Libro;
import org.example.eserciiosettimana5.models.Prestito;
import org.example.eserciiosettimana5.models.User;
import org.example.eserciiosettimana5.repositories.LoanRepository;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    @Autowired LoanRepository db;

    @Autowired @Qualifier("creaPrestito")
    ObjectProvider<Prestito> prestitoProvider;

    public Prestito creaPrestito(Libro libro, User user) {
        Prestito prestito = prestitoProvider.getObject();
        prestito.setDataPrestito(LocalDate.now());
        prestito.setLibro(libro);
        prestito.setUser(user);
        return prestito;
    }

    public void savePrestito(Prestito prestito) {
        db.save(prestito);
        System.out.println("Prestito iniziato da: " + prestito.getUser().getNome() + ". Libro: " + prestito.getLibro().getTitolo());
    }

    public void chiudiPrestito(Prestito prestito) {
        prestito.setDataRestituzione(LocalDate.now());
        db.save(prestito);
        System.out.println("Prestito chiuso da: " + prestito.getUser().getNome() + ". Libro: " + prestito.getLibro().getTitolo());
    }

    public void removePrestito(Prestito prestito) {
        db.delete(prestito);
        System.out.println("Prestito rimosso: " + prestito.getId());
    }

    public Prestito findPrestitoById(long id) {
        return db.findById(id).orElse(null);
    }

    public List<Prestito> findAllLoans() {
        return db.findAll();
    }

}
