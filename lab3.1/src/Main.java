
import java.util.ArrayList;
import java.util.Arrays; // КОММЕНТАРИЙ: Импорт для создания списка из массива


public class Main {
    public static void main(String[] args) {

        // КОММЕНТАРИЙ: Использование Diamond Operator <> для краткости,
        // а также создание списка сразу из массива для более чистого кода.
        ArrayList<Plant> plants = new ArrayList<>(Arrays.asList(
                new Flowering("Орхидея", 45.0, 7, 4),
                new Flowering("Герань", 25.0, 4, 3),
                new Succulent("Алоэ", 50.0, 10),
                new Succulent("Эхеверия", 15.0, 6),
                new Fern("Нефролепис", 60.0, 8),
                new Fern("Адиантум", 30.0, 3),
                new Flowering("Роза", 70.0, 5, 6),
                new Succulent("Кактус", 40.0, 12),
                new Fern("Птерис", 90.0, 4),
                new Flowering("Фиалка", 20.0, 2, 2)
        ));

        // --- Фильтр 1: Красивоцветущие растения ---
        System.out.println("=== Информация о всех красивоцветущих ===");

        for(Plant p : plants) {
            // КОММЕНТАРИЙ: Условие для поиска экземпляров класса Flowering.
            if (p instanceof Flowering) {
                p.displayInfo();
            }
        }

        // --- Фильтр 2: Растения с коротким сроком жизни ---
        System.out.println("\n=== Растения с продолжительностью жизни < 5 лет ===");

        for(Plant p : plants) {
            // КОММЕНТАРИЙ: Условие, использующее геттер, для проверки
            // свойства lifeSpan, которое теперь является приватным.
            if (p.getLifeSpan() < 5) {
                p.displayInfo();
            }
        }

        // --- Фильтр 3: Высокие папоротники ---
        double heightLimit = 50.0;
        System.out.println("\n=== Папоротники, высота больше " + heightLimit + " см ===");

        for(Plant p : plants) {
            // КОММЕНТАРИЙ: Комбинированное условие: проверка типа и высоты,
            // также использующее геттер getHeight().
            if (p instanceof Fern && p.getHeight() > heightLimit) {
                p.displayInfo();
            }
        }
    }
}