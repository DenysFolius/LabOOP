package lab6;

public class Task2 {
    public String number;
    public String model;
    public double weight;

    public Task2(String number, String model, double weight) {
        this.number = number;
        this.model = model;
        this.weight = weight;
    }

    public Task2(String number, String model) {
        this.number = number;
        this.model = model;
    }

    public Task2() {
    }

    public void receiveCall(String callerName) {
        System.out.println("Дзвонить " + callerName);
    }

    public void receiveCall(String callerName, String callerNumber) {
        System.out.println("Дзвонить " + callerName + ", номер телефону: " + callerNumber);
    }

    public String getNumber() {
        return number;
    }

    public void sendMessage(String... numbers) {
        System.out.println("Надсилання повідомлення на номери:");
        for (String num : numbers) {
            System.out.println(num);
        }
    }
}