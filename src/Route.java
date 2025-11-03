public class Route {
    private  String start_address;
    private String destination_address;
    private  double tripe_price;

    public Route(String start_address, String destination_address, double tripe_price) {
        this.start_address = start_address;
        this.destination_address = destination_address;
        this.tripe_price = tripe_price;
    }

    public String getStart_address() {
        return start_address;
    }

    public void setStart_address(String start_address) {
        this.start_address = start_address;
    }

    public String getDestination_address() {
        return destination_address;
    }

    public void setDestination_address(String destination_address) {
        this.destination_address = destination_address;
    }

    public double getTripe_price() {
        return tripe_price;
    }

    public void setTripe_price(double tripe_price) {
        this.tripe_price = tripe_price;
    }




}
