/*Noah Pouliot, 2332606, Lab4.1
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab41 {
    public static void main(String[] args) {
        
        //Q1();Q5();Q2();Q3();Q4();Q6();
        Q7();
        
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a ASCII code (0-127): ");
        int numASCII=inpt.nextInt();
        //char charASCII=(char)numASCII;
        System.out.println("The corresponding ASCII character is "+(char)numASCII);
    }
    public static void Q2(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a character: ");
        String sChar=inpt.nextLine();
        char cChar=sChar.charAt(0);
        System.out.println("The corresponding Unicode code is "+(int)cChar);
    }
    public static void Q3(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a number between 0 and 15: ");
        int num10=inpt.nextInt();
        if (num10<0 || num10>15){
            System.out.println("Invalid input");
        }
        else{
            switch(num10){
            case 0: System.out.println("The hex value is 0");
                break;
            case 1: System.out.println("The hex value is 1");
                break;
            case 2: System.out.println("The hex value is 2");
                break;
            case 3: System.out.println("The hex value is 3");
                break;
            case 4: System.out.println("The hex value is 4");
                break;
            case 5: System.out.println("The hex value is 5");
                break;
            case 6: System.out.println("The hex value is 6");
                break;
            case 7: System.out.println("The hex value is 7");
                break;
            case 8: System.out.println("The hex value is 8");
                break;
            case 9: System.out.println("The hex value is 9");
                break;
            case 10: System.out.println("The hex value is A");
                break;
            case 11: System.out.println("The hex value is B");
                break;
            case 12: System.out.println("The hex value is C");
                break;
            case 13: System.out.println("The hex value is D");
                break;
            case 14: System.out.println("The hex value is E");
                break;
            case 15: System.out.println("The hex value is F");
                break;
            }
        }
    }
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a hex digit: ");
        char sChar=inpt.nextLine().charAt(0);
        int numChar=(int)sChar;
        switch (numChar){
            case 48: System.out.println("The binary value is 0000");
                break;
            case 49: System.out.println("The binary value is 0001");
                break;
            case 50: System.out.println("The binary value is 0010");
                break;
            case 51: System.out.println("The binary value is 0011");
                break;
            case 52: System.out.println("The binary value is 0100");
                break;
            case 53: System.out.println("The binary value is 0101");
                break;
            case 54: System.out.println("The binary value is 0110");
                break;
            case 55: System.out.println("The binary value is 0111");
                break;
            case 56: System.out.println("The binary value is 1000");
                break;
            case 57: System.out.println("The binary value is 1001");
                break;
            case 65:System.out.println("The binary value is 1010");
                break;
            case 66:System.out.println("The binary value is 1011");
                break;
            case 67:System.out.println("The binary value is 1100");
                break;
            case 68:System.out.println("The binary value is 1101");
                break;
            case 69:System.out.println("The binary value is 1110");
                break;    
            case 70:System.out.println("The binary value is 1111");
                break;   
            default:System.out.println(sChar+" is an invalid input");
                break;               
            
        }
    }
    public static void Q5(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a letter: ");
        char ch=inpt.nextLine().charAt(0);
        
        if(Character.isLetter(ch)){
            char capLetterChar=Character.toUpperCase(ch);
            //int numChar=(int)capLetterChar;
            if(capLetterChar=='A'||capLetterChar=='E' || capLetterChar=='I' || capLetterChar=='O' || capLetterChar=='U'){
                System.out.println(ch + " is a voyelle.");
            }/*if(numChar==65||numChar==69 || numChar==73 || numChar==79 || numChar==85){
                System.out.println(ch + " is a voyelle.");
            }*/
            else{
                System.out.println(ch + " is a consonant.");
            }    
        }
        else{
            System.out.println(ch+" is an invalid input.");
        }
        
    }
    public static void Q6(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a letter: ");
        char ch=inpt.nextLine().charAt(0);
        
        if(Character.isLetter(ch)){
            char capLetter=Character.toUpperCase(ch);
            switch(capLetter){
                case 'A': case'B': case'C':System.out.println("The coresponding number is 2"); break;
                case 'D': case'E': case'F':System.out.println("The coresponding number is 3"); break;         
                case 'G': case'H': case'I':System.out.println("The coresponding number is 4"); break;
                case 'J': case'K': case'L':System.out.println("The coresponding number is 5"); break;
                case 'M': case'N': case'O':System.out.println("The coresponding number is 6"); break;
                case 'P': case'Q': case'R':case 'S':System.out.println("The coresponding number is 7");break;
                case 'T': case'U': case'V':System.out.println("The coresponding number is 8"); break;
                case 'X': case'Y': case'Z':System.out.println("The coresponding number is 9"); break;
            }
        }
        else{
            System.out.println(ch+" is an invalid input.");
        }
    }
    public static void Q7(){
        int letterNum=(int)(Math.random()*26)+65;
        System.out.println((char)letterNum+" is a random uppercase letter.");
    }
    
}
