package ShuZu;

public class test3 {
    public static void main(String[] args){
        //去除数组中重复的的数
        int arr[]={1,2,2,2,3,3,3,1,1};
        int slow=0;
        int fast=1;
        while(fast<arr.length){
            if(arr[slow] == arr[fast]){
                fast++;
            }else{
                slow++;
                arr[slow] = arr[fast];
                fast++;
            }
        }
        for(int i = 0;i <slow;i++){
            System.out.println(arr[i] + " ");
        }
    }
}
