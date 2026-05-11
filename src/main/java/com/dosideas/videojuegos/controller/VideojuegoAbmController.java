package com.dosideas.videojuegos.controller;

import com.dosideas.videojuegos.domain.Distribuidor;
import com.dosideas.videojuegos.domain.Videojuego;
import com.dosideas.videojuegos.service.DistribuidorService;
import com.dosideas.videojuegos.service.VideojuegoService;
import java.util.Optional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author Javier
 */
@Controller
public class VideojuegoAbmController {

    private final DistribuidorService distribuidorService;
    private final VideojuegoService videojuegoService;

    public VideojuegoAbmController(DistribuidorService distribuidorService,
            VideojuegoService videojuegoService) {
        this.distribuidorService = distribuidorService;
        this.videojuegoService = videojuegoService;
    }

    @RequestMapping("/videojuegos/crear")
    public String mostrarFormAlta(Model model) {
        Videojuego nuevoVideojuego = new Videojuego();
        // ESTO ES VITAL: Crea un objeto distribuidor vacío para que el formulario tenga donde guardar el ID
        nuevoVideojuego.setDistribuidor(new Distribuidor());

        model.addAttribute("videojuego", nuevoVideojuego);
        model.addAttribute("distribuidores", distribuidorService.buscarTodos());
        return "formvideojuego";
    }

    /**
     * Inserta un nuevo videojuego
     *
     * @param videojuego
     * @return
     */
    @PostMapping("/videojuegos/guardar")
    public String guardar(Videojuego videojuego) {
        videojuegoService.guardar(videojuego);
        return "redirect:/";
    }

    /**
     * Elimina un videojuego según su Id.
     *
     * @param idVideojuego
     * @return
     */
    @RequestMapping("/videojuegos/eliminar")
    public String eliminarVideojuegoPorId(@RequestParam("id") String idVideojuego) {
        int idv = Integer.parseInt(idVideojuego);
        videojuegoService.eliminarPorId(idv);
        return "redirect:/";
    }

    /**
     * Muestra el formulario con los datos cargados para editar usando
     * RequestMapping
     */
    @RequestMapping("/videojuegos/editar")
    public String mostrarFormEditar(@RequestParam("id") String idVideojuego, Model model) {
        // Usamos la misma lógica de tu método eliminar para el ID
        int idv = Integer.parseInt(idVideojuego);

        // Buscamos el videojuego (usamos .get() porque tu servicio devuelve Optional)
        Videojuego v = videojuegoService.buscarPorId(idv).get();

        model.addAttribute("videojuego", v);
        model.addAttribute("distribuidores", distribuidorService.buscarTodos());

        return "formvideojuego";
    }
}
