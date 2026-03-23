package org.example.eserciiosettimana5.services;
import org.example.eserciiosettimana5.models.Autore;
import org.example.eserciiosettimana5.repositories.AuthorRepository;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AuthorService {

    @Autowired AuthorRepository db;
    @Autowired @Qualifier("creaAutore") ObjectProvider<Autore> autoreProvider;
    @Autowired @Qualifier("creaAutoreFake") ObjectProvider<Autore> autoreFakeProvider;

    public Autore creaAutore(String nome, String nazionalita){
        Autore a = autoreProvider.getObject();
        a.setNome(nome);
        a.setNazionalita(nazionalita);
        return a;
    }

    public Autore creaFakeAutore(){
        return autoreFakeProvider.getObject();
    }

    // DB

    public void saveAutore(Autore a){
        db.save(a);
        System.out.println("Autore " + a.getNome()+ " salvato.");
    }

    public Autore getAutore(long id){
        return db.findById(id).orElse(null);
    }
    public List<Autore> getAllAutori(){
        return db.findAll();
    }

    public void deleteAutore(Autore a){
        db.delete(a);
        System.out.println("Autore " + a.getNome()+ " eliminato.");
    }


}
