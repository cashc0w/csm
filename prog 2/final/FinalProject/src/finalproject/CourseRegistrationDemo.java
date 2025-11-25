
package finalproject;

import java.io.*;
import java.util.*;

/**
 *
 * @author Noah
 */
public class CourseRegistrationDemo {

    public static void main(String[] args) {
        LinkedList<Course> courseList = new LinkedList<Course>();
        CourseRegistrationInfo.readList("course.txt", courseList);
        
        int count=1;
        System.out.println("Before sorting:");
        for (Course course : courseList) 
            System.out.println(count++ +". "+course.toString());

        boolean swapping = true;
        while (swapping) {
            swapping = false;
            for (int i = 0; i < courseList.size() - 1; i++) {
                if (courseList.get(i).getCourseName().compareTo(courseList.get(i + 1).getCourseName()) > 0) {
                    Course t = courseList.get(i);
                    courseList.set(i, courseList.get(i + 1));
                    courseList.set(i + 1, t);
                    swapping = true;
                }
            }
        }
        
        count=1;
        System.out.println("\nAfter sorting:");
        for (Course course : courseList) 
            System.out.println(count++ +". "+course.toString());
    }
}

abstract class Person{
    private String name;
    private String familyName;
    
    Person(String name,String familyName){
        this.familyName=familyName;
        this.name=name;
    }
    
    // Getter 
    public String getName() {
        return name;
    }
    public String getFamilyName() {
        return familyName;
    }
    // Setter 
    public void setName(String name) {
        this.name = name;
    }
    public void setFamilyName(String familyName) {
        this.familyName = familyName;
    }
}
class Instructor extends Person{
    String officeNum;
    
    Instructor(String name,String familyName, String officeNum){
        super(name,familyName);
        this.officeNum=officeNum;
    }
    // Getter 
    public String getOfficeNum() {
        return officeNum;
    }
    
    // Setter 
    public void setOfficeNum(String officeNum) {
        this.officeNum = officeNum;
    }
    
    @Override
    public String toString(){
        return this.getName()+" "+this.getFamilyName()+" Office: "+officeNum;
    }
}
class TextBook {
    // Private data fields
    private String title;
    private String author;

    // Constructor
    public TextBook(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Accessor
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    // Mutator 
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }

    // toString method
    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author;
    }
}

class Course {
    private String courseName;
    private Instructor instructor;
    private TextBook textBook;

    // Constructor
    public Course(String courseName, Instructor instructor, TextBook textBook) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.textBook = textBook;
    }

    // Accessor method for courseName
    public String getCourseName() {
        return courseName;
    }
    public Instructor getInstructor() {
        return instructor;
    }
    public TextBook getTextBook() {
        return textBook;
    }
    
    // Mutator method for courseName
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
    public void setTextBook(TextBook textBook) {
        this.textBook = textBook;
    }

    // toString method
    @Override
    public String toString() {
        return "Course Name: " + courseName + "\nInstructor: " + instructor + "\nTextbook: " + textBook;
    }
}

class CourseRegistrationInfo {
    public static void readList(String fileName, LinkedList<Course> courseList) {
        try {
            Scanner scanner = new Scanner(new File(fileName));
            while (scanner.hasNextLine()) {
                String s = scanner.nextLine();
                
                String courseName=s.substring(0, s.indexOf(" "));
                
                s=s.substring(courseName.length()+1);
                String familyName=s.substring(0, s.indexOf(" "));
                s=s.substring(familyName.length()+1);
                String name=s.substring(0, s.indexOf(" "));
                String officeNum=s.substring(name.length()+1);
                
                
                Instructor instructor=new Instructor(name,familyName,officeNum);
                String textbookTitle = scanner.nextLine();
                String textbookAuthor = scanner.nextLine();
                
                
                // Create instances of Instructor and TextBook
                
                TextBook textbook = new TextBook(textbookTitle, textbookAuthor);
                
                // Create a Course object and add it to the courseList
                Course course = new Course(courseName, instructor, textbook);
                courseList.add(course);
            }
            scanner.close();
        } catch (IOException e) {
            System.err.println("File not found: " + fileName);
            e.printStackTrace();
        }
    }
}
