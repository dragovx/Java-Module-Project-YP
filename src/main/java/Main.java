import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите кол-во машин:");
        int countCars;
        while (true) {
            try {
                countCars = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Неправильный формат количества, введите еще раз");
            }
        }

        ArrayList<Car> listCars = new ArrayList<>();
        for (int i = 1; i <= countCars; i++) {
            System.out.println("Введите название машины №" + i);
            String carName;
            while (true){
                carName = scanner.nextLine().trim();
                if (carName.isEmpty()) {
                    System.out.println("Пустое название машины, введите еще раз");
                } else {
                    break;
                }
            }
            System.out.println("Введите скорость машины №" + i);
            int carSpeed;
            while (true){
                try {
                    carSpeed = Integer.parseInt(scanner.nextLine());
                    if (carSpeed > 0 && carSpeed <= 250) {
                        break;
                    } else {
                        System.out.println("Неправильная скорость, она должна быть в диапазоне от 0 до 250");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Неправильный формат скорости, введите еще раз");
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
    int distance;

    Car(String name, int speed){
        this.name = name;
        this.speed = speed;
        this.distance = speed * 24;
    }
}

class Race {
    static void holdRace(ArrayList<Car> cars) {
        Car winner;
        if (cars.isEmpty()) {
            System.out.println("Нет машин для гонки");
            return;
        }
        winner = cars.getFirst();
        for (Car car : cars) {
            if (car.distance > winner.distance) {
                winner = car;
            }
        }
        System.out.println("Самая быстрая машина: " + winner.name);
    }
}