package co.edu.uniquindio.gamestore.controller;

import co.edu.uniquindio.gamestore.entity.Videojuego;
import co.edu.uniquindio.gamestore.service.VideojuegoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videojuegos")
@RequiredArgsConstructor
public class VideojuegoController {

    private final VideojuegoService service;

    @GetMapping
    public List<Videojuego> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Videojuego obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public Videojuego crear(@RequestBody Videojuego videojuego) {
        return service.crear(videojuego);
    }

    @PutMapping("/{id}")
    public Videojuego actualizar(@PathVariable Long id,
                                 @RequestBody Videojuego videojuego) {
        return service.actualizar(id, videojuego);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @GetMapping("/buscar")
    public List<Videojuego> buscarPorTitulo(@RequestParam String titulo) {
        return service.buscarPorTitulo(titulo);
    }

    @GetMapping("/rango-precio")
    public List<Videojuego> rangoPrecio(@RequestParam Double min,
                                        @RequestParam Double max) {
        return service.buscarPorRango(min, max);
    }

    @PatchMapping("/{id}/descuento")
    public Videojuego aplicarDescuento(@PathVariable Long id,
                                       @RequestParam Double porcentaje) {
        return service.aplicarDescuento(id, porcentaje);
    }
}