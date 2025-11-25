
public class Rectangle {
    double width;
    double height;
    
    Rectangle(){
        width=1; height=1;
    }
    Rectangle(double w, double h){
        width=w; height=h;
        
    }
    public double getArea(){
        return(width*height);
    }
    public double getPerimeter(){
        return((width+height)*2.0);
    }
}
