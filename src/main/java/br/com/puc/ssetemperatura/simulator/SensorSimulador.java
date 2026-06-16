package br.com.puc.ssetemperatura.simulator;

import br.com.puc.ssetemperatura.model.LeituraTemperatura;
import br.com.puc.ssetemperatura.service.EventoService;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Random;

@Component
@EnableScheduling
public class SensorSimulador {

    private final EventoService eventoService;

    private final Random random = new Random();

    private final String[] sensores = {
            "Sala",
            "Server",
            "Externo"
    };

    public SensorSimulador(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @Scheduled(fixedRate = 2000)
    public void emitirLeituras() throws IOException {

        for (String sensor : sensores) {

            LeituraTemperatura leitura = new LeituraTemperatura(
                    sensor,
                    20 + random.nextDouble() * 10,
                    System.currentTimeMillis()
            );

            eventoService.publicar("temperatura", leitura);

        }

    }

}