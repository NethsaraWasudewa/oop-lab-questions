package lab08;

public class StudentSearchUpdateMain {
    public static void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();
        
        System.out.println("--- Finding Student 1 ---");
        studentDAO.findStudentById(1);
        
        System.out.println("\n--- Updating Mark for Student 1 ---");
        studentDAO.updateStudentMark(1, 95);
        
        System.out.println("\n--- Finding Student 1 After Update ---");
        studentDAO.findStudentById(1);
    }
}