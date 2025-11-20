package computershop.shop;

import computershop.entities.Computer;
import computershop.enums.Brand;
import computershop.components.Processor;
import computershop.components.Memory;
import computershop.components.Monitor;
import java.util.List;
import java.util.Scanner;

    public class ComputerShopApp {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            ComputerShop shop = new ComputerShop();

            shop.addComputer(new Computer(Brand.ASUS, new Processor("Intel i5", 3.2),
                    new Memory(16, "DDR4"), new Monitor(15.6, "1920x1080"), 800));
            shop.addComputer(new Computer(Brand.APPLE, new Processor("M1", 3.2),
                    new Memory(8, "LPDDR4"), new Monitor(13.3, "2560x1600"), 1200));

            while (true) {
                System.out.println("\n=== ИНТЕРНЕТ-МАГАЗИН КОМПЬЮТЕРНОЙ ТЕХНИКИ ===");
                System.out.println("1. Показать все компьютеры");
                System.out.println("2. Добавить компьютер");
                System.out.println("3. Удалить компьютер");
                System.out.println("4. Найти по бренду");
                System.out.println("5. Найти по цене");
                System.out.println("0. Выход");
                System.out.print("Выберите действие: ");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        shop.displayAllComputers();
                        break;

                    case 2:
                        addComputerInteractive(scanner, shop);
                        break;

                    case 3:
                        shop.displayAllComputers();
                        System.out.print("Введите номер компьютера для удаления: ");
                        int index = scanner.nextInt() - 1;
                        shop.removeComputer(index);
                        break;

                    case 4:
                        System.out.println("Доступные бренды:");
                        for (Brand brand : Brand.values()) {
                            System.out.println(brand.ordinal() + ". " + brand);
                        }
                        System.out.print("Выберите бренд: ");
                        int brandIndex = scanner.nextInt();
                        if (brandIndex >= 0 && brandIndex < Brand.values().length) {
                            Brand selectedBrand = Brand.values()[brandIndex];
                            List<Computer> found = shop.findComputersByBrand(selectedBrand);
                            System.out.println("\nНайдено компьютеров " + selectedBrand + ": " + found.size());
                            for (Computer computer : found) {
                                System.out.println(computer);
                            }
                        }
                        break;

                    case 5:
                        System.out.print("Введите максимальную цену: $");
                        double maxPrice = scanner.nextDouble();
                        List<Computer> foundByPrice = shop.findComputersByMaxPrice(maxPrice);
                        System.out.println("\nНайдено компьютеров до $" + maxPrice + ": " + foundByPrice.size());
                        for (Computer computer : foundByPrice) {
                            System.out.println(computer);
                        }
                        break;

                    case 0:
                        System.out.println("До свидания!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Неверный выбор!");
                }
            }
        }

        private static void addComputerInteractive(Scanner scanner, ComputerShop shop) {
            System.out.println("\n=== ДОБАВЛЕНИЕ НОВОГО КОМПЬЮТЕРА ===");

            System.out.println("Доступные бренды:");
            for (Brand brand : Brand.values()) {
                System.out.println(brand.ordinal() + ". " + brand);
            }
            System.out.print("Выберите бренд: ");
            int brandIndex = scanner.nextInt();
            Brand brand = Brand.values()[brandIndex];

            scanner.nextLine();
            System.out.print("Модель процессора: ");
            String procModel = scanner.nextLine();
            System.out.print("Частота процессора (GHz): ");
            double procFreq = scanner.nextDouble();

            System.out.print("Объем памяти (GB): ");
            int memSize = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Тип памяти: ");
            String memType = scanner.nextLine();

            System.out.print("Размер монитора (дюймы): ");
            double monSize = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Разрешение монитора: ");
            String monRes = scanner.nextLine();

            System.out.print("Цена: $");
            double price = scanner.nextDouble();

            Computer computer = new Computer(brand,
                    new Processor(procModel, procFreq),
                    new Memory(memSize, memType),
                    new Monitor(monSize, monRes),
                    price);

            shop.addComputer(computer);
        }
    }
