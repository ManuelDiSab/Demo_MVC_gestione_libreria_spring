package org.example.eserciiosettimana5.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "books")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "book_id")
    private long id;
    @Column(name = "title", nullable = false)
    private String titolo;
    @Column(nullable = false, unique = true)
    private String isbn;
    @Column(name = "year_of_pubblication")
    private String annoPubblicazione;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "books_categories",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private List<Categoria> categorie =  new ArrayList<>();

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id", nullable = true)
    private Autore autore;

    @OneToOne(mappedBy = "libro", cascade = CascadeType.ALL)
    private DettagliLibro dettagli;

    // Prestito
    @OneToMany(mappedBy = "libro", cascade = CascadeType.ALL)
    private List<Prestito> prestito = new ArrayList<>();

    @Override
    public String toString() {
        return id + " " + titolo + " " + isbn + " " + annoPubblicazione + dettagli.getNPagine() + " "
                + prestito.size() + " " + categorie.size() + " " + autore.getNome() +" "  + autore.getId() ;
    }
}
