public enum VehicleType {
    CAR("Car"),
    MOTORCYCLE("Motorcycle")
    TRUCK("Truck"),

     private String displayName;

    VehicleType(String displayName){
        this.displayName = displayName;
    }
    public String getDisplayName(){
        return displayName;
    }
}
