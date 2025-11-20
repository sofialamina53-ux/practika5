package packageNameable;

public class Main {

    public static void printName(Nameable nameable) {
        // Полиморфизм: один метод работает с разными типами объектов
        System.out.println("Object name: " + nameable.getName());
        System.out.println("Full info: " + nameable.toString());
        System.out.println("---");
    }

    public static void main(String[] args) {
        System.out.println("=== Nameable Interface Demo ===\n");

        // Создаем объекты разных классов, реализующих интерфейс Nameable
        Nameable earth = new Planet("Earth", 5.97e24, 6371);
        Nameable mars = new Planet("Mars", 6.39e23, 3389);

        Nameable bmw = new Car("BMW", "X5", 2023);
        Nameable tesla = new Car("Tesla", "Model S", 2024);

        Nameable lion = new Animal("Simba", "Lion", 5);
        Nameable dog = new Animal("Rex", "Dog", 3);

        // Демонстрация полиморфизма: один метод работает с разными типами объектов
        System.out.println("=== Planets ===");
        printName(earth);
        printName(mars);

        System.out.println("=== Cars ===");
        printName(bmw);
        printName(tesla);

        System.out.println("=== Animals ===");
        printName(lion);
        printName(dog);

        // Дополнительная демонстрация: работа с массивом объектов Nameable
        System.out.println("=== Array of Nameable Objects ===");
        Nameable[] nameableObjects = {earth, mars, bmw, tesla, lion, dog};

        for (Nameable obj : nameableObjects) {
            System.out.println("Name: " + obj.getName());
        }

        System.out.println("\n=== Detailed Information ===");
        // Демонстрация доступа к специфическим методам через приведение типов
        if (earth instanceof Planet) {
            Planet planet = (Planet) earth;
            System.out.println("Earth mass: " + String.format("%.2e", planet.getMass()) + " kg");
        }

        if (bmw instanceof Car) {
            Car car = (Car) bmw;
            System.out.println("Car year: " + car.getYear());
        }

        if (lion instanceof Animal) {
            Animal animal = (Animal) lion;
            System.out.println("Animal species: " + animal.getSpecies());
        }
    }
}
