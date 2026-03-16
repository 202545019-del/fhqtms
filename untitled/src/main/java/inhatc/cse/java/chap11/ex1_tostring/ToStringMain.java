package inhatc.cse.java.chap11.ex1_tostring;

public class ToStringMain {
    public static void main(String[] args) {
        Book book =new Book(200,"개미");
        System.out.println(book.getBookNumber());
        System.out.println(book.getBookTItle());
        System.out.println(book.toString());
        System.out.println(book);
    }
}
