package Test;
import java.util.*;
public class dongTaiChuShiHua {
    public static void main(String[] args){
        int arr[] = new int [5];
        Scanner sc = new Scanner(System.in);
        arr[0] = 2;
        for (int i =0;i<=8;i++)
            {
                if(i>=5){
                System.out.println("超出数组范围");
                break;
              }
              System.out.println("请输入数组数字");
              arr[i] = sc.nextInt();
              System.out.println("数组"+(i+1)+"存储的值\n"+arr[i]);
            } 
         System.out.print("已到达最大存储限制");   
    }
}