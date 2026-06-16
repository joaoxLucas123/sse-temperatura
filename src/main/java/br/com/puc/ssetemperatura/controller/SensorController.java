package br.com.puc.ssetemperatura.controller;

import br.com.puc.ssetemperatura.service.EventoService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@CrossOrigin(origins = "*")
public class SensorController {

    private final EventoService eventoService;

    public SensorController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping(value = "/sensores/stream",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter stream() {

        SseEmitter emitter = new SseEmitter(-1L);

        eventoService.registrar(emitter);

        emitter.onCompletion(() -> eventoService.remover(emitter));
        emitter.onTimeout(() -> eventoService.remover(emitter));
        emitter.onError((e) -> eventoService.remover(emitter));

        return emitter;
    }
}