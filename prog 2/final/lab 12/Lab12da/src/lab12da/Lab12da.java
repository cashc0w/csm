
package lab12da;

import java.io.*;
import java.util.*;

public class Lab12da {

    public static void main(String[] args) {
        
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
    int officeNum;
    Instructor(String name,String familyName, int officeNum){
        super(name,familyName);
        this.officeNum=officeNum;
    }
    // Getter 
    public int getOfficeNum() {
        return officeNum;
    }
    
    // Setter 
    public void setOfficeNum(int officeNum) {
        this.officeNum = officeNum;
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
