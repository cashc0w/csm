/*Noah Pouliot, 2332606, Lab10.2
for MD Istiaque Shahriar, Introduction to programming class
*/
public class Lab10_2 {

    public static void main(String[] args) {
        Q1();
        System.out.println();
        Q2();System.out.println();
        Q3();System.out.println();
        Q4();System.out.println();
        Q5();
    }
    public static void Q1(){
        Rectangle rDefault=new Rectangle();
        Rectangle r1= new Rectangle(4, 40);
        Rectangle r2= new Rectangle(3.5, 35.9);
        
        System.out.println("Rectangle 1 has a width "+r1.width+", a height "+r1.height +", "
                + "\n\tan area "+r1.getArea()+" and a perimeter "+r1.getPerimeter());
        System.out.println("Rectangle 2 has a width "+r2.width+", a height "+r2.height +", "
                + "\n\tan area "+r2.getArea()+" and a perimeter "+r2.getPerimeter());
    }
    public static void Q2(){
        Stock s=new Stock("ORCL","Oracle Corporation", 34.5, 34.35);
        System.out.printf("The stock %s, ticket symbol %s, moved %.2f percent, from %.2f to %.2f.\n", 
                s.name, s.symbol,s.getChangePercent(),
                s.previousClosingPrice,s.currentPrice);
    }
    public static void Q3(){
        StopWatch sw=new StopWatch();
        int[] list=new int[100000];
        
        for(int i=0; i<list.length;i++){
            list[i]=(int)(Math.random()*100000.0);
        }
        int min;
        sw.start();
        for(int i=0; i<list.length;i++){
            min=list[i];
            for(int i2=i+1; i2<list.length;i2++){
                if(min>list[i2]){
                    int t=min;
                    min=list[i2];
                    list[i2]=t;
                }
            }
            list[i]=min;
        }sw.stop();
        System.out.println("\n100000 numbers were sorted in "+sw.getElapsedTime()+" milliseconds.");
        /*for(int i=0; i<list.length;i++){
            if(i%100==0){
                System.out.println();
            }
            System.out.print(list[i]+" ");
        }*/
    }
    public static void Q4(){
        Fan f1=new Fan();
        Fan f2= new Fan();
        
        f1.setColor("yellow");f1.setOn(true);
        f1.setRadius(10); f1.setSpeed(f1.FAST);
        System.out.println(f1.toString());
        
        f2.setColor("blue");f2.setOn(false);
        f2.setRadius(5); f2.setSpeed(f2.MEDIUM);
        System.out.println(f2.toString());
        
    }
    public static void Q5(){
        RegularPolygon p1=new RegularPolygon();
        RegularPolygon p2= new RegularPolygon(6,4);
        RegularPolygon p3= new RegularPolygon(10,4,5.6,7.8);
        
        System.out.println("Default polygon:\nArea: "+p1.getArea()+" Perimeter: "+p1.getPerimeter());
        System.out.println("Polygon 2:\nArea: "+p2.getArea()+" Perimeter: "+p2.getPerimeter());
        System.out.println("Polygon 3:\nArea: "+p3.getArea()+" Perimeter: "+p3.getPerimeter());
    }
}
