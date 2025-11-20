package packageNameable;

public class Animal implements Nameable {
    private String name;        // Кличка животного
    private String species;     // Вид животного
    private int age;            // Возраст в годах

    /**
     * Конструктор животного
     * @param name кличка животного
     * @param species вид животного
     * @param age возраст в годах
     */
    public Animal(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    /**
     * Реализация метода интерфейса Nameable
     * @return кличка животного
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Возвращает вид животного
     * @return вид
     */
    public String getSpecies() {
        return species;
    }

    /**
     * Возвращает возраст животного
     * @return возраст в годах
     */
    public int getAge() {
        return age;
    }

    /**
     * Представление животного в виде строки
     * @return строковое описание животного
     */
    @Override
    public String toString() {
        return "Animal: " + name +
                " (" + species + ")" +
                ", Age: " + age + " years";
    }
}
