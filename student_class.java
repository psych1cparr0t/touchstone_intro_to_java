import java.text.DecimalFormat;
import java.util.HashMap;

/**
 * Student class represents an individual student in a classroom.
 * Manages student name and grades for multiple assignments.
 */
public class Student {
    // Student's full name
    private String name;
    
    // HashMap to store assignment names and corresponding grades
    private HashMap<String, Double> grades;
    
    /**
     * Constructor to create a new student with given name
     * @param name The student's full name
     */
    public Student(String name) {
        this.name = name;
        // Initialize HashMap to store grades for different assignments
        grades = new HashMap<String, Double>();
    }
    
    /**
     * Method to add a grade for a specific assignment
     * @param assignmentName Name of the assignment
     * @param grade The grade received (0-100)
     */
    public void addGrade(String assignmentName, double grade) {
        // Store the grade in HashMap with assignment name as key
        grades.put(assignmentName, grade);
    }
    
    /**
     * Method to calculate and return the student's overall average
     * @return The average grade across all assignments
     */
    public double calculateAverage() {
        // Return 0 if student has no grades recorded
        if(grades.isEmpty()) {
            return 0.0;
        }
        
        // Calculate sum of all grades
        double total = 0.0;
        for(double grade : grades.values()) {
            total += grade;
        }
        
        // Return average by dividing total by number of assignments
        return total / grades.size();
    }
    
    /**
     * Method to get the number of assignments completed by student
     * @return Number of assignments with recorded grades
     */
    public int getGradeCount() {
        return grades.size();
    }
    
    /**
     * Method to get student's grade for a specific assignment
     * @param assignmentName Name of the assignment
     * @return The grade if it exists, otherwise -1 to indicate no grade
     */
    public double getGradeForAssignment(String assignmentName) {
        return grades.getOrDefault(assignmentName, -1.0);
    }
    
    /**
     * Accessor method to get student's name
     * @return The student's name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Method to create a formatted string representation of the student
     * @return Formatted string with student name, average, and assignment count
     */
    public String toString() {
        DecimalFormat gradeFormat = new DecimalFormat("0.00");
        return name + " - Average: " + gradeFormat.format(calculateAverage()) + 
               " (" + getGradeCount() + " assignments)";
    }
}