/**
 * Noah Pouliot 2332606
 */
public class Month2Demo {
    public static void main(String[] args) {
        try{
            Month2 test1=new Month2();
            test1.setMonthNumber(11);
            System.out.println(test1.getMonthNumber()+"\n"+test1.getMonthName());
        } catch (Exception e) {
            System.out.println(e);
        }
        try{
            Month1 test2=new Month1(13);
        } catch (Exception e) {
            System.out.println(e);
        }
        try{
            Month1 test3=new Month1("Janary");

        } catch (Exception e) {
            System.out.println(e);
        }
        try{
            Month2 test1=new Month2(1);
            Month2 test3=new Month2(5);
            System.out.println(test3.equals(test1));
            System.out.println(test3.greaterThan(test1));
            System.out.println(test3.lessThan(test1));
        } catch (Exception e) {
            System.out.println(e);
        }







    }
}
