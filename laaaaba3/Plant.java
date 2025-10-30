package plants;

public class Plant {
    protected String name;
    protected double height; // см
    protected int lifeSpan; // лет

    public Plant(String name, double height, int lifeSpan) {
        this.name = name;
        this.height = height;
        this.lifeSpan = lifeSpan;
    }

    public String getName() {
        return name;
    }

    public double getHeight() {
        return height;
    }

    public int getLifeSpan() {
        return lifeSpan;
    }

    public void displayInfo() {
        System.out.println("Растение: " + name +
                ", высота: " + height + " см, жизнь: " + lifeSpan + " лет");
    }
}
