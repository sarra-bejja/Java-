//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AffectationHashMap af = new AffectationHashMap();

        Employe e1 = new Employe(3, "Sarra", "Bejja", "Informatique", 5);
        Employe e2 = new Employe(1, "Karim", "Slim", "Comptabilité", 3);
        Employe e3 = new Employe(2, "Nour", "Hedi", "Marketing", 4);

        Departement d1 = new Departement(10, "Informatique", 20);
        Departement d2 = new Departement(20, "Comptabilité", 12);
        Departement d3 = new Departement(30, "Marketing", 15);

        af.ajouterEmployeDepartement(e1, d1);
        af.ajouterEmployeDepartement(e2, d2);
        af.ajouterEmployeDepartement(e3, d3);

        System.out.println();
        af.afficherEmployesEtDepartements();

        System.out.println("\n=== Test doublon ===");
        af.ajouterEmployeDepartement(e1, d2);

        System.out.println("\nRecherche Sarra : " + af.rechercherEmploye(e1));
        System.out.println("Recherche département Marketing : " + af.rechercherDepartement(d3));

        System.out.println("\nEmployés :");
        af.afficherEmployes();

        System.out.println("\nDépartements :");
        af.afficherDepartements();

        System.out.println("\nSuppression d'une affectation :");
        af.supprimerEmployeEtDepartement(e2, d2);

        System.out.println("\nTri :");
        System.out.println(af.trierMap());

        System.out.println("\nSupprimer e3 :");
        af.supprimerEmploye(e3);

        System.out.println("\nAffichage final :");
        af.afficherEmployesEtDepartements();
    }
}





