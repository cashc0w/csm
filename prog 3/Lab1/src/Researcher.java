public class Researcher extends Employee{
    private String field;
    private int publications;

    public Researcher(String name, int age, double salary, String field, int publications) {
        super(name, age, salary);
        this.field = field;
        this.publications = publications;
    }

    public String getField() {
        return field;
    }

    public void setField(String field) {
        this.field = field;
    }

    public int getPublications() {
        return publications;
    }

    public void setPublications(int publications) {
        this.publications = publications;
    }

    public String toString(){
        return "Researcher "+super.toString()+" is in field "+field+
                "\nand has publicated "+publications+" publications.";
    }
}
