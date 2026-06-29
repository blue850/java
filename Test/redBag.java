package Test;
import java.util.*;
public class redBag {
   public static void main(String[] args) {
    int m,n;
    m = 100;
    n = 8;
    int[] arr = new int [n];
    Random r = new Random();
    int total = 0;
    int j =0;
    for(int i = 0;i<n-1;i++){
        total = m - j;
         arr[i] = r.nextInt( total);
         if (arr[i] <= 0){
            arr[i] = 1;
         }         
         j += arr[i];
         System.out.println(arr[i]);
    }
   }
}
