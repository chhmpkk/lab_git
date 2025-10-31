package demo;

import plants.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Plant> plants = new ArrayList<>();

        plants.add(new Flowering("Орхидея", 45, 7, 4));
        plants.add(new Flowering("Герань", 25, 4, 3));
        plants.add(new Succulent("Алоэ", 50, 10));
        plants.add(new Succulent("Эхеверия", 15, 6));
        plants.add(new Fern("Нефролепис", 60, 8));
        plants.add(new Fern("Адиантум", 30, 3));
        plants.add(new Flowering("Роза", 70, 5, 6));
        plants.add(new Succulent("Кактус", 40, 12));
        plants.add(new Fern("Птерис", 90, 4));
        plants.add(new Flowering("Фиалка", 20, 2, 2));

        System.out.println("=== Информация о всех красивоцветущих ===");
        for (Plant p : plants) {
            if (p instanceof Flowering)
                p.displayInfo();
        }

        System.out.println( "\n=== Растения с продолжительностью жизни < 5 лет ===");
        for (Plant p : plants) {
            if (p.getLifeSpan() < 5)
                p.displayInfo();
        }

        double heightLimit = 50;
        System.out.println("\n=== Папоротники, высота больше " + heightLimit + " см ===");
        for (Plant p : plants) {
            if (p instanceof Fern && p.getHeight() > heightLimit)
                p.displayInfo();
        }
    }
}
