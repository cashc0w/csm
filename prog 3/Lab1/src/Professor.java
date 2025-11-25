public class Professor extends Employee{
    private String department;
    private String officeHours;

    public Professor(String name, int age, double salary, String department, String officeHours) {
        super(name, age, salary);
        this.department = department;
        this.officeHours = officeHours;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getOfficeHours() {
        return officeHours;
    }

    public void setOfficeHours(String officeHours) {
        this.officeHours = officeHours;
    }

    public String toString(){
        return "Professor "+super.toString()+" is in department "+department+
                "\nand has the following office hours "+officeHours;
    }
}
