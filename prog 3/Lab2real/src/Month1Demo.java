/**
 * Noah Pouliot 2332606
 */
public class Month1Demo {
    public static void main(String[] args) {
        Month1 test1=new Month1();
        test1.setMonthNumber(11);
        System.out.println(test1.getMonthNumber()+"\n"+test1.getMonthName());
        Month1 test2=new Month1(13);
        System.out.println(test2.getMonthNumber()+"\n"+ test2.getMonthName());
        Month1 test3=new Month1("Janary");
        test3.setMonthNumber(1);
        System.out.println(test3.equals(test1));
        System.out.println(test3.greaterThan(test1));
        System.out.println(test3.lessThan(test1));
    }
}