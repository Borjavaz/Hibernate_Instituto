package Serializacion;

import Model.AsignaturaModel;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Serial {

    // Serializa la lista de asignaturas
    public static void serializarAsignaturas(List<AsignaturaModel> asignaturaModels){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Serializar.txt"))) {
            oos.writeObject(asignaturaModels);
            System.out.println("Asignaturas serializadas correctamente en Serializar.txt");
        } catch (IOException e) {
            System.out.println("Error al serializar: "+e.getMessage());
        }
    }

    // Deserializa la lista de asignaturas
    public static List<AsignaturaModel> deserializar() {
        List<AsignaturaModel> asignaturaModels = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Serializar.txt"))) {
            asignaturaModels = (List<AsignaturaModel>) ois.readObject();
            System.out.println("--- Asignaturas Deserializadas ---");
            for (AsignaturaModel asignatura : asignaturaModels) {
                System.out.println(asignatura);
            }
            System.out.println("----------------------------------");
        } catch (FileNotFoundException e) {
            System.out.println("Archivo de serialización no encontrado. Ejecute la serialización primero.");
        } catch (IOException e) {
            System.out.println("Error al deserializar: "+e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Objeto no encontrado al deserializar: "+e.getMessage());
        }
        return asignaturaModels;
    }
}