package review.lecture2;
import java.util.Scanner;
public class SalesTax{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double purchase = sc.nextDouble();
        double tax = purchase * 0.06;
        System.out.println((int)(tax * 100) / 100.0);
    }
}
