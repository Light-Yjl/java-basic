package review.lecture2.If;
import java.util.Scanner;
 public class IfElse{
    public static void main(String[] args){
        demo2();
    }

    /** 两种 if 语句 */
    public static void demo1(){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if (a > 0){
            System.out.println("a > 0");
        }
    }
    //else 子句匹配最近的一块代码中的if子句 ，强制匹配第一个if 子句的话必须添加一对大括号
    public static void demo2() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a > 100 || a < 0){
            System.out.println("输入错误");
        }else if(a >= 90){
            System.out.println("A");
        }else if(a >= 80){
            System.out.println("B");
        }else if(a >= 70){
            System.out.println("C");
        }else{
            System.out.println("D");
        }
    }
}
