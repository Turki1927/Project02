public class SubscriberPassenger extends  Passenger{


    public SubscriberPassenger(String name, int ID, Car reserved_car, double trip_cost) {
        super(name, ID, reserved_car, trip_cost);
    }

    @Override
    public void reservedCar(Car car) throws  IllegalArgumentException {
        if (car.getMaximum_capacity() == 0) {
            throw new IllegalArgumentException("the capacity equal to 0!");
        }


            double discount = car.getFixed_route().getTripe_price() * 0.5;
            setTrip_cost(car.getFixed_route().getTripe_price() - discount);

    }
    @Override
    public void displayInfo() {
        System.out.println("Subscriber Passenger Information:");
        System.out.println("Name: " + getName());
        System.out.println("ID: " + getID());
        System.out.println("Reserved Car Code: " + getReserved_car().getCode());
        System.out.println("Trip Cost: " + getTrip_cost());
        System.out.println("Route Start Address: " + getReserved_car().getFixed_route().getStart_address());
        System.out.println("Route Destination Address: " + getReserved_car().getFixed_route().getDestination_address());
    }
}
