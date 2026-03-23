package org.example.eserciiosettimana5.repositories;

import org.example.eserciiosettimana5.models.Autore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Autore, Long> {



}
