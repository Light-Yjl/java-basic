package review.lecture2.While;
import java.util.Random;
import java.util.Scanner;
public class CalculationProblems {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        int n = r.nextInt(5,10) + 1;
        int all = n;
        int count = 0;
        System.out.printf("此次测试共 %d 道题\n" , n);
        while (n !=0 ){
            int a = r.nextInt(10);
            int b = r.nextInt(10);
            int finite = a - b;
            System.out.println(a + " - " + b + " = ? ");
            int res = sc.nextInt();
            if(finite == res){
                count ++;
                System.out.println("恭喜答对一题！");
            }else{
                System.out.println("啊哦，这道题做错了~");
            }
            n--;
        }
        double right = (double)count / all;
        System.out.printf("你一共答了 %d 道题,答对了 %d 道题 ,正确率为 %.2f",all,count,right);

    }
}
