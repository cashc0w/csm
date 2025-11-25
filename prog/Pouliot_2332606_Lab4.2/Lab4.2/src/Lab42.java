/*Noah Pouliot, 2332606, Lab4.2
for MD Istiaque Shahriar, Introduction to programming class
*/

import java.util.Scanner;

public class Lab42 {

    public static void main(String[] args) {
        Q3();
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence1=inpt.nextLine();
        System.out.println("The lenght of your sentence is of "+sentence1.trim().length()+" characters.");
        System.out.println("The first character of your sentence is \n"+sentence1.trim().charAt(0));
        System.out.println("Your sentence in uppercase is \n"+sentence1.toUpperCase());
        System.out.println("Your sentence in lowercase is \n"+sentence1.toLowerCase());
        System.out.print("Enter additions to your sentence: ");
        String sentence2=inpt.nextLine();
        System.out.println("You made a new senence with this word: "+sentence1.concat(sentence2));
        
    }
    public static void Q2(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence1=inpt.nextLine();
        System.out.print("Enter a sentence: ");
        String sentence2=inpt.nextLine();
        String prefixe="H";
        String suffix=".";
        
        System.out.println("Your two sentences being equal is \n"+sentence1.equals(sentence2));
        System.out.println("Your two sentences being equal without bein casesensitive is \n"+sentence1.equalsIgnoreCase(sentence2));
        System.out.println("Your sentence has more valuable letters then sentence 2 by " + sentence1.compareToIgnoreCase(sentence2));
        System.out.println("Your sentence 1 starting with the letter H is " + sentence1.startsWith(prefixe));
        System.out.println("Your sentence 1 ending with a dot is " + sentence1.endsWith(suffix));
                
        
    }
    public static void Q3(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter your first name and last name: ");
        String fullName=inpt.nextLine().trim();
        int endName=fullName.indexOf(' ');
        
        System.out.println("Your first name is "+fullName.substring(0, endName));
        System.out.println("Your last name is "+fullName.substring(endName+1));  
    }
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence1=inpt.nextLine();
        int space1=sentence1.indexOf(' ');
        int space2=sentence1.indexOf(' ', space1);
        int lastSpace=sentence1.lastIndexOf(' ');
        
        int word1=sentence1.indexOf("Hello");
        int word2=sentence1.indexOf("name", space1);
        int lastWord=sentence1.lastIndexOf("e.");
        
        
        System.out.println("You entered a space after "+space1+" characters.");
        System.out.println("You entered a second space after "+space2+"characters");
        System.out.println("You entered your last space after "+lastSpace+"characters");
        System.out.println("The space before the last was at character number " + sentence1.lastIndexOf(' ', lastSpace));
        
        System.out.println("You entered Hello at index number "+word1);
        System.out.println("You entered name after the first space at index number "+word2);
        System.out.println("You ended your sentence with e. at index number "+lastWord);
        
    }
    public static void Q5(){
        boolean b1=true;
        char c1='a';
        int d1=200;
        float f1=45.46f;
        double e1=45.56;
        String s1="Java is cool";
        
        System.out.printf(" %b \n %c \n %d \n %f \n %e \n %s \n ", b1, c1, d1, f1, e1, s1);
    }
}
