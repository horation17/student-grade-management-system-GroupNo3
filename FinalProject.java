package finalproject;
import java.util.Scanner;



public class FinalProject {
	

	public static void main(String[] args) {
		
		
		Scanner scanner = new Scanner(System.in);                                     //scanner variable will be fort he user's input.
		
		String[] studentNames = new String[50];                                       // cerate an array of Student names
		int[] studentGrades = new int[50];											  // create an array fo student grades
		int studentCount = 0;                                                         //this keeps count of student so we can calc the average later
		
	
		int choice = 0;                                                               //this stores the users menu choice
		
		while(choice != 6) {	                                                      // THIS IS THE PART OF THE PROGRAM THAT LOOPS THRU THE MENU FOR THE USER TO CALL AND USE THE METHODS
		System.out.println(" "); 
		System.out.println("Welcome to the Student Grade Management System");
		System.out.println("1. Add a Student and a Grade");
		System.out.println("2. Display all students and grades.");
		System.out.println("3. Find a student grade.");
		System.out.println("4. Calculate the class average.");
		System.out.println("5. Find the highest and lowest grades.");
		System.out.println("6. Exit");
		System.out.println("ENTER YOUR CHOICE");
	
		int userInput = scanner.nextInt();                                            // this parts records the user's menu choice
		choice = userInput;
		
		
		if (choice < 0 || choice > 6) {                                               // this is validation or checking the users menu choice
			System.out.println("That's not a valid input!!! Try again!!!");
			choice = 0;
			System.out.println(" ");
		}
		
		
		switch(choice) {                                                                      // depending on the users input, this send the user to the method they selected. go to the bottom of the code to find your method
		case 1:
			studentCount = addStudent(studentNames, studentGrades, studentCount);
			break;
		case 2: 
			displayAllStudents(studentNames, studentGrades, studentCount);
			break;
		case 3:
			findStudentGrade(studentNames,studentGrades,studentCount);
			break;
		case 4:
			calculateClassAverage(studentGrades, studentCount);
			break;
		case 5:
			findHighestAndLowestGrades(studentNames, studentGrades,studentCount);
			break;
		case 6:
			System.out.println("Exiting the System! Goodbye : ) " );
			break;
		}
	
		}
	
		
	}                 // ------------------- MAIN ENDS HERE ----------  , what follows after are the methods.
	
	
	
	//METHOD 1  -- adding a student
	public static int addStudent(String[] names, int[] grades, int count) {
		
		if(count >= names.length) {
			System.out.println("Sorry this calss is full!!. Can't add any m ore students here.  ");
			return count;
		}
		
		// this is the scanner setup to receive a name and a grade. 
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter a new student name.");
		String name = scanner.nextLine();
		
		System.out.println("Enter the students grade. Must be from 0 - 100");
		int grade = scanner.nextInt();
		
		//this provides grade validation, ensuring the user enters a valid number
		while(grade < 0 || grade > 100) 
		{
			System.out.println("Invalid grade! Please enter a grade between 0-100.");
			grade = scanner.nextInt(); // stores the grade in the grade variable
		}
		
		// whatever the count is on, this then puts the name and the grade in their respective arrays at that count number.
		names[count] = name;
		grades[count] = grade;
		count ++;
		
		// after count is incremented it returns the number back to main, and sets the student count number to its correct number. 
		return count;
		
	}
	
	
	
	
	
	
	
	//METHOD 2  -- displayAllStudents
	public static void displayAllStudents(String[] names, int[] grades, int count) {

		// Check if there are any students
		if (count == 0) {
			System.out.println("No student records found.");
			return;
		}

		System.out.println("List of Students and Grades:");

		// Display each student and grade
		for (int i = 0; i < count; i++) {
			System.out.println(names[i] + " - " + grades[i]);
		}
	}	
	
	
	//METHOD 3 -- find a student grade
	// have the user enter a name, store that name as a variable
	// loop thru the student names and see if the names == the user inputs
	// if it does then print the student grade and n ame
	public static void findStudentGrade(String[] names, int[] grades, int count) {

		// check if there are any students
		if (count == 0) {
			System.out.println("No student records found.");
			return;
		}

		// user inputs name, store as variable
		Scanner input = new Scanner(System.in);
		System.out.print("Enter student name: ");
		String searchName = input.nextLine().trim();

		// use for loop and .equalsIgnoreCase() to compare student names to user input
		boolean found = false;
		for (int i = 0; i < count; i++) {
			if (names[i].equalsIgnoreCase(searchName)) {

				// print student name and grade 
				System.out.println(names[i] + "'s Grade: " + grades[i]);
				found = true;
				break;
			}
		}

		// if no names are found, print "Student not found."
		if (!found) {
			System.out.println("Student not found.");
		}
	}
	
	
	//Method 4 -- calculate the class average 
	public static void calculateClassAverage(int[] grades, int count) {

		// Check if there are any students
		if (count == 0) {
			System.out.println("No student records found.");
			return;
		}

		int total = 0;

		// Add all student grades
		for (int i = 0; i < count; i++) {
			total += grades[i];
		}

		// Calculate average using decimal division
		double average = (double) total / count;

		System.out.println("Class Average: " + average);
	}
	


	//Method 5 -- find the highest and lowest grades
	public static void findHighestAndLowestGrades(String[] names, int[] grades, int count) {

		// Check if there are any students
		if (count == 0) {
			System.out.println("No student records found.");
			return;
		}

		int highestGrade = grades[0];
		String highestName = names[0];

		int lowestGrade = grades[0];
		String lowestName = names[0];

		// Loop through remaining students to find highest and lowest grades
		for (int i = 1; i < count; i++) {
			if (grades[i] > highestGrade) {
				highestGrade = grades[i];
				highestName = names[i];
			}
			if (grades[i] < lowestGrade) {
				lowestGrade = grades[i];
				lowestName = names[i];
			}
		}

		System.out.println("Highest Grade: " + highestName + " - " + highestGrade);
		System.out.println("Lowest Grade: " + lowestName + " - " + lowestGrade);
	}
	
	

}
