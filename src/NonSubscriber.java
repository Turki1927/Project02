public class NonSubscriber extends Passenger{
private  boolean discount_coupon;

    public NonSubscriber(String name, int ID, Car reserved_car, double trip_cost, boolean discount_coupon) {
        super(name, ID, reserved_car, trip_cost);
        this.discount_coupon = discount_coupon;
    }

    public boolean hasDiscount_coupon() {
        return discount_coupon;
    }

    public void setDiscount_coupon(boolean discount_coupon) {
        this.discount_coupon = discount_coupon;
    }

    @Override
    public void reservedCar(Car car) throws  IllegalArgumentException {
        if (car.getMaximum_capacity()==0){
            throw new IllegalArgumentException("the car is full");
        }


        if (hasDiscount_coupon()){

            double discount = car.getFixed_route().getTripe_price()*0.1;
            setTrip_cost(car.getFixed_route().getTripe_price()-discount);

        }else{
            System.out.println( "there is no coupon available");
        }
    }


    @Override
    public void displayInfo() {
        System.out.println("Non-Subscriber Passenger");
        System.out.println("Name: "+getName());
        System.out.println("ID: "+getID());
        System.out.println("Reversed Car: "+ getReserved_car().getCode());
        System.out.println("Strat address: "+getReserved_car().getFixed_route().getStart_address());
        System.out.println("Destination address: "+ getReserved_car().getFixed_route().getDestination_address());
        System.out.println("Trip Cost is: "+ getTrip_cost());
        System.out.println("it has a coupon? "+(hasDiscount_coupon()? " yes 10%":" NO"));
    }
}
