package Services;

import Config.HibernateConfig;
import Model.ProfesorModel;
import Model.AsignaturaModel;
import Model.AlumnoModel;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class AlumnoService {

    //Crear
    public void crearAlumno(String nome, Date nacemento, int asignaturaId, int profesorId) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            AlumnoModel alumnoModel = new AlumnoModel();

            // Los servicios deben ser instanciados o pasados, aquí los instanciamos para simplicidad
            ProfesorModel profesorModel = new ProfesorService().leerProfesor(profesorId);
            AsignaturaModel asignaturaModel = new AsignaturaService().leerAsignatura(asignaturaId);

            alumnoModel.setNome(nome);
            alumnoModel.setNacemento(nacemento);
            alumnoModel.setAsignatura(asignaturaModel); // Relación OneToOne
            alumnoModel.setProfesor(profesorModel); // Relación ManyToOne

            session.save(alumnoModel);
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al crear alumno: " + e.getMessage());
        }
    }

    //Leer
    public AlumnoModel leerAlumno(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.get(AlumnoModel.class, id);
        } catch (Exception e) {
            System.out.println("Error al leer el alumno: " + e.getMessage());
            return null;
        }
    }

    //Actualizar
    public void actualizarAlumno(int id, String novoNome, Date novoNacemento) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            AlumnoModel alumno = session.get(AlumnoModel.class, id);

            if (alumno != null) {
                alumno.setNome(novoNome);
                alumno.setNacemento(novoNacemento);
                session.update(alumno);
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al actualizar alumno: " + e.getMessage());
        }
    }

    //Eliminar
    public void eliminarAlumno(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            AlumnoModel alumnoModel = session.get(AlumnoModel.class, id);
            if (alumnoModel != null) {
                session.delete(alumnoModel);
            } else {
                System.out.println("No se encontró el alumno para borrar");
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al eliminar alumno: " + e.getMessage());
        }
    }

    //Listar
    public List<AlumnoModel> listarAlumnos() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("from AlumnoModel", AlumnoModel.class).getResultList();
        } catch (Exception e) {
            System.out.println("Error al listar los alumnos: " + e.getMessage());
            return null;
        }
    }
}