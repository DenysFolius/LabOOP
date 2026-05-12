package lab1;

import java.util.List;

public class Task4 {

    record Car(int hp, double volume, String brand, String model, int year, String color, boolean isElectric) {}

    public static void main(String[] args) {
        List<Car> cars = List.of(
            new Car(150, 2.0, "Toyota", "Camry", 2020, "Black", false),
            new Car(300, 3.5, "Ford", "Mustang", 2021, "Red", false),
            new Car(204, 0.0, "Volkswagen", "ID.4", 2023, "White", true),
            new Car(110, 1.6, "Skoda", "Octavia", 2019, "Silver", false),
            new Car(450, 4.4, "BMW", "M5", 2022, "Blue", false),
            new Car(490, 0.0, "Tesla", "Model 3", 2023, "Red", true),
            new Car(190, 2.0, "Audi", "A6", 2021, "Black", false),
            new Car(250, 2.5, "Mazda", "CX-5", 2022, "Grey", false),
            new Car(130, 1.2, "Peugeot", "308", 2020, "Green", false),
            new Car(585, 4.0, "Mercedes", "G63", 2023, "Black", false)
        );

        int totalHp = cars.stream().mapToInt(Car::hp).sum();
        double totalVolume = cars.stream().mapToDouble(Car::volume).sum();

        System.out.println("--- Завдання 4: Автомобілі ---");
        System.out.printf("Сумарна потужність: %d к.с.%n", totalHp);
        System.out.printf("Сумарний об'єм двигунів: %.1f л%n", totalVolume);
    }
}
