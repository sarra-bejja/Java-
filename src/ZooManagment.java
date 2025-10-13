
public class ZooManagment {
    public static void main(String[] args) {

        Zoo z = new Zoo("Zee", "Djerba", 15);
        Penguin p1=new Penguin("p1","pep",5,true,"ocean",50);
        Penguin p2=new Penguin("p2","peppe",4,true,"ocean",80);

        Dolphin d=new Dolphin("d","doudou",5,true,"ocean",20);


        z.AddAquaticAnimal(p1);
        z.AddAquaticAnimal(p2);
        z.AddAquaticAnimal(d);

        for (Aquatic aqua: z.aquaticAnimals){
            if (aqua !=null){
                aqua.swim();
            }

        }
        System.out.println(z.maxPenguinSwimmingDepth());
        z.displayNumberOfAquaticsByType();
        System.out.println(p1.equals(p2));



    }}