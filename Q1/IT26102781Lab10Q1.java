import java.util.Scanner;
public class IT26102781Lab10Q1{
    public static void main(String[] args){
        char grade='-';
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the mark (0-100):");
        int mark=input.nextInt();
        System.out.println();
        assert(mark>=0&&mark<=100):"Invalid Mark";
        if(mark>=0&&mark<=100){
            System.out.println("Mark is Validated");}
        if(mark>=75&&mark<=100){
            grade='A';
        }else if(mark>=60&&mark<=64){
            grade='B';
        }else if(mark>=50&&mark<=59){
            grade='C';
        }else if(mark>=40&&mark<=49){
            grade='D';
        }else if(mark>=0&&mark<=39){
            grade='F';
        }
        boolean isGradeCorrect =
                (mark>=75&&grade=='A') ||
                        (mark>=60&&mark<75&&grade=='B') ||
                        (mark>=50&&mark<60&&grade=='C') ||
                        (mark>=40&&mark<50&&grade=='D') ||
                        (mark< 40&&grade=='F');
        assert isGradeCorrect : "Incorrect Grade Assigned";
        System.out.print("The Grade for the Entered Mark is: "+grade);
    }
}