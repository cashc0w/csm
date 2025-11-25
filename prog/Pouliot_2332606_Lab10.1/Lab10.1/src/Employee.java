public class Employee {
    private String name;
    private int hours_Worked;
    private double hourly_Rate;
    
    Employee(String n, int hWork, double rate){
        name=n; hours_Worked=hWork; hourly_Rate=rate;}
    Employee(String n){
        name=n;}
    
    public void setName(String n){
        name=n;}
    public void setHoursWorked(int i){
        hours_Worked=i;}
    public void setDailySalary(double i){
        hourly_Rate=i;}
    public String getName(){
        return name;}
    public int getHoursWorked(){
        return hours_Worked;}
    public double getHourlySalary(){
        return hourly_Rate;}
    public double getSalary(){
        double salary;
        int overtime=hours_Worked-40;
        int normalRateHours;
        if(overtime<=0){
            normalRateHours=hours_Worked;
            overtime=0;
        }
        else{
            normalRateHours=40;
        }
        return(normalRateHours*hourly_Rate +  overtime*2*hourly_Rate);
    }
}
