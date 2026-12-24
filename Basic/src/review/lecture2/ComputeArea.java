package review.lecture2;
import java.util.Scanner;
public class ComputeArea {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入圆的半径：");
        double radius = sc.nextDouble();
        double areas;
        areas = radius * radius * 3.14159;
        System.out.println("The area for the circle of radius "+ radius + " is "+ areas);
    }
}
