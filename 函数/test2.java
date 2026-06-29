package 函数;
import java.util.Random;
public class test2 {
    public static void main(String[] args){
     int[] arr = new int[10];
     Random r =new Random();
     for (int i=0;i<arr.length;i++){
        arr[i] = r.nextInt(100) +1;
     }
    }
    public static int getSum (int[] arr){
        int sum =0;
        int j = 0;
        for (int i=0;i<arr.length;i++){
            if(arr[i] > 60){
            j++;
            }
        }
        sum = j/3;
        return sum;
    }
}
