package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;

public class ZooManagment {
    public static void main(String[] args) {


        Animal lion = new Animal("lions", "Lion", 5, true);
        Zoo myZoo = new Zoo("sara's tn.esprit.gestionzoo.entities.Zoo", "Djerba", 3);
        //6-2:après l'utilisation de constructeur Le code devient plus facile et lisible et on réduit le nombre de lignes nécessaires pour créer un objet

        Animal tiger = new Animal("tigers", "Tiger", 4, true);
        Animal eagle = new Animal("birds", "Eagle", 3, false);
        Animal cat = new Animal("cats", "bicha", 2, true);

        Zoo anotherZoo = new Zoo("Another tn.esprit.gestionzoo.entities.Zoo", "Tunis",2);



        myZoo.displayZoo();

        System.out.println(myZoo);
        System.out.println(myZoo.toString());

        //je remarque que Sans redéfinir toString(), System.out.println(myZoo) affiche l'adresse mémoire

        System.out.println(lion);
        System.out.println(tiger);
        System.out.println(eagle);

        System.out.println(myZoo.AddAnimal(lion));   // true
        System.out.println(myZoo.AddAnimal(tiger));  // true
        System.out.println(myZoo.AddAnimal(eagle));  // true


        System.out.println(myZoo.AddAnimal(cat)); // false
        //10- i noticed that when the zoo is full it returns false

        myZoo.afficherAnimaux();
        // i noticed that all 3 animals (lion, tiger, eagle) are displayed in the order added

        int indexLion = myZoo.searchAnimal(lion);
        System.out.println("Index du lion: " + indexLion);
        // i noticed that it returns the correct index of the lion (0)

        int indexCat = myZoo.searchAnimal(cat);
        System.out.println("Index du chat: " + indexCat);
        // i noticed that it returns -1 because the cat is not in the zoo

        anotherZoo.afficherAnimaux();

        System.out.println("Is " + myZoo.getName() + " full? " + myZoo.isZoofull());

        Zoo biggerZoo = Zoo.comparerZoo(myZoo, anotherZoo);
        System.out.println("The zoo with more animals is: " + biggerZoo.getName());


    }
}
