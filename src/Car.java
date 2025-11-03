public class Car  {
    private  String code;
    private Route fixed_route;
    private int maximum_capacity;

    public Car(String code, Route fixed_route, int maximum_capacity) {
        this.code = code;
        this.fixed_route = fixed_route;
        this.maximum_capacity = maximum_capacity;
    }


    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Route getFixed_route() {
        return fixed_route;
    }

    public void setFixed_route(Route fixed_route) {
        this.fixed_route = fixed_route;
    }

    public int getMaximum_capacity() {
        return maximum_capacity;
    }

    public void setMaximum_capacity(int maximum_capacity) {
        this.maximum_capacity = maximum_capacity;
    }


    public  void  decreseCapacity (){
        if (maximum_capacity>0){
            maximum_capacity--;
        }else {
            System.out.println("The capacity is already at 0!");
        }



    }






}
