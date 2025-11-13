import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        // Создаем репозиторий. Он сам загрузит все данные.
        // Мы больше не используем массивы в Main.
        TrainRepository repository = new TrainRepository();
        Scanner scanner = new Scanner(System.in);

        // 2. Отображение меню (без изменений)
        System.out.println("=== SISTEMA POISKA POEZDOV ===");
        System.out.println("1 - Poezda do punkta naznacheniya");
        System.out.println("2 - Poezda posle zadannogo chasa");
        System.out.println("3 - Poezda s obshchimi mestami");
        System.out.print("Vash vybor: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // "Съедаем" символ новой строки

        // 3. Обработка выбора
        // Логика if-else теперь вызывает методы репозитория
        // вместо того, чтобы выполнять поиск самостоятельно.

        // Устранен дублирующийся код - запрашиваем город один раз
        String city = "";
        if (choice >= 1 && choice <= 3) {
            System.out.print("Vvedite punkt naznacheniya: ");
            city = scanner.nextLine();
        }

        // Список для хранения результатов поиска
        List<Train> results = null;

        if (choice == 1) {
            System.out.println("Poezda v " + city + ":");
            // Вызываем метод репозитория
            results = repository.findByDestination(city);

            // Цикл вывода результатов отделен от логики поиска
            for (Train train : results) {
                System.out.println("Poezd #" + train.getNumber() + " | Vremya: " + train.getTime());
            }

        } else if (choice == 2) {
            System.out.print("Vvedite chas (0-23): ");
            int hour = scanner.nextInt();
            System.out.println("Poezda v " + city + " posle " + hour + ":00:");

            // Вызываем метод репозитория
            results = repository.findByDestinationAfterTime(city, hour);

            for (Train train : results) {
                System.out.println("Poezd #" + train.getNumber() + " | Vremya: " + train.getTime());
            }

        } else if (choice == 3) {
            System.out.println("Poezda v " + city + " s obshchimi mestami:");

            // Вызываем метод репозитория
            results = repository.findByDestinationWithGeneralSeats(city);

            for (Train train : results) {
                System.out.println("Poezd #" + train.getNumber() + " | Obshchikh mest: " + train.getGeneralSeats());
            }

        } else {
            System.out.println("Nepravilnyy vybor!");
        }

        // Проверяем, были ли найдены результаты (если был корректный выбор)
        if (results != null && results.isEmpty()) {
            System.out.println("Poezdov po vashemu zaprosu ne naideno.");
        }

        scanner.close();
    }
}