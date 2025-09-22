public class Zoo {
    Animal[] animals;
    String name;
    String city;
    final int nbrCages = 25;
    int compteur = 0;

    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        //this.nbrCages = nbrCages;
        animals = new Animal[nbrCages];
    }

    void displayZoo() {
        System.out.println("Name: " + name + " ,City: " + city + ", Number of cages: " + nbrCages + " ");
    }

    @Override
    public String toString() {
        return "Zoo{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                ", currentAnimals=" + compteur +
                '}';
    }

    // Improved AddAnimal method
    public boolean AddAnimal(Animal a) {
        // Check if zoo is full
        if (compteur >= animals.length) {
            System.out.println("Zoo is full! Cannot add " + a.name);
            return false;
        }

        // Check if animal already exists
        if (searchAnimal(a) != -1) {
            System.out.println(a.name + " is already in the zoo!");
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
            if (animals[i].name.equals(animal.name)) {
                return i; // Return index if found
            }
        }
        return -1; // Return -1 if not found
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) {
            System.out.println(animal.name + " not found in the zoo!");
            return false; // animal not found
        }

        // Shift elements to remove the animal
        for (int i = index; i < compteur - 1; i++) {
            animals[i] = animals[i + 1];
        }

        animals[compteur - 1] = null; // clear last element
        compteur--; // reduce the count
        System.out.println(animal.name + " has been removed from the zoo.");
        return true;
    }

    public boolean isZoofull() {
        return compteur >= nbrCages;
    }

    public static Zoo comparerZoo(Zoo z1, Zoo z2) {
        return (z1.compteur >= z2.compteur) ? z1 : z2;
    }

}
