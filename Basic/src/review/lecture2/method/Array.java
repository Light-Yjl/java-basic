package review.lecture2.method;

public class Array{
    public static void main(String[] args){
        int[] list ={1,2,3,4,5};
        changeArray(list);
        for(int i = 0; i < list.length ;i++){
            System.out.print(list[i] + " ");
        }
    }
    public static void changeArray(int[] list){
        for(int i = 0; i< list.length ;i++){
            list[i] = list[i] + 1;
        }
    }
}
