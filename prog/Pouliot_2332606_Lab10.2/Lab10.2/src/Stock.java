public class Stock {
    String symbol;
    String name;
    double previousClosingPrice;
    double currentPrice;
    
    Stock(String s, String n, double open, double current){
        symbol=s; name=n; 
        previousClosingPrice=open; currentPrice=current;
    }
    public double getChangePercent(){
        return ((currentPrice-previousClosingPrice)/previousClosingPrice*100);
    }
}
