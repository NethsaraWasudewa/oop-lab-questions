package lab08;

public class Student {
    private int studentId;
    private String studentName;
    private int mark;

    // Constructor [cite: 626]
    public Student(int studentId, String studentName, int mark) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.mark = mark;
    }

    // Getters [cite: 626]
    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public int getMark() { return mark; }
}