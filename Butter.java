
import java.time.LocalDate;

// Клас Butter успадковує клас MilkProduct
public class Butter extends MilkProduct {

    // Власні властивості масла
    private double fatContent; // Жирність
    private double weight;     // Вага
    private int quantity;      // Кількість товару

    // Конструктор без параметрів
    public Butter() {
        super();

        fatContent = 0;
        weight = 0;
        quantity = 0;
    }

    // Конструктор з параметрами
    public Butter(LocalDate date, String manufacturer,
                  double price, double fatContent,
                  double weight, int quantity) {

        // Виклик конструктора батьківського класу
        super(date, manufacturer, price);

        this.fatContent = fatContent;
        this.weight = weight;
        this.quantity = quantity;
    }

    // Метод виведення повної інформації про масло
    @Override
    public void showInfo() {

        System.out.println("\n===== МАСЛО =====");

        // Виведення загальної інформації батьківського класу
        super.showInfo();

        System.out.println("Жирність: " + fatContent + "%");
        System.out.println("Вага: " + weight + " г");
        System.out.println("Кількість: " + quantity);
    }

    // Метод обчислення вартості всього наявного товару
    public double calculateTotalValue() {
        return price * quantity;
    }
}
