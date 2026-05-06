package es.iesclaradelrey.da2d1a.tiendajhdoasr.security.handlers;

import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.entities.EventoSeguridad;
import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.services.EventoSeguridadService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class LoginSuccessHandler implements AuthenticationSuccessHandler {

    private final EventoSeguridadService eventoSeguridadService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        eventoSeguridadService.registrar(authentication.getName(), EventoSeguridad.TipoEvento.LOGIN_OK);
        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        response.sendRedirect(isAdmin ? "/admin" : "/");
    }
}