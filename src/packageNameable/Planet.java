package packageNameable;

public class Planet implements Nameable {
    private String name;        // Название планеты
    private double mass;        // Масса планеты в кг
    private double radius;      // Радиус планеты в км

    public Planet(String name, double mass, double radius) {
        this.name = name;
        this.mass = mass;
        this.radius = radius;
    }


    @Override
    public String getName() {
        return name;
    }


    public double getMass() {
        return mass;
    }


    public double getRadius() {
        return radius;
    }


    @Override
    public String toString() {
        return "Planet: " + name +
                ", Mass: " + String.format("%.2e", mass) + " kg" +
                ", Radius: " + radius + " km";
    }
}
