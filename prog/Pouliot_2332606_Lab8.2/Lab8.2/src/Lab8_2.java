/*Noah Pouliot, 2332606, Lab8.2
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;

public class Lab8_2 {
    public static void main(String[] args) {
        Q5();
    }
    public static void Q1() {
       int numOfProhibed=(int)(Math.random()*10)+1;
       int[] prohibed=new int[numOfProhibed];
       for (int i=0; i<prohibed.length; i++){
           prohibed[i]=(int)(Math.random()*55);
       }
       System.out.print("Prohibed numbers: ");
       for(int value:prohibed){
           System.out.printf("%d ",value);
       }
       System.out.println("\nRandomly generated number: "+ getRandom(prohibed));
    }
    public static int getRandom(int...prohibed){
        int num, bad=0;
        for(;;){
            num=(int)(Math.random()*55)+1;
            for(int value:prohibed){
                if(value==num){
                    ++bad;
                }
            }
            if(bad==0){
                break;
            }
        }
        return num;
    }
    public static void Q2() {
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a number of inputs: ");
        int numAmmount=inpt.nextInt();
        int[] numbers=new int[numAmmount];
        System.out.print("Enter a your desired integers: ");
        for (int i=0;i<numbers.length;i++){
            numbers[i]=inpt.nextInt();
        }
        System.out.println("The GCD of these numbers is "+gcd(numbers));
        
    }
    public static int gcd(int... numbers){
        int i, min=numbers[0];
        //find minimum value
        for( i=1; i<numbers.length; i++){
            if(min>numbers[i]){
                min=numbers[i];
            }
        }
        //find gcd starting from the minimum
        for(;;){
            int bad=0;
            //test gcd on all values
            for(i=0; i<numbers.length; i++){
                if(numbers[i]%min!=0){
                    bad++;
                }
            }
            if(bad==0){
                break;
            }min--;
        }
        return min;
    }
    public static void Q3() {
        Scanner inpt=new Scanner(System.in);
        int[] numbers=new int[10];
        System.out.print("Enter 10 integers: ");
        for (int i=0;i<numbers.length;i++){
            numbers[i]=inpt.nextInt();
        }
        System.out.print("Distinct numbers are: ");
        int[] distinctNum=eliminateDuplicates(numbers);
        for(int value:distinctNum){
            System.out.printf("%d ", value);
        }
        
    }
    public static int[] eliminateDuplicates(int[] list){
        int[] eliminatedList=new int[list.length];
        short index=0;
        for(int value:list){
            short bad=0;
            for(int i=0;i<eliminatedList.length;i++){
                if(eliminatedList[i]==value){
                    bad++;
                }
            }
            if (bad==0){
                eliminatedList[index++]=value;
            } 
        }
        //Delete un-used elements in the array 
        int[] trunkedEliminatedList=new int[index];
        System.arraycopy(eliminatedList, 0, trunkedEliminatedList, 0, index);
        return trunkedEliminatedList;
    }
    public static void Q4() {
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter list1 length and contents: ");
        int[] list1=new int[inpt.nextInt()];
        for (int i=0;i<list1.length;i++){
            list1[i]=inpt.nextInt();
        }
        System.out.print("Enter list2 length and contents: ");
        int[] list2=new int[inpt.nextInt()];
        for (int i=0;i<list2.length;i++){
            list2[i]=inpt.nextInt();
        }
        if(equals(list1, list2)){
            System.out.println("The 2 lists are strictly identical");
        }
        else{
            System.out.println("The 2 lists are not strictly identical");
        }
    }
    public static boolean equals(int[]list1, int[]list2){
        int index=0, good=0;
        if(list1.length==list2.length){
            for(int value:list1){
                if (value==list2[index++])
                    good++;
            }
            if(good==list1.length){
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }
    public static void Q5() {
        //create deck of card
        int[] deck=new int[52];
        int cardNum, cardSort, index=0, sum=0, pickTo24=0;
        for (cardNum=1; cardNum<=13; cardNum++){
            for(cardSort=0;cardSort<4;cardSort++){
                deck[index++]=cardNum;
            }
        }
        /*for (int value:deck){
            System.out.printf("%d ",value);
        }*/
        System.out.println("You randomly picked a: ");
        for(int pick=1;pick<=4;pick++){//Pick random
            index=(int)(Math.random()*deck.length);
            switch(deck[index]){//Show random picks
                case 1: System.out.printf("%s ", "Ace");
                    break;
                case 11: System.out.printf("%s ", "Jack");
                    break;
                case 12: System.out.printf("%s ", "Queen");
                    break;
                case 13: System.out.printf("%s ", "King");
                    break;
                default: System.out.printf("%d ", deck[index]);
                    break;
            }
            sum+=deck[index];
            if (sum>=24 && pickTo24==0){//Store when 24 is reached
                pickTo24=pick;
            }
        }
        System.out.println("\nThe sum is: "+sum);
        if(pickTo24>=1){
            System.out.println("You reached sum 24 in "+pickTo24);
        }
        else{
            System.out.println("You did not reach sum 24");
        }
    }
}


