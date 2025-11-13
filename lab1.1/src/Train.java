/**
 * Класс-сущность, представляющий один Поезд.
 * Хранит всю информацию, относящуюся к поезду.
 */
public class Train {

    // Приватные поля для инкапсуляции данных
    private String destination;
    private String number;
    private String time;
    private int generalSeats;

    /**
     * Конструктор для создания нового экземпляра поезда.
     */
    public Train(String number, String destination, String time, int generalSeats) {
        this.number = number;
        this.destination = destination;
        this.time = time;
        this.generalSeats = generalSeats;
    }

    // --- Геттеры (методы доступа) ---
    // Позволяют другим классам читать данные, но не изменять их напрямую.

    public String getDestination() {
        return destination;
    }

    public String getNumber() {
        return number;
    }

    public String getTime() {
        return time;
    }

    public int getGeneralSeats() {
        return generalSeats;
    }

    /**
     * Вспомогательный метод для парсинга часа из строки времени.
     * @return час отправления (0-23)
     */
    public int getDepartureHour() {
        // Извлекаем час (часть строки до ":") и преобразуем в число
        return Integer.parseInt(this.time.split(":")[0]);
    }

    // --- Сеттеры (методы для изменения) ---
    // Добавлены для выполнения п.2 задания (изменение элементов)

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setGeneralSeats(int generalSeats) {
        this.generalSeats = generalSeats;
    }

    /**
     * Переопределенный метод toString для удобного вывода информации о поезде.
     */
    @Override
    public String toString() {
        return "Poezd #" + number + " | Naznachenie: " + destination +
                " | Vremya: " + time + " | Obshchikh mest: " + generalSeats;
    }
}