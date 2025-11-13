package Model;
import javax.persistence.*;
import java.io.Serializable;


@Entity
@Table(name = "asignatura")
public class AsignaturaModel implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(name = "nome")
    String nome;

    @Column(name = "creditos") // Equivalente a 'peso'
    double creditos;

    @Column(name = "descripcion") // Equivalente a 'misc'
    String descripcion;

    // Constructores, Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setNombre(String s) {
        this.nome = s;
    }

    public String getNombre() {
        return nome;
    }

    public double getCreditos() {
        return creditos;
    }

    public void setCreditos(double creditos) {
        this.creditos = creditos;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString(){
        return "Asignatura - Id: "+getId()+ ", Nome: "+ getNome()+ ", Creditos: "+ getCreditos() + ", Descripcion: "+ getDescripcion();
    }


}