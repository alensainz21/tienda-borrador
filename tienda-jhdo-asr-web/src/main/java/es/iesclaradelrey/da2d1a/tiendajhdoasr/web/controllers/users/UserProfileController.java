package es.iesclaradelrey.da2d1a.tiendajhdoasr.web.controllers.users;

import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.entities.Usuario;
import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.services.UsuarioService;
import es.iesclaradelrey.da2d1a.tiendajhdoasr.security.details.UsuarioDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserProfileController {

    private final UsuarioService usuarioService;

    /** Muestra el perfil del usuario autenticado. */
    @GetMapping("/profile")
    public String miPerfil(@AuthenticationPrincipal UsuarioDetails usuarioDetails, Model model) {
        Usuario usuario = usuarioService.findById(usuarioDetails.getId())
                .orElseThrow(() -> new IllegalStateException("Usuario no encontrado"));
        model.addAttribute("usuario", usuario);
        return "users/profile";
    }

    /**
     * Muestra el perfil del usuario con el id indicado.
     * Solo accesible por: el propio usuario o un administrador (ADMIN).
     */
    @GetMapping("/profile/{userId}")
    public String perfilPorId(@PathVariable Long userId,
                              @AuthenticationPrincipal UsuarioDetails usuarioDetails,
                              Model model) {
        boolean esAdmin = usuarioDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        boolean esPropioUsuario = usuarioDetails.getId().equals(userId);

        if (!esAdmin && !esPropioUsuario) {
            throw new AccessDeniedException("No tienes permiso para ver este perfil");
        }

        Usuario usuario = usuarioService.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + userId));
        model.addAttribute("usuario", usuario);
        return "users/profile";
    }
}
