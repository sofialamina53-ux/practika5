package computershop.shop;

import computershop.entities.Computer;
import computershop.enums.Brand;
import java.util.ArrayList;
import java.util.List;

    public class ComputerShop {
        private List<Computer> computers = new ArrayList<>();

        public void addComputer(Computer computer) {
            computers.add(computer);
            System.out.println("Компьютер добавлен в магазин!");
        }

        public void removeComputer(int index) {
            if (index >= 0 && index < computers.size()) {
                Computer removed = computers.remove(index);
                System.out.println("Удален: " + removed);
            } else {
                System.out.println("Неверный индекс!");
            }
        }

        public List<Computer> findComputersByBrand(Brand brand) {
            List<Computer> result = new ArrayList<>();
            for (Computer computer : computers) {
                if (computer.getBrand() == brand) {
                    result.add(computer);
                }
            }
            return result;
        }

        public List<Computer> findComputersByMaxPrice(double maxPrice) {
            List<Computer> result = new ArrayList<>();
            for (Computer computer : computers) {
                if (computer.getPrice() <= maxPrice) {
                    result.add(computer);
                }
            }
            return result;
        }

        public void displayAllComputers() {
            if (computers.isEmpty()) {
                System.out.println("В магазине нет компьютеров!");
                return;
            }

            System.out.println("\n=== КОМПЬЮТЕРЫ В МАГАЗИНЕ ===");
            for (int i = 0; i < computers.size(); i++) {
                System.out.println((i + 1) + ". " + computers.get(i));
            }
        }
    }
