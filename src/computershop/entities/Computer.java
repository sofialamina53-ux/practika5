package computershop.entities;

import computershop.enums.Brand;
import computershop.components.Processor;
import computershop.components.Memory;
import computershop.components.Monitor;

    public class Computer {
        private Brand brand;
        private Processor processor;
        private Memory memory;
        private Monitor monitor;
        private double price;

        public Computer(Brand brand, Processor processor, Memory memory, Monitor monitor, double price) {
            this.brand = brand;
            this.processor = processor;
            this.memory = memory;
            this.monitor = monitor;
            this.price = price;
        }

        @Override
        public String toString() {
            return brand + " | Процессор: " + processor + " | Память: " + memory +
                    " | Монитор: " + monitor + " | Цена: $" + price;
        }

        public Brand getBrand() {
            return brand;
        }

        public Processor getProcessor() {
            return processor;
        }

        public Memory getMemory() {
            return memory;
        }

        public Monitor getMonitor() {
            return monitor;
        }

        public double getPrice() {
            return price;
        }
    }
