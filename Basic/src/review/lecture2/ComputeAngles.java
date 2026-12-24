package review.lecture2;
import java.util.Scanner;
import java.lang.Math;

public class ComputeAngles{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入A的坐标");
        int ax = sc.nextInt();
        int ay = sc.nextInt();
        System.out.println("请输入B的坐标");
        int bx = sc.nextInt();
        int by = sc.nextInt();
        System.out.println("请输入C的坐标");
        int cx = sc.nextInt();
        int cy = sc.nextInt();
        double a = Math.sqrt(Math.pow((cx - bx),2) + Math.pow((cy - by),2));
        double b = Math.sqrt(Math.pow((cx - ax),2) + Math.pow((cy - ay),2));
        double c = Math.sqrt(Math.pow((bx - ax),2) + Math.pow((by - ay),2));

        double A = Math.toDegrees(Math.acos((a*a - b*b -c*c)/(-2 * b * c) ));
        double B = Math.toDegrees(Math.acos((b*b - a*a -c*c)/(-2 * a * c) ));
        double C = Math.toDegrees(Math.acos((c*c - b*b -a*a)/(-2 * b * a) ));

        System.out.println("A:" + A);
        System.out.println("B:" + B);
        System.out.println("C:" + C);

    }
}

