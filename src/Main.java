public class Main {

    public static void main(String[] args) {

        Driver driver1 = new Driver("Beibarys", "123456");
        Driver driver2 = new Driver("Arsen", "789012");

        Car car = new Car("Toyota", 2023, 4, "Petrol", driver1);

        Motorcycle motorcycle = new Motorcycle("Ducati", 2022, false, driver1);

        Truck truck = new Truck("Volvo", 2021, 10.5, 3, driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.displayDriver();

            System.out.println("--------------------");
        }
    }
}