
package lab5.pkg1data;

public class Person {
    private String name;
    private String address;
    private String phoneNumber;
    private String email;

    // Constructor
    public Person(String name, String address, String phoneNumber, String email) {
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
    
    public String getName(){
        return name;
    }
    
    public String toString() {
        return "Person: " + name;
    }
}
class Student extends Person {
    private final String status;

    // Constructor
    public Student(String name, String address, String phoneNumber, String email, String status) {
        super(name, address, phoneNumber, email);
        this.status = status;
    }
    
    // Override toString method
    
    public String toString() {
        
        return "Student: " + super.getName();
    }
}

class Employee extends Person {
    private String office;
    private double salary;
    private MyDate dateHired;

    // Constructor
    public Employee(String name, String address, String phoneNumber, String email, String office, double salary, MyDate dateHired) {
        super(name, address, phoneNumber, email);
        this.office = office;
        this.salary = salary;
        this.dateHired = dateHired;
    }

    // Override toString method
    public String toString() {
        return "Employee: " + super.getName();
    }
}

class Faculty extends Employee {
    private String officeHours;
    private String rank;

    // Constructor
    public Faculty(String name, String address, String phoneNumber, String email, String office, double salary, MyDate dateHired, String officeHours, String rank) {
        super(name, address, phoneNumber, email, office, salary, dateHired);
        this.officeHours = officeHours;
        this.rank = rank;
    }

    // Override toString method
    public String toString() {
        return "Faculty: " + super.getName();
    }
}

class Staff extends Employee {
    private String title;

    // Constructor
    public Staff(String name, String address, String phoneNumber, String email, String office, double salary, MyDate dateHired, String title) {
        super(name, address, phoneNumber, email, office, salary, dateHired);
        this.title = title;
    }

    // Override toString method
   
    public String toString() {
        return "Staff: " + super.getName();
    }
}
/*
 ----------------
|     Person     |

- name: String 
- address: String 
- phoneNumber: String 
- email: String 
+ Person(name: String, address: String, phoneNumber: String, email: String) 
 ----------------

 ----------------
|     Student    |
 ----------------
- status: String 
+ Student(name: String, address: String, phoneNumber: String, email: String, status: String) 
 ----------------

 ----------------
|     Employee   |
 ----------------
- office: String 
- salary: double 
- dateHired: MyDate 
+ Employee(name: String, address: String, phoneNumber: String, email: String, office: String, salary: double, dateHired: MyDate) |
 ----------------

 ----------------
|     Faculty    |
 ----------------
- officeHours: String 
- rank: String 
+ Faculty(name: String, address: String, phoneNumber: String, email: String, office: String, salary: double, dateHired: MyDate, officeHours: String, rank: String) |
 ----------------

 ----------------
|     Staff      |
 ----------------
- title: String 
+ Staff(name: String, address: String, phoneNumber: String, email: String, office: String, salary: double, dateHired: MyDate, title: String) |
 ----------------
*/