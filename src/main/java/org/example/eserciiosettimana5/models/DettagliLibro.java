package org.example.eserciiosettimana5.models;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table(name = "book_details")
public class DettagliLibro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detail_id", nullable = false)
    private long id;
    @Column (nullable = false, name = "n_pages")
    private int nPagine;
    @Column(name = "language",  nullable = false)
    private String lingua;
    @Column(name = "editor",  nullable = true)
    private String editore;

    @Column(name = "synopsis", nullable = true, length = 500)
    private String  sinossi;

    @Column(name = "url_image", nullable = true)
    private String urlImg;
    // Relazione libro
    @OneToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Libro libro;

}
