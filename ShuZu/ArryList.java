package ShuZu;
import java.util.ArrayList;
public class ArryList {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(90);
        list.add(85);
        list.add(78);
        int sum = list.get(0) + list.get(1) + list.get(2);
        System.out.println("平均数：" + sum / 3.0);
    }
}
