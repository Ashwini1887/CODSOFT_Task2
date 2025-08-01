import java.util.*;
public class StudentGrade_Calculator {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the total number of Subjects");
        int TotalNoSubjects=sc.nextInt();
        int Marks[]=new int[TotalNoSubjects];
        int TotalMarks=0;
        for(int i=0;i<TotalNoSubjects;i++){
            System.out.println("Enter the Marks out of 100");
            Marks[i]=sc.nextInt();
            while(Marks[i]<0||Marks[i]>100){
                System.out.println("Invalid Marks Please Enter Marks between 0 to 100 ");
                Marks[i]=sc.nextInt();
            } 
            TotalMarks=TotalMarks+Marks[i];  
        }
        char Grade;
        double AvgPercentage=((double)TotalMarks/(TotalNoSubjects*100))*100;
        if(AvgPercentage>=90){
            Grade='A';
        }else if(AvgPercentage>=80){
            Grade='B';
        }else if(AvgPercentage>=70){
            Grade='C';
        }else if(AvgPercentage>=60){
            Grade='D';
        }else if(AvgPercentage>=50){
            Grade='E';
        }else{
            Grade='F';
        }
        System.out.println("Student Result are-->");
        System.out.println("Total Marks is "+TotalMarks+" Out Of "+(TotalNoSubjects*100));
        System.out.println("Average Percentage is "+AvgPercentage);
        System.out.println("Grade:"+Grade);
    }
}
