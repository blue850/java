package date;

public class Dog {
    String name;
   private int age;
    double weight;
    String color;
    public void eat() {
        System.out.println("狗吃东西");
    }
    public void setAge(int age){
       this.age = age;
    }
    public int getAge(){
        return age;
    }
}
