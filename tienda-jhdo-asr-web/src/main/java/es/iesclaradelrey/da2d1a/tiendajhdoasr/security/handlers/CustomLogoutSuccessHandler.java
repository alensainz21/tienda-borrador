package es.iesclaradelrey.da2d1a.tiendajhdoasr.security.handlers;

import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.entities.EventoSeguridad;
import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.services.EventoSeguridadService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SimpleUrlLogoutSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class CustomLogoutSuccessHandler extends SimpleUrlLogoutSuccessHandler {

    private final EventoSeguridadService eventoSeguridadService;

    @Override
    public void onLogoutSuccess(HttpServletRequest request,
                                HttpServletResponse response,
                                Authentication authentication) throws IOException {
        if (authentication != null) {
            eventoSeguridadService.registrar(authentication.getName(), EventoSeguridad.TipoEvento.LOGOUT);
        }
        // Redirige a la página inicial de la tienda (actividad 11)
        response.sendRedirect("/");
    }
}
