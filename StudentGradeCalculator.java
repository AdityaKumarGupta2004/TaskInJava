import java.util.Scanner;
public class StudentGradeCalculator {
    public static String studentGrade(double percentage)
        {
            if(percentage>=90)
            {
                return "O";
            }
            else if(percentage>=80 && percentage<=89)
            {
              return "E";
            }
            else if(percentage>=70 && percentage<=79)
            {
                return "A";
            }
            else if(percentage>=60 && percentage<=69)
            {
                return "B";
            }
            else if(percentage>=50 && percentage<=59)
            {
                return "C";
            }
            else if(percentage>=40 && percentage<=49)
            {
                return "D";
            }
            else {
                return "F";
            }
        }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter total number of subject");
        int numSub=sc.nextInt();
        int[] marks=new int[numSub];
        int totalMarks=0;
        for(int i=0;i<numSub;i++)
        {
            System.out.println("Enter the marks of "+(i+1)+"st subject");
            marks[i]=sc.nextInt();
            totalMarks+=marks[i];
        
        }
        double averagePercetange=(totalMarks*100)/(numSub*100);
        System.out.println("Your total number of subject is:"+numSub);
        System.out.println("Your total Marks is:"+totalMarks);
        System.out.println("Your percentage is:"+averagePercetange+"%");
        String grade=studentGrade(averagePercetange);
        System.out.println("Your Grade is:"+grade);

        
    }
}