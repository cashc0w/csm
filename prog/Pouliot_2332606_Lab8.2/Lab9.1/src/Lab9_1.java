/*Noah Pouliot, 2332606, Lab9.1
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner; 
import java.util.Arrays;
public class Lab9_1 {

    public static void main(String[] args) {
        Q1();
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter the number of values: ");
        int size=inpt.nextInt();
        int[] list=new int[size];
        System.out.print("Enter the values: ");
        for (int i=0;i<list.length;i++){
            list[i]=inpt.nextInt();
        }
        if(isConsecutiveFour(list)){
            System.out.println("The list has consecutive fours.");
        }
        else{
            System.out.println("The list has no consecutive fours");
        }
    }
    public static boolean isConsecutiveFour(int[] values){
        boolean consecutiveFours=false;
        for(int i=0; i<=values.length-4; i++){
            if (values[i]==values[i+1]&&values[i]==values[i+2]&&values[i]==values[i+3]){
                consecutiveFours= true;
                break;
            }
            else{
                consecutiveFours= false;
            }
        }
        return consecutiveFours;
    }
    public static void Q2() {
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter list1 length and contents: ");
        int[] list1=new int[inpt.nextInt()];
        for (int i=0;i<list1.length;i++){
            list1[i]=inpt.nextInt();
        }
        Arrays.sort(list1);
        System.out.print("Enter list2 length and contents: ");
        int[] list2=new int[inpt.nextInt()];
        for (int i=0;i<list2.length;i++){
            list2[i]=inpt.nextInt();
        }
        Arrays.sort(list2);
        
        int[] merged=merge(list1, list2);
        System.out.print("list1 is");
        for(int value:list1){
            System.out.printf(" %d", value);
        }
        System.out.print("\nlist2 is");
        for(int value:list2){
            System.out.printf(" %d", value);
        }
        System.out.print("\nThe merged list is");
        for(int value:merged){
            System.out.printf(" %d", value);
        }
    }
    public static int[] merge(int[] list1, int[]list2){
        int[] merged=new int[list1.length+list2.length];
        int index1=0, index2=0;
        
        for(int i=0; i<merged.length;i++){
            //Check if an array has been fully copied
            if(index1>list1.length-1){
                merged[i]=list2[index2++];
            }
            else if(index2>list2.length-1){
                merged[i]=list1[index1++];
            }//If not compare the value of the 2 lists
            else if(list1[index1]<list2[index2]){
                merged[i]=list1[index1++];
            }
            else{
                merged[i]=list2[index2++];
            }
        }
        return merged;
    }
    public static void Q3() {
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a string: ");
        String userString=inpt.nextLine();
        System.out.println("The sorted string "+sort(userString.trim()));
    }
    public static String sort(String s){
        char[] string=new char[s.length()];
        for(int i=0; i<s.length();i++){
            string[i]=s.charAt(i);
        }
        Arrays.sort(string);
        String sorted="";
        for(char letter:string){
            sorted+=Character.toString(letter);
        }
        return sorted;
    }
    public static void Q4(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter a number of inputs: ");
        int numAmmount=inpt.nextInt();
        int[] numbers=new int[numAmmount];
        System.out.print("Enter a your desired integers: ");
        for (int i=0;i<numbers.length;i++){
            numbers[i]=inpt.nextInt();
        }
        System.out.println("Your list is: ");
        for(int value:numbers){
            System.out.printf("%d ", value);
        }
        //1
        System.out.print("\n1) ");
        double sum=0;
        for(int value:numbers){
            sum+=value;
        }
        System.out.println("Sum: "+sum);
        //2
        double average=sum/(numbers.length);
        System.out.println("2) Average: "+average);
        
        //3
        System.out.print("3) Max: ");
        int max=numbers[0];
        for(int value:numbers){
            if(max<value){
                max=value;
            }
        }
        System.out.println(max);
        //4
        System.out.print("4) Min: ");
        int min=numbers[0];
        for(int value:numbers){
            if(min>value){
                min=value;
            }
        }
        System.out.println(min);
    }
    public static void Q5(){
        Scanner inpt=new Scanner(System.in);
        double[][] matrix=new double[3][4];
        System.out.println("Enter a 3-by-4 matrix row by row: ");
        for(int i=0;i<3;i++){
            for(int i2=0;i2<4;i2++){
                matrix[i][i2]=inpt.nextDouble();
            }
        }
        for(int i=0;i<4;i++){
            System.out.println("Sum of the elements at column "+i+" is "+sumColumn(matrix, i));
        }
    }
    public static double sumColumn(double[][]m, int columnIndex){
        double sum=0;
        for(int i=0;i<3;i++){
            sum+=m[i][columnIndex];
        }
        return sum;
    }
}
