package Model;
import javax.persistence.*;
import java.sql.Date;
import java.util.Set;

@Entity
@Table(name = "profesor")
public class ProfesorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "nome", length = 100)
    private String nome;

    @Column(name = "nacemento")
    private Date nacemento;

    // Relación OneToMany (Un profesor tiene muchos alumnos)
    @OneToMany(mappedBy = "profesor", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<AlumnoModel> alumnos;

    // Constructores, Getters y Setters

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Date getNacemento() { return nacemento; }
    public void setNacemento(Date nacemento) { this.nacemento = nacemento; }

    public Set<AlumnoModel> getAlumnos() { return alumnos; }
    public void setAlumnos(Set<AlumnoModel> alumnos) { this.alumnos = alumnos; }

    @Override
    public String toString(){
        return "Profesor - Id: "+ getId() + ", Nome: "+ getNome()+ ", Nacemento: "+ getNacemento();
    }
}