package org.example.eserciiosettimana5.services;

import org.example.eserciiosettimana5.models.Autore;
import org.example.eserciiosettimana5.models.Categoria;
import org.example.eserciiosettimana5.repositories.CategoryRepository;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService {

    @Autowired
    CategoryRepository db;
    @Autowired @Qualifier("createCategoria") ObjectProvider<Categoria> categoriaProvider;
    @Autowired @Qualifier("createFakeCategoria") ObjectProvider<Categoria> categoriaFakeProvider;

    public Categoria creaCategoria(String nome) {
        Categoria categoria = categoriaProvider.getObject();
        categoria.setNome(nome);
        return categoria;
    }
     public Categoria creaFakeCategoria() {
        return categoriaFakeProvider.getObject();
     }

    // Db

    public void saveCategoria(Categoria categoria) {
        db.save(categoria);
        System.out.println("Categoria " + categoria.getNome() + " salvata con successo");
    }

    public void deleteCategoria(Categoria categoria) {
        db.delete(categoria);
        System.out.println("Categoria " + categoria.getNome() + " eliminata con successo");
    }

    public Categoria findCategoria(long id) {
        return db.findById(id).orElse(null);
    }

    public List<Categoria> findAllCategoria() {
        return db.findAll();
    }

    public List<Categoria> findAllCategoriesById(List<Long> id) {
        if (id == null || id.isEmpty()) {
            return new ArrayList<>();
        }
        return db.findAllById(id);
    }
}
