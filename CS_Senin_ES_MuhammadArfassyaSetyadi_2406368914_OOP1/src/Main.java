public class Main {
    public static void main(String[] args){
        Vehicle v1 = new Vehicle("Honda Supra", 1998 , VehicleType.MOTORCYCLE, 3000.0f);
        Customer c1 = new Customer("Bapak Arfa", v1);

        c1.showDetail();
        System.out.println("Total Price:" + c1.getTotalPrice());
    }
}
