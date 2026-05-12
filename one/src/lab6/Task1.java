package lab6;

public class Task1 {
    public String fullName;
    public int age;
    
    public Task1() {
        this.fullName = "Невідомий";
        this.age = 0;
    }

    public Task1(String fullName, int age) {
        this.fullName = fullName;
        this.age = age;
    }

    public void move() {
        System.out.println(fullName + " говорить");
    }

    public void talk() {
        System.out.println(fullName + " говорить");
    }
}