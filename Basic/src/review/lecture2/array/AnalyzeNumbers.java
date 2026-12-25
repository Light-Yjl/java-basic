package review.lecture2.array;
import java.util.Random;
public class AnalyzeNumbers{
    public static void main(String[] args){
        int[] list = new int[100];
        int sum = 0;
        Random r = new Random();
        for(int i = 0;i < list.length;i++){
            int x = r.nextInt(100) +1;
            list[i] = x;
            sum += x;
        }
        double average = (double)sum / 100;

        int count = 0;
        for(int j = 0; j < list.length ;j++){
            if(list[j] > average){
                count++;
            }
        }

        System.out.println("sum = " + sum);
        System.out.printf("average = %.2f \n",average);
        System.out.printf("大于均值的有 %d 个", count);

    }

}
