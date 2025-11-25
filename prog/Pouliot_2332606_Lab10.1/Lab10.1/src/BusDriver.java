public class BusDriver {
    private int ID;
    private String name;
    private int days_Worked;
    private double daily_Salary;
    
    public void setID(int i){
        ID=i;
    }
    public void setName(String n){
        name=n;
    }
    public void setDaysWorked(int i){
        days_Worked=i;
    }
    public void setDailySalary(double i){
        daily_Salary=i;
    }
    public int getID(){
        return ID;
    }
    public String getName(){
        return name;
    }
    public int getDaysWorked(){
        return days_Worked;
    }
    public double getDailySalary(){
        return daily_Salary;
    }
    public double calcSalary(){
        return (days_Worked*daily_Salary);
    }
   
}
