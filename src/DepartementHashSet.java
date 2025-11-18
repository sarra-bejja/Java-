import java.util.*;
import java.util.Comparator.*;

public class DepartementHashSet implements IDepartement<Departement>{
    private HashSet<Departement> departements;
    public DepartementHashSet(){
        this.departements = new HashSet<>();
    }

    @Override
    public void ajouterDepartement(Departement departement) {
        departements.add(departement);

    }

    @Override
    public boolean RechercherDepartement(Departement departement) {
        return departements.contains(departement);
    }


    @Override
    public void supprimerDepartement(Departement departement) {
        departements.remove(departement);

    }

    @Override
    public void affichierDepartement() {
        if(departements.isEmpty()){
            System.out.println("Les departements est vide");
        }
        else{
            Iterator<Departement> iterator = departements.iterator();
            while(iterator.hasNext()){
                System.out.println(iterator.next());
            }
        }

    }

    @Override
    public void trierDepartementParId() {
        List<Departement> Ldepartements = new ArrayList<>(departements);
        Ldepartements.sort(Comparator.comparingInt(Departement::getId));
        for (Departement departement : Ldepartements) {
            System.out.println(departement);
        }
    }

    @Override
    public void trierDepartementParNomEtNombreEmployes() {
        List<Departement> Ldepartements = new ArrayList<>(departements);
        Ldepartements.sort(Comparator.comparing(Departement::getNomdep).thenComparingInt(Departement::getNbrEmploye));
        for (Departement departement : Ldepartements) {
            System.out.println(departement);
        }

    }

    public boolean RechercherDepartement(String nomdep) {
        Iterator<Departement> iterator = departements.iterator();
        while (iterator.hasNext()) {
            Departement departement = iterator.next();
            if(departement.getNomdep().equals(nomdep)){
                return true;
            }
        }
        return false;


    }


}
