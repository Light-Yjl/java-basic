package review.lecture2;
import static java.lang.Character.*;

public class ascii{
    public static void main(String[] args){
        int a = '2';
        char c = 97;
        char ch = '1';
        System.out.println("a=" + a);
        System.out.println("c=" + c);
        System.out.println(ch >= 'A' && ch <= 'Z');
        boolean flagA = isDigit(a);
        boolean flagA2 = isLetter(a);
        System.out.println(flagA);
        System.out.println(flagA2);
        char c1 = toUpperCase(c);
        System.out.println(c1);
    }
}
