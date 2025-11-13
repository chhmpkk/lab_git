

public class Flowering extends Plant {
    private int bloomingDuration;

    public Flowering(String name, double height, int lifeSpan, int bloomingDuration) {
        super(name, height, lifeSpan);
        this.bloomingDuration = bloomingDuration;
    }

    public int getBloomingDuration() {
        return this.bloomingDuration;
    }

    // КОММЕНТАРИЙ: Аннотация @Override подтверждает, что
    // это обязательная реализация абстрактного метода из Plant.
    @Override
    public void displayInfo() {
        System.out.println("Красивоцветущее растение: " + this.getName() + ", высота: " + this.getHeight() + " см, жизнь: " + this.getLifeSpan() + " лет, цветёт: " + this.bloomingDuration + " мес");
    }
}