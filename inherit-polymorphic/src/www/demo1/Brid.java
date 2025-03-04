package www.demo1;

public class Brid extends Animal{
    public Brid(String name, int age) {
        super(name, age);
    }

    public void fly() {
        System.out.println(this.name+" 正在库库飞...");
    }

    @Override
    public void eat() {
        System.out.println(this.name +" 正在吃虫子...");
    }

}
