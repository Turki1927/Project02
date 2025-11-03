public class Main {
    public static void main(String[] args) {


                Route route1 = new Route("Dammam", "Khobar", 75.0);
                Route route2 = new Route("Qassim", "Riyadh", 150.0);
                Car car1 = new Car("A123", route1, 2);
                Car car2 = new Car("B456", route2, 0);
                Passenger[] passengers = new Passenger[2];
                passengers[0] = new SubscriberPassenger("Mansour", 1001231, car1, route1.getTripe_price());
                passengers[1] = new NonSubscriber("Fahad", 1002552, car2, route2.getTripe_price(), true);

                System.out.println("********** Passenger 1 **********");
                try {
                    passengers[0].reservedCar(car1);
                    car1.decreseCapacity(); //call methode to decrease capacity after reversed car
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                passengers[0].displayInfo();

                System.out.println("********** Passenger 2 **********");
                try {
                    passengers[1].reservedCar(car2);
                    car2.decreseCapacity();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                passengers[1].displayInfo();
            }
        }

