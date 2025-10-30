package plants;


public class Fern extends Plant {
    public Fern(String name, double height, int lifeSpan) {
        super(name, height, lifeSpan);
    }

    @Override
    public void displayInfo() {
        System.out.println("Папоротник: " + name +
                ", высота: " + height + " см, жизнь: " + lifeSpan + " лет");
    }
}
