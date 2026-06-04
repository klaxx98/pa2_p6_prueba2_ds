package main.java.uce.edu.ec.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "asignatura")
public class Asignatura {

    @Id
    @SequenceGenerator(name = "asignatura_seq", sequenceName = "asignatura_seq", allocationSize = 1)
    @GeneratedValue(strategy=GenerationType.SEQUENCE, generator = "asignatura_seq")
    @Column(name = "asig_id")
    private Integer id;
    @Column(name = "asig_codigo")
    private String codigo;
    @Column(name = "asig_nombre")
    private String nombre;
    @Column(name = "asig_nivel")
    private String nivel;
    @Column(name = "asig_creditos")
    private Integer creditos;
    @Column(name = "asig_fecha_creacion")
    private LocalDate fechaCreacion;

    public Asignatura(Integer id, String codigo, String nombre, String nivel, Integer creditos, LocalDate fechaCreacion) {
        this.id = id;
        this.codigo = codigo;
        this.creditos = creditos;
        this.fechaCreacion = fechaCreacion;
        this.nivel = nivel;
        this.nombre = nombre;
        
    }

    public Asignatura() {

    }

    public Integer getId() {
        return id;

    }

    public void setId(Integer id) {
        this.id = id;

    }

    public String getCodigo() {
        return codigo;

    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;

    }

    public String getNombre() {
        return nombre;

    }

    public void setNombre(String nombre) {
        this.nombre = nombre;

    }

    public String getNivel() {
        return nivel;

    }

    public void setNivel(String nivel) {
        this.nivel = nivel;

    }

    public Integer getCreditos() {
        return creditos;

    }

    public void setCreditos(Integer creditos) {
        this.creditos = creditos;

    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;

    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;

    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Asignatura{");
        sb.append("id=").append(id);
        sb.append(", codigo=").append(codigo);
        sb.append(", nombre=").append(nombre);
        sb.append(", nivel=").append(nivel);
        sb.append(", creditos=").append(creditos);
        sb.append(", fechaCreacion=").append(fechaCreacion);
        sb.append('}');
        return sb.toString();

    }

}
