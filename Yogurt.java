
import java.time.LocalDate;

// Клас Yogurt успадковує клас MilkProduct
public class Yogurt extends MilkProduct {

    // Власні властивості йогурту
    private String starterType; // Тип закваски
    private double volume;      // Об'єм
    private int quantity;       // Кількість товару

    // Конструктор без параметрів
    public Yogurt() {
        super();

        starterType = "Класична";
        volume = 0;
        quantity = 0;
    }

    // Конструктор з параметрами
    public Yogurt(LocalDate date, String manufacturer,
                  double price, String starterType,
                  double volume, int quantity) {

        // Виклик конструктора батьківського класу
        super(date, manufacturer, price);

        this.starterType = starterType;
        this.volume = volume;
        this.quantity = quantity;
    }

    // Метод виведення повної інформації про йогурт
    @Override
    public void showInfo() {

        System.out.println("\n===== ЙОГУРТ =====");

        // Виведення загальної інформації батьківського класу
        super.showInfo();

        System.out.println("Тип закваски: " + starterType);
        System.out.println("Об'єм: " + volume + " мл");
        System.out.println("Кількість: " + quantity);
    }

    // Метод обчислення вартості всього наявного товару
    public double calculateTotalValue() {
        return price * quantity;
    }
}
