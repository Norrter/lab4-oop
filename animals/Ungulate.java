package animals;

public class Ungulate extends Animal {

    private int hoofCount;

    public Ungulate(String name, int weight, String habitat, int lifespan, int hoofCount) {
        super(name, weight, habitat, lifespan);
        this.hoofCount = hoofCount;
    }

    public int getHoofCount() {
        return hoofCount;
    }

    public void setHoofCount(int hoofCount) {
        this.hoofCount = hoofCount;
    }

    @Override
    public void makeSound() {
        System.out.println("Парнокопытное " + getName() + " стучит копытами!");
    }

    public void run() {
        System.out.println(getName() + " бежит на " + hoofCount + " копытах!");
    }
}