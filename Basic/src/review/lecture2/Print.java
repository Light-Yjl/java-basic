package review.lecture2;
import java.util.Scanner;
public class Print{
    public static void main(String[] args){
        demo1();
    }
    public static void demo1(){
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        System.out.printf("%.2f", a);
    }
}
