/*Noah Pouliot, 2332606, Lab11.2
for MD Istiaque Shahriar, Introduction to programming class
*/
import java.util.Scanner;
public class Lab11_2 {

    public static void main(String[] args) {
        Scanner inpt=new Scanner(System.in);
        System.out.println("Which question would you like? (1-4)");
        int q=inpt.nextInt();
        switch(q){
            case 1: Q1(); break;
            case 2: Q2(); break;
            case 3: Q3(); break;
            case 4: Q4(); break;
        }
    }
    public static void Q1(){
        Scanner inpt=new Scanner(System.in);
        System.out.print("Enter number of rows and columns in array: ");
        double[][] array=new double[inpt.nextInt()][inpt.nextInt()];
        System.out.println("Enter the array, row afeter row:");
        for(int i=0; i<array.length; i++){
            for (int i2=0; i2<array[i].length; i2++){
                array[i][i2]=inpt.nextDouble();
            }
        }
        
        Location info=locateLargest(array);
        System.out.printf("The largest element is %.2f, located at (%d, %d)",info.maxValue, info.row, info.column);
    }
    public static Location locateLargest(double[][] a){
        double max=a[0][0];
        int maxR=0, maxC=0;
        for(int i=0;i<a.length;i++){
            for(int i2=0; i2<a[i].length; i2++){
                if(a[i][i2]>max){
                    max=a[i][i2];
                    maxR=i; maxC=i2;
                }
            }
        }
        Location locationLargest=new Location(maxR, maxC, max);
        return locationLargest;
    }
    public static void Q2(){
        Scanner inpt=new Scanner(System.in);
        System.out.println("Enter a, b, c, d, e, f: ");
        LinearEquation equation=new LinearEquation(inpt.nextDouble(),inpt.nextDouble(),inpt.nextDouble(),
                inpt.nextDouble(),inpt.nextDouble(),inpt.nextDouble());
        if(equation.isSolvable()){
            System.out.println("x is "+equation.getX()+" and y is "+equation.getY());
        }
        else{
            System.out.println("The equation has no solution.");
        }
                
    }        
    public static void Q3(){
        Time t1=new Time();
        Time t2=new Time(555550000);
        Time t3=new Time(5, 23,55);
        
        System.out.printf("%d:%d:%d\n", t1.getH(), t1.getM(), t1.getS());
        System.out.printf("%d:%d:%d\n", t2.getH(), t2.getM(), t2.getS());
        System.out.printf("%d:%d:%d\n", t3.getH(), t3.getM(), t3.getS());
    }
    public static void Q4(){
        
    }
}
