package ShuZu;

public class test4 {
    public static void main(String[] args){
        int[] arr = {1,2,3,44,2,4,1};
        int val = 1;
        int j = 0;
        int temp =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] != val){
                arr[j] = arr[i];
                j++;
            }temp = j;
        }for (j =0;j<temp;j++)System.out.println(arr[j]);
    }
}
