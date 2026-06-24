package Test;

public class linxing {
    public static void main(String[] args){
        int i,j;
        for (i = 0; i <= 6;i++){
            if(i<=3){
            for(j =1;j<=3-i;j++){
                System.out.print(" ");
            }for(j =1;j<=2*i+1;j++){
                System.out.print("*");
            }
            }
            else{
                for(j = 1;j<=i-3;j++){
            System.out.print(" ");
            }
            for(j =1;j<=13-2*i;j++){
                System.out.print("*");

            }
            }
        System.out.println(" ");
        }
    } 
}
