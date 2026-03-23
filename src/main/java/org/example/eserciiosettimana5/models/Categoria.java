package org.example.eserciiosettimana5.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Builder
@Table(name = "categories")

public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id",  nullable = false)
    private long id;

    @Column(name = "name",  nullable = false)
    private String nome;

    //N a N Libro
    @ManyToMany(mappedBy = "categorie", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Libro> libri;
}
