package org.example.eserciiosettimana5.repositories;

import org.example.eserciiosettimana5.models.Libro;
import org.example.eserciiosettimana5.models.Prestito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Prestito, Long> {
    public List<Prestito> findByDataRestituzioneIsNull();
}
