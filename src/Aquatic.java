public abstract class Aquatic extends Animal {
    protected String habitat;

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    @Override
    public String toString() {
        return " Aquatic{" + super.toString()+
                "habitat='" + habitat + '\'' +
                '}';
    }

    public abstract void swim();

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (obj instanceof Aquatic aquatic) {
            return  age == aquatic.age &&
                    name.equals(aquatic.name) &&
                    habitat.equals(aquatic.habitat);
        }
        return false;
    }
}