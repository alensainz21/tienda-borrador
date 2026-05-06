package es.iesclaradelrey.da2d1a.tiendajhdoasr.security.handlers;

import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.entities.EventoSeguridad;
import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.services.EventoSeguridadService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class LoginFailureHandler extends SimpleUrlAuthenticationFailureHandler {

    private final EventoSeguridadService eventoSeguridadService;

    @Override
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException exception) throws IOException {
        String username = request.getParameter("username");
        eventoSeguridadService.registrar(
                username != null ? username : "desconocido",
                EventoSeguridad.TipoEvento.LOGIN_ERROR
        );
        response.sendRedirect("/login?error=true");
    }
}
