package org.example.eserciiosettimana5.configurations;

import com.github.javafaker.Faker;
import org.example.eserciiosettimana5.models.Categoria;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import java.util.Locale;

@Configuration
public class CategoriaConfiguration {

    private static final Faker faker = new Faker(new Locale("it-IT"));

    @Bean
    @Scope("prototype")
    public Categoria createCategoria(){
        return new Categoria();
    }

    @Bean
    @Scope("prototype")
    public Categoria createFakeCategoria(){
        Categoria c = new Categoria();
        c.setNome(faker.book().genre());
        return c;
    }

    @Bean
    @Scope("prototype")
    public Categoria createCategoriaCustom(String name){
        Categoria c = new Categoria();
        c.setNome(name);
        return c;
    }
}
