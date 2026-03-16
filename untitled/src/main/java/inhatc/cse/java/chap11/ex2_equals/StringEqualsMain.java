package inhatc.cse.java.chap11.ex2_equals;

public class StringEqualsMain {
    public static void main(String[] args) {
        String str1 =new String("JAVA");
        String str2 =new String("JAVA");
        String str3 ="JAVA";
        String str4 ="JAVA";
        str4=str1;
        if(str1==str2){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}
