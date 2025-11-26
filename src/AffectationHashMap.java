import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
public class AffectationHashMap {

    private HashMap<Employe, Departement> map = new HashMap<>();

    // 2. Ajouter un employé dans un département
    public void ajouterEmployeDepartement(Employe e, Departement d) {

        if (map.containsKey(e)) {
            System.out.println(" L'employé " + e.getNom() +
                    " est déjà affecté au département : " +
                    map.get(e).getNomdep());
        } else {
            map.put(e, d);
            System.out.println("✔ Employé " + e.getNom() +
                    " affecté à " + d.getNomdep());
        }
    }

    // 3.a Affichage
    public void afficherEmployesEtDepartements() {
        if (map.isEmpty()) {
            System.out.println("Aucune affectation.");
            return;
        }

        System.out.println("=== Affectations ===");
        for (Map.Entry<Employe, Departement> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "  ->  " + entry.getValue());
        }
    }

    // 4. Supprimer un employé
    public void supprimerEmploye(Employe e) {
        if (map.remove(e) != null)
            System.out.println("✔ Employé supprimé.");
        else
            System.out.println(" Employé introuvable.");
    }

    // 5. Supprimer une affectation précise
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        if (map.containsKey(e) && map.get(e).equals(d)) {
            map.remove(e);
            System.out.println(" Affectation supprimée.");
        } else {
            System.out.println(" Cette affectation n'existe pas.");
        }
    }

    // 6. Liste employés
    public void afficherEmployes() {
        System.out.println("=== Employés ===");
        for (Employe e : map.keySet()) {
            System.out.println(e);
        }
    }

    // 7. Liste départements
    public void afficherDepartements() {
        System.out.println("=== Départements ===");
        for (Departement d : map.values()) {
            System.out.println(d);
        }
    }

    // 8. Recherche Employe
    public boolean rechercherEmploye(Employe e) {
        return map.containsKey(e);
    }

    // 9. Recherche Département
    public boolean rechercherDepartement(Departement d) {
        return map.containsValue(d);
    }

    // 10. Tri employés par ID
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(map);
    }
}