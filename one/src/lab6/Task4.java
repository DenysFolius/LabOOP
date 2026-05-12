package lab6;

public abstract class Task4 {
    public String model;
    public String color;
    public int maxSpeed;

    public Task4(String model, String color, int maxSpeed) {
        this.model = model;
        this.color = color;
        this.maxSpeed = maxSpeed;
    }

    public void gas() {
        System.out.println("Газуємо!");
    }

    public abstract void brake();

    public static class Sedan extends Task4 {
        public Sedan(String model,  int maxSpeed, String col7or) {
            super(model, col7or, maxSpeed);
        }

        @Override
        public void brake() {
            System.out.println("Седан " + model + " гальмує.");
        }
    }

    public static class Truck extends Task4 {
        public Truck(String model, String color, int maxSpeed) {
            super(model, color, maxSpeed);
        }

        @Override
        public void brake() {
            System.out.println("Грузовик " + model + " застосовує пневматичні гальма.");
        }
    }
}