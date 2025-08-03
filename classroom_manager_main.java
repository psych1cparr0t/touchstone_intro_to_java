import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * ClassroomManager is the main driver class for the Classroom Management System.
 * Provides a menu-driven interface for managing students, assignments, and grades.
 * Includes comprehensive error handling and file output capabilities.
 */
public class ClassroomManager {
    
    /**
     * Main method - entry point for the Classroom Management System
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Scanner object to read user input
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== WELCOME TO CLASSROOM MANAGEMENT SYSTEM ===");
        
        // Get classroom name from user
        System.out.print("Enter classroom name: ");
        String className = input.nextLine();
        
        // Create new classroom object
        Classroom classroom = new Classroom(className);
        
        // Log file for saving reports
        File logFile = new File("classroom_report.txt");
        
        // Display sample demonstration
        System.out.println("\n=== SAMPLE DEMONSTRATION ===");
        System.out.println("Adding sample data to demonstrate system functionality...");
        
        // Add sample students
        classroom.addStudent("Alice Johnson");
        classroom.addStudent("Bob Smith");
        classroom.addStudent("Carol Davis");
        
        // Add sample assignments
        classroom.addAssignment("Quiz 1");
        classroom.addAssignment("Homework 1");
        
        // Add sample grades
        classroom.recordGrade("Alice Johnson", "Quiz 1", 85.0);
        classroom.recordGrade("Bob Smith", "Quiz 1", 92.0);
        classroom.recordGrade("Carol Davis", "Quiz 1", 78.0);
        classroom.recordGrade("Alice Johnson", "Homework 1", 90.0);
        classroom.recordGrade("Bob Smith", "Homework 1", 88.0);
        classroom.recordGrade("Carol Davis", "Homework 1", 95.0);
        
        System.out.println("\nSample data has been added. Here's the initial report:");
        classroom.generateStudentReport();
        
        // Main program loop
        boolean continueProgram = true;
        
        while(continueProgram) {
            // Display menu options to user
            System.out.println("\n=== " + className + " MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. Add Assignment");
            System.out.println("3. Record Grade");
            System.out.println("4. View Student Report");
            System.out.println("5. View Class Analytics");
            System.out.println("6. Display Students");
            System.out.println("7. Display Assignments");
            System.out.println("8. Save Report to File");
            System.out.println("9. Quit");
            
            // Get user choice with input validation
            int choice = 0;
            boolean validChoice = false;
            
            while(!validChoice) {
                try {
                    System.out.print("Enter your choice (1-9): ");
                    choice = input.nextInt();
                    input.nextLine(); // Clear input buffer
                    
                    if(choice >= 1 && choice <= 9) {
                        validChoice = true;
                    } else {
                        System.out.println("Please enter a number between 1 and 9.");
                    }
                }
                catch(InputMismatchException ex) {
                    System.out.println("Please enter a valid number.");
                    input.nextLine(); // Clear input buffer
                }
            }
            
            // Process user choice using switch statement
            switch(choice) {
                case 1:
                    // Add new student to classroom
                    System.out.print("Enter student name: ");
                    String studentName = input.nextLine();
                    classroom.addStudent(studentName);
                    break;
                    
                case 2:
                    // Add new assignment to classroom
                    System.out.print("Enter assignment name: ");
                    String assignmentName = input.nextLine();
                    classroom.addAssignment(assignmentName);
                    break;
                    
                case 3:
                    // Record grade for student on assignment
                    System.out.println("\nAvailable students:");
                    classroom.displayStudents();
                    System.out.print("Enter student name: ");
                    String gradingStudent = input.nextLine();
                    
                    System.out.println("\nAvailable assignments:");
                    classroom.displayAssignments();
                    System.out.print("Enter assignment name: ");
                    String gradingAssignment = input.nextLine();
                    
                    // Get grade with input validation
                    double grade = 0.0;
                    boolean validGrade = false;
                    
                    while(!validGrade) {
                        try {
                            System.out.print("Enter grade (0-100): ");
                            grade = input.nextDouble();
                            input.nextLine(); // Clear input buffer
                            
                            if(grade >= 0 && grade <= 100) {
                                validGrade = true;
                            } else {
                                System.out.println("Grade must be between 0 and 100.");
                            }
                        }
                        catch(InputMismatchException ex) {
                            System.out.println("Please enter a valid number.");
                            input.nextLine(); // Clear input buffer
                        }
                    }
                    
                    classroom.recordGrade(gradingStudent, gradingAssignment, grade);
                    break;
                    
                case 4:
                    // Display comprehensive student report
                    classroom.generateStudentReport();
                    break;
                    
                case 5:
                    // Display class analytics
                    String analytics = classroom.generateClassAnalytics();
                    System.out.println(analytics);
                    break;
                    
                case 6:
                    // Display list of students
                    classroom.displayStudents();
                    break;
                    
                case 7:
                    // Display list of assignments
                    classroom.displayAssignments();
                    break;
                    
                case 8:
                    // Save comprehensive report to file
                    try {
                        String reportContent = classroom.generateClassAnalytics();
                        String timestamp = LocalDateTime.now().format(
                            DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss"));
                        String fullReport = "Report generated on: " + timestamp + "\n" + 
                                          reportContent + "\n" + 
                                          "=".repeat(50) + "\n\n";
                        
                        // Create log file if it doesn't exist and append to it
                        Files.writeString(logFile.toPath(), fullReport, 
                                        StandardOpenOption.CREATE, 
                                        StandardOpenOption.APPEND);
                        
                        System.out.println("Report saved to " + logFile.getName());
                        System.out.println("File location: " + logFile.getAbsolutePath());
                    }
                    catch(IOException ex) {
                        System.out.println("Error saving report: " + ex.getMessage());
                    }
                    break;
                    
                case 9:
                    // Exit program
                    System.out.println("\n=== THANK YOU ===");
                    System.out.println("Thank you for using the Classroom Management System!");
                    System.out.println("Final class statistics:");
                    System.out.println(classroom.generateClassAnalytics());
                    continueProgram = false;
                    break;
            }
        }
        
        // Close scanner to prevent resource leak
        input.close();
    }
}