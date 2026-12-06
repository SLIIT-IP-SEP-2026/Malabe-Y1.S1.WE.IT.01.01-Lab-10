import java.util.Scanner;
public class IT26102742Lab10Q1{
	public static void main(String[] args){
		int mark;
		Scanner input = new Scanner(System.in);
		System.out.print("\nEnter the mark (0 - 100):  ");
		mark = input.nextInt();
		assert (mark>=0 && mark<=100):"Inavalid Mark";
		System.out.println("\nMark is Validated.");
		assert calculateGrade(25)=='F':"Incorrect Grade Assigned";
		assert calculateGrade(45)=='D':"Incorrect Grade Assigned";
		assert calculateGrade(55)=='C':"Incorrect Grade Assigned";
		assert calculateGrade(65)=='B':"Incorrect Grade Assigned";
		assert calculateGrade(90)=='A':"Incorrect Grade Assigned";
		System.out.println("The Grade for the Entered Mark is : "+calculateGrade(mark));
		
	}
	public static char calculateGrade(int mark){
		if (mark>=75){
			return 'A';
		}
		else if (mark<75 && mark>=60){
			return 'B';
		}
		else if(mark<60 && mark>=50){
			return 'C';
		}
		else if (mark<50 && mark>=40){
			return 'D';
		}
		else {
			return 'F';
		}
	}
}