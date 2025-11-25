
public class Class_Homework {
    public static void main(String[] args) {
        Dog dog=new Dog();
        
        dog.setName("Cauliflower");
        dog.setAge(3);
        
        System.out.println("My dog is called "+dog.getName()+" and it is "+ dog.getAge()+" y/o.");
        System.out.print("My dog goes: ");
        dog.bark();
        System.out.println(", when it sees a nice person!");
    }
    
}
