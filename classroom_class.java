import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Classroom class manages a collection of students and assignments.
 * Provides functionality for adding students/assignments, recording grades,
 * and generating comprehensive reports and analytics.
 */
public class Classroom {
    // Name of the classroom/course
    private String className;
    
    // ArrayList to store all students in the class
    private ArrayList<Student> students;
    
    // ArrayList to store all assignments for the class
    private ArrayList<Assignment> assignments;
    
    /**
     * Constructor to create a new classroom with given name
     * @param className The name of the classroom or course
     */
    public Classroom(String className) {
        this.className = className;
        // Initialize ArrayLists to store students and assignments
        students = new ArrayList<Student>();
        assignments = new ArrayList<Assignment>();
    }
    
    /**
     * Method to add a new student to the classroom
     * Prevents duplicate students from being added
     * @param studentName Name of the student to add
     */
    public void addStudent(String studentName) {
        // Check if student already exists to prevent duplicates
        for(Student student : students) {
            if(student.getName().equalsIgnoreCase(studentName)) {
                System.out.println("Student " + studentName + " already exists in class.");
                return;
            }
        }
        
        // Create new student object and add to list
        Student newStudent = new Student(studentName);
        students.add(newStudent);
        System.out.println("Added student: " + studentName);
    }
    
    /**
     * Method to add a new assignment to the classroom
     * Prevents duplicate assignments from being added
     * @param assignmentName Name of the assignment to add
     */
    public void addAssignment(String assignmentName) {
        // Check if assignment already exists to prevent duplicates
        for(Assignment assignment : assignments) {
            if(assignment.getAssignmentName().equalsIgnoreCase(assignmentName)) {
                System.out.println("Assignment " + assignmentName + " already exists.");
                return;
            }
        }
        
        // Create new assignment object and add to list
        Assignment newAssignment = new Assignment(assignmentName);
        assignments.add(newAssignment);
        System.out.println("Added assignment: " + assignmentName);
    }
    
    /**
     * Method to record a grade for a specific student and assignment
     * Updates both student and assignment records
     * @param studentName Name of the student
     * @param assignmentName Name of the assignment
     * @param grade The grade to record (0-100)
     */
    public void recordGrade(String studentName, String assignmentName, double grade) {
        // Find the student in the list
        Student targetStudent = null;
        for(Student student : students) {
            if(student.getName().equalsIgnoreCase(studentName)) {
                targetStudent = student;
                break;
            }
        }
        
        // Find the assignment in the list
        Assignment targetAssignment = null;
        for(Assignment assignment : assignments) {
            if(assignment.getAssignmentName().equalsIgnoreCase(assignmentName)) {
                targetAssignment = assignment;
                break;
            }
        }
        
        // Check if both student and assignment were found
        if(targetStudent == null) {
            System.out.println("Student " + studentName + " not found.");
            return;
        }
        
        if(targetAssignment == null) {
            System.out.println("Assignment " + assignmentName + " not found.");
            return;
        }
        
        // Record the grade in both student and assignment records
        targetStudent.addGrade(assignmentName, grade);
        targetAssignment.addScore(studentName, grade);
        
        System.out.println("Recorded grade " + grade + " for " + studentName + 
                          " on " + assignmentName);
    }
    
    /**
     * Method to generate and display comprehensive student reports
     * Shows all students ranked by their overall average
     */
    public void generateStudentReport() {
        if(students.isEmpty()) {
            System.out.println("No students in class.");
            return;
        }
        
        System.out.println("\n=== STUDENT GRADE REPORT FOR " + className + " ===");
        
        // Create a copy of students list for sorting
        ArrayList<Student> sortedStudents = new ArrayList<Student>(students);
        
        // Sort students by average grade in descending order
        Collections.sort(sortedStudents, new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.calculateAverage(), s1.calculateAverage());
            }
        });
        
        DecimalFormat gradeFormat = new DecimalFormat("0.00");
        
        // Display each student's information
        for(int i = 0; i < sortedStudents.size(); i++) {
            Student student = sortedStudents.get(i);
            System.out.println((i + 1) + ". " + student.toString());
        }
    }
    
    /**
     * Method to generate comprehensive class analytics
     * Calculates class statistics, grade distributions, and performance metrics
     * @return Formatted string containing detailed analytics
     */
    public String generateClassAnalytics() {
        if(students.isEmpty()) {
            return "No students in class for analytics.";
        }
        
        StringBuilder report = new StringBuilder();
        DecimalFormat gradeFormat = new DecimalFormat("0.00");
        
        report.append("\n=== CLASS ANALYTICS FOR " + className + " ===\n");
        report.append("Total Students: " + students.size() + "\n");
        report.append("Total Assignments: " + assignments.size() + "\n\n");
        
        // Calculate overall class average
        double classTotal = 0.0;
        int studentCount = 0;
        for(Student student : students) {
            if(student.getGradeCount() > 0) {
                classTotal += student.calculateAverage();
                studentCount++;
            }
        }
        
        if(studentCount > 0) {
            double overallAverage = classTotal / studentCount;
            report.append("Overall Class Average: " + gradeFormat.format(overallAverage) + "\n");
        }
        
        // Grade distribution analysis
        int aCount = 0, bCount = 0, cCount = 0, dCount = 0, fCount = 0;
        
        for(Student student : students) {
            if(student.getGradeCount() > 0) {
                double avg = student.calculateAverage();
                if(avg >= 90) aCount++;
                else if(avg >= 80) bCount++;
                else if(avg >= 70) cCount++;
                else if(avg >= 60) dCount++;
                else fCount++;
            }
        }
        
        report.append("\nGrade Distribution:\n");
        report.append("A (90-100): " + aCount + " students\n");
        report.append("B (80-89): " + bCount + " students\n");
        report.append("C (70-79): " + cCount + " students\n");
        report.append("D (60-69): " + dCount + " students\n");
        report.append("F (0-59): " + fCount + " students\n");
        
        return report.toString();
    }
    
    /**
     * Method to display all students in the class
     * Shows numbered list of student names
     */
    public void displayStudents() {
        if(students.isEmpty()) {
            System.out.println("No students in class.");
            return;
        }
        
        System.out.println("Students in " + className + ":");
        for(int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }
    }
    
    /**
     * Method to display all assignments in the class
     * Shows numbered list of assignment names
     */
    public void displayAssignments() {
        if(assignments.isEmpty()) {
            System.out.println("No assignments created.");
            return;
        }
        
        System.out.println("Assignments in " + className + ":");
        for(int i = 0; i < assignments.size(); i++) {
            System.out.println((i + 1) + ". " + assignments.get(i).getAssignmentName());
        }
    }
    
    /**
     * Accessor method to get classroom name
     * @return The name of the classroom
     */
    public String getClassName() {
        return className;
    }
}