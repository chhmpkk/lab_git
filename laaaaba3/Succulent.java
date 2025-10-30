package plants;

public class Succulent extends Plant {
    public Succulent(String name, double height, int lifeSpan) {
        super(name, height, lifeSpan);
    }

    @Override
    public void displayInfo() {
        System.out.println("Суккулент: " + name +
                ", высота: " + height + " см, жизнь: " + lifeSpan + " лет");
    }
}
