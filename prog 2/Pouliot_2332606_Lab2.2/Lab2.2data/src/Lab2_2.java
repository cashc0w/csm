import java.util.Scanner;
public class Lab2_2 {
    public static void main(String args[]){
        Scanner inpt=new Scanner(System.in);
        
        TownHouse[] houseArray=new TownHouse[3];
        
        for(int i=0; i<3;i++){
            System.out.print("Civic number of house "+i+": "); int civNum=inpt.nextInt();
            inpt.nextLine();
            System.out.print("Street name of house "+i+": "); String strName=inpt.nextLine().trim();
            System.out.print("City of house "+i+": "); String city=inpt.nextLine().trim();
            System.out.print("Postal code name of house "+i+": "); String postCode=inpt.nextLine().trim();
            System.out.print("Province of house "+i+": "); String province=inpt.nextLine().trim();
            System.out.print("Country of house "+i+": "); String country=inpt.nextLine().trim();
            
            System.out.print("Color of house "+i+": "); String color=inpt.nextLine().trim();
            System.out.print("No of beds of house "+i+": "); int noOfBeds=inpt.nextInt();
            System.out.print("No of washrooms of house "+i+": "); int noOfWashRooms=inpt.nextInt();
            System.out.print("No of floors of house "+i+": "); int noOfFloors=inpt.nextInt();
            System.out.print("Year of construction of house "+i+": "); int yearOfConstruction=inpt.nextInt();
            System.out.print("House "+i+" has a waterfront?(true or false) "); boolean isWaterfront=inpt.nextBoolean();
            System.out.print("Daily rent of house "+i+": "); double dailyRent=inpt.nextDouble();
            System.out.print("Discount rate of house "+i+": "); double discountRate=inpt.nextDouble();
            
            if(i==0){
                houseArray[0]=new TownHouse();
                
                Address address=new Address();
                address.setCivicNb(civNum);
                address.setStreetName(strName);
                address.setCity(city);
                address.setPostalCode(postCode);
                address.setProvince(province);
                address.setCountry(country);
                
                houseArray[0].setAddress(address);
                houseArray[0].setColor(color);
                houseArray[0].setNoOfBeds(noOfBeds);
                houseArray[0].setNoOfWashRooms(noOfWashRooms);
                houseArray[0].setNoOfFlorrs(noOfFloors);
                houseArray[0].setYearOfCOnstruction(yearOfConstruction);
                houseArray[0].setDailyRent(dailyRent);
                houseArray[0].setDiscountRate(discountRate);
            }
            else if(i==1){
                Address address=new Address(civNum,strName,city,postCode,province,country);
                houseArray[1]=new TownHouse(address,color, noOfBeds,noOfWashRooms);
                houseArray[1].setNoOfFlorrs(noOfFloors);
                houseArray[1].setYearOfCOnstruction(yearOfConstruction);
                houseArray[1].setDailyRent(dailyRent);
                houseArray[1].setDiscountRate(discountRate);
            }
            else{
                houseArray[2]= new TownHouse(civNum,strName,city,postCode,
                        province,country,color,noOfBeds,noOfWashRooms, noOfFloors,yearOfConstruction, 
                        isWaterfront,dailyRent,discountRate);
            }
        }
        int i=1;
        for(TownHouse house:houseArray){
            System.out.println();
            System.out.println("House "+(i++));
            System.out.println(house.toString());
            
        }
        TownHouse cheapest=houseArray[0];
        for(int c=0;c<3;c++){
            if(cheapest.calcRent()>houseArray[c].calcRent()){
                cheapest=houseArray[c];
            }
        }
        System.out.println("The cheapest house to rent is the "+cheapest.getColor()+" house built in "+cheapest.getYearOfConstruction()+" for "+cheapest.calcRent()+"$.");
    }
}
