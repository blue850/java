package ShuZu;
import java.util.Random;
public class test2 {
    public static void main(String[] args){
        //需求：随机生成10个0~100的书并且存入数组之中，要求每个数都是唯一的；
        //1：需要一个能存放10个数字的数组
        //2.生成10随机的数字；
        //3.确保每个数字唯一；
        int arr[] = new int[10];
        Random r = new Random();
        for (int i =0;i<arr.length;){
            int num = r.nextInt(10) + 1;
            boolean copy = true;
           for (int j =0;j <arr.length;j++){
            if(num == arr[j]){
                copy = false;
            }
            
           } if (copy){
                arr[i] = num; 
                i++; 
            }
        }for(int i =0;i<arr.length;i++){System.out.println(arr[i]);}
    }
}
