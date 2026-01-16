import animals.Animal;

import java.util.ArrayList;

public class Zoo {
    private ArrayList<Animal> animals;

    public Zoo(){
        animals = new ArrayList<Animal>();
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
        System.out.println("Добавлено животное: " + animal.getName());
    }

    public void printAllAnimals() {
        if (animals.isEmpty()) {
            System.out.println("Зоопарк пуст");
            return;
        }
        System.out.println("=== ЖИВОТНЫЕ В ЗООПАРКЕ ===");
        for (Animal animal : animals) {
            animal.printInfo();
        }
    }

    public void removeAnimal(String animalName) {
        for (int i = 0; i < animals.size(); i++) {
            if (animals.get(i).getName().equals(animalName)) {
                Animal removedAnimal = animals.remove(i);
                System.out.println("Животное " + removedAnimal.getName() + " успешно удалено!");
                return;
            }
        }
        System.out.println("Животное с именем '" + animalName + "' не найдено");
    }

    public void makeAllAnimalsSound() {
        System.out.println("=== ВСЕ ЖИВОТНЫЕ ИЗДАЮТ ЗВУКИ ===");
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }

    public Animal findAnimal(String animalName) {
        for (Animal animal : animals) {
            if (animal.getName().equals(animalName)) {
                return animal;
            }
        }
        System.out.println("Животное с именем '" + animalName + "' не найдено");
        return null;
    }

    public boolean isEmpty() {
        return animals.isEmpty();
    }
}
