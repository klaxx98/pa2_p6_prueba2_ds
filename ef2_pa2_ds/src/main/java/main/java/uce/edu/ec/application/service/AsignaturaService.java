package main.java.uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import main.java.uce.edu.ec.domain.model.Asignatura;
import main.java.uce.edu.ec.domain.repository.AsignaturaRepository;

@ApplicationScoped
@Transactional
public class AsignaturaService {

    @Inject
    private AsignaturaRepository asignaturaRepository;

    public void insertarAsignatura(Asignatura asignatura) {
        this.asignaturaRepository.insertar(asignatura);

    }

    public List<Asignatura> buscarAsignaturasPorNivel(String nivel) {
        return this.asignaturaRepository.buscarPorNivel(nivel);

    }

    public List<Asignatura> buscarAsignaturasPorNombre(String nombre) {
        return this.asignaturaRepository.buscarPorNombre(nombre);

    }

    public List<Asignatura> buscarTodasLasAsignaturas() {
        return this.asignaturaRepository.buscarTodas();

    }

    public Long contarAsignaturas() {
        return this.asignaturaRepository.contarAsignaturas();

    }

}
