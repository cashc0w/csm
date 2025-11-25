public class Reectangle {
    private double width;
    private double length;
    
    
    //no arc constructor
    Reectangle(){
        width=0.0;
        length=0.0;
    }
    //regular constructor
    Reectangle(double l, double w){
        width=l;
        length=w;
    }
    
    public void setLength(double l){
        length=l;
    }
    
    public double getLength(){
        return length;
    }
    public void setWidth(double w){
        width=w;
    }
    
    public double getWidth(){
        return width;
    }
}

