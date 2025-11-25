
package finalexam;

public class Employee {
    private String name;
    private int hours_Worked;
    private double hourly_Rate;
    
    Employee(){
    }
    Employee(String n,int w, double r){
        name=n;  hours_Worked=w;  hourly_Rate=r;
    }
    public void setName(String n){
        name=n;}
    public void setHoursWorked(int i){
        hours_Worked=i;}
    public void setHourlyRate(double i){
        hourly_Rate=i;}
    
    public String getName(){
        return name;}
    public int getHoursWorked(){
        return hours_Worked;}
    public double getHourlyRate(){
        return hourly_Rate;}
    
    public double getSalary(){
        int overtime=hours_Worked-40;
        int normalRateHours;
        if(overtime<=0){ //if there is no overtime set hours worked to normal rate 
            normalRateHours=hours_Worked;
            overtime=0;
        }
        else{ //if overtime set normal rate hours to max
            normalRateHours=40;
        }
        return(normalRateHours*hourly_Rate +  overtime*2*hourly_Rate);
    }
   // @Override
    public String toString(){
        String info=("Name: "+name+" Worked: "+hours_Worked+" hours at an hourly "
                + "\nrate of "+hourly_Rate+" Salary: "+this.getSalary());
        return info;
    }
}
