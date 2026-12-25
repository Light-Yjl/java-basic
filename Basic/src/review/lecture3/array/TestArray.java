package review.lecture3.array;
import java.util.Scanner;
public class TestArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入n:");
        int n = sc.nextInt();
        Circle[] myCircles = new Circle[n];

        for(int i = 0;i<n;i++){
            System.out.println("请输入r:");
            double r = sc.nextDouble();
            myCircles[i] = new Circle(r);
        }
        for(int i = 0;i<n;i++){
            double r = myCircles[i].getRadius();
            double area = myCircles[i].getAreas();
            System.out.printf("第 %d 个 圆的半径是 %.2f ,面积是 %.2f\n",i+1,r,area);
        }

    }
}
