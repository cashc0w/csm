public class RegularPolygon {
    private int n;//3
    private double side;//1
    private double x;//0
    private double y; //0
    
    RegularPolygon(){
        n=3; side=1;
        x=0; y=0;}
    RegularPolygon(int numberOfSide, double sideLength){
        n=numberOfSide; side=sideLength;
        x=0; y=0;}
    RegularPolygon(int numberOfSide, double sideLength, double positionX, double positionY){
        n=numberOfSide; side=sideLength;
        x=positionX; y=positionY;}
    public void setN(int numberOfSide){
        n=numberOfSide;}
    public void setSide(double sideLength){
        side= sideLength;}
    public void setX(double positionX){
        x= positionX;}
    public void setY(double positionY){
        y= positionY;}
    public int getN(){
        return n;}
    public double getSide(){
        return side;}
    public double getX(){
        return x;}
    public double getY(){
        return y;}
    public double getPerimeter(){
        return (n*side);}
    public double getArea(){
        return (n*Math.pow(side,2)/(4*Math.tan(Math.PI/n)));}
    
}
