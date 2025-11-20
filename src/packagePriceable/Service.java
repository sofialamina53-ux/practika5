package packagePriceable;

// Класс услуги с почасовой оплатой в рублях
public class Service implements Priceable {
    private String serviceName;     // Название услуги
    private double hourlyRate;      // Почасовая ставка в рублях
    private int hours;              // Количество часов

    // Конструктор услуги
    public Service(String serviceName, double hourlyRate, int hours) {
        this.serviceName = serviceName;
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }

    // Реализация метода интерфейса - рассчитывает общую стоимость в рублях
    @Override
    public double getPrice() {
        return hourlyRate * hours;
    }

    // Геттер для названия услуги
    public String getServiceName() {
        return serviceName;
    }

    // Геттер для почасовой ставки
    public double getHourlyRate() {
        return hourlyRate;
    }

    // Геттер для количества часов
    public int getHours() {
        return hours;
    }

    // Строковое представление услуги
    @Override
    public String toString() {
        return "Услуга: " + serviceName + " | Ставка: " + String.format("%.2f", hourlyRate) + " руб./час | Часы: " + hours + " | Итого: " + String.format("%.2f", getPrice()) + " руб.";
    }
}
