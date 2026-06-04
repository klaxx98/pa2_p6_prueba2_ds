package main.java.uce.edu.ec.domain.repository;

import java.util.List;

import main.java.uce.edu.ec.domain.model.Estudiante;

public interface EstudianteRepository {

    public void insertar(Estudiante estudiante);
    public List<Estudiante> buscarTodos();
    public void actualizar(Estudiante estudiante);
    public void eliminar(Integer id);

}
