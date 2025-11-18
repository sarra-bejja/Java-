import java.util.Objects;

public class Departement {
    private int id;
    private String nomdep;
    private int nbrEmploye;
    public Departement(int id, String nomdep, int nbrEmploye) {
        this.id = id;
        this.nomdep = nomdep;
        this.nbrEmploye = nbrEmploye;

    }
    public Departement() {}
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNomdep() {
        return nomdep;
    }
    public void setNomdep(String nomdep) {
        this.nomdep = nomdep;
    }
    public int getNbrEmploye() {
        return nbrEmploye;
    }
    public void setNbrEmploye(int nbrEmploye) {
        this.nbrEmploye = nbrEmploye;
    }

    @Override
    public String toString() {
        return "Departement{" +
                "id=" + id +
                ", nomdep='" + nomdep + '\'' +
                ", nbrEmploye=" + nbrEmploye +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!(o instanceof Departement departement)) {
            return false;
        }
        return id == departement.id && Objects.equals(nomdep, departement.nomdep);
    }


    @Override
    public int hashCode() {
        return Objects.hash(id, nomdep, nbrEmploye);
    };




}

