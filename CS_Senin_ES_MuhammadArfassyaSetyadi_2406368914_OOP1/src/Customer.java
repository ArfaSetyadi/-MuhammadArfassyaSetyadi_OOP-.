public class Customer {
    private String name;
    private Vehicle vehicle;

    public Customer(String name , Vehicle vehicle){
        this.name = name;
        this.vehicle = vehicle;
    }
    public double getTotalPrice(){
        return vehicle.getPrice();
    }
    public void showDetail(){
        System.out.println("Customer Name:"+ name);
        vehicle.showDetails();
    }
}
