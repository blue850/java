package ShuZu;
import java.util.Scanner;
public class ChaZhaoShuJu {
    public static void main(String[] args){
        int arr[] = {1,2,3,4,5};
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要查找的数字");
        int num = sc.nextInt();
        boolean flag = false;
        for(int i =0;i<arr.length;i++){
            if (arr[i] == num){
                System.out.println("查找成功是第" +i+ "个数字");
                flag = true;
                break;
            }
        }if(!flag)System.out.println("数字不存在");
        sc.close();
    }
}
