import java.text.DecimalFormat;
import java.util.HashMap;

/**
 * Assignment class represents a single assignment in the classroom.
 * Manages assignment name and scores for all students who completed it.
 */
public class Assignment {
    // Name of the assignment
    private String assignmentName;
    
    // HashMap to store student names and their scores for this assignment
    private HashMap<String, Double> studentScores;
    
    /**
     * Constructor to create a new assignment with given name
     * @param assignmentName The name of the assignment
     */
    public Assignment(String assignmentName) {
        this.assignmentName = assignmentName;
        // Initialize HashMap to store student scores
        studentScores = new HashMap<String, Double>();
    }
    
    /**
     * Method to add a score for a specific student
     * @param studentName Name of the student
     * @param score The score received on this assignment
     */
    public void addScore(String studentName, double score) {
        studentScores.put(studentName, score);
    }
    
    /**
     * Method to get a student's score for this assignment
     * @param studentName Name of the student
     * @return Score if exists, otherwise -1 to indicate no score
     */
    public double getScore(String studentName) {
        return studentScores.getOrDefault(studentName, -1.0);
    }
    
    /**
     * Method to calculate the class average for this assignment
     * @return The average score across all students who completed the assignment
     */
    public double calculateClassAverage() {
        if(studentScores.isEmpty()) {
            return 0.0;
        }
        
        double total = 0.0;
        for(double score : studentScores.values()) {
            total += score;
        }
        
        return total / studentScores.size();
    }
    
    /**
     * Method to get the number of students who completed this assignment
     * @return Number of students with recorded scores
     */
    public int getStudentCount() {
        return studentScores.size();
    }
    
    /**
     * Accessor method to get assignment name
     * @return The assignment name
     */
    public String getAssignmentName() {
        return assignmentName;
    }
    
    /**
     * Method to create formatted string representation of assignment
     * @return Formatted string with assignment name, class average, and student count
     */
    public String toString() {
        DecimalFormat gradeFormat = new DecimalFormat("0.00");
        return assignmentName + " - Class Average: " + 
               gradeFormat.format(calculateClassAverage()) + 
               " (" + getStudentCount() + " students)";
    }
}