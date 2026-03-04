package co.edu.uniquindio.gamestore.service;

import co.edu.uniquindio.gamestore.entity.Desarrolladora;
import co.edu.uniquindio.gamestore.repository.DesarrolladoraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DesarrolladoraService {

    private final DesarrolladoraRepository repository;

    public List<Desarrolladora> listar() {
        return repository.findAll();
    }

    public Desarrolladora crear(Desarrolladora d) {
        return repository.save(d);
    }
}