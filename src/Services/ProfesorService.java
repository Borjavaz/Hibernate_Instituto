package Services;

import Config.HibernateConfig;
import Model.ProfesorModel;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.Date;
import java.util.List;

public class ProfesorService {

    //Crear
    public void crearProfesor(String nome, Date nacemento ) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            ProfesorModel profesorModel = new ProfesorModel();
            profesorModel.setNacemento(nacemento);
            profesorModel.setNome(nome);
            session.save(profesorModel);
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al crear profesor: " + e.getMessage());
        }
    }

    //Leer
    public ProfesorModel leerProfesor(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.get(ProfesorModel.class, id);
        } catch (Exception e) {
            System.out.println("Error al leer el Profesor: " + e.getMessage());
            return null;
        }
    }

    //Actualizar
    public void actualizarProfesor(int id, String nome, Date nacemento) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            ProfesorModel profesor = session.get(ProfesorModel.class, id);

            if (profesor != null) {
                profesor.setNome(nome);
                profesor.setNacemento(nacemento);
                session.update(profesor);
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al actualizar el profesor: " + e.getMessage());
        }
    }

    //Eliminar
    public void eliminarProfesor(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            ProfesorModel profesorModel = session.get(ProfesorModel.class, id);
            if (profesorModel != null) {
                session.delete(profesorModel);
            } else {
                System.out.println("No se encontró Profesor para eliminar");
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al eliminar profesor: " + e.getMessage());
        }
    }

    //Listar
    public List<ProfesorModel> listarProfesor() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("from ProfesorModel", ProfesorModel.class).getResultList();
        } catch (Exception e) {
            System.out.println("Error al listar profesores: " + e.getMessage());
            return null;
        }
    }
}