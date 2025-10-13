public class Penguin extends Aquatic{
    public float swimmingDepth;

    public Penguin(String family, String name, int age, boolean isMammal, String habitat, float swimmingDepth) {
        super(family, name, age, isMammal, habitat);
        this.swimmingDepth = swimmingDepth;
    }

    @Override
    public String toString() {
        return " Penguin{" + super.toString()+
                "swimmingDepth=" + swimmingDepth +
                '}';
    }

    @Override
    public void swim() {
        System.out.println("The penguin " + name + " is swimming in the " + habitat);
    }
}
