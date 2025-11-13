package Services;

import Config.HibernateConfig;
import Model.AsignaturaModel;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.Serializable;
import java.util.List;

public class AsignaturaService implements Serializable {

    //Crear
    public void crearAsignatura(String nome, double creditos, String descripcion ) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            AsignaturaModel asignaturaModel = new AsignaturaModel();
            asignaturaModel.setNome(nome);
            asignaturaModel.setDescripcion(descripcion);
            asignaturaModel.setCreditos(creditos);
            session.save(asignaturaModel);
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al crear en asignatura: " + e.getMessage());
        }
    }

    //Leer
    public AsignaturaModel leerAsignatura(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.get(AsignaturaModel.class, id);
        } catch (Exception e) {
            System.out.println("Error al leer la asignatura: " + e.getMessage());
            return null;
        }
    }

    //Actualizar
    public void actualizarCamposAsignatura(int id, String nuevoNombre, double nuevosCreditos, String nuevaDescripcion) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            AsignaturaModel asignatura = session.get(AsignaturaModel.class, id);

            // Cambiar campos
            if (asignatura != null) {
                asignatura.setNome(nuevoNombre);
                asignatura.setCreditos(nuevosCreditos);
                asignatura.setDescripcion(nuevaDescripcion);
                // Hibernate actualiza los cambios
                session.update(asignatura);
            }

            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al actualizar la asignatura: " + e.getMessage());
        }
    }

    //Eliminar
    public void eliminarAsignatura(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            AsignaturaModel asignaturaModel = session.get(AsignaturaModel.class, id);
            if (asignaturaModel != null) {
                session.delete(asignaturaModel);
            } else {
                System.out.println("No se encontro la asignatura");
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error al eliminar la asignatura: " + e.getMessage());
        }
    }

    //Listar
    public List<AsignaturaModel> listarAsignaturas() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("from AsignaturaModel", AsignaturaModel.class).getResultList();
        } catch (Exception e) {
            System.out.println("Error al listar las asignaturas: " + e.getMessage());
            return null;
        }
    }
}