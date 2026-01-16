package animals;

public class Mammal extends Animal {

    private int gestationPeriod;

    public Mammal(String name, int weight, String habitat, int lifespan, int gestationPeriod) {
        super(name, weight, habitat, lifespan);
        this.gestationPeriod = gestationPeriod;
    }

    public int getGestationPeriod() {
        return gestationPeriod;
    }

    public void setGestationPeriod(int gestationPeriod) {
        this.gestationPeriod = gestationPeriod;
    }

    @Override
    public void makeSound() {
        System.out.println("Млекопитающее " + getName() + " издает звук!");
    }

    public void feedMilk() {
        System.out.println("Млекопитающее " + getName() + " вскармливает детенышей молоком");
    }
}