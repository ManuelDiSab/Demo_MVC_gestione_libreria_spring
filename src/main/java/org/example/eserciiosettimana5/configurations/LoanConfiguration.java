package org.example.eserciiosettimana5.configurations;

import org.example.eserciiosettimana5.models.Prestito;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class LoanConfiguration {

    @Bean
    @Scope("prototype")
    public Prestito creaPrestito() {
        return new Prestito();
    }


}
