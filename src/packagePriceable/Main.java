package packagePriceable;

public class Main {

    // Метод для вывода информации о любом объекте с ценой
    public static void printPriceInfo(Priceable item) {
        System.out.println("Цена: " + String.format("%.2f", item.getPrice()) + " руб.");
        System.out.println("Полная информация: " + item.toString());
        System.out.println("---");
    }

    public static void main(String[] args) {
        System.out.println("=== Демонстрация интерфейса Priceable ===\n");

        // Создаем объекты разных классов с ценами в рублях
        Priceable laptop = new Product("Ноутбук", 79999.99, "Электроника");
        Priceable book = new Product("Java Programming", 2499.99, "Книги");

        Priceable consulting = new Service("IT консультация", 2500.0, 8);
        Priceable repair = new Service("Ремонт автомобиля", 1500.5, 6);

        Priceable apartment = new RealEstate("ул. Ленина, 123", 8500000, 65.5, 2);
        Priceable house = new RealEstate("пр. Мира, 456", 12500000, 120.0, 4);

        // Демонстрация работы с разными типами объектов через общий интерфейс
        System.out.println("=== Товары ===");
        printPriceInfo(laptop);
        printPriceInfo(book);

        System.out.println("=== Услуги ===");
        printPriceInfo(consulting);
        printPriceInfo(repair);

        System.out.println("=== Недвижимость ===");
        printPriceInfo(apartment);
        printPriceInfo(house);

        // Работа с массивом объектов Priceable
        System.out.println("=== Массив объектов с ценами ===");
        Priceable[] priceableItems = {laptop, book, consulting, repair, apartment, house};

        double totalCost = 0;
        for (Priceable item : priceableItems) {
            System.out.println("Цена объекта: " + String.format("%.2f", item.getPrice()) + " руб.");
            totalCost += item.getPrice();
        }

        System.out.println("\nОбщая стоимость всех объектов: " + String.format("%.2f", totalCost) + " руб.");

        // Демонстрация специфических методов через приведение типов
        System.out.println("\n=== Дополнительная информация ===");

        if (consulting instanceof Service) {
            Service service = (Service) consulting;
            System.out.println("Почасовая ставка услуги: " + String.format("%.2f", service.getHourlyRate()) + " руб./час");
        }

        if (apartment instanceof RealEstate) {
            RealEstate estate = (RealEstate) apartment;
            System.out.println("Адрес квартиры: " + estate.getAddress());
            System.out.println("Цена за квадратный метр: " + String.format("%.0f", estate.getPricePerSquareMeter()) + " руб./м²");
        }

        if (laptop instanceof Product) {
            Product product = (Product) laptop;
            System.out.println("Категория товара: " + product.getCategory());
        }
    }
}

