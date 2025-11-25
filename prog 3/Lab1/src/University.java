/**
 * Noah Pouliot
 * 2332606 */

public class University {
    public static void main(String[] args) {
        Employee employee=new Employee("John Smith", 30,50000.0);
        Professor professor=new Professor("Jane Doe", 40,80000.0, "Computer Science", "9am-12pm");
        Researcher researcher=new Researcher("Bob Johnson", 35, 60000.0, "Biology", 10);
        AdminStaff adminStaff=new AdminStaff("Samantha Brown",25,45000.0,"Human Resources", "Manager");

        System.out.println(employee.toString()+"\n"+professor.toString()+"\n"+researcher.toString()+"\n"+adminStaff.toString());
    }
}