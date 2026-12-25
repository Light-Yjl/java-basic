package review.lecture2.While;
import java.util.Scanner;
public class JustWhile{
    public static void main(String[] args){
        demo2();
    }
    /** 普通的 while 循环*/
    public static void demo1(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 0;
        int sum = 0;
        while(i <= n){
            sum += i;
            i++;
        }
        System.out.println(sum);
    }

    /** 普通的 do while 循环 */
    public static void demo2(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 0;
        int sum = 0;
        do{
            sum += i;
            i++;
        }while(i <= n);
        System.out.println(sum);
    }


}
