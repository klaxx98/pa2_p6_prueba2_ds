package main.java.uce.edu.ec.infrastructure.repository;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import main.java.uce.edu.ec.domain.model.Asignatura;
import main.java.uce.edu.ec.domain.repository.AsignaturaRepository;

@ApplicationScoped
public class AsignaturaRepositoryImpl implements AsignaturaRepository {

    @Inject
    EntityManager em;

     @Override
    public void insertar(Asignatura asignatura) {
        em.persist(asignatura);

    }

    @Override
    public List<Asignatura> buscarPorNivel(String nivel) {
        TypedQuery<Asignatura> query = em.createQuery("SELECT a FROM Asignatura a WHERE a.nivel = :nivel", Asignatura.class);
        query.setParameter("nivel", nivel);
        return query.getResultList();
        
    }

    @Override
    public List<Asignatura> buscarPorNombre(String nombre) {
        //SELECT * FROM asignatura WHERE asig_nombre LIKE '%nombre%'
        TypedQuery<Asignatura> query = em.createQuery("SELECT a FROM Asignatura a WHERE a.nombre LIKE :nombre", Asignatura.class);
        query.setParameter("nombre", "%" + nombre + "%");
        return query.getResultList();

    }

    @Override
    public Long contarAsignaturas() {
        return this.em.createQuery("SELECT COUNT(a) FROM Asignatura a", Long.class).getSingleResult();

    }

    @Override
    public List<Asignatura> buscarTodas() {
        TypedQuery<Asignatura> query = em.createQuery("SELECT a FROM Asignatura a", Asignatura.class);
        return query.getResultList();
        
    }

}
