package inhatc.cse.java.chap11.ex1_tostring;

import java.util.Objects;

public class Book extends Object{
    private  int bookNumber;
    private  String bookTItle;

    public Book(int bookNumber, String bookTItle) {
        this.bookNumber = bookNumber;
        this.bookTItle = bookTItle;
    }

    public int getBookNumber() {
        return bookNumber;
    }

    public void setBookNumber(int bookNumber) {
        this.bookNumber = bookNumber;
    }

    public String getBookTItle() {
        return bookTItle;
    }

    public void setBookTItle(String bookTItle) {
        this.bookTItle = bookTItle;
    }

    @Override
    public String toString() {
        return "Book(" +
                "bookNumber=" + bookNumber +
                ", bookTItle='" + bookTItle + '\'' +
                ')';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return bookNumber == book.bookNumber && Objects.equals(bookTItle, book.bookTItle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookNumber, bookTItle);
    }
}
