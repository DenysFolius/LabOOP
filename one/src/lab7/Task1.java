package lab7;

import java.util.ArrayList;
import java.util.Random;

class Driver {
    private String name;
    private int age;
    private int experience;

    public Driver(String name, int age, int experience) {
        this.name = name;
        this.age = age;
        this.experience = experience;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }
}

// Клас автомобіля
class Car {
    private String brand;
    private double enginePower;
    private Driver driver;
    private double price;
    private int year;

    public Car(String brand, double enginePower, Driver driver, double price, int year) {
        this.brand = brand;
        this.enginePower = enginePower;
        this.driver = driver;
        this.price = price;
        this.year = year;
    }

    public String getBrand() { return brand; }
    
    public double getEnginePower() { return enginePower; }
    public void setEnginePower(double enginePower) { this.enginePower = enginePower; }
    
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
}

// Клас Helper
class Helper {
    // Метод для вибору випадкового автомобіля
    public static void dispatchCar(ArrayList<Car> cars) {
        if (cars.isEmpty()) return;
        
        int randomIndex = new Random().nextInt(cars.size());
        Car selectedCar = cars.get(randomIndex);
        
        System.out.println("Автомобіль марки " + selectedCar.getBrand() + 
                           " з водієм " + selectedCar.getDriver().getName() + " виїхав за вами");
        
        driverArrived(selectedCar);
    }

    // Метод повідомлення про прибуття
    public static void driverArrived(Car car) {
        System.out.println("Водій " + car.getDriver().getName() + " прибув на місце\n");
    }
}

// Головний клас для запуску Завдання 1
public class Task1 {
    public static void main(String[] args) {
        ArrayList<Car> taxiPark = new ArrayList<>();

        // Створюємо 10 автомобілів з водіями
        for (int i = 1; i <= 10; i++) {
            Driver d = new Driver("Водій_" + i, 20 + i, i); // Різний вік та стаж
            Car c = new Car("Бренд_" + i, 100.0, d, 5000.0 + (i * 100), 2010 + i);
            taxiPark.add(c);
        }

        // 1. Половині автопарку робимо ремонт мотору (+10% потужності) та наймаємо нових водіїв
        int halfSize = taxiPark.size() / 2;
        for (int i = 0; i < halfSize; i++) {
            Car car = taxiPark.get(i);
            car.setEnginePower(car.getEnginePower() * 1.10);
            car.setDriver(new Driver("Новий_Водій_" + i, 30, 10)); // Новий водій
        }

        // 2. Кожній другій машині підвищуємо потужність на 10% та ціну на 5%
        for (int i = 0; i < taxiPark.size(); i += 2) {
            Car car = taxiPark.get(i);
            car.setEnginePower(car.getEnginePower() * 1.10);
            car.setPrice(car.getPrice() * 1.05);
        }

        // 3. Перевірка досвіду ВСІХ водіїв
        for (Car car : taxiPark) {
            Driver d = car.getDriver();
            // Якщо досвід < 5 років і вік > 25, відправляємо на курси (+1 рік досвіду)
            if (d.getExperience() < 5 && d.getAge() > 25) {
                d.setExperience(d.getExperience() + 1);
            }
        }

        // 4. Виклик методів з хелпера
        Helper.dispatchCar(taxiPark);
    }
}