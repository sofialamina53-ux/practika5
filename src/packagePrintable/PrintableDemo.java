package packagePrintable;

public class PrintableDemo {
    public static void main(String[] args) {
        Printable[] printables = new Printable[6];

        printables[0] = new Book("Война и мир", "Лев Толстой");
        printables[1] = new Shop("Книжный мир", "ул. Ленина, 15");
        printables[2] = new Magazine("Наука и техника", 5);
        printables[3] = new Book("Преступление и наказание", "Федор Достоевский");
        printables[4] = new Shop("Супермаркет", "пр. Победы, 42");
        printables[5] = new Magazine("Компьютерный мир", 12);

        System.out.println("=== ВСЕ ОБЪЕКТЫ ===");
        for (int i = 0; i < printables.length; i++) {
            System.out.print((i + 1) + ". ");
            printables[i].print();
        }

        System.out.println("\n=== ТОЛЬКО ЖУРНАЛЫ ===");
        for (Printable item : printables) {
            if (item instanceof Magazine) {
                item.print();
            }
        }
    }
}
