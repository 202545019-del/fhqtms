package inhatc.cse.java.chap11.ex1_tostring;

import java.util.Objects;

public class Student {
    private String studentId; // 학번
    private String name;      // 이름
    private int grade;        // 학년

    public Student(String studentId, String name, int grade) {
        this.studentId = studentId;
        this.name = name;
        this.grade = grade;
    }

    // toString: 학생의 정보를 문자열로 반환
    @Override
    public String toString() {
        return "Student[학번=" + studentId + ", 이름=" + name + ", 학년=" + grade + "]";
    }

    // equals: 학번이 같으면 같은 학생으로 처리
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
