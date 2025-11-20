package packagePriceable;

// Класс недвижимости с ценой в рублях
public class RealEstate implements Priceable {
    private String address;         // Адрес недвижимости
    private double price;           // Цена в рублях
    private double area;            // Площадь в кв. метрах
    private int rooms;              // Количество комнат

    // Конструктор недвижимости
    public RealEstate(String address, double price, double area, int rooms) {
        this.address = address;
        this.price = price;
        this.area = area;
        this.rooms = rooms;
    }

    // Реализация метода интерфейса - возвращает цену в рублях
    @Override
    public double getPrice() {
        return price;
    }

    // Рассчитывает цену за квадратный метр в рублях
    public double getPricePerSquareMeter() {
        return price / area;
    }

    // Геттер для адреса
    public String getAddress() {
        return address;
    }

    // Геттер для площади
    public double getArea() {
        return area;
    }

    // Геттер для количества комнат
    public int getRooms() {
        return rooms;
    }

    // Строковое представление недвижимости
    @Override
    public String toString() {
        return "Недвижимость: " + address + " | Площадь: " + area + " м² | Комнат: " + rooms +
                " | Цена: " + String.format("%.0f", price) + " руб. | Цена/м²: " + String.format("%.0f", getPricePerSquareMeter()) + " руб.";
    }
}