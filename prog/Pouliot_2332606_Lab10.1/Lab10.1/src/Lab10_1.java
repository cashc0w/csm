/*Noah Pouliot, 2332606, Lab10.1
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab10_1 {

    public static void main(String[] args) {
        EmployeeDemo();
    }
    public static void Q2(){
        Scanner inpt=new Scanner(System.in);
        BusDriver driver1=new BusDriver();
        BusDriver driver2=new BusDriver();
        
        System.out.println("Enter, in order, ID number, name, number of days worked "
                + "\nin the last month and daily salary of first bus driver\n"
                + "(press enter between every input):");
        driver1.setID(inpt.nextInt());     inpt.nextLine();
        driver1.setName(inpt.nextLine().trim());
        driver1.setDaysWorked(inpt.nextInt());
        driver1.setDailySalary(inpt.nextDouble());
        System.out.println("Enter, in order, ID number, name, number of days worked "
                + "\nin the last month and daily salary of second bus driver\n"
                + "(press enter between every input):");
        driver2.setID(inpt.nextInt());     inpt.nextLine();
        driver2.setName(inpt.nextLine().trim());
        driver2.setDaysWorked(inpt.nextInt());
        driver2.setDailySalary(inpt.nextDouble());
        
        System.out.printf("Bud driver %s, %d worked %d days "
                + "\nat an average salary of %.2f$. Its monthly salary is: %.2f$.\n", 
                driver1.getName(), driver1.getID(), driver1.getDaysWorked(), 
                driver1.getDailySalary(), driver1.calcSalary());
        System.out.printf("Bud driver %s, %d worked %d days "
                + "\nat an average salary of %.2f$. Its monthly salary is: %.2f$.\n", 
                driver2.getName(), driver2.getID(), driver2.getDaysWorked(), 
                driver2.getDailySalary(), driver2.calcSalary());
    }
    public static void EmployeeDemo(){
        Scanner inpt=new Scanner(System.in);
        
        System.out.println("Enter employee's name, hours worked and hourly rate (in order, with enters):");
        Employee employee1=new Employee(inpt.nextLine(), inpt.nextInt(), inpt.nextDouble());
        System.out.println("Enter employee's name, hours worked and hourly rate (in order, with enters):");
        inpt.nextLine();
        Employee employee2=new Employee(inpt.nextLine());
        employee2.setHoursWorked(inpt.nextInt());
        employee2.setDailySalary(inpt.nextDouble());
        
        System.out.printf("Employee %s worked %d hours at a hourly rate of %.2f$."
                + "\nEmployee's salary is %.2f$.\n", employee1.getName(), 
                employee1.getHoursWorked(), employee1.getHourlySalary(), 
                employee1.getSalary());
        System.out.printf("\nEmployee %s worked %d hours at a hourly rate of %.2f$."
                + "\nEmployee's salary is %.2f$.", employee2.getName(), 
                employee2.getHoursWorked(), employee2.getHourlySalary(), 
                employee2.getSalary());
    }
}
