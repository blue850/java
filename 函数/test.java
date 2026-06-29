package 函数;
import java.util.Random;
public class test {
    public static void main(String[] args) {
        int[] arr = new int[10];
        Random r = new Random();

        for (int i = 0; i < arr.length; ) {
            int num = r.nextInt(100) + 1;
            // 调用方法判断是否重复，不重复才存入
            if (!panduan(num, arr)) {
                arr[i] = num;
                i++;
            }
        }

        // 打印结果
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    /**
     * 判断 num 是否在数组中已存在
     * @return true=已存在(重复), false=不存在
     */
    public static boolean panduan(int num, int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]) {
                return true;   // 找到了，重复
            }
        }
        return false;  // 遍历完都没找到，不重复
    }
}
