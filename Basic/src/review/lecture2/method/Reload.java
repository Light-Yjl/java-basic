package review.lecture2.method;
import java.util.Scanner;
public class Reload{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        double c = sc.nextDouble();
        double d = sc.nextDouble();
        int e = max(a,b);
        double f = max(c,d);
        System.out.println(e);
        System.out.println(f);
    }
    /** int 类型比较max */
    public static int max(int num1,int num2){
        int max;
        if(num1 >= num2){
            max = num1;
        }else{
            max = num2;
        }
        return max;
    }

    /** double 类型比较max */
    public static double max(double num1,double num2){
        double max;
        if(num1 >= num2){
            max = num1;
        }else{
            max = num2;
        }
        return max;
    }
}
