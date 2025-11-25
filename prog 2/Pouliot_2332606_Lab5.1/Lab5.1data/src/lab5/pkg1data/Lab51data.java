
package lab5.pkg1data;
import java.util.Scanner;

public class Lab51data {

    public static void main(String[] args) {
        System.out.println("enter question #:");
        Scanner inpt=new Scanner(System.in);
        boolean run=true;
        while(run){
            switch(inpt.nextInt()){
            case 1:q1();break;
            case 2:q2();break;
            default: run=false; System.out.println("Ending program.");break;
            }}}
    public static void q1() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter three sides of the triangle:");
        double side1 = scanner.nextDouble();
        double side2 = scanner.nextDouble();
        double side3 = scanner.nextDouble();

        System.out.println("Enter the color of the triangle:");
        String color = scanner.next();

        System.out.println("Is the triangle filled? (true/false):");
        boolean filled = scanner.nextBoolean();

        Triangle triangle = new Triangle(side1, side2, side3);
        triangle.setColor(color);
        triangle.setFilled(filled);

        System.out.println("Area of the triangle: " + triangle.getArea());
        System.out.println("Perimeter of the triangle: " + triangle.getPerimeter());
        System.out.println("Color of the triangle: " + triangle.getColor());
        System.out.println("Filled status of the triangle: " + triangle.isFilled());
    }
    public static void q2() {
        // Creating objects for each class
        Person person = new Person("John Doe", "123 rue de latre", "1234567890", "john@gmail.com");
        Student student = new Student("Jane Doe", "456 Elm St", "9876543210", "jane@gmail.com", "senior");
        Employee employee = new Employee("Bob Smith", "789 Oak St", "4567890123", "bob@gmail.com", "Office A", 50000, new MyDate(2023, 5, 10));
        Faculty faculty = new Faculty("Alice Johnson", "101 Pine St", "7890123456", "alice@gmail.com", "Office B", 60000, new MyDate(2022, 8, 15), "9h- 17h", "Professor");
        Staff staff = new Staff("David Brown", "202 Cedar St", "0123456789", "david@gmail.com", "Office C", 40000, new MyDate(2021, 3, 20), "Secretary");

        // Invoking toString methods for each object
        System.out.println(person);
        System.out.println(student);
        System.out.println(employee);
        System.out.println(faculty);
        System.out.println(staff);
    }
}
