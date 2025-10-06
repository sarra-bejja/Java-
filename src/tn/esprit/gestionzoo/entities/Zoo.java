package tn.esprit.gestionzoo.entities;

public class Zoo {
    Animal[] animals;
    private String name;
    private String city;
    private static final int nbrCages = 25;
    private static int compteur = 0;

    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        //this.nbrCages = nbrCages;
        animals = new Animal[nbrCages];
    }

    public void displayZoo() {
        System.out.println("Name: "+name+ " ,City: " + city + ", Number of cages: " + nbrCages + " ");
    }

    @Override
    public String toString() {
        return "tn.esprit.gestionzoo.entities.Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                ", currentAnimals=" + compteur +
                '}';
    }

    // Improved AddAnimal method
    public boolean AddAnimal(Animal a) {
        // Check if zoo is full
        if (Zoo.isZoofull()) {
            System.out.println("Zoo is full! Cannot add " + a.getName());
            return false;
        }

        // Check if animal already exists
        if (searchAnimal(a) != -1) {
            System.out.println(a.getName() + " is already in the zoo!");
            return false;
        }

        // Add animal
        animals[compteur] = a;
        compteur++;
        return true;
    }

    public void afficherAnimaux() {
        System.out.println("Animaux dans le zoo " + name + " :");
        for (int i = 0; i < compteur; i++) {
            System.out.println(animals[i]);
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < compteur; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i; // Return index if found
            }
        }
        return -1; // Return -1 if not found
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) {
            return false; // animal not found
        }

        // Shift elements to remove the animal
        for (int i = index; i < compteur - 1; i++) {
            animals[i] = animals[i + 1];
        }

        animals[compteur - 1] = null; // clear last element
        compteur--; // reduce the count
        return true;
    }

    public static boolean isZoofull() {
        return compteur >= nbrCages;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        return (z1.compteur > z2.compteur) ? z1 : z2;
    }

    public Animal[] getAnimals() {
        return animals;
    }
    public void setAnimals(Animal[] animals) {
        this.animals = animals;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if(name.isEmpty()){
            System.out.println("Name is empty");
        }
        else{
            this.name = name;
        }
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public int getNbrCages() {
        return nbrCages;
    }



}
