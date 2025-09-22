
public class Zoomanagement {
        public  static void main(String args[]) {

            /*
                Animal lion = new Animal();
                lion.family = "lilouuu";
                lion.name = "Lion";
                lion.age = 5;
                lion.isMammal = true;

                Zoo myZoo = new Zoo();
                myZoo.name = "Esprit Zoo";
                myZoo.city = "Tunis";
                myZoo.nbrCages = 20;
             */

            Animal lion = new Animal("lions", "Lion", 5, true);
            Zoo myZoo = new Zoo("sara's Zoo", "Djerba", 20);
            //6-2:après l'utilisation de constructeur Le code devient plus facile et lisible et on réduit le nombre de lignes nécessaires pour créer un objet

            Animal tiger = new Animal("tigers", "Tiger", 4, true);
            Animal eagle = new Animal("birds", "Eagle", 3, false);


            myZoo.displayZoo();

            System.out.println(myZoo);
            System.out.println(myZoo.toString());

            //je remarque que Sans redéfinir toString(), System.out.println(myZoo) affiche l'adresse mémoire

            System.out.println(lion);
            System.out.println(tiger);
            System.out.println(eagle);




        }
    }


