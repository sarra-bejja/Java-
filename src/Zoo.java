public class Zoo {
    Animal[] animals;
    private String name;
    private String city;
    private static final int nbrCages = 25;
    private static int compteur = 0;
    public float maxDepth;

    Aquatic[] aquaticAnimals=new  Aquatic[10];

    public void AddAquaticAnimal(Aquatic aquatic){
        for(int i = 0;i<aquaticAnimals.length;i++){
            if (aquaticAnimals[i] == null) {
                aquaticAnimals[i] = aquatic;
                break;
            }
        }

    }

    public float maxPenguinSwimmingDepth(){
        for(int i = 0;i<aquaticAnimals.length;i++){
            if (aquaticAnimals[i]!=null && aquaticAnimals[i].getClass()==Penguin.class) {
                Penguin p = (Penguin) aquaticAnimals[i]; // Cast to Penguin
                if (p.swimmingDepth> maxDepth) {
                    maxDepth = p.swimmingDepth;
                }
            }
        }
        return maxDepth;
    }


    public void displayNumberOfAquaticsByType() {
        int dolphinCount = 0;
        int penguinCount = 0;

        for (Aquatic a : aquaticAnimals) {
            if (a != null) {
                if (a.getClass() == Dolphin.class) {
                    dolphinCount++;
                } else if (a.getClass() == Penguin.class) {
                    penguinCount++;
                }
            }
        }

        System.out.println("Number of Dolphins: " + dolphinCount);
        System.out.println("Number of Penguins: " + penguinCount);
    }




    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        //this.nbrCages = nbrCages;
        animals = new Animal[nbrCages];
    }



    @Override
    public String toString() {
        return "{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", nbrCages=" + nbrCages +
                ", currentAnimals=" + compteur +
                '}';
    }


}
