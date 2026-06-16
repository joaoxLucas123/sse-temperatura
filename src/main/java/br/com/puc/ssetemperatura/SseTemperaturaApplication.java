package br.com.puc.ssetemperatura;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SseTemperaturaApplication {

    public static void main(String[] args) {
        SpringApplication.run(SseTemperaturaApplication.class, args);
    }

}