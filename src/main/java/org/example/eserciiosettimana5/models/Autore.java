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
@Entity
@Builder
@Table(name = "authors")
public class Autore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "author_id", nullable = false)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String nome;

    @Column(name = "nationality", nullable = true)
    private String nazionalita;

    @Column(name = "biography", nullable = true, length = 500)
    private String biografia;

    @Column(name = "url_img", nullable = true, length = 100)
    private String urlImg;
    //Relazione libro
    @OneToMany(mappedBy = "autore")
    private List<Libro> libri = new ArrayList<Libro>();


}
