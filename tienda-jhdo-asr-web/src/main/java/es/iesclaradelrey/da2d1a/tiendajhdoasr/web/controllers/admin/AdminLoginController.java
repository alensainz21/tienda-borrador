package es.iesclaradelrey.da2d1a.tiendajhdoasr.web.controllers.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Redirige las antiguas URLs de login de administración
 * al nuevo formulario de login unificado en /login.
 */
@Controller
@RequestMapping("/admin/login")
public class AdminLoginController {

    @GetMapping
    public String redirectToLogin() {
        return "redirect:/login";
    }
}
