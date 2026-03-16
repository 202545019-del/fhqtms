package inhatc.cse.java.chap11.ex2_equals;

import inhatc.cse.java.chap11.ex1_tostring.Book;

public class EqualsMain {
    public static void main(String[] args) {
        Book book1 =new Book(200,"개미");
        Book book3 =book1;
        Book book2 =new Book(200,"개미");
        if (book1.equals(book2)){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
    }
}
