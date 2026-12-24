package review.lecture2;
import java.util.Scanner;

public class string{
    public static void main(String[] args){
        demo7();
    }
    /** 读取字符串输入 */
    public static void demo1(){
        Scanner sc= new Scanner(System.in);
        //字符串输入，有空格的时候用nextLine，没有空格的时候用next()
        String className = sc.nextLine();
        String mes = "Welcome to";
        System.out.println(mes + " " + className);
    }

    /** length and charAt */
    public static void demo2(){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String mes = sc.nextLine();
        int len1 = str.length();
        int len2 = mes.length();
        System.out.println("str length:" + len1);
        System.out.println("mes length:" + len2);
        for(int i = 0; i < str.length();i++){
            char c = str.charAt(i);
            System.out.println(c);
        }
        String newStr = str.concat(mes);
        System.out.println(newStr);
        //去掉两侧的空格
        String inStr = str.trim();
        System.out.println(inStr);
    }

    /** equals */
    public static void demo3(){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        boolean flag = str1.equals(str2);
        boolean flag2 = str1.equalsIgnoreCase(str2);
        System.out.println(flag);
        System.out.println(flag2);
    }

    /** compareTo */
    public static void demo4(){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        //还有一个compareToIgnoreCase 忽略大小写
        if(str1.compareTo(str2) < 0){
            System.out.println(str1 + " " + str2);
        }else if(str1.compareTo(str2) > 0) {
            System.out.println(str2 + " " + str1);
        }else{
            System.out.println(str1 + " and " + str2 + " are equals");
        }
    }

    /** endsWith  / startsWith */
    public static void demo5(){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        boolean flag = str.startsWith("abc");
        boolean flag2 = str.endsWith(".");
        System.out.println(flag);
        System.out.println(flag2);
    }

    /** subString 左闭右开 */
    public static void demo6(){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String str2 = str.substring(2,4);
        System.out.println(str2);
    }

    /** indexOf 查找指定字符/字符串 */
    public static void demo7(){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int a = str.indexOf('a');
        int b = str.indexOf('a',5);
        System.out.println(a);
        System.out.println(b);
    }

}