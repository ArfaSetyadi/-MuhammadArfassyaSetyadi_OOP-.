public class Vehicle{
   private String brand;
   private int year;
   private VehicleType type;
   private float price;

   public Vehicle(String brand, int year, VehicleType type, float price){
       this.brand = brand;
       this.year = year;
       this.type = type;
       this.price = price;
   }
   public float getPrice(){
       return price;
   }

   public void showDetails(){
       System.out.println("Brand:"+ brand);
       System.out.println("Year:"+ year);
       System.out.println("Type:"+ type);
       System.out.println("Price:"+ price);
   }
}