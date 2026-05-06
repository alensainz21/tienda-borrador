package es.iesclaradelrey.da2d1a.tiendajhdoasr.web.controllers;

import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.entities.Usuario;
import es.iesclaradelrey.da2d1a.tiendajhdoasr.common.services.UsuarioService;
import es.iesclaradelrey.da2d1a.tiendajhdoasr.web.dto.RegistroUsuarioDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
@RequiredArgsConstructor
public class RegistroController {

    private final UsuarioService usuarioService;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public String mostrarFormulario(Authentication auth, Model model) {
        // Solo accesible para usuarios no autenticados
        if (auth != null && auth.isAuthenticated()) {
            return "redirect:/";
        }
        model.addAttribute("registroDto", new RegistroUsuarioDto());
        return "register";
    }

    @PostMapping
    public String procesarRegistro(@Valid @ModelAttribute("registroDto") RegistroUsuarioDto dto,
                                   BindingResult result,
                                   Authentication auth,
                                   Model model) {
        if (auth != null && auth.isAuthenticated()) {
            return "redirect:/";
        }

        // Verificar email duplicado
        if (!result.hasFieldErrors("email") && usuarioService.existsByEmail(dto.getEmail())) {
            result.rejectValue("email", "email.duplicado", "Ya existe un usuario con ese correo electrónico");
        }

        if (result.hasErrors()) {
            return "register";
        }

        try {
            Usuario usuario = new Usuario();
            usuario.setNombre(dto.getNombre());
            usuario.setApellidos(dto.getApellidos());
            usuario.setEmail(dto.getEmail());
            usuario.setTelefono(dto.getTelefono());
            usuario.setFechaNacimiento(dto.getFechaNacimiento());
            usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
            usuarioService.save(usuario);

            return "redirect:/login?registered=true";
        } catch (Exception e) {
            model.addAttribute("errorGlobal", "Error al registrar el usuario: " + e.getMessage());
            return "register";
        }
    }
}
