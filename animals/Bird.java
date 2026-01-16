package animals;

public class Bird extends Animal {

    private int wingspan;

    public Bird(String name, int weight, String habitat, int lifespan, int wingspan) {
        super(name, weight, habitat, lifespan);
        this.wingspan = wingspan;
    }

    public int getWingspan() {
        return wingspan;
    }

    public void setWingspan(int wingspan) {
        this.wingspan = wingspan;
    }

    @Override
    public void makeSound() {
        System.out.println("Птица " + getName() + " поет!");
    }

    public void fly() {
        System.out.println(getName() + " летит с размахом крыльев " + wingspan + " см!");
    }
}