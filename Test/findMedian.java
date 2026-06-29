package Test;

public class findMedian {
    public static void main(String[] args){
        //1.定义两个数组，先合并数组，然后找出中位数。
        int[] arr1 = {1,3,5,7,9};
        int[] arr2 = {2,3,5,8};
        double number = findMedianSorteArrays(arr1,arr2);
        System.out.println(number);
    }
    public static double findMedianSorteArrays(int[] arr1,int[] arr2){
        //这个方法是把arr1和arr2合并到一个大数组里面
        int temp = 0;
        int[] arr = new int[arr1.length + arr2.length];
        for(int i =0;i<arr1.length;i++){
            arr[i] = arr1[i];
        }
        for (int i = 0;i<arr2.length;i++){
            arr[arr1.length + i] = arr2[i];
        }
        // 冒泡排序（升序）
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        // 计算中位数
        int mid = arr.length / 2;
        if (arr.length % 2 == 1) {
            // 奇数长度：返回中间那个
            return arr[mid];
        } else {
            // 偶数长度：返回中间两个的平均值
            return (arr[mid - 1] + arr[mid]) / 2.0;
        }
    }
}
