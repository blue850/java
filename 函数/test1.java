package 函数;
import java.util.Scanner;
public class test1 {
    public static void main(String[] args) {
        //1.创建五个空间的数组；
        //2.键盘输入五个0~100的数字
        //3.去掉一个最高分一个最低分求平均值（这个应该是方法）
        //4.输出成绩
        int [] arr = new int[5];
        int i;
        Scanner sc = new Scanner(System.in);
        for (i=0;i<arr.length;i++){
            System.out.println("输入评分");
            arr[i] = sc.nextInt();
        }
        int sum = getSum(arr);
        System.out.println("最终成绩" +sum);

    }
    public static int getSum(int[] arr) {
        // 冒泡排序：从小到大
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 1; j < arr.length  - i; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        // 去掉最小 arr[0] 和最大 arr[4]，求中间 3 个的平均值
        int sum = 0;
        for (int i = 1; i < arr.length - 1; i++) {
            sum += arr[i];
        }
        return sum / 3;
    }
}