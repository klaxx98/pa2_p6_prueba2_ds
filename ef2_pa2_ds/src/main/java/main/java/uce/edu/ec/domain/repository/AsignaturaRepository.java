package main.java.uce.edu.ec.domain.repository;

import java.util.List;

import main.java.uce.edu.ec.domain.model.Asignatura;

public interface AsignaturaRepository {

    public void insertar(Asignatura asignatura);
    public List<Asignatura> buscarPorNivel(String nivel);
    public List<Asignatura> buscarPorNombre(String nombre);
    public List<Asignatura> buscarTodas();
    public Long contarAsignaturas();

}
