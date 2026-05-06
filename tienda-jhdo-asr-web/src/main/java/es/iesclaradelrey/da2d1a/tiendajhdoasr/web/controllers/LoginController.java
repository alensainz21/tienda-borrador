package es.iesclaradelrey.da2d1a.tiendajhdoasr.web.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/login")
public class LoginController {

    @GetMapping
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String registered,
                            Model model) {
        if (error != null) {
            model.addAttribute("errorMsg", "Usuario y/o contraseña incorrectos");
        }
        if (registered != null) {
            model.addAttribute("infoMsg", "Usuario registrado correctamente. Ya puedes iniciar sesión.");
        }
        return "login";
    }
}
