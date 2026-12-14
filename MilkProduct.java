
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Батьківський клас для всіх молочних продуктів
public class MilkProduct {

    // Загальні властивості продукту
    protected LocalDate expirationDate; // Термін придатності
    protected String manufacturer;      // Виробник
    protected double price;             // Ціна продукту

    // Конструктор без параметрів
    public MilkProduct() {
        expirationDate = LocalDate.now();
        manufacturer = "Невідомий";
        price = 0;
    }

    // Конструктор з параметрами
    public MilkProduct(LocalDate expirationDate,
                       String manufacturer, double price) {

        this.expirationDate = expirationDate;
        this.manufacturer = manufacturer;
        this.price = price;
    }

    // Метод визначає кількість днів до завершення терміну придатності
    public long daysUntilExpiration(LocalDate currentDate) {
        return ChronoUnit.DAYS.between(currentDate, expirationDate);
    }

    // Метод виводить загальну інформацію про продукт
    public void showInfo() {
        System.out.println("Виробник: " + manufacturer);
        System.out.println("Ціна: " + price + " грн");
        System.out.println("Термін придатності: " + expirationDate);
    }
}
