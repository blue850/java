package ShuZu;
import java.util.Scanner;
public class test1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[] =new int[5];
        for (int i =0;i< arr.length;i++){
            System.out.println("输入设定攻击力：");
            arr[i] =  sc.nextInt();
       }
       int max = arr[0];
       for (int i =1;i <arr.length;i++){
        if (max < arr[i]){
            max = arr[i];
        }
       }System.out.println("最大值："+max);
    }
}
