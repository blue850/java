import java.io.*;
public class ReadAndWrit {
    public static void main(String[] args){
        try{FileWriter fw = new FileWriter("test.txt");
        fw.write("Hello World");
        fw.close();}catch(Exception e){
            System.out.println("文件写入失败");
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader("test.txt"));
            String line = br.readLine();
            System.out.println(line);
            br.close();
        } catch (Exception e) {
            System.out.println("文件读取失败");
        }
    }
}
