package inhatc.cse.java.chap11.ex1_tostring;

public class Main {
    public static void main(String[] args) {


    Student s1 = new Student("202401", "홍길동", 1);
    Student s2 = new Student("202401", "홍길동", 1);
    Student s3 = new Student("202402", "김철수", 2);

        System.out.println("--- 학생 정보 (toString) ---");
        System.out.println(s1);
        System.out.println(s3);

        System.out.println("\n--- 학생 비교 (equals) ---");
        System.out.println("s1과 s2는 같은가? " + s1.equals(s2)); // true
        System.out.println("s1과 s3는 같은가? " + s1.equals(s3)); // false

    // 2. WeekDay 전체 내용 출력
        System.out.println("\n--- 요일 정보 전체 출력 ---");
        for (WeekDay day : WeekDay.values()) {
        System.out.println(day);
    }
}}

