
public class TownHouse {
    private Address address;
    private String color;
    private int noOfBeds;
    private int noOfWashRooms;
    private int noOfFloors;
    private int yearOfConstruction;
    private boolean isWaterfront;
    private double dailyRent;
    private double discountRate;
    
    TownHouse(){    }
    
    TownHouse(Address address, String color, int noOfBeds, int noOfWashRooms){
        this.address=address;
        this.color=color;
        this.noOfBeds=noOfBeds; 
        this.noOfWashRooms=noOfWashRooms;
    }
    
    TownHouse(int civicNb, String streetName, String city, String postalCode, 
            String province, String country, String color, int noOfBeds, int noOfWashRooms, 
            int noOfFloors, int yearOfConstruction, boolean isWaterFront, 
            double dailyRent, double discountRate){
        this.address=new Address( civicNb,  streetName,  city,  postalCode,  province,  country);
        this.color=color;
        this.noOfBeds=noOfBeds; 
        this.noOfWashRooms=noOfWashRooms;
        this.noOfFloors=noOfFloors; 
        this.yearOfConstruction=yearOfConstruction;
        this.isWaterfront=isWaterFront;
        this.dailyRent=dailyRent;
        this.discountRate=discountRate;
    }
    
    public String getColor(){
        return color;
    }
    public int getNoOfBeds(){
        return noOfBeds;
    }
    public int getNoOfWashRooms(){
        return noOfWashRooms;
    }
    public int getNoOfFloors(){
        return noOfFloors;
    }
    public int getYearOfConstruction(){
        return yearOfConstruction;
    }
    public boolean getIsWaterFront(){
        return isWaterfront;
    }
    public double getDailyRent(){
        return dailyRent;
    }
    public double getDiscountRate(){
        return discountRate;
    }
    
     public void setAddress(Address address){
         this.address=address;
     }
    public void setAddress(int civicNb, String streetName, String city, String postalCode, String province, String country){
        this.address=new Address(civicNb, streetName, city, postalCode, province,country);
    }
    public void setColor(String color){
        this.color=color;        
    }
    public void setNoOfBeds(int noOfBeds){
        this.noOfBeds=noOfBeds;
    }
    public void setNoOfWashRooms(int noOfWashRooms){
        this.noOfWashRooms=noOfWashRooms;
    }
    public void setNoOfFlorrs(int noOfFloors){
        this.noOfFloors=noOfFloors;     
    }
    public void setYearOfCOnstruction(int yearOfConstruction){
        this.yearOfConstruction=yearOfConstruction;
    }
    public void setIsWaterFront(boolean isWaterFront){
        this.isWaterfront=isWaterFront;
    }
    public void setDailyRent(double dailyRent){
        this.dailyRent=dailyRent;
    }
    public void setDiscountRate(double discountRate){
        this.discountRate=discountRate;
    }    
    
    public double calcRent(){
        return dailyRent*(1-(discountRate/100));
    }
    public String toString(){
        String water;
        if(isWaterfront){
            water="There is a waterfront. ";
        }
        else{
            water="There is not a waterfront. ";
        }
        return ("This town house is "+color+", has "+noOfFloors+" floors, "+noOfWashRooms+" washrooms, "+noOfBeds+" beds. "
                + water+ "\nIt was built in "+yearOfConstruction+"at the address "+this.address.toString()+". "
                + "\nThe total rent is "+this.calcRent());
    }
}
