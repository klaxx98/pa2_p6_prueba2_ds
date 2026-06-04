package main.java.uce.edu.ec.infrastructure.repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import main.java.uce.edu.ec.domain.model.Estudiante;
import main.java.uce.edu.ec.domain.repository.EstudianteRepository;

@ApplicationScoped
public class EstudianteRepositoryImpl implements EstudianteRepository {

    @Inject
    EntityManager em;

    @Override
    public void insertar(Estudiante estudiante) {
        this.em.persist(estudiante);
    }

    @Override
    public List<Estudiante> buscarTodos() {
        TypedQuery<Estudiante> query = em.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return query.getResultList();

    }

    @Override
    public void actualizar(Estudiante estudiante) {
        this.em.merge(estudiante);

    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.em.find(Estudiante.class, id));

    }

}
