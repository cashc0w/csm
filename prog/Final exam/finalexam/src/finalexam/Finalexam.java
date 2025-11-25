
package finalexam;

import java.util.Scanner;
public class Finalexam {
    public static void main(String[] args) {
        Scanner inpt=new Scanner(System.in);
        Employee[] employee=new Employee[2];
        
        String name; int hoursWorked; double hourlyRate; 
//Store the values of the user to pass them to the constructor
        System.out.print("Enter name of first employee: "); 
        name=inpt.nextLine().trim();
        System.out.print("Enter number of hours worked by this employee: ");
        hoursWorked=inpt.nextInt();
        System.out.print("Enter this employee's hourly rate: ");
        hourlyRate=inpt.nextDouble();
        employee[0]=new Employee(name, hoursWorked, hourlyRate);
        inpt.nextLine();//clear scanner
        employee[1]=new Employee();
//Pass the values from the user directly to the setter methods since using no arg constructor
        System.out.print("Enter name of second employee: ");
        employee[1].setName(inpt.nextLine().trim());//name=inpt.nextLine().trim();
        System.out.print("Enter number of hours worked by this employee: ");
        employee[1].setHoursWorked(inpt.nextInt());
        System.out.print("Enter this employee's hourly rate: ");
        employee[1].setHourlyRate(inpt.nextDouble());
        
        richEmployee(employee[0], employee[1]);
        
        for(Employee e:employee){
            System.out.println(e.toString());
        }
    }
    public static void richEmployee(Employee e1, Employee e2){
        if(e1.getSalary()<e2.getSalary()){//Rich employee is second
            System.out.println("The richest employee has a salary of "
                    + ""+e2.getSalary()+" and is named "+e2.getName());
        }
        else{//rich employee is first (default if they are equal)
            System.out.println("The richest employee has a salary of "
                    + ""+e1.getSalary()+" and is named "+e1.getName());
        }
    }
}
