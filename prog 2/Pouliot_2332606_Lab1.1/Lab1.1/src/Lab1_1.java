import java.util.Scanner;
public class Lab1_1 {

    public static void main(String[] args) {
        Scanner inpt=new Scanner(System.in);
        System.out.println("You better give me a good grade dude");
        
        System.out.print("Let's cook!"); //question
        String recipe="Here is the recipe with the things you chose!"
                + "\nStep 1: In a blender mix everything together. "
                + "\nYou made a ";
        byte answer;
        do{
            recipe+=foodChooser();
            System.out.println("Do you want to pick something else? yes(1), no(0)");
            answer=inpt.nextByte();
        }while(answer==1); //ask inifitely until the user has enough foods
        
       System.out.println("\n"+recipe +"smoothie!");
    }
    public static String foodChooser(){
        Scanner inpt=new Scanner(System.in);
        String [][][] home= { //predetermined foods in home, sorted in 3d array
        {{"banana","tomato","orange"},{"egg", "chicken", "milk"}},
        {{"frozenberries","frozen bread"},{"cereal", "ketchup"}}
        };
        
        System.out.print("Where in your house do you want to look?\nUpstairs (0) or Downstairs(1): ");
        int level=inpt.nextInt(), compartement, food;
        if(level==0){ //navigate upstair possibilities
            System.out.println("Do you want to look on the counter(0) or the fridge(1)"); 
            
            compartement=inpt.nextInt();
            
            System.out.println("What do you want to use?"); 
            for(int i=0;i<home[level][compartement].length;i++){ //show all possibilities
                System.out.print(home[level][compartement][i]+"("+i+") ");
            }
            food=inpt.nextInt();
        }
        else{ //navigate downstair possibilities
            System.out.println("Do you want to look in the freezer(0) or the pantry(1)");
            
            compartement=inpt.nextInt();
            
            System.out.println("What do you want to use?"); 
            for(int i=0;i<home[level][compartement].length;i++){ //show all possibilities
                System.out.print(home[level][compartement][i]+"("+i+") ");
            }
            food=inpt.nextInt();
        }
        
        return home[level][compartement][food]+" ";
    }
    
}
