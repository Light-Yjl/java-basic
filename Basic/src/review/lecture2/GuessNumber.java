package review.lecture2;
import java.util.Scanner;
import java.util.Random;

public class GuessNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int finite = r.nextInt(99) + 10;
        System.out.println("中奖数字：" + finite);
        System.out.println("请输入一个数字：");
        int num = sc.nextInt();

        String Num = String.valueOf(num);
        String Finite = String.valueOf(finite);

        if(num == finite){
            System.out.println("10000美元");
        }else if(Num.charAt(0) == Finite.charAt(1) &&
                Num.charAt(1) == Finite.charAt(0)){
            System.out.println("3000美元");
        }else if(Num.charAt(0) == Finite.charAt(1) ||
                Num.charAt(1) == Finite.charAt(0) ||
                Num.charAt(0) == Finite.charAt(0) ||
                Num.charAt(1) == Finite.charAt(1)){
            System.out.println("1000美元");
        }else{
            System.out.println("很遗憾，您未中奖");
        }

    }
}
