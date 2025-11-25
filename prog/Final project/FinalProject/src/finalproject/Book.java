
package finalproject;

public class Book {
    private String title;
    private String author;
    private int year;
    private int[] saleNumber;
    
    Book(String givenTitle, String givenAuthor, int givenYear){
        title=givenTitle; author=givenAuthor; year=givenYear;
        saleNumber= new int[6];
    }
    Book(String givenTitle, String givenAuthor, int givenYear, int[] booksSold){
        title=givenTitle; author=givenAuthor; year=givenYear;
        int month=0; saleNumber= new int[6];
        for(int booksSoldPerMonth:booksSold){
            saleNumber[month++]=booksSoldPerMonth;
        }
    }
    
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public int getYear(){
        return year;
    }
    public int[] getSaleNumber(){
        return saleNumber;
    }
    public int getSaleNumber(int monthNumber){//January is 0
        return saleNumber[monthNumber];
    }
    
    public void setTitle(String givenTitle){
        title=givenTitle;
    }
    public void setAuthor(String givenAuthor){
        author=givenAuthor;
    }
    public void setYear(int givenYear){
        year=givenYear;
    }
    public void setSaleNumber(int[] booksSold){
        int month=0;
        for(int booksSoldPerMonth:booksSold){
            saleNumber[month++]=booksSoldPerMonth;
        }
    }
    public void setSaleNumber(int monthNumber, int booksSoldThisMonth){//January is 0
        saleNumber[monthNumber]=booksSoldThisMonth;
    }
    
    public int getTotal(){
        int sum=0;
        for(int booksSoldInMonth:saleNumber){
            sum+=booksSoldInMonth;
        }
        return sum;
    }
}
