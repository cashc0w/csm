public class Employee {
    private String name;
    private int age;
    private double salary;

    /**
     *
     * @param name this is the name of the employee
     * @param age
     * @param salary
     */
    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String toString(){
        return name+" is "+age+" y/o and has a salary of "+salary;
    }
}
