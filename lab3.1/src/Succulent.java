
public class Succulent extends Plant {
    public Succulent(String name, double height, int lifeSpan) {
        super(name, height, lifeSpan);
    }

    @Override
    public void displayInfo() {
        System.out.println("Суккулент: " + this.getName() + ", высота: " + this.getHeight() + " см, жизнь: " + this.getLifeSpan() + " лет");
    }
}