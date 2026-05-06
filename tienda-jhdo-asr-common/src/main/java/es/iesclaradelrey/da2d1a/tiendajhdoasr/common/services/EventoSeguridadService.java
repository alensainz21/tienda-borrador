package es.iesclaradelrey.da2d1a.tiendajhdoasr.common.services;

import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.entities.EventoSeguridad;
import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.repositories.EventoSeguridadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EventoSeguridadService {

    private final EventoSeguridadRepository eventoSeguridadRepository;

    public void registrar(String username, EventoSeguridad.TipoEvento tipo) {
        EventoSeguridad evento = new EventoSeguridad();
        evento.setUsername(username);
        evento.setTipoEvento(tipo);
        evento.setFechaHora(LocalDateTime.now());
        eventoSeguridadRepository.save(evento);
    }
}
