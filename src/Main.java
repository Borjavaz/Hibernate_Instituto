import Model.AsignaturaModel;
import Model.ProfesorModel;
import Model.AlumnoModel;
import Serializacion.Serial;
import Services.ProfesorService;
import Services.AsignaturaService;
import Services.AlumnoService;
import XML.ProfesorXML;
import XML.LeerXML;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // instancio los 3 servicios
        ProfesorService profesor = new ProfesorService();
        AsignaturaService asignatura = new AsignaturaService();
        AlumnoService alumno = new AlumnoService();

        // 1. Creacion de 2 profesores
        System.out.println("--- 1. Creación de Profesores ---");
        profesor.crearProfesor("Laura Míguez", new Date(100, 5, 14)); // Fecha 2000-06-14
        profesor.crearProfesor("Marcos Castro", new Date(95, 10, 23)); // Fecha 1995-11-23

        // 2. Creación de Asignaturas
        System.out.println("\n--- 2. Creación de Asignaturas ---");
        // ID 1
        asignatura.crearAsignatura("Programación", 12.0, "Introducción a Java y estructuras de datos.");
        // ID 2
        asignatura.crearAsignatura("Bases de Datos", 6.0, "SQL y modelado de sistemas de información.");
        // ID 3
        asignatura.crearAsignatura("Desarrollo Web", 9.0, "Frontend y Backend con frameworks modernos.");
        // ID 4
        asignatura.crearAsignatura("Sistemas Operativos", 6.0, "Conceptos de SO y administración de redes.");
        // ID 5
        asignatura.crearAsignatura("Inglés Técnico", 3.0, "Terminología y documentación en inglés.");

        // 3. Creación de Alumnos (Asignación: Alumno.profesor = ManyToOne; Alumno.asignatura = OneToOne)
        System.out.println("\n--- 3. Creación de Alumnos ---");
        // Alumnos de Laura (ID 1)
        alumno.crearAlumno("Ana López", new Date(105, 3, 1), 1, 1); // ID 1 - Prog - Laura
        alumno.crearAlumno("Luis Gómez", new Date(106, 7, 15), 2, 1); // ID 2 - BBDD - Laura
        alumno.crearAlumno("Sara Rey", new Date(107, 11, 22), 3, 1); // ID 3 - Web - Laura

        // Alumnos de Marcos (ID 2)
        alumno.crearAlumno("Javier Paz", new Date(105, 0, 5), 4, 2); // ID 4 - SO - Marcos
        alumno.crearAlumno("Eva Soto", new Date(106, 9, 10), 5, 2); // ID 5 - Inglés - Marcos
        alumno.crearAlumno("Carlos Noya", new Date(107, 4, 25), 1, 2); // ID 6 - Prog - Marcos


        // 4. Listar antes de actualizar
        System.out.println("\n--- 4. Listado Inicial ---");
        profesor.listarProfesor().forEach(System.out::println);
        asignatura.listarAsignaturas().forEach(System.out::println);
        alumno.listarAlumnos().forEach(System.out::println);

        // 5. Serializar 2 Asignaturas
        System.out.println("\n--- 5. Serialización ---");
        List<AsignaturaModel> asignaturasParaSerializar = new ArrayList<>();
        // ID 1 y ID 2 (Programación y Bases de Datos)
        asignaturasParaSerializar.add(asignatura.leerAsignatura(1));
        asignaturasParaSerializar.add(asignatura.leerAsignatura(2));
        Serial.serializarAsignaturas(asignaturasParaSerializar);

        // 6. Actualizar datos en BD
        System.out.println("\n--- 6. Actualización en BD ---");

        // Actualizar Profesores
        profesor.actualizarProfesor(1, "Laura Míguez (Actualizada)", new Date(101, 7, 7));
        profesor.actualizarProfesor(2, "Marcos Castro (Actualizado)", new Date(96, 12, 3));

        // Actualizar Asignaturas
        asignatura.actualizarCamposAsignatura(3, "Desarrollo Web (Avanzado)", 15.0, "Frontend, Backend y Cloud.");
        asignatura.actualizarCamposAsignatura(4, "Sistemas Operativos (Linux)", 6.0, "Conceptos de SO y administración en Linux.");

        // Actualizar Alumnos
        alumno.actualizarAlumno(1, "Ana López (Senior)", new Date(106, 1, 1));
        alumno.actualizarAlumno(4, "Javier Paz (Junior)", new Date(106, 2, 2));


        // 7. Deserializar y Usar Datos para Actualizar Asignaturas en BD
        System.out.println("\n--- 7. Deserialización y Re-actualización de BD ---");
        List<AsignaturaModel> asignaturasDeserializadas = Serial.deserializar();

        // Simular una actualización de los objetos deserializados antes de guardarlos de nuevo
        if (asignaturasDeserializadas != null && asignaturasDeserializadas.size() >= 2) {
            AsignaturaModel prog = asignaturasDeserializadas.get(0);
            prog.setCreditos(prog.getCreditos() + 1.0); // Añadir un crédito
            prog.setNombre(prog.getNombre() + " V2");

            AsignaturaModel bbdd = asignaturasDeserializadas.get(1);
            bbdd.setDescripcion("Base de datos: Temas de optimización avanzada.");

            // Actualizar en BD usando el Service (asumiendo que los objetos deserializados tienen el ID correcto)
            asignatura.actualizarCamposAsignatura(prog.getId(), prog.getNome(), prog.getCreditos(), prog.getDescripcion());
            asignatura.actualizarCamposAsignatura(bbdd.getId(), bbdd.getNome(), bbdd.getCreditos(), bbdd.getDescripcion());
            System.out.println("Asignaturas actualizadas en BD con datos deserializados.");
        }


        // 8. Listar despues de la segunda actualización
        System.out.println("\n--- 8. Listado Final después de Actualizaciones ---");
        profesor.listarProfesor().forEach(System.out::println);
        asignatura.listarAsignaturas().forEach(System.out::println);
        alumno.listarAlumnos().forEach(System.out::println);


        // 9. Operaciones XML
        System.out.println("\n--- 9. Operaciones XML ---");
        // Escribir todos los profesores a XML
        ProfesorXML.XMLProfesor(profesor.listarProfesor());
        // Leer el XML
        LeerXML.leerXML();
    }
}
