
// КОММЕНТАРИЙ: Базовый класс объявлен как 'abstract',
// чтобы гарантировать, что его нельзя инстанцировать напрямую,
// и чтобы явно указать, что метод displayInfo() должен быть переопределен.
public abstract class Plant {
    // КОММЕНТАРИЙ: Поля стали 'private' для лучшей инкапсуляции.
    private String name;
    private double height;
    private int lifeSpan;

    public Plant(String name, double height, int lifeSpan) {
        this.name = name;
        this.height = height;
        this.lifeSpan = lifeSpan;
    }

    public String getName() {
        return this.name;
    }

    public double getHeight() {
        return this.height;
    }

    public int getLifeSpan() {
        return this.lifeSpan;
    }

    // КОММЕНТАРИЙ: Метод объявлен 'abstract', что обязывает
    // все неабстрактные классы-наследники предоставить свою реализацию.
    public abstract void displayInfo();
}