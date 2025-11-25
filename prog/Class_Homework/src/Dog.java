
public class Dog {
    private String name;
    private int age;
    
    public void setName(String s){
        name=s;
    }
    public void setAge(int a){
        age=a;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public void bark(){
        System.out.print("Woof *licking* Woof");
    }           
}
