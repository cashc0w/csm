import java.util.Date;
import java.util.Scanner;
public class Lab3_1 {
    public static void main(String[] args) {
        Scanner inpt=new Scanner(System.in);
        
        GradingGroup[] pairs= new GradingGroup[2];
        for(int i=0;i<2;i++){
            System.out.println("Give information about grading group "+(i+1));
            Student[] student=new Student[2];
            for(int j=0;j<2;j++){
                System.out.print("Student "+(j+1)+"'s ID: ");int studentID=inpt.nextInt(); inpt.nextLine();
                System.out.print("Student "+(j+1)+"'s last name: ");String lastNm=inpt.nextLine();
                System.out.print("Student "+(j+1)+"'s first name: ");String firstNm =inpt.nextLine();
                System.out.print("Student "+(j+1)+"'s latest score recieved: ");int latestScore =inpt.nextInt();
                System.out.print("Student "+(j+1)+"'s latest score given: ");int scoreGiven =inpt.nextInt(); inpt.nextLine();
                System.out.print("Student "+(j+1)+"'s latest comment recieved: ");String latestComment =inpt.nextLine();
                System.out.print("Student "+(j+1)+"'s latest comment given: ");String commentRecieved =inpt.nextLine();
                
                student[j]=new Student(studentID, lastNm, firstNm, latestScore, scoreGiven, latestComment, commentRecieved);
            }
            System.out.print("Date of the evaluation(year month day): ");
            Date evalDate=new Date(inpt.nextInt(), inpt.nextInt(), inpt.nextInt());
            System.out.print("No of the lab being evaluated: ");int noOfLab=inpt.nextInt(); 
            if(i==0){
                pairs[i]=new GradingGroup();
                pairs[0].setStudent1(student[0]);
                pairs[0].setStudent2(student[1]);
                pairs[0].setEvaluationDate(evalDate);
                pairs[0].setEvaluationLabNo(noOfLab);
            }
            else{
                pairs[i]=new GradingGroup(student[0],student[1],evalDate,noOfLab);
            }
            System.out.println();System.out.println();
        }
        
        int i=1;
        for(GradingGroup groups:pairs){
            System.out.println();
            System.out.println("Group "+(i++));
            System.out.println(groups.toString());
        }
        
        //Compare
        for(int c=0;c<2;c++){
            if(pairs[c].getStudent1().getScoreSelfLatest()<pairs[c].getStudent2().getScoreSelfLatest()){
                Student t=pairs[c].getStudent1();
                pairs[c].setStudent1(pairs[c].getStudent2());
                pairs[c].setStudent2(t);
            }
        }
        Student best;
        if(pairs[0].getStudent1().getScoreSelfLatest()<pairs[1].getStudent1().getScoreSelfLatest()){
            best=pairs[1].getStudent1();
        }
        else{
            best=pairs[0].getStudent1();
        }
        System.out.println("The best student is "+best.getFirstName()+" "+ best.getLastName()+" with a latest score of "+ best.getScoreSelfLatest());  
            
    }
    
}
