//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        // Création des employés
        Employe e1 = new Employe(1, "Sarra", "Bejja", "Informatique", 3);
        Employe e2 = new Employe(2, "Moomen", "Trabelsi", "Finance", 2);
        Employe e3 = new Employe(3, "Douha", "Mansour", "Informatique", 4);
        Employe e4 = new Employe(4, "Ouma", "Ben Ali", "RH", 1);

        // Ajout
        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);
        societe.ajouterEmploye(e4);

        // Affichage
        societe.displayEmploye();

        // Recherche
        System.out.println("\n Recherche de 'Sarra' : " + societe.rechercherEmploye("Sarra"));
        System.out.println(" Recherche de 'kiki' : " + societe.rechercherEmploye("Kiki"));

        // Suppression
        System.out.println("\n🗑 Suppression de Moomen :");
        societe.supprimerEmploye(e2);

        societe.displayEmploye();

        // Tri par ID
        societe.trierEmployeParId();
        societe.displayEmploye();

        // Tri par Nom, Département et Grade
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();
        DepartementHashSet departementHashSet=new DepartementHashSet();
        Departement dep=new Departement(112,"dep1",56);
        Departement depp=new Departement(113,"dep2",210);
        Departement deppp=new Departement(114,"dep3",12);

        departementHashSet.ajouterDepartement(dep);
        departementHashSet.ajouterDepartement(depp);
        departementHashSet.ajouterDepartement(deppp);




        System.out.println("/n affichage liste:");
        departementHashSet.affichierDepartement();

        System.out.println("/n Recherche dep par nom:");
        departementHashSet.RechercherDepartement("dep2");

        departementHashSet.trierDepartementParId();
        System.out.println("/n tri par id:");
        departementHashSet.affichierDepartement();

        departementHashSet.trierDepartementParNomEtNombreEmployes();
        System.out.println("/n tri par nom et nombre emplyes:");
        departementHashSet.affichierDepartement();

        System.out.println("/n set after deleting:");
        departementHashSet.supprimerDepartement(dep);
        departementHashSet.affichierDepartement();




    }
    }


