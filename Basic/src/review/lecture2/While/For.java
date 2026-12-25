package review.lecture2.While;
import java.util.Scanner;
public class For{
    public static void main(String[] args){
       demo1();
    }

    /** 普通的 for 循环 */
    public static void demo1(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for( int i = 0; i <= n;i++){
            sum += i;
        }
        System.out.println(sum);
    }
}
