package packagePriceable;

// Класс товара с ценой в рублях
public class Product implements Priceable {
    private String name;        // Название товара
    private double price;       // Цена в рублях
    private String category;    // Категория товара

    // Конструктор товара
    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // Реализация метода интерфейса - возвращает цену в рублях
    @Override
    public double getPrice() {
        return price;
    }

    // Геттер для названия
    public String getName() {
        return name;
    }

    // Геттер для категории
    public String getCategory() {
        return category;
    }

    // Строковое представление товара
    @Override
    public String toString() {
        return "Товар: " + name + " | Категория: " + category + " | Цена: " + String.format("%.2f", price) + " руб.";
    }
}