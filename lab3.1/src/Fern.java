

public class Fern extends Plant {
    public Fern(String name, double height, int lifeSpan) {
        super(name, height, lifeSpan);
    }

    @Override
    public void displayInfo() {
        System.out.println("Папоротник: " + this.getName() + ", высота: " + this.getHeight() + " см, жизнь: " + this.getLifeSpan() + " лет");
    }
}