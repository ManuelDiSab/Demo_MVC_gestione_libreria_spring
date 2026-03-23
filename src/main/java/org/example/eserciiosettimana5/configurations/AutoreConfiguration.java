package org.example.eserciiosettimana5.configurations;

import com.github.javafaker.Faker;
import org.example.eserciiosettimana5.models.Autore;
import org.example.eserciiosettimana5.models.Categoria;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.util.Locale;

@Configuration
    public class AutoreConfiguration {

    private static final Faker FAKER = new Faker(new Locale("it-IT"));

    @Bean
    @Scope("prototype")
    public Autore creaAutore() {
        return new Autore();
    }

    @Bean
    @Scope("prototype")
    public Autore creaAutoreFake() {
        Autore a =  new Autore();
        a.setNome(FAKER.name().fullName());
        a.setNazionalita(FAKER.nation().nationality());
        a.setBiografia(FAKER.lorem().paragraph());
        a.setUrlImg(FAKER.avatar().image());
        return a;
    }

    @Bean
    @Scope("prototype")
    public Autore creaAutoreCustom(String nome, String nazionalita, String  biografia, String urlImg) {
        Autore a =  new Autore();
        a.setNome(nome);
        a.setNazionalita(nazionalita);
        a.setBiografia(biografia);
        a.setUrlImg(urlImg);
        return a;
    }

}
