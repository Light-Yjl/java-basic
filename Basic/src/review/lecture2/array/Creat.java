package review.lecture2.array;
import java.util.Scanner;
public class Creat{
    public static void main(String[] args){
        demo3();
    }
    /** 创建数组 type[] name = new type[n] */
    public static void demo1(){
        int[] list1 = {1,2,3,4,5};
        int[] list2 = new int[10];
    }
    /**数组的初始化 */
    public static void demo2(){
        //第一种直接写入
        int[] list1 = {1,2,3,4,5};
        //第二种通过遍历写入
        int[] list2 = new int[10];

        Scanner sc = new Scanner(System.in);
        for(int i = 0 ; i < list2.length; i++){
            int x = sc.nextInt();
            list2[i] = x;
        }

    }

    /** 数组的遍历 */
    public static void demo3(){
        int[] list1 = {1,2,3,4,5};
        int[] list2 = new int[3];

        Scanner sc = new Scanner(System.in);
        for(int i = 0 ; i < list2.length; i++){
            int x = sc.nextInt();
            list2[i] = x;
        }

        for(int j = 0 ; j < list1.length ; j++){
            System.out.printf("%d ",list1[j]);
        }
        System.out.println();
        for(int k = 0 ; k < list2.length ; k++){
            System.out.printf("%d ",list2[k]);
        }

    }
}
