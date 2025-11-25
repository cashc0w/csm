
import java.util.Scanner;
import java.util.Arrays;

public class Lab9_2 {

    
    public static void main(String[] args) {
        /*qLab21();System.out.println();
        qLab22();System.out.println();
        qLab31();System.out.println();
        qLab32();System.out.println();
        qLab41();System.out.println();
        qLab42();System.out.println();
        qLab51();System.out.println();
        */qLab42();System.out.println();
        //qLab61();System.out.println();
        //qLab62();System.out.println();
    }
    public static void qLab21(){//q4
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a 3 digit number: ");
        int num=inpt.nextInt();
        int[] number=new int[3];
        for(int i=0;i<3;i++){
            number[i]=(num/(int)Math.pow(10, i))%10;
        }
        
        System.out.println("The multiplication of every digit in your number is " +(number[0]*number[1]*number[2]));
    
    }
    public static void qLab22(){//q2
        int[]base={1,2, 3,4, 5};
        int[] pow={2,3, 4, 5, 6};//Creating 5 varibles that will be exponents to their correspondig a variable
        System.out.println("a    b    pow(a, b)");
        for(int i=0;i<5;i++){
            System.out.println(base[i]+"    "+ pow[i]+"    "+Math.pow(base[i], pow[i]));
        }
    }
    public static void qLab31(){//4
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter 3 integers: ");
        int[] num=new int[3];
        for(int i=0;i<3;i++){
            num[i]=inpt.nextInt();
        }
        System.out.print("Your numbers in order: ");
        Arrays.sort(num);
        for(int value:num){
            System.out.print(value+" ");
        }
          
    }
    public static void qLab32(){//q2
        Scanner inpt=new Scanner(System.in);
        System.out.print("\nEnter a 3 digit integer: ");
        int num=inpt.nextInt();
        int[] number=new int[3];
        for(int i=0;i<3;i++){
            number[i]=(num/(int)Math.pow(10, i))%10;
        }
        if (number[0]==number[2]){
            System.out.println("Your number is a palindrome number.");
        }
        else {
            System.out.println("Your number is not a palindrome number.");
                }
    }
    public static void qLab41(){//q3
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a number between 0 and 15: ");
        int num=inpt.nextInt();
        if (num<0 || num>15){
            System.out.println("Invalid input");
        }
        char[] hexValues={'0','1','2','3', '4', '5', '6' ,'7','8','9','A', 'B','C','D','E','F'};
        if (num<0 || num>15){
            System.out.println("Invalid input");
        }
        else{
            System.out.println("The corresponding hex value: "+hexValues[num]);
        }
    }
    public static void qLab42(){//q3
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter your first name and last name(two words): ");
        String fullName=inpt.nextLine().trim();
        char [] string=new char[fullName.length()];
        int i;
        for(i=0; i<string.length;i++){
            string[i]=fullName.charAt(i);
        }
        System.out.print("Your first name is (first word): ");
        i=0;
        while(string[i]!=' '){
            System.out.print(string[i++]);
        }
        System.out.print("\nYour last name is (second word):");
        while(i<string.length){
            System.out.print(string[i++]);
        }System.out.println();
    }
    public static void qLab51(){//q5
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter the number of lines: ");
        int numLine=inpt.nextInt();
        int[][] pyramid= new int[numLine][numLine*2-1];
        int num=numLine;
        for(int i=numLine-1;i>=0;i--){
            int print=num--, i2;
            for( i2=0; i2<=numLine;i2++){
                if(i+1-numLine+i2<0){
                    pyramid[i][i2]=0;
                }
                else{
                    pyramid[i][i2]=print--;
                }
            }
            for(int i3=0; i3<i; i3++){
                pyramid[i][i2+i3-1]=i3+2;
            }
        }
        
        for(int i=0;i<numLine;i++){//print pyramid matrix
            for(int value:pyramid[i]){
                if (value==0){
                    System.out.print("  ");
                }
                else{
                    System.out.print(value+" ");
                }
            }System.out.println();
        }
    }
    public static void qLab52(){//q5
        int[][] pyramide=
        {{1, 2, 3, 4, 5, 6},
         {0, 1, 2, 3, 4, 5},
         {0, 0, 1, 2, 3, 4},
         {0, 0, 0, 1, 2, 3},
         {0, 0, 0, 0, 1, 2},
         {0, 0, 0, 0, 0, 1}};
        for(int i=0; i<pyramide.length;i++){
            for(int value:pyramide[i]){
                if (value==0){
                    System.out.print("  ");
                }
                else{
                    System.out.print(value+" ");
                }
            }System.out.println();
        }
    
    }
    public static void qLab61(){//q5
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s=inpt.nextLine();
        char[]letters=new char[s.trim().length()];
        for(int i=letters.length-1;i>=0;i--){
            letters[letters.length-1-i]=s.charAt(i);            
        }
        for(char letter:letters){
            System.out.print(letter);
        }
        
    }
    public static void qLab62(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num=inpt.nextInt(), digit=10, digitCount=1;
        
        while((num/digit)>0){
            digit*=10; digitCount++;
        }
        System.out.print("Your number in reverse is "); 
        reversed(num, digitCount); System.out.println();
        
    }
    public static void reversed(int num, int length){
        int[] original=new int[length];
        int i;
        for(i=0; i<length; i++){//Store in original order
            original[i]=(num/(int)Math.pow(10, i))%10;
        }
        for(i=0; i<length; i++){//print reversed array
            System.out.printf("%d", original[i]);
        }
    }        
}
