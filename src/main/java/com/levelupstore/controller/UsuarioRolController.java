package com.levelupstore.controller;

import com.levelupstore.domain.Rol;
import com.levelupstore.domain.Usuario;
import com.levelupstore.service.UsuarioService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuario-rol")
public class UsuarioRolController {

    private final UsuarioService usuarioService;

    public UsuarioRolController(
            UsuarioService usuarioService) {

        this.usuarioService = usuarioService;
    }

    @GetMapping("/mantenimiento")
    public String mantenimiento(Model model) {

        model.addAttribute(
                "usuarios",
                usuarioService.getUsuarios()
        );

        model.addAttribute(
                "usuarioSeleccionado",
                null
        );

        model.addAttribute(
                "rolesAsignados",
                Collections.emptySet()
        );

        model.addAttribute(
                "rolesDisponibles",
                Collections.emptyList()
        );

        return "usuario_rol/mantenimiento";
    }

    @GetMapping("/seleccionar")
    public String seleccionar(
            @RequestParam Integer idUsuario,
            Model model,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = usuarioService
                .getUsuario(idUsuario)
                .orElse(null);

        if (usuario == null) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "El usuario seleccionado no existe."
            );

            return "redirect:/usuario-rol/mantenimiento";
        }

        List<Rol> rolesDisponibles = new ArrayList<>(
                usuarioService.getTodosLosRoles()
        );

        rolesDisponibles.removeIf(rolDisponible ->
                usuario.getRoles()
                        .stream()
                        .anyMatch(rolAsignado ->
                                rolAsignado.getIdRol()
                                        .equals(
                                                rolDisponible.getIdRol()
                                        )
                        )
        );

        model.addAttribute(
                "usuarios",
                usuarioService.getUsuarios()
        );

        model.addAttribute(
                "usuarioSeleccionado",
                usuario
        );

        model.addAttribute(
                "rolesAsignados",
                usuario.getRoles()
        );

        model.addAttribute(
                "rolesDisponibles",
                rolesDisponibles
        );

        return "usuario_rol/mantenimiento";
    }

    @PostMapping("/agregar")
    public String agregar(
            @RequestParam Integer idUsuario,
            @RequestParam Integer idRol,
            RedirectAttributes redirectAttributes) {

        try {

            usuarioService.asignarRol(
                    idUsuario,
                    idRol
            );

            redirectAttributes.addFlashAttribute(
                    "todoOk",
                    "El rol fue asignado correctamente."
            );

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        return "redirect:/usuario-rol/seleccionar"
                + "?idUsuario=" + idUsuario;
    }

    @PostMapping("/eliminar")
    public String eliminar(
            @RequestParam Integer idUsuario,
            @RequestParam Integer idRol,
            RedirectAttributes redirectAttributes) {

        try {

            usuarioService.eliminarRol(
                    idUsuario,
                    idRol
            );

            redirectAttributes.addFlashAttribute(
                    "todoOk",
                    "El rol fue eliminado correctamente."
            );

        } catch (RuntimeException e) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        return "redirect:/usuario-rol/seleccionar"
                + "?idUsuario=" + idUsuario;
    }
}