package org.example.eserciiosettimana5.configurations;

import com.github.javafaker.Faker;
import org.example.eserciiosettimana5.models.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class UserConfiguration {

    @Bean
    @Scope("prototype")
    public User createUser(){
        return new User();
    }

    @Bean
    @Scope("prototype")
    public User createFakeUser(){
        Faker faker = new Faker();
        User user = new User();
        user.setEmail(faker.internet().emailAddress());
        user.setNome(faker.name().fullName());
        user.setTelefono(faker.phoneNumber().phoneNumber());
        return user;
    }

}
