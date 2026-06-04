package main.java.uce.edu.ec.application.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import main.java.uce.edu.ec.domain.model.Estudiante;
import main.java.uce.edu.ec.domain.repository.EstudianteRepository;

@ApplicationScoped
@Transactional
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public void insertarEstudiante(Estudiante estudiante) {
        this.estudianteRepository.insertar(estudiante);

    }

    public List<Estudiante> buscarTodosLosEstudiantes() {
        return this.estudianteRepository.buscarTodos();

    }

    public void actualizarEstudiante(Estudiante estudiante) {
        this.estudianteRepository.actualizar(estudiante);

    }

    public void eliminarEstudiante(Integer id) {
        this.estudianteRepository.eliminar(id);
        
    }

}
