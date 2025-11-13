package Model;

import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name = "alumno")
public class AlumnoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(name = "nome")
    String nome;

    @Column(name = "nacemento")
    Date nacemento;

    // Relación OneToOne (Un Alumno tiene una Asignatura/Matrícula)
    @OneToOne
    @JoinColumn(name = "asignatura_id") // Equivalente a 'pokedexentry'
            AsignaturaModel asignatura;

    // Relación ManyToOne (Muchos Alumnos tienen un Profesor)
    @ManyToOne
    @JoinColumn(name = "profesor_id") // Equivalente a 'adestrador'
            ProfesorModel profesor;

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

    public Date getNacemento() {
        return nacemento;
    }

    public void setNacemento(Date nacemento) {
        this.nacemento = nacemento;
    }

    public AsignaturaModel getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(AsignaturaModel asignatura) {
        this.asignatura = asignatura;
    }

    public ProfesorModel getProfesor() {
        return profesor;
    }

    public void setProfesor(ProfesorModel profesor) {
        this.profesor = profesor;
    }

    @Override
    public String toString(){
        return "Alumno - Id: "+getId()+", Nome: "+getNome()+", Nacemento: "+getNacemento()+", Asignatura: "+
                (asignatura != null ? asignatura.getNome() : "N/A") + ", Profesor: "+
                (profesor != null ? profesor.getNome() : "N/A");
    }
}