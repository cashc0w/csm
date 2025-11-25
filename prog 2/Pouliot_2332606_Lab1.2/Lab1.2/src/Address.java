

/**
 *
 * @author swimm
 */
public class Address {
    private int civicNb;
    private String streetName;
    private String city;
    private String postalCode;
    private String province;
    private String country;
    
    Address(){
    }
    
    Address(int civicNb, String streetName, String city, String postalCode, String province, String country){
       this.civicNb=civicNb;
       this.streetName=streetName;
       this.city=city;
       this.postalCode=postalCode;
       this.province=province;
       this.country=country;
    }
    public void setCivicNb(int civicNb){
        this.civicNb=civicNb;
    }
    public void setStreetName(String streetName){
        this.streetName=streetName;
    }
    public void setCity(String city){
        this.city=city;
    }
    public void setPostalCode(String postalCode){
        this.postalCode=postalCode;
    }
    public void setProvince(String province){
        this.province=province;
    }
    public void setCountry(String country){
        this.country=country;
    }
    public String toString(){
       return ("civic Number is "+civicNb+", the Street Name is "+streetName+","
               + "the City is "+city+", the postal code is "+ postalCode+", the "
               + "Province is "+province+"and the country "+country+"."); 
    }
    
}
