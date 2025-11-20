package packageNameable;

public class Car implements Nameable {
    private String brand;       // Марка автомобиля
    private String model;       // Модель автомобиля
    private int year;           // Год выпуска

    /**
     * Конструктор автомобиля
     *  brand марка автомобиля
     *  model модель автомобиля
     *  year год выпуска
     */
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    @Override
    public String getName() {
        return brand + " " + model;
    }

    // Возвращает марку автомобиля

    public String getBrand() {
        return brand;
    }

    // Возвращает модель автомобиля

    public String getModel() {
        return model;
    }

    // Возвращает год выпуска

    public int getYear() {
        return year;
    }


     // Представление автомобиля в виде строки

    @Override
    public String toString() {
        return "Car: " + getName() +
                ", Year: " + year;
    }
}
