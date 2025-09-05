import java.util.Scanner;

public class Main  {
    public static void main(String[] args) {
        Dimensions sourseDimensions = new Dimensions(7.5, 12.5, 32.2);
        Delivery delivery = new Delivery(sourseDimensions, 5,
                                "Ул. Победы, 10", false,
                                "4G67GT", true);
        System.out.println("Исходный груз");
        System.out.println(delivery);

        Delivery updDelivery = delivery.withToAddress("ул.Карамзина, 25");
        System.out.println("\nНовый адрес: ");
        System.out.println(updDelivery);

        Delivery heavyDelivery = updDelivery.withWeight(12);
        System.out.println("\nНовая масса груза: ");
        System.out.println(heavyDelivery);

        Dimensions newDims = new Dimensions(20.1, 33.3,12.3);
        Delivery largeDelivery = heavyDelivery.withDimensions(newDims);
        System.out.println("\nНовые габариты груза:");
        System.out.println(largeDelivery);
        System.out.println(delivery + "\n - груз остался неизменным!");


        Elevator elevator = new Elevator(-3, 26);
        while (true) {
            System.out.println("Введите номер этажа: ");
            int floor = new Scanner(System.in).nextInt();
            elevator.move(floor);
        }
    }
}
