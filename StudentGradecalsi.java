package task2;

import java.util.Scanner;

public class StudentGradecalsi {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter number of subjects:");
		int subjects=sc.nextInt();
		
		int[]marks=new int[subjects];
		int totalMarks=0;
		for (int i = 0; i < subjects; i++) {
			System.out.println("enter marks for subjects"+(i+1)+"(out of 100)");
			
			marks[i]=sc.nextInt();
			
			if (marks[i]<0 || marks[i]>100) {
				System.out.println("invalid marks1 Enter 0 to 100");
				i--;
				continue;
				
			}
			totalMarks=totalMarks+marks[i];
			
		}
		double average=(double)totalMarks/subjects;
		char grade;
		if (average>=90) {
			grade='A';
		}
		else if (average>=75) {
			grade='B';
		}
		else if (average>=50) {
			grade='C';
		}
		else if (average>=40) {
			grade='D';
		}
		else {
			grade='F';
		}
		System.out.println("\n\nResults-----");
		 System.out.println("Total marks:"+totalMarks+"/"+(subjects*100));
		 System.out.printf("Average percentage:%.2f%%\n",average);
		 
		 System.out.println("Grade:"+grade);
		 
		 sc.close();
	}

}
