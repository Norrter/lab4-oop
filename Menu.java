import animals.*;

import java.util.Scanner;

public class Menu {
    private static Scanner scanner = new Scanner(System.in);
    private static Zoo zoo = new Zoo();


    public static void showMainMenu() {
        while (true) {
            System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
            System.out.println("1. Добавить животное");
            System.out.println("2. Удалить животное");
            System.out.println("3. Найти животное");
            System.out.println("4. Показать всех животных");
            System.out.println("5. Подать голос всем животным");
            System.out.println("6. Добавить тестовых животных");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            try {
                if (!scanner.hasNextInt()) {
                    System.out.println("Ошибка! Введите число от 0 до 5.");
                    scanner.nextLine();
                    continue;
                }

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> addAnimalMenu();
                    case 2 -> removeAnimalMenu();
                    case 3 -> findAnimalMenu();
                    case 4 -> zoo.printAllAnimals();
                    case 5 -> zoo.makeAllAnimalsSound();
                    case 6 -> createDemoZoo();
                    case 0 -> {
                        System.out.println("Выход из программы. До свидания!");
                        return;
                    }
                    default -> System.out.println("Неверный выбор! Введите число от 0 до 6.");
                }
            } catch (Exception e) {
                System.out.println("Произошла ошибка: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }

    private static void addAnimalMenu() {
        System.out.println("\n=== ДОБАВЛЕНИЕ ЖИВОТНОГО ===");
        System.out.println("Выберите тип животного:");
        System.out.println("1. Млекопитающее");
        System.out.println("2. Парнокопытное");
        System.out.println("3. Птица");
        System.out.println("0. Назад");
        System.out.print("Ваш выбор: ");

        int typeChoice;
        try {
            typeChoice = scanner.nextInt();
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Ошибка! Введите число от 0 до 3.");
            scanner.nextLine();
            return;
        }

        if (typeChoice == 0) return;
        if (typeChoice < 1 || typeChoice > 3) {
            System.out.println("Неверный тип животного!");
            return;
        }

        String name;
        while (true) {
            System.out.print("Введите название животного: ");
            name = scanner.nextLine().trim();
            if (!name.isEmpty()) {
                break;
            }
            System.out.println("Название не может быть пустым!");
        }

        int weight = 0;
        while (true) {
            try {
                System.out.print("Введите вес (кг): ");
                weight = scanner.nextInt();
                if (weight > 0) {
                    break;
                }
                System.out.println("Вес должен быть положительным числом!");
            } catch (Exception e) {
                System.out.println("Ошибка! Введите число.");
                scanner.nextLine();
            }
        }

        scanner.nextLine();

        String habitat;
        while (true) {
            System.out.print("Введите среду обитания: ");
            habitat = scanner.nextLine().trim();
            if (!habitat.isEmpty()) {
                break;
            }
            System.out.println("Среда обитания не может быть пустой!");
        }

        int lifespan = 0;
        while (true) {
            try {
                System.out.print("Введите продолжительность жизни (лет): ");
                lifespan = scanner.nextInt();
                if (lifespan > 0) {
                    break;
                }
                System.out.println("Продолжительность жизни должна быть положительной!");
            } catch (Exception e) {
                System.out.println("Ошибка! Введите число.");
                scanner.nextLine();
            }
        }

        try {
            switch (typeChoice) {
                case 1 -> {
                    int gestationPeriod = 0;
                    while (true) {
                        try {
                            System.out.print("Введите срок беременности (дней): ");
                            gestationPeriod = scanner.nextInt();
                            if (gestationPeriod > 0) {
                                break;
                            }
                            System.out.println("Срок беременности должен быть положительным!");
                        } catch (Exception e) {
                            System.out.println("Ошибка! Введите число.");
                            scanner.nextLine();
                        }
                    }
                    Mammal animal = new Mammal(name, weight, habitat, lifespan, gestationPeriod);
                    zoo.addAnimal(animal);
                }
                case 2 -> {
                    int hoofCount = 0;
                    while (true) {
                        try {
                            System.out.print("Введите количество копыт: ");
                            hoofCount = scanner.nextInt();
                            if (hoofCount > 0 && hoofCount % 2 == 0) {
                                break;
                            }
                            System.out.println("Количество копыт должно быть положительным четным числом!");
                        } catch (Exception e) {
                            System.out.println("Ошибка! Введите число.");
                            scanner.nextLine();
                        }
                    }
                    Ungulate animal = new Ungulate(name, weight, habitat, lifespan, hoofCount);
                    zoo.addAnimal(animal);
                }
                case 3 -> {
                    int wingspan = 0;
                    while (true) {
                        try {
                            System.out.print("Введите размах крыльев (см): ");
                            wingspan = scanner.nextInt();
                            if (wingspan > 0) {
                                break;
                            }
                            System.out.println("Размах крыльев должен быть положительным!");
                        } catch (Exception e) {
                            System.out.println("Ошибка! Введите число.");
                            scanner.nextLine();
                        }
                    }
                    Bird animal = new Bird(name, weight, habitat, lifespan, wingspan);
                    zoo.addAnimal(animal);
                }
            }

            scanner.nextLine();
            System.out.println("Животное успешно добавлено!");

        } catch (Exception e) {
            System.out.println("Ошибка при создании животного: " + e.getMessage());
            scanner.nextLine();
        }
    }

    private static void removeAnimalMenu() {
        System.out.println("\n=== УДАЛЕНИЕ ЖИВОТНОГО ===");

        if (zoo.isEmpty()) {
            System.out.println("Зоопарк пуст! Нечего удалять.");
            return;
        }

        System.out.println("Текущие животные:");
        zoo.printAllAnimals();

        System.out.print("\nВведите название животного для удаления (или 'отмена' для выхода): ");
        String animalName = scanner.nextLine().trim();

        if (animalName.equalsIgnoreCase("отмена")) {
            System.out.println("Удаление отменено.");
            return;
        }

        if (animalName.isEmpty()) {
            System.out.println("Название не может быть пустым!");
            return;
        }

        zoo.removeAnimal(animalName);
    }

    private static void findAnimalMenu() {
        System.out.println("\n=== ПОИСК ЖИВОТНОГО ===");

        if (zoo.isEmpty()) {
            System.out.println("Зоопарк пуст! Нечего искать.");
            return;
        }

        System.out.print("Введите название животного для поиска: ");
        String animalName = scanner.nextLine();

        if (animalName.isEmpty()) {
            System.out.println("Название не может быть пустым!");
            return;
        }

        Animal foundAnimal = zoo.findAnimal(animalName);

        if (foundAnimal != null) {
            System.out.println("\n=== ЖИВОТНОЕ НАЙДЕНО ===");
            foundAnimal.printInfo();

            if (foundAnimal instanceof Mammal) {
                Mammal mammal = (Mammal) foundAnimal;
                System.out.println("Срок беременности: " + mammal.getGestationPeriod() + " дней");
                while(true){
                    System.out.print("\n1. Покормить детенышей.");
                    System.out.print("\n2. Далее.\n");
                    System.out.print("\nВыберите действие: ");
                    int choise = scanner.nextInt();
                    if(choise == 1){
                        mammal.feedMilk();
                    } else {
                        System.out.print("\nПокидаем вольер...\n");
                        break;
                    }
                }
            } else if (foundAnimal instanceof Ungulate) {
                Ungulate ungulate = (Ungulate) foundAnimal;
                System.out.println("Количество копыт: " + ungulate.getHoofCount());
                while(true){
                    System.out.print("\n1. Пробежаться по полю.");
                    System.out.print("\n2. Далее.\n");
                    System.out.print("\nВыберите действие: ");
                    int choise = scanner.nextInt();
                    if(choise == 1){
                        ungulate.run();
                    } else {
                        System.out.print("\nПокидаем поле...\n");
                        break;
                    }
                }
            } else if (foundAnimal instanceof Bird) {
                Bird bird = (Bird) foundAnimal;
                System.out.println("Размах крыльев: " + bird.getWingspan() + " см");
                while(true){
                    System.out.print("\n1. Взлететь.");
                    System.out.print("\n2. Далее.\n");
                    System.out.print("\nВыберите действие: ");
                    int choise = scanner.nextInt();
                    if(choise == 1){
                        bird.fly();
                    } else {
                        System.out.print("\nПокидаем клетку...\n");
                        break;
                    }
                }
            }
        } else {
            System.out.println("Животное с именем '" + animalName + "' не найдено.");
        }
    }

    private static void createDemoZoo() {
        System.out.println("\n=== СОЗДАНИЕ ТЕСТОВОГО ЗООПАРКА ===");

        Mammal lion = new Mammal("Лев", 190, "Саванна", 15, 110);
        Mammal elephant = new Mammal("Слон", 5000, "Саванна", 70, 645);

        Ungulate deer = new Ungulate("Олень", 200, "Лес", 20, 4);
        Ungulate giraffe = new Ungulate("Жираф", 1200, "Саванна", 25, 2);

        Bird eagle = new Bird("Орел", 6, "Горы", 30, 220);
        Bird penguin = new Bird("Пингвин", 30, "Антарктика", 20, 80);

        zoo.addAnimal(lion);
        zoo.addAnimal(elephant);
        zoo.addAnimal(deer);
        zoo.addAnimal(giraffe);
        zoo.addAnimal(eagle);
        zoo.addAnimal(penguin);

        System.out.println("Создано 6 тестовых животных!");
    }
}