package inhatc.cse.java.chap11.ex4_stringbuffer;

public class StringBufferTest {
    public static void main(String[] args) {
        String str1= new String("Java");
        System.out.println("주소 :"+System.identityHashCode(str1));
        str1= str1+"world";
        System.out.println(str1);
        System.out.println("주소 :"+System.identityHashCode(str1));
        StringBuilder builder =new StringBuilder(str1);
        System.out.println("연산전 주소 :"+System.identityHashCode(str1));

        builder.append(" and ");
        builder.append("android");
        System.out.println(builder);
        System.out.println("연산전 주소 :"+System.identityHashCode(str1));
    }
}
