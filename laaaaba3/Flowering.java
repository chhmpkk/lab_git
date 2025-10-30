package plants;

public class Flowering extends Plant {
    private int bloomingDuration; // месяцев

    public Flowering(String name, double height, int lifeSpan, int bloomingDuration) {
        super(name, height, lifeSpan);
        this.bloomingDuration = bloomingDuration;
    }

    public int getBloomingDuration() {
        return bloomingDuration;
    }

    @Override
    public void displayInfo() {
        System.out.println("Красивоцветущее растение: " + name +
                ", высота: " + height + " см, жизнь: " + lifeSpan +
                " лет, цветёт: " + bloomingDuration + " мес");
    }
}
