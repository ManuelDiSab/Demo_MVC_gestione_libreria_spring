package org.example.eserciiosettimana5.configurations;

import com.github.javafaker.Faker;
import org.example.eserciiosettimana5.models.Autore;
import org.example.eserciiosettimana5.models.Categoria;
import org.example.eserciiosettimana5.models.DettagliLibro;
import org.example.eserciiosettimana5.models.Libro;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.util.List;
import java.util.Locale;

@Configuration
public class LibroConfiguration {

    private static final Faker faker = new Faker(new Locale("it-IT"));

    @Bean
    @Scope("prototype")
    public Libro createLibro() {
        return new Libro();
    }

    @Bean
    @Scope("prototype")
    public Libro createFakeLibro(){
        DettagliLibro dettagli = createFakeDettagliLibro();
        Libro libro = Libro.builder()
                .isbn(faker.phoneNumber().phoneNumber())
                .annoPubblicazione(String.valueOf(faker.number().numberBetween(1500, 2026)))
                .titolo(faker.book().title())
                .dettagli(dettagli)
                .build();
        dettagli.setLibro(libro);
        return libro;
    }

    @Bean
    @Scope("prototype")
    public Libro createLibroCustom(String titolo, String isbn, String anno, Autore autore, List<Categoria> categoria, DettagliLibro dettagli ) {
        return Libro.builder().isbn(isbn).annoPubblicazione(anno).titolo(titolo).autore(autore)
                .categorie(categoria).dettagli(dettagli).build();
    }

    @Bean
    @Scope("prototype")
    public DettagliLibro createDettagliLibro(){
        return new DettagliLibro();
    }

    @Bean
    @Scope("prototype")
    public DettagliLibro createFakeDettagliLibro(){
        DettagliLibro d = new DettagliLibro();
        d.setSinossi(faker.lorem().paragraph());
        d.setUrlImg(faker.internet().image());
        d.setEditore(faker.name().fullName());
        d.setLingua(faker.nation().language());
        d.setNPagine(faker.number().numberBetween(30,800));
        return d;
    }


}

