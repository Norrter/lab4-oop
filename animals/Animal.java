package animals;

public abstract class Animal {

    private String name;
    private int weight;
    private String habitat;
    private int lifespan;

    public Animal(String name, int weight, String habitat, int lifespan) {
        this.name = name;
        this.weight = weight;
        this.habitat = habitat;
        this.lifespan = lifespan;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public String getHabitat() {
        return habitat;
    }

    public int getLifespan() {
        return lifespan;
    }

    // Сеттеры
    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public void setLifespan(int lifespan) {
        this.lifespan = lifespan;
    }

    public abstract void makeSound();

    public void printInfo() {
        System.out.println("Животное: " + name + ", Вес: " + weight + " кг" +
                ", Среда обитания: " + habitat +
                ", Продолжительность жизни: " + lifespan + " лет");
    }

    @Override
    public String toString() {
        return name ;
    }

}