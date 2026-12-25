package review.lecture3.circle;
import java.util.Scanner;
public class TestCircle {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        SimpleCircle circle = new SimpleCircle(r);
        double a = circle.getRadius();
        double area = circle.getAreas();
        double perimeter = circle.getPerimeter();
        System.out.println("a:" + a);
        System.out.printf("半径：%.2f , 面积： %.2f ,周长： %.2f",r,area,perimeter);
    }
}
