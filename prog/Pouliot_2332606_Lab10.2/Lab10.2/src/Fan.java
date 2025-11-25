public class Fan {
    public static int SLOW=1;
    public static int MEDIUM=2;
    public static int FAST=3;
    
    private int speed;//=SLOW;
    private boolean on;//=false;
    private double radius;// = 5;
    private String color;//="blue";
    
    Fan(){
        speed=SLOW; color="blue";
        on=false; radius = 5;
    }
    public void setSpeed(int s){
        speed=s;}
    public void setColor(String c){
        color=c;}
    public void setOn(boolean o){
        on=o;}
    public void setRadius(int r){
        radius=r;}
    public int getSpeed(){
        return speed;}
    public String getColor(){
        return color;}
    public boolean getOn(){
        return on;}
    public double getRadius(){
        return radius;}
    public String toString(){
        String fan="The fan is "+color+", it has a radius "+radius+". ";
        if(on){
            fan+="It has a ";
            if(speed==SLOW){
                fan+="SLOW speed.";
            }
            else if(speed==MEDIUM){
                fan+="MEDIUM speed.";
            }
            if(speed==FAST){
                fan+="FAST speed.";
            }
        }
        else{
            fan+="Fan is off";
        }
        return fan;}
}
