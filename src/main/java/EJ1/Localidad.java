package EJ1;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table (name = "localidades")
public class Localidad {
    //clave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cod_loc;
    private String nombre;
    private int censo;
    private int habitantes;
    private String nom_prov;

    @Column(name = "cod_loc")
    private Integer codLoc;

    public Localidad () {

    }

    public Localidad (int cod_loc, String nombre, int censo, int habitantes, String nom_prov) {
        this.cod_loc = cod_loc;
        this.nombre =nombre;
        this.censo = censo;
        this.habitantes = habitantes;
        this.nom_prov =nom_prov;
    }

    public int getCod_loc() {
        return cod_loc;
    }

    public void setCod_loc(int cod_loc) {
        this.cod_loc = cod_loc;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCenso() {
        return censo;
    }

    public void setCenso(int censo) {
        this.censo = censo;
    }

    public int getHabitantes() {
        return habitantes;
    }

    public void setHabitantes(int habitantes) {
        this.habitantes = habitantes;
    }

    public String getNom_prov() {
        return nom_prov;
    }

    public void setNom_prov(String nom_prov) {
        this.nom_prov = nom_prov;
    }

    public Integer getCodLoc() {
        return codLoc;
    }

    public void setCodLoc(Integer codLoc) {
        this.codLoc = codLoc;
    }

    @Override
    public String toString () {
        return "Localidad {" +
                " codigo localidad: " + cod_loc +
                " nombre: " + nombre +
                " censo: " + censo +
                " habitantes: " + habitantes +
                " provincia: " + nom_prov +
                " }";
    }
}
