public class AdminStaff extends Employee{
    private String department;
    private String position;

    public AdminStaff(String name, int age, double salary, String department, String position) {
        super(name, age, salary);
        this.department = department;
        this.position = position;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String toString(){
        return "Admin Staff "+super.toString()+" is in department "+department+
                "\nand has position "+position;
    }
}
