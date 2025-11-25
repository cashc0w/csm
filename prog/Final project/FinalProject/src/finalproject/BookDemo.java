
package finalproject;
import java.util.Scanner;
public class BookDemo {
    
    public static void main(String[] args) {
        Scanner inpt=new Scanner(System.in);
        Book[] bookArray=new Book[7];
                
        String title;
        String author;
        int year;
        int[] booksSold=new int[6];
        
        //Getting books info from user with first constructor
        for(int i=0; i<4;i++){//For 4 books
            System.out.println("Enter title of book "+(i+1));
            title=inpt.nextLine(); 
            System.out.println("Enter author of book "+(i+1));
            author=inpt.nextLine();
            System.out.println("Enter year of book "+(i+1));
            year=inpt.nextInt();
            bookArray[i]=new Book(title, author, year);
            System.out.println("Enter how many sales of this book were made every month (6 months), separed by spaces: ");
            
            for(int i2=0; i2<6; i2++){
                booksSold[i2]=inpt.nextInt();
            }
            bookArray[i].setSaleNumber(booksSold);
            
            inpt.nextLine();
        }
        //Getting books info from user with second constructor
        for(int i=4; i<7;i++){//For 3 books, starts at the 5th book
            System.out.println("Enter title of book "+(i+1));
            title=inpt.nextLine(); 
            System.out.println("Enter author of book "+(i+1));
            author=inpt.nextLine();
            System.out.println("Enter year of book "+(i+1));
            year=inpt.nextInt();
            
            System.out.println("Enter how many sales of this book were made every month (6 months), separed by spaces: ");
            for(int i2=0; i2<6; i2++){
                booksSold[i2]=inpt.nextInt();
            }
            bookArray[i]=new Book(title, author, year, booksSold);
            inpt.nextLine();
        }
        //Using the individual set month number
        System.out.println("Do you have any modifications to bring to sale numbers? (0 no, 1 yes)");
        if(inpt.nextInt()==1){
            changingSales(bookArray);
        }
        //Sorting the books by sales
        int bookWithMostTotalSales;
        for(int i=0; i<bookArray.length; i++){
            bookWithMostTotalSales=bookArray[i].getTotal();
            for(int i2=(i+1); i2<bookArray.length; i2++){
                if(bookWithMostTotalSales<bookArray[i2].getTotal()){
                    bookWithMostTotalSales=bookArray[i2].getTotal();
                    Book bookChangerMemory=bookArray[i2];
                    bookArray[i2]=bookArray[i];
                    bookArray[i]=bookChangerMemory;
                }
            }
        }
        
        System.out.println("The books classed by total sale numbers in decreasing order are: ");
        int rank=1;
        for(Book book:bookArray){
            System.out.printf((rank++)+". Title: %s Author: %s Year: %d Total sales: %d\n", 
                book.getTitle(),book.getAuthor(),
                book.getYear(), book.getTotal() );
        }
    }
    
    public static void changingSales(Book[] bookArray){
        Scanner inpt=new Scanner(System.in);
        int bookNumber;
        for(;;){
            System.out.println("In which book do you want to change the sale numbers?(1-7)");
            bookNumber=inpt.nextInt()-1;
            if(bookNumber<0 ^ bookNumber>6){
                System.out.println("Invalid input");
            }
            else{
                break;
            }
        }
        
        int monthNumber;
        for(;;){
            System.out.println("Which month do you want to change?(1-6)");
            monthNumber=inpt.nextInt()-1;
            if(monthNumber<0 ^ monthNumber>5){
                System.out.println("Invalid input");
            }
            else{
                break;
            }
        }
        System.out.print("Enter the desired ammount of sales for this month: ");
        bookArray[bookNumber].setSaleNumber(monthNumber, inpt.nextInt());
    }
    
}