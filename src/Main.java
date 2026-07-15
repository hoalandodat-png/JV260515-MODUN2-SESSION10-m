package session;

public class Main {
    public static void main(String[] args) {

        Car car = new Car();

        // Tăng tốc mặc định
        car.accelerate();
        car.printStatus();

        System.out.println();

        // Tăng tốc theo speed
        car.accelerate(20);
        car.printStatus();

        System.out.println();

        // Tăng tốc theo speed × time
        car.accelerate(10, 2);
        car.printStatus();
    }
}