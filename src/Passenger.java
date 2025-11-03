public  abstract class Passenger {
    private String name;
    private int ID;
    private  Car reserved_car;
    private  double trip_cost;

    public Passenger(String name, int ID, Car reserved_car, double trip_cost) {
        this.name = name;
        this.ID = ID;
        this.reserved_car = reserved_car;
        this.trip_cost = trip_cost;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public Car getReserved_car() {
        return reserved_car;
    }

    public void setReserved_car(Car reserved_car) {
        this.reserved_car = reserved_car;
    }

    public double getTrip_cost() {
        return trip_cost;
    }

    public void setTrip_cost(double trip_cost) {
        this.trip_cost = trip_cost;
    }


    public abstract void  displayInfo();
    public  abstract  void  reservedCar(Car car);









}
