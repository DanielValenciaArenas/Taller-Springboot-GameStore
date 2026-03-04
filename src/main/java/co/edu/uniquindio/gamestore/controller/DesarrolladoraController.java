package co.edu.uniquindio.gamestore.controller;

import co.edu.uniquindio.gamestore.entity.Desarrolladora;
import co.edu.uniquindio.gamestore.service.DesarrolladoraService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/desarrolladoras")
@RequiredArgsConstructor
public class DesarrolladoraController {

    private final DesarrolladoraService service;

    @GetMapping
    public List<Desarrolladora> listar() {
        return service.listar();
    }

    @PostMapping
    public Desarrolladora crear(@RequestBody Desarrolladora desarrolladora) {
        return service.crear(desarrolladora);
    }
}