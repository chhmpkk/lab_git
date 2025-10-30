import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Массивы данных о поездах
        String[] destinations = { "Moskva", "Sankt-Peterburg", "Moskva", "Kiev", "Moskva", "Minsk" };
        String[] numbers = { "001", "002", "003", "004", "005", "006" };
        String[] times = { "08:30", "14:45", "20:15", "09:00", "16:20", "22:10" };
        int[] generalSeats = { 100, 80, 120, 90, 110, 70 };

        Scanner scanner = new Scanner(System.in);

        // Меню выбора
        System.out.println("=== SISTEMA POISKA POEZDOV ===");
        System.out.println("1 - Poezda do punkta naznacheniya");
        System.out.println("2 - Poezda posle zadannogo chasa");
        System.out.println("3 - Poezda s obshchimi mestami");
        System.out.print("Vash vybor: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        // Обработка выбора пользователя
        if (choice == 1) {
            // Поиск по пункту назначения
            System.out.print("Vvedite punkt naznacheniya: ");
            String city = scanner.nextLine();
            System.out.println("Poezda v " + city + ":");

            for (int i = 0; i < destinations.length; i++) {
                if (destinations[i].equalsIgnoreCase(city)) {
                    System.out.println("Poezd #" + numbers[i] + " | Vremya: " + times[i]);
                }
            }

        } else if (choice == 2) {
            // Поиск по времени отправления
            System.out.print("Vvedite punkt naznacheniya: ");
            String city = scanner.nextLine();
            System.out.print("Vvedite chas (0-23): ");
            int hour = scanner.nextInt();
            System.out.println("Poezda v " + city + " posle " + hour + ":00:");

            for (int i = 0; i < destinations.length; i++) {
                if (destinations[i].equalsIgnoreCase(city)) {
                    // Парсим время поезда
                    int trainHour = Integer.parseInt(times[i].split(":")[0]);
                    if (trainHour > hour) {
                        System.out.println("Poezd #" + numbers[i] + " | Vremya: " + times[i]);
                    }
                }
            }

        } else if (choice == 3) {
            // Поиск по наличию общих мест
            System.out.print("Vvedite punkt naznacheniya: ");
            String city = scanner.nextLine();
            System.out.println("Poezda v " + city + " s obshchimi mestami:");

            for (int i = 0; i < destinations.length; i++) {
                if (destinations[i].equalsIgnoreCase(city) && generalSeats[i] > 0) {
                    System.out.println("Poezd #" + numbers[i] + " | Obshchikh mest: " + generalSeats[i]);
                }
            }

        } else {
            // Неверный выбор
            System.out.println("Nepravilnyy vybor!");
        }

        scanner.close();
    }
}
