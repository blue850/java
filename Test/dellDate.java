package Test;
import java.util.*;
public class dellDate{
    public static void main(String[] args) {
        int [] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<arr.length;i++){
            System.out.println("请输入数字：");
            arr[i] = sc.nextInt(); 
        }
        int val = 6;
        int j = 0;
        for(int i =0;i<arr.length;i++){
            if (arr[i] != val){
                arr[j++] = arr[i];
            }
        }
        for(int i = 0;i<j;i++)
        {
            System.out.println("接下来输出的是结果：" +i);
            System.out.println(arr[i]);
        }
    }
}