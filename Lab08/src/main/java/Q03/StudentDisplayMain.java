package lab08;

public class StudentDisplayMain {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();
        
        // Adding the required additional records [cite: 631]
        studentDAO.addStudent(new Student(2, "Kamal Silva", 74));
        studentDAO.addStudent(new Student(3, "Sunethra Fernando", 91));
        
        System.out.println("\nAll Students:");
        studentDAO.displayAllStudents();
    }
}