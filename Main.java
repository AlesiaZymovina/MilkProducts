
import java.time.LocalDate;

// Головний клас програми
public class Main {

    public static void main(String[] args) {

        // Створення об'єкта класу Yogurt
        Yogurt yogurt = new Yogurt(
            LocalDate.now().plusDays(10),
            "Галичина",
            45,
            "Біфідобактерії",
            250,
            20
        );

        // Створення об'єкта класу Butter
        Butter butter = new Butter(
            LocalDate.now().plusDays(20),
            "Яготинське",
            85,
            82.5,
            200,
            15
        );

        // Виведення інформації про йогурт
        yogurt.showInfo();

        // Виведення кількості днів до завершення терміну придатності
        System.out.println("Днів до прострочення: "
            + yogurt.daysUntilExpiration(LocalDate.now()));

        // Обчислення загальної вартості йогурту на складі
        System.out.println("Вартість наявного товару: "
            + yogurt.calculateTotalValue() + " грн");


        // Виведення інформації про масло
        butter.showInfo();

        // Виведення кількості днів до завершення терміну придатності
        System.out.println("Днів до прострочення: "
            + butter.daysUntilExpiration(LocalDate.now()));

        // Обчислення загальної вартості масла на складі
        System.out.println("Вартість наявного товару: "
            + butter.calculateTotalValue() + " грн");
    }
}
