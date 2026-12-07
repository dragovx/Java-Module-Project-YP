import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите кол-во машин:");
        int countCars = Integer.parseInt(scanner.next());
        ArrayList<Car> listCars = new ArrayList<>();
        for (int i = 1; i <= countCars; i++) {
            System.out.println("Введите название машины №" + i);
            String carName = scanner.next();
            System.out.println("Введите скорость машины №" + i);
            int carSpeed;
            while (true){
                carSpeed = Integer.parseInt(scanner.next());
                if (carSpeed > 0 && carSpeed <= 250) {
                    break;
                } else {
                    System.out.println("Неправильная скорость, она должна быть в диапазоне от 0 до 250");
                }
            }
            listCars.add(new Car(carName, carSpeed));
        }
        Race.holdRace(listCars);
    }
}
class Car {

    String name;
    int speed;

    Car(String name, int speed){
        this.name = name;
        this.speed = speed;
    }
}

class Race {
    static Car winner;
    static void holdRace(ArrayList<Car> cars) {
        if (cars.isEmpty()) {
            System.out.println("Нет машин для гонки");
            return;
        }
        winner = cars.getFirst();
        for (Car car : cars) {
            if (car.speed > winner.speed) {
                winner = car;
            }
        }
        System.out.println("Самая быстрая машина: " + winner.name);
    }
}