package main.java.uce.edu.ec;

import java.time.LocalDate;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import main.java.uce.edu.ec.application.service.AsignaturaService;
import main.java.uce.edu.ec.application.service.EstudianteService;
import main.java.uce.edu.ec.domain.model.Asignatura;
import main.java.uce.edu.ec.domain.model.Estudiante;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
        
    }

    public static class App implements QuarkusApplication {

        @Inject
        private AsignaturaService asignaturaService;

        @Inject
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) throws Exception {
            System.out.println("\nIniciando aplicación...\n");


            /*
            PRIMERA PREGUNTA: ENTIDAD ASIGNATURA Y REPOSITORIO ASIGNATURA
            */
            Asignatura asignatura1 = new Asignatura();
            asignatura1.setCodigo("11-11");
            asignatura1.setNombre("Matemáticas");
            asignatura1.setNivel("Primer Nivel");
            asignatura1.setCreditos(4);
            asignatura1.setFechaCreacion(LocalDate.of(2020, 1, 15));
            asignaturaService.insertarAsignatura(asignatura1);

            Asignatura asignatura2 = new Asignatura();
            asignatura2.setCodigo("22-22");
            asignatura2.setNombre("Física");
            asignatura2.setNivel("Primer Nivel");
            asignatura2.setCreditos(3);
            asignatura2.setFechaCreacion(LocalDate.of(2021, 5, 10));
            asignaturaService.insertarAsignatura(asignatura2);

            Asignatura asignatura3 = new Asignatura();
            asignatura3.setCodigo("33-33");
            asignatura3.setNombre("Química");
            asignatura3.setNivel("Segundo Nivel");
            asignatura3.setCreditos(4);
            asignatura3.setFechaCreacion(LocalDate.of(2022, 3, 20));
            asignaturaService.insertarAsignatura(asignatura3);

            Asignatura asignatura4 = new Asignatura();
            asignatura4.setCodigo("44-44");
            asignatura4.setNombre("Matemáticas Avanzadas");
            asignatura4.setNivel("Segundo Nivel");
            asignatura4.setCreditos(3);
            asignatura4.setFechaCreacion(LocalDate.of(2023, 7, 5));
            asignaturaService.insertarAsignatura(asignatura4);

            Asignatura asignatura5 = new Asignatura();
            asignatura5.setCodigo("55-55");
            asignatura5.setNombre("Físicas Avanzadas");
            asignatura5.setNivel("Tercer Nivel");
            asignatura5.setCreditos(4);
            asignatura5.setFechaCreacion(LocalDate.of(2023, 9, 15));
            asignaturaService.insertarAsignatura(asignatura5);

            /*
            BUSCAR ASIGNATURAS POR NIVEL
            */
            System.out.println(this.asignaturaService.buscarAsignaturasPorNivel("Primer Nivel"));

            /*
            BUSCAR ASIGNATURAS CUYO NOMBRE CONTIENE TEXTO DETERMINADO
            */
            this.asignaturaService.buscarAsignaturasPorNombre("Avanzadas").forEach(System.out::println);

            /*
            CONTAR EL NUMERO TOTAL DE ASIGNATURAS
            */
            System.out.println("Número total de asignaturas: " + this.asignaturaService.contarAsignaturas());

            this.asignaturaService.buscarTodasLasAsignaturas().forEach(System.out::println);

            /*
            SEGUNDA PREGUNTA: ENTIDAD ESTUDIANTE CON INTERCEPTORES
            */
            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("David");
            estudiante.setApellido("Salazar");
            estudiante.setCedula("1234567890");

            this.estudianteService.insertarEstudiante(estudiante);

            return 0;
        }

    }

}
