import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Класс-репозиторий.
 * Управляет коллекцией экземпляров Train
 * Инкапсулирует всю логику хранения и поиска данных.
 */
public class TrainRepository {

    // Коллекция экземпляров иерархии (задание 2)
    private List<Train> trains;

    /**
     * Конструктор инициализирует репозиторий и загружает в него
     * наши исходные "захардкоженные" данные, но уже в виде объектов.
     */
    public TrainRepository() {
        this.trains = new ArrayList<>();
        // Инициализация данных (раньше это были массивы в Main)
        trains.add(new Train("001", "Moskva", "08:30", 100));
        trains.add(new Train("002", "Sankt-Peterburg", "14:45", 80));
        trains.add(new Train("003", "Moskva", "20:15", 120));
        trains.add(new Train("004", "Kiev", "09:00", 90));
        trains.add(new Train("005", "Moskva", "16:20", 110));
        trains.add(new Train("006", "Minsk", "22:10", 70));
    }

    // --- Методы поиска (Отрефакторенная логика из Main) ---

    /**
     * Поиск поездов по пункту назначения.
     */
    public List<Train> findByDestination(String destination) {
        // Используем Stream API для чистого и декларативного поиска
        return trains.stream()
                .filter(train -> train.getDestination().equalsIgnoreCase(destination))
                .collect(Collectors.toList());
    }

    /**
     * Поиск поездов по пункту назначения, отправляющихся после заданного часа.
     */
    public List<Train> findByDestinationAfterTime(String destination, int hour) {
        return trains.stream()
                .filter(train -> train.getDestination().equalsIgnoreCase(destination) &&
                        train.getDepartureHour() > hour)
                .collect(Collectors.toList());
    }

    /**
     * Поиск поездов по пункту назначения, имеющих общие места.
     */
    public List<Train> findByDestinationWithGeneralSeats(String destination) {
        return trains.stream()
                .filter(train -> train.getDestination().equalsIgnoreCase(destination) &&
                        train.getGeneralSeats() > 0)
                .collect(Collectors.toList());
    }

    // --- Методы из задания 2 (добавление, удаление, изменение) ---

    /**
     * 2.1. Метод добавления элемента в коллекцию.
     */
    public void addTrain(Train train) {
        this.trains.add(train);
        System.out.println("LOG: Dobavlen poezd " + train.getNumber());
    }

    /**
     * 2.2. Метод удаления элемента из коллекции (например, по номеру).
     */
    public boolean deleteTrainByNumber(String number) {
        // removeIf удаляет все элементы, соответствующие условию,
        // и возвращает true, если хотя бы один был удален.
        boolean removed = this.trains.removeIf(train -> train.getNumber().equals(number));
        if (removed) {
            System.out.println("LOG: Udalen poezd " + number);
        }
        return removed;
    }

    /**
     * 2.3. Метод изменения элемента коллекции.
     * Находит поезд по номеру и обновляет его время.
     */
    public boolean modifyTrainTime(String number, String newTime) {
        // Ищем поезд по номеру
        for (Train train : trains) {
            if (train.getNumber().equals(number)) {
                // Нашли! Меняем его время.
                train.setTime(newTime); // Используем сеттер
                System.out.println("LOG: Vremya poezda " + number + " izmeneno na " + newTime);
                return true; // Успех
            }
        }
        return false; // Поезд не найден
    }
}