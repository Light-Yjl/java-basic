package review.lecture2.method;
import java.util.Scanner;
public class Max{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        int maxNum = max(num1,num2);
        System.out.println(maxNum);
    }
    public static int max(int num1,int num2){
        int max;
        if(num1 >= num2){
            max = num1;
        }else{
            max = num2;
        }
        return max;
    }
}
