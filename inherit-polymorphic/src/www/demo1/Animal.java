package www.demo1;

public class Animal {
    public  String name;
    public int age;

    public Animal(String name,int age)
    {
        this.age = age;
        this.name = name;
    }
    public void eat() {
    System.out.println(this.name +" 正在吃饭...");

    }
}
