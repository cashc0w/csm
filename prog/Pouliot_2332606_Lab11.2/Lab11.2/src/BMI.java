
public class BMI {
    private String name;
    private int age;
    private double weight;
    private double height;
    
    public BMI(String n, int a, double w, double f, double i){
        name=n; age=a; weight=w; height=(f*12)+ i;
    }
}
