package org.example.eserciiosettimana5.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "loans")
public class Prestito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loan_id",  nullable = false)
    private long id;

    @Column(name = "loan_date", nullable = false)
    private LocalDate dataPrestito;

    @Column(name = "return_date", nullable = true)
    private LocalDate dataRestituzione;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Libro libro;
}
