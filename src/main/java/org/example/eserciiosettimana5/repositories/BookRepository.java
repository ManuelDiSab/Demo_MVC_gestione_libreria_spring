package org.example.eserciiosettimana5.repositories;

import org.example.eserciiosettimana5.models.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface BookRepository extends JpaRepository<Libro, Long> {

    @Query("SELECT l FROM Libro l WHERE LOWER(l.titolo) LIKE LOWER(CONCAT('%', :titolo, '%'))")
    List<Libro> findByTitoloLike(@Param("titolo") String titolo);

}
