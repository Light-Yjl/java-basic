package review.lecture2.If;
import java.util.Scanner;
public class Switch{
    public static void main(String[] args){
        demo2();
    }
    /** 普通的 switch 加上冒号和 break */
    public static void demo1(){
        Scanner sc = new Scanner(System.in);
        int type = sc.nextInt();
        switch(type){
            case 0 :System.out.println("A");
                    break;
            case 1 :System.out.println("B");
                    break;
            default :System.out.println("C");
                    break;
        }
    }

    /** 带 ->的 switch */
    public static void demo2(){
        Scanner sc = new Scanner(System.in);
        int type = sc.nextInt();
        double money = sc.nextDouble();
        double tax;
        switch(type){
            case 0 -> {
                tax = money * 0.06;
            }
            case 1 -> {
                tax = money * 0.1;
            }
            default ->{
                tax = 0;
            }
        }
        System.out.printf("tax = %.2f" , tax);
    }

}