package co.edu.uniquindio.gamestore.service;

import co.edu.uniquindio.gamestore.entity.*;
import co.edu.uniquindio.gamestore.exception.ResourceNotFoundException;
import co.edu.uniquindio.gamestore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VideojuegoService {

    private final VideojuegoRepository videojuegoRepo;
    private final DesarrolladoraRepository desarrolladoraRepo;

    private void validar(Videojuego v) {

        if (v.getPrecio() < 0)
            throw new IllegalArgumentException("El precio no puede ser negativo");

        if (v.getTitulo() == null || v.getTitulo().isBlank())
            throw new IllegalArgumentException("El título no puede estar vacío");

        desarrolladoraRepo.findById(v.getDesarrolladora().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("La desarrolladora no existe"));
    }

    private void calcularIVA(Videojuego v) {
        v.setPrecioConIva(v.getPrecio() * 1.19);
    }

    public List<Videojuego> listar() {
        List<Videojuego> lista = videojuegoRepo.findAll();
        lista.forEach(this::calcularIVA);
        return lista;
    }

    public Videojuego obtener(Long id) {
        Videojuego v = videojuegoRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Videojuego no encontrado"));
        calcularIVA(v);
        return v;
    }

    public Videojuego crear(Videojuego v) {
        validar(v);
        Videojuego guardado = videojuegoRepo.save(v);
        calcularIVA(guardado);
        return guardado;
    }

    public Videojuego actualizar(Long id, Videojuego v) {
        Videojuego existente = obtener(id);
        validar(v);

        existente.setTitulo(v.getTitulo());
        existente.setPrecio(v.getPrecio());
        existente.setGenero(v.getGenero());
        existente.setCodigoRegistro(v.getCodigoRegistro());
        existente.setDesarrolladora(v.getDesarrolladora());

        Videojuego actualizado = videojuegoRepo.save(existente);
        calcularIVA(actualizado);
        return actualizado;
    }

    public void eliminar(Long id) {
        if (!videojuegoRepo.existsById(id))
            throw new ResourceNotFoundException("Videojuego no encontrado");
        videojuegoRepo.deleteById(id);
    }

    public List<Videojuego> buscarPorTitulo(String texto) {
        List<Videojuego> lista = videojuegoRepo.findByTituloContainingIgnoreCase(texto);
        lista.forEach(this::calcularIVA);
        return lista;
    }

    public List<Videojuego> buscarPorRango(Double min, Double max) {
        List<Videojuego> lista = videojuegoRepo.buscarPorRangoPrecio(min, max);
        lista.forEach(this::calcularIVA);
        return lista;
    }

    public Videojuego aplicarDescuento(Long id, Double porcentaje) {
        Videojuego v = obtener(id);
        double nuevoPrecio = v.getPrecio() * (1 - porcentaje / 100);
        v.setPrecio(nuevoPrecio);
        Videojuego actualizado = videojuegoRepo.save(v);
        calcularIVA(actualizado);
        return actualizado;
    }
}